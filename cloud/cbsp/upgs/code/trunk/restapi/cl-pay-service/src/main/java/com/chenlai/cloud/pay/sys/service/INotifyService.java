/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.sys.service;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.pay.sys.entity.Notify;

/**
 * 通知服务Service
 * 
 * @author swing.luo
 */
public interface INotifyService {

	/**
	 * 保存通知信息
	 * 
	 * @param orderNo 订单号
	 * @param notifyType 通知类型
	 */
	public void saveNotify(String orderNo, String notifyType);

	/**
	 * 
	 * 修改通知消息
	 *
	 * @param notify
	 */
	public void updateNotify(Notify notify);

	/**
	 * 
	 * 根据notifyId 查询数据
	 *
	 * @param notifyId
	 * @return
	 */
	public Notify queryByNotifyId(String notifyId);

	/**
	 * 
	 * 根据订单号和通知类型查找
	 *
	 * @param notifyType 通知类型PAY,REFUND
	 * @param orderNo 订单编号
	 * @return
	 */
	public Notify queryByOrderNo(String notifyType, String orderNo);

	/**
	 * 
	 * 获取需要执行的通知信息
	 *
	 * @param runTime 运行时间 nextNotifyTime小于此时间
	 * @param status 通知状态 ： FAILED ，只有失败的才发送通知
	 * @param runStatus 运行状态 ： 0 = 等待执行
	 * @return
	 */
	public List<Notify> getRunNotifys(Date runTime, String status, int runStatus);

	/**
	 * 
	 * 批量通知状态
	 * 
	 * @param notifyIds 需要通知集合
	 * @param runStatus 运行状态 ：1=正在执行
	 */
	public void updateRunStatus(List<String> notifyIds, int runStatus);
}
