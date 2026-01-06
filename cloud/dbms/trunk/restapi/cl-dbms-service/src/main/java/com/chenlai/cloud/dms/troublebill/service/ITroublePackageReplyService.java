/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.troublebill.service;

import java.util.List;

import com.chenlai.cloud.dms.troublebill.entity.TroublePackageReply;

/**
 * 问题件回复Service接口
 *
 * @author Lance.Lin
 */
public interface ITroublePackageReplyService {

	/**
	 * 根据问题件ID查询问题件回复
	 *
	 * @param troublePackageReply 传入对象参数
	 * @return
	 * @throws Exception
	 */
	public List<TroublePackageReply> findByTroublePackageId(TroublePackageReply troublePackageReply) throws Exception;

	/**
	 * 问题件回复内容查询
	 *
	 * @param troublePackageReply 传入对象参数
	 * @param tenantId 登录者租户ID
	 * @param replyer 登录者
	 * @param replyBranchCode 登录者网点编号
	 * @return
	 * @throws Exception
	 */
	public List<TroublePackageReply> findTroublePackageReply(TroublePackageReply troublePackageReply, Integer tenantId, Integer replyer,
			String replyBranchCode) throws Exception;

	/**
	 *
	 * 根据租户ID及运单号删除
	 *
	 * @param troublePackageReplyList 删除的集合
	 */
	public void delete(Integer tenantId, Integer troublePackageId) throws Exception;

	/**
	 * 添加回复
	 *
	 * @param troublePackageReply 对象参数的传入
	 * @throws Exception
	 */
	public boolean save(List<TroublePackageReply> troublePackageReplyList) throws Exception;
}
