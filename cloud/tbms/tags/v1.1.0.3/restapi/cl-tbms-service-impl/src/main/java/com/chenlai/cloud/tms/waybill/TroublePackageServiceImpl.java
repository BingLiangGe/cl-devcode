/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.common.entity.SessionUser;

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
	private ITroublePackageReplyService troublePackageReplyService;

	@Autowired
	private IWayBillService wayBillService;

	@Override
	public List<TroublePackage> findTroublePackage(TroublePackage troublePackage) throws Exception {
		// 查询运单信息
		List<TroublePackage> troublePackages = troublePackageDao.findTroublePackage(troublePackage);

		if (troublePackages != null && troublePackages.size() > 0) {
			// 添加寄件客户
			for (TroublePackage tps : troublePackages) {
				tps.setSenderCustomer(tps.getWayBillNo());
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
					troublePackageMap.put(new String(tp.getWayBillNo()), tp);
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
	public boolean save(List<TroublePackage> troublePackageList, SessionUser sessionUser) throws Exception {
		// 入库的数据
		if (troublePackageList == null || troublePackageList.size() == 0) {
			return false;
		}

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
			if (existsWayBill(info.getTenantId(), info.getWayBillNo())) {
				info.setBooker(sessionUser.getUserId());
				insert(info);
				wayBillService.updateTroubleCountAdd(info.getTenantId(), info.getWayBillNo());
			} else {
				return false;
			}
		}

		// 调用更新方法
		for (TroublePackage info : updateList) {
			troublePackageDao.update(info);
			// 处理时与已处理才给运单表的troubleCount字段减1
			if (info.getReduce() != null && info.getReduce() == 1 && info.getState() != null && info.getState() == 2) {
				wayBillService.updateTroubleCountReduce(info.getTenantId(), info.getWayBillNo());
			}
		}

		// 根据租户ID及运单号删除
		for (TroublePackage info : deleteList) {
			troublePackageDao.delete(info.getTenantId(), info.getTroublePackageId());
			// 根据租户ID以及问题件ID删除回复列表记录
			troublePackageReplyService.delete(info.getTenantId(), info.getTroublePackageId());
		}
		return true;
	}

	@Override
	public boolean existsWayBill(Integer tenantId, String wayBillNo) throws Exception {
		int count = troublePackageDao.findWayBillCount(tenantId, wayBillNo);
		return count == 0 ? false : true;
	}

	@Override
	public void insert(TroublePackage troublePackage) throws Exception {
		troublePackageDao.insert(troublePackage);
	}
}
