/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.listener;

import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.paas.common.helper.SignHelper;
import com.chenlai.cloud.paas.common.listener.AbstractListener;
import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.paas.common.util.HttpClientUtils;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.payorder.service.IPayOrderService;
import com.chenlai.cloud.pay.queue.SaveNotifyQueue;
import com.chenlai.cloud.pay.queue.SendNotifyQueue;
import com.chenlai.cloud.pay.sys.entity.Notify;
import com.chenlai.cloud.pay.sys.service.INotifyService;
import com.chenlai.cloud.pay.sys.service.IProductService;
import com.chenlai.cloud.utils.PayUtils;

/**
 * 向业务系统发送通知监听
 * 
 * @author Swing.luo
 */
public class SendNotifyListener extends AbstractListener {

	private SendNotifyQueue sendNotifyQueue = SendNotifyQueue.getInstance();

	private SaveNotifyQueue saveNotifyQueue = SaveNotifyQueue.getInstance();

	@Autowired
	private INotifyService notifyService;

	@Autowired
	private IPayOrderService payOrderService;

	@Autowired
	private IProductService productService;

	/**
	 * 下次通知的间隔时间 以,分隔 单位为分钟 间隔规则：2m,10m,10m,1h,2h,6h,15h
	 */
	private static Integer[] TIMES = new Integer[] { 2, 10, 10, 60, 120, 360, 1800 };

	/**
	 * 
	 * 向业务系统发送通知服务
	 * 
	 * @author Swing.luo
	 */
	class NotifyRunner implements Runnable {

		@Override
		public void run() {
			while (isRunning) {
				try {
					// 获取消息通知
					Notify notify = sendNotifyQueue.take();
					// 业务处理
					this.handler(notify);
				} catch (Exception e) {
					logger.error("Send Notify Listener Error ", e);
				}
			}
		}

		private void handler(Notify notify) {
			Date now = DateUtils.getNow();
			String notifyId = null;
			String notifyType = null;
			String orderNo = null;
			String result = null;
			try {
				notifyType = notify.getNotifyType();
				orderNo = notify.getOrderNo();
				notifyId = notify.getNotifyId();
				if (PayContants.NotifyType.PAY.equals(notifyType)) {
					// 发送付款通知
					result = sendPayNotify(notifyId, notifyType, orderNo);
				} else if (PayContants.NotifyType.REFUND.equals(notifyType)) {
					// 发送退款通知
					result = sendRefundNotify(notifyId, notifyType, orderNo);
				}
				logger.debug("服务器发送通知【NotifyTpye:{}】【NotifyId:{}】【OrderNo:{}】-> 返回结果【{}】", notifyType, notifyId, orderNo, result);
				// 通知次数1
				Integer notifyNum = notify.getNotifyNum();
				// 设置通知时间
				notify.setNotifyTime(now);
				notify.setResponseText(result);
				// 发起业务通知请求
				if (PayContants.NotifyStatus.SUCCESS.equalsIgnoreCase(result)) {
					notify.setStatus(PayContants.NotifyStatus.SUCCESS);
					notify.setRunStatus(PayContants.NotifyRunStatus.END);// 结束
					notify.setResponseText(result);
				} else {
					notify.setStatus(PayContants.NotifyStatus.FAILED);
					// 通知次数达到极限
					if (notifyNum >= TIMES.length) {
						notify.setRunStatus(PayContants.NotifyRunStatus.END);
					} else {
						notify.setNextNotifyTime(DateUtils.addMinute(now, TIMES[notifyNum]));
						// 等待执行
						notify.setRunStatus(PayContants.NotifyRunStatus.WAIT);
					}
				}
				// 通知次数+1
				notify.setNotifyNum(notifyNum + 1);
			} catch (Exception e) {
				logger.error("发送通知【{}】出现异常", notify.getNotifyId(), e);
				// 出现异常，回到等待状态，启动下一次执行
				notify.setRunStatus(PayContants.NotifyRunStatus.WAIT);
			} finally {
				// 保存通知到数据库队列中
				saveNotifyQueue.put(notify);
				now = null;
				notifyId = null;
				notifyType = null;
				orderNo = null;
				result = null;
			}
		}

		/**
		 * 
		 * 付款通知
		 *
		 * @param notifyId 通知Id
		 * @param notifyType 通知类型
		 * @param orderNo 订单号
		 * @return
		 */
		private String sendPayNotify(String notifyId, String notifyType, String orderNo) {
			PayOrder payOrder = payOrderService.queryByPayNo(orderNo);
			// 封装通知函数的参数
			Map<String, String> paramMap = PayUtils.getNotifyMap(payOrder);
			paramMap.put("notifyId", notifyId);
			paramMap.put("notifyType", notifyType);
			// 获取产品密钥,生成签名
			String productKey = productService.getProductKey(payOrder.getProductCode());
			String mysign = SignHelper.buildMysign(paramMap, productKey);
			paramMap.put("sign", mysign);
			// 通知URL
			String notifyUrl = payOrder.getNotifyUrl();
			// 发起业务通知请求
			return HttpClientUtils.post(notifyUrl, paramMap);
		}

		/**
		 * 
		 * 退款通知
		 *
		 * @param notifyId
		 * @param notifyType
		 * @param orderNo
		 * @return
		 */
		private String sendRefundNotify(String notifyId, String notifyType, String orderNo) {
			return null;
		}
	}

	@Override
	public void init() {
		// 设置线程
		super.setRunnable(new NotifyRunner());
	}
}
