/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.troublebill.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.troublebill.dao.ITroublePackageReplyDao;
import com.chenlai.cloud.dms.troublebill.entity.TroublePackageReply;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 问题件回复实现类
 * 
 * @author Lance.Lin
 */
@Service("troublePackageReplyService")
public class TroublePackageReplyServiceImpl implements ITroublePackageReplyService {

	@Autowired
	private ITroublePackageReplyDao troublePackageReplyDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<TroublePackageReply> findByTroublePackageId(TroublePackageReply troublePackageReply) throws Exception {
		return troublePackageReplyDao.findTroublePackageReply(troublePackageReply);
	}

	@Override
	public List<TroublePackageReply> findTroublePackageReply(TroublePackageReply troublePackageReply, Integer tenantId, Integer replyer,
			String replyBranchCode) throws Exception {
		List<TroublePackageReply> result = new ArrayList<TroublePackageReply>();
		troublePackageReply.setReplyTime(new Date());
		troublePackageReply.setReplyBranchCode(replyBranchCode);
		troublePackageReply.setReplyer(replyer);
		troublePackageReply.setTenantId(tenantId);
		troublePackageReply.setReplyContent(null);
		troublePackageReply.setReplyInfo(null);

		List<TroublePackageReply> troublePackageReplys = troublePackageReplyDao.findTroublePackageReply(troublePackageReply);
		if (troublePackageReplys != null && troublePackageReplys.size() > 0) {
			List<String> replyInfo = new ArrayList<String>();
			// 动态查询回复网点和回复人
			List<IDynamicEntity> branch = dynamicEntityService.find(tenantId, "pub_branch");
			List<IDynamicEntity> user = dynamicEntityService.find(tenantId, "pub_user");
			for (TroublePackageReply tpr : troublePackageReplys) {
				StringBuffer sb = new StringBuffer();
				// 存储回复内容
				for (int i = 0; i < branch.size(); i++) {
					if (branch.get(i).getValue("branchCode").equals(tpr.getReplyBranchCode())) {
						sb.append(branch.get(i).getValue("branchName")).append("　");
					}
				}
				for (int i = 0; i < user.size(); i++) {
					if (user.get(i).getValue("userId").equals(tpr.getReplyer())) {
						sb.append(user.get(i).getValue("userName")).append("　");
					}
				}
				sb.append(DateUtil.formatISODate(tpr.getReplyTime())).append("\n");
				sb.append(tpr.getReplyContent()).append("\n");
				replyInfo.add(sb.toString());
			}
			troublePackageReply.setReplyInfo(replyInfo);
		}
		result.add(troublePackageReply);
		return result;
	}

	@Override
	public void delete(Integer tenantId, Integer troublePackageId) throws Exception {
		troublePackageReplyDao.delete(tenantId, troublePackageId);
	}

	@Override
	public boolean save(List<TroublePackageReply> troublePackageReplyList) throws Exception {
		// 入库的数据
		if (troublePackageReplyList == null || troublePackageReplyList.size() == 0) {
			return false;
		}

		// 拆分需要新增的数据
		List<TroublePackageReply> insertList = new ArrayList<TroublePackageReply>();
		for (TroublePackageReply tpr : troublePackageReplyList) {
			insertList.add(tpr);
		}

		// 调用新增方法
		for (TroublePackageReply info : insertList) {
			troublePackageReplyDao.insert(info);
		}
		return true;
	}
}
