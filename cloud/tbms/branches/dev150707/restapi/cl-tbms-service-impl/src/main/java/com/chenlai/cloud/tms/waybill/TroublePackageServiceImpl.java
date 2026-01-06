/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.waybill;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.session.UserSession;

/**
 * 问题件登记实现类
 *
 * @author Lance.Lin
 */
@Service("troublePackageService")
public class TroublePackageServiceImpl implements ITroublePackageService {
	
	private static Logger log = LoggerFactory.getLogger(TroublePackageServiceImpl.class);

	@Autowired
	private ITroublePackageDao troublePackageDao;

	@Autowired
	private ITroublePackageReplyService troublePackageReplyService;

	@Autowired
	private IWayBillService wayBillService;
	
	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<TroublePackage> findTroublePackage(TroublePackage troublePackage) throws Exception {
		String innerCode = troublePackage.getInnerCode();
		Integer tenantId = troublePackage.getTenantId();
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("innerCode", innerCode);
		List<IDynamicEntity> branchs = null;
		List<String> branchCodes = new ArrayList<String>();
		try {
			branchs = dynamicEntityService.find(tenantId, "pub_branch",paramsMap, true);
			if(null != branchs && branchs.size() > 0){
				for(int i=0; i<branchs.size(); i++){
					branchCodes.add((String) branchs.get(i).get("branchCode"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
			log.error("查询网点名称失败", e);
		}
		troublePackage.setBranchCodes(branchCodes);
		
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
	public boolean save(List<TroublePackage> troublePackageList, UserSession sessionUser) throws Exception {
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
