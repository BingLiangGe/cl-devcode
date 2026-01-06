/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.api;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.chenlai.cloud.paas.common.contant.PayContants;
import com.chenlai.cloud.paas.common.exception.PAYException;
import com.chenlai.cloud.paas.common.helper.ParameterHelper;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.paas.common.util.NoUtils;
import com.chenlai.cloud.paas.common.util.ParamValid;
import com.chenlai.cloud.pay.api.entity.PayInfo;
import com.chenlai.cloud.pay.api.helper.BeanHelper;
import com.chenlai.cloud.pay.api.helper.ValidateHelper;
import com.chenlai.cloud.pay.api.param.PayParam;
import com.chenlai.cloud.pay.api.param.RefundParam;
import com.chenlai.cloud.pay.api.result.PayListResult;
import com.chenlai.cloud.pay.api.result.PayResult;
import com.chenlai.cloud.pay.api.result.RefundListResult;
import com.chenlai.cloud.pay.api.result.RefundResult;
import com.chenlai.cloud.pay.api.service.IPayService;
import com.chenlai.cloud.pay.payorder.entity.PayOrder;
import com.chenlai.cloud.pay.payorder.service.IPayOrderService;
import com.chenlai.cloud.pay.refund.entity.RefundOrder;
import com.chenlai.cloud.pay.refund.service.IRefundOrderService;
import com.chenlai.cloud.pay.sys.entity.Notify;
import com.chenlai.cloud.pay.sys.service.INotifyService;
import com.chenlai.cloud.pay.sys.service.IProductService;

/**
 * 支付对外服务业务实现类<br>
 * 提供创建支付订单，订单状态查询功能
 * 
 * @author swing.luo
 */
@Service("payService")
public class PayServiceImpl implements IPayService {

	private Logger logger = LoggerFactory.getLogger(PayServiceImpl.class);

	private final static String SYSTEM_ERROR = "SYSTEM_ERROR";

	/**
	 * 过期时间，60秒
	 */
	private final static int EXPIRED_TIME = 60;

	/**
	 * 退款期限，30天
	 */
	private final static int EXPIRED_DAY = 30;

	@Autowired
	private IPayOrderService payOrderService;

	@Autowired
	private IRefundOrderService refundOrderService;

	@Autowired
	private IProductService productService;

	@Autowired
	private INotifyService notifyService;

	/**
	 * 不支持事物
	 */
	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public PayResult createPay(PayParam param) {
		String payNo = null;
		PayOrder payOrder = null;
		PayResult payResult = null;
		String productKey = null;
		try {
			payResult = new PayResult();
			// 订单的参数效验
			ValidateHelper.validatePayParam(param);
			// 获取产品密钥，并且签名效验
			productKey = this.getProductKey(param.getProductCode());
			ValidateHelper.virefySign(param.toMap(), productKey, param.getSign());

			// 如果业务订单号已经存在，并且验证通过，则返回原支付订单信息，无需创建新订单
			payOrder = payOrderService.queryByBusinessNo(param.getProductCode(), param.getBusinessNo());
			if (payOrder != null) {
				// 业务验证
				ValidateHelper.validatePayBusi(payOrder, param);
				payNo = payOrder.getPayNo();
			} else {
				// 将参数转换为payOrder
				payOrder = BeanHelper.convertToPayOrder(param);
				// 生成订单号
				payNo = NoUtils.payNo();
				payOrder.setPayNo(payNo);
				payOrder.setCreateTime(DateUtils.getNow());
				payOrder.setTradeStatus(PayContants.TradeStatus.WAIT_PAY);
				payOrderService.savePayOrder(payOrder);
			}
			// 设置支付订单号
			payResult.setPayNo(payNo);
		} catch (PAYException e) {
			payResult.setSuccess(false);
			payResult.setErrorCode(e.getCode());
			payResult.setErrorMessage(e.getMessage());
		} catch (Exception e) {
			logger.error("COMMON : Create pay order error :", e);
			payResult.setSuccess(false);
			payResult.setErrorCode(SYSTEM_ERROR);
			payResult.setErrorMessage(MessageHelper.getMessage(SYSTEM_ERROR));
		}
		return payResult;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public RefundResult createRefund(RefundParam param) {
		RefundOrder refundOrder = null;
		RefundResult refundResult = null;
		String refundNo = null;
		String productKey = null;
		try {
			refundResult = new RefundResult();
			// 订单的参数效验
			ValidateHelper.validateRefundParam(param);
			// 获取产品密钥，并且签名效验
			productKey = this.getProductKey(param.getProductCode());
			ValidateHelper.virefySign(param.toMap(), productKey, param.getSign());
			// 如果业务订单号已经存在，并且验证通过，则返回原支付订单信息，无需创建新订单
			refundOrder = refundOrderService.queryByBusinessNo(param.getProductCode(), param.getBusinessNo());
			if (refundOrder != null) {
				// 业务验证
				ValidateHelper.validateRefundBusi(refundOrder, param);
				refundNo = refundOrder.getRefundNo();
				refundResult.setRefundNo(refundNo);
				return refundResult;
			}
			// 判断原订单信息是否存在并且成功支付
			PayOrder payOrder = payOrderService.queryByPayNo(param.getPayNo());
			if (payOrder == null || !PayContants.TradeStatus.TRADE_SUCCESS.equals(payOrder.getTradeStatus())) {
				throw new PAYException("RETURN_PAYORDER_NOT_EXIST");
			}
			Date now = DateUtils.getNow();
			// 超过指定时间的订单不允许退款，默认30天
			if (DateUtils.getDayBetween(payOrder.getPaymentTime(), now) > EXPIRED_DAY) {
				throw new PAYException("PAYORDER_OVERDUE");
			}
			// 判断订单是否已经办理过退款
			if (PayContants.RefundStatus.REFUND_SUCCESS.equals(payOrder.getRefundStatus())) {
				throw new PAYException("PAYORDER_HAS_REFUND");
			}
			// 退款金额不能超过原支付金额
			if (NumberUtils.createBigDecimal(param.getRefundFee()).compareTo(payOrder.getTotalFee()) > 0) {
				throw new PAYException("REFUNDFEE_NOT_MORE_THAN_PAYFEE");
			}
			// 将参数转换为payOrder
			refundOrder = BeanHelper.convertToRefundOrder(param);
			// 生成订单号
			refundNo = NoUtils.refundNo();
			refundOrder.setRefundNo(refundNo);
			refundOrder.setCreateTime(now);
			refundOrder.setRefundStatus(PayContants.RefundStatus.WAIT_REFUND);
			refundOrderService.saveOrder(refundOrder);
			// 设置支付订单号
			refundResult.setRefundNo(refundNo);
		} catch (PAYException e) {
			refundResult.setSuccess(false);
			refundResult.setErrorCode(e.getCode());
			refundResult.setErrorMessage(e.getMessage());
		} catch (Exception e) {
			logger.error("COMMON : Create pay order error :", e);
			refundResult.setSuccess(false);
			refundResult.setErrorCode(SYSTEM_ERROR);
			refundResult.setErrorMessage(MessageHelper.getMessage(SYSTEM_ERROR));
		}
		return refundResult;
	}

	@Override
	@Transactional(readOnly = true)
	public PayListResult queryPayResult(String productCode, String sign, String[] payNos) {
		PayListResult payListResult = new PayListResult();
		List<PayOrder> payOrderList = null;
		List<PayInfo> payInfoList = null;
		try {
			ParamValid.validNull(productCode, "PRODUCT_MUST_NOT_BE_NULL");
			ParamValid.validNull(sign, "SIGN_MUST_NOT_BE_NULL");
			if (payNos == null || payNos.length > 100) {
				throw new PAYException("PAYNOS_ILLEGAL");
			}
			// 获取产品密钥，并且签名效验
			String productKey = this.getProductKey(productCode);
			// 将参数封装到map中
			Map<String, String> param = new HashMap<String, String>();
			param.put("productCode", productCode);
			param.put("payNos", ParameterHelper.joinArray(payNos));
			// 验证签名
			ValidateHelper.virefySign(param, productKey, sign);
			payOrderList = payOrderService.getSuccessByPayNos(payNos);
			if (payOrderList == null || payOrderList.isEmpty()) {
				return payListResult;
			}
			payInfoList = new ArrayList<PayInfo>(payOrderList.size());
			for (PayOrder payOrder : payOrderList) {
				payInfoList.add(BeanHelper.convertToPayInfo(payOrder));
			}
			payListResult.setResults(payInfoList);
		} catch (PAYException e) {
			payListResult.setSuccess(false);
			payListResult.setErrorCode(e.getCode());
			payListResult.setErrorMessage(e.getMessage());
		} catch (Exception e) {
			logger.error("COMMON : Create pay order error :", e);
			payListResult.setSuccess(false);
			payListResult.setErrorCode(SYSTEM_ERROR);
			payListResult.setErrorMessage(MessageHelper.getMessage(SYSTEM_ERROR));
		}
		return payListResult;
	}

	@Override
	@Transactional(readOnly = true)
	public RefundListResult queryRefundResult(String productCode, String sign, String[] refundNos) {
		return null;
	}

	@Override
	@Transactional(readOnly = true, propagation = Propagation.NOT_SUPPORTED)
	public boolean verifyNotify(String notifyId) {
		try {
			// 逻辑验证
			Notify notify = notifyService.queryByNotifyId(notifyId);
			if (notify == null) {
				return false;
			}
			Date now = DateUtils.getNow();
			// 通知状态已结束，并且超过60秒，notifyId则失效
			if (notify.getRunStatus().equals(PayContants.NotifyRunStatus.END)
					&& DateUtils.getSecondBetween(notify.getNotifyTime(), now) > EXPIRED_TIME) {
				return false;
			}
		} catch (Exception e) {
			logger.error("验证通知ID出现异常", e);
			return false;
		}
		return true;
	}

	/**
	 * 
	 * 获取产品密钥,如果产品为空，则抛出异常
	 *
	 * @param productCode
	 * @return
	 */
	private String getProductKey(String productCode) {
		String productKey = productService.getProductKey(productCode);
		ParamValid.validNull(productKey, "PRODUCT_NOT_FOUND");
		return productKey;
	}

}
