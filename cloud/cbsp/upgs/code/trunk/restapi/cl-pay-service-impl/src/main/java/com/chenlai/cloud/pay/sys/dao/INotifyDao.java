/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.pay.sys.dao;

import java.util.Date;
import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.pay.IPayMarker;
import com.chenlai.cloud.pay.sys.entity.Notify;

/**
 * 通知Dao
 * 
 * @author swing.luo
 */
public interface INotifyDao extends IPayMarker {
	/**
	 * 
	 * 增加通知消息
	 *
	 * @param notify
	 */
	public void addNotify(Notify notify);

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
	 * @param notifyType
	 * @param orderNo
	 * @return
	 */
	public Notify queryByOrderNo(@Param("notifyType") String notifyType, @Param("orderNo") String orderNo);

	/**
	 * 
	 * 获取需要执行的通知信息
	 *
	 * @param runTime 运行时间 nextNotifyTime小于此时间
	 * @param status 通知状态 ： FAILED ，只有失败的才发送通知
	 * @param runStatus 运行状态 ： 0 = 等待执行
	 * @return
	 */
	public List<Notify> getRunNotifys(@Param("runTime") Date runTime, @Param("status") String status, @Param("runStatus") int runStatus);

	/**
	 * 
	 * 批量通知状态
	 * 
	 * @param notifyIds 需要通知集合
	 * @param runStatus 运行状态 ：1=正在执行
	 */
	public void updateRunStatus(@Param("notifyIds") List<String> notifyIds, @Param("runStatus") int runStatus);
}
