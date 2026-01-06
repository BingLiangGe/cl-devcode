/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.troublebill.service;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.order.service.IOrderService;
import com.chenlai.cloud.dms.troublebill.dao.ITroublePackageDao;
import com.chenlai.cloud.dms.troublebill.entity.TroublePackage;
import com.chenlai.cloud.dms.troublebill.entity.TroublePackage.troubleState;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 问题件登记实现类
 *
 * @author Lance.Lin
 */
@Service("troublePackageService")
public class TroublePackageServiceImpl implements ITroublePackageService {

	@Autowired
	private ITroublePackageDao troublePackageDao;

	@Autowired
	private IOrderService orderService;

	@Autowired
	private ITroublePackageReplyService troublePackageReplyService;

	@Override
	public List<TroublePackage> findTroublePackage(TroublePackage troublePackage) throws Exception {
		// 查询运单信息
		List<TroublePackage> troublePackages = troublePackageDao.findTroublePackage(troublePackage);

		if (troublePackages != null && troublePackages.size() > 0) {
			// 添加寄件客户
			for (TroublePackage tps : troublePackages) {
				// 改变附件的空值
				if (tps.getAttachUrl() == null) {
					tps.setAttachUrl("");
				}
				if (tps.getAttachName() == null) {
					tps.setAttachName("");
				}
			}
			// 根据输入的单号排序,IdentityHashMap是一个允许key重复的HashMap,只有当key的内存地址相等时才认为是重复,所以这里用new String(wayBillNo)作为key
			if (troublePackage.getWayBillNos() != null && troublePackage.getWayBillNos().size() > 0) {
				IdentityHashMap<String, TroublePackage> troublePackageMap = new IdentityHashMap<String, TroublePackage>();
				for (TroublePackage tp : troublePackages) {
					troublePackageMap.put(new String(tp.getOrderNo()), tp);
				}

				// 清空库存List，重新排序后再依次放入
				troublePackages.clear();

				Iterator<String> iterator = null;
				for (String wayBillNo : troublePackage.getWayBillNos()) {
					iterator = troublePackageMap.keySet().iterator();
					while (iterator.hasNext()) {
						String key = iterator.next();
						if (wayBillNo.equals(key)) {
							troublePackages.add(troublePackageMap.get(key));
						}
					}
				}
			}
		}
		return troublePackages;
	}

	@Override
	public void save(List<TroublePackage> troublePackageList, UserSession sessionUser, StaticExchangeEntity<TroublePackage> entities)
			throws Exception {
		// 入库的数据
		if (troublePackageList != null && !troublePackageList.isEmpty()) {
			// 拆分需要新增、更新及删除的数据
			List<TroublePackage> insertList = new ArrayList<TroublePackage>();
			List<TroublePackage> updateList = new ArrayList<TroublePackage>();
			List<TroublePackage> deleteList = new ArrayList<TroublePackage>();
			for (TroublePackage troublePackage : troublePackageList) {
				if (troublePackage.inserted()) {
					insertList.add(troublePackage);
				} else if (troublePackage.updated()) {
					updateList.add(troublePackage);
				} else if (troublePackage.deleted()) {
					deleteList.add(troublePackage);
				}
			}
			// 增加方法
			for (TroublePackage info : insertList) {
				info.setBooker(sessionUser.getUserCode());
				insert(info);
				orderService.updateTroubleCountAdd(info.getTenantId(), info.getOrderNo());
				// 问题件登记时修改订单状态为问题件 2015-10-9 hardy.cui
				orderService.updateByOrderNo(info.getTenantId(), info.getOrderNo(),DMSConstant.ORDER_STATE_SEVEN);
			}
			// 调用更新方法
			for (TroublePackage info : updateList) {
				Integer tenantId = info.getTenantId();
				TroublePackage dbTroublePackage = troublePackageDao.findTroublePackageById(tenantId, info.getTroublePackageId());
				int dbstate = dbTroublePackage.getState();
				int upstate = info.getState();
				if (troubleState.TREATING.getValue() == dbstate && upstate == troubleState.UNTREATED.getValue()) {
					// 处理中的状态不能改成未处理
					entities.setErrorCode("d6005");
					entities.setErrorMessage(MessageHelper.getMessage("d6005"));
				}
				troublePackageDao.update(info);
				// 处理时与已处理才给运单表的troubleCount字段减1
				if (info.getReduce() != null && info.getReduce() == 1 && info.getState() != null && info.getState() == 2) {
					orderService.updateTroubleCountReduce(tenantId, info.getOrderNo());
				}
			}
			// 根据租户ID及运单号删除
			for (TroublePackage info : deleteList) {
				troublePackageDao.delete(info.getTenantId(), info.getTroublePackageId());
				// 根据租户ID以及问题件ID删除回复列表记录
				troublePackageReplyService.delete(info.getTenantId(), info.getTroublePackageId());
			}
		} else {
			// t5001=问题件保存失败！
			entities.setErrorCode("d6001");
			entities.setErrorMessage(MessageHelper.getMessage("d6001"));
		}
	}

	@Override
	public boolean existsOrder(Integer tenantId, String orderNo) throws Exception {
		return orderService.findOrderCount(tenantId, orderNo);
	}

	@Override
	public void insert(TroublePackage troublePackage) throws Exception {
		troublePackageDao.insert(troublePackage);
	}
}
