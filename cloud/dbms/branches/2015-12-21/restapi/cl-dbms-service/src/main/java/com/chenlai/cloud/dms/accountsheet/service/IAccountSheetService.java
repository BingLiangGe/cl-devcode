/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.accountsheet.service;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.dms.accountsheet.entity.AccountSheet;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheetDetail;
import com.chenlai.cloud.dms.accountsheet.entity.AccountSheetObj;
import com.chenlai.cloud.dms.accountsheet.entity.BranchShipmentsStatics;
import com.chenlai.cloud.dms.signbill.entity.SignBill;

/**
 * 对账接口
 * 
 * @author jerry.chen
 */
public interface IAccountSheetService {

	/**
	 * 新增对账单
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void add(AccountSheet accountSheet);

	/**
	 * 修改对账单
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void update(AccountSheet accountSheet);

	/**
	 * 删除对账单
	 *
	 * @param tenantId - 租户ID
	 * @param sheetId - 对账单唯一主键
	 */
	public void delete(Integer tenantId, Integer sheetId);

	/**
	 * 查找对账单
	 *
	 * @param accountSheets - 对账单实体列表（查询条件）
	 * @param queryType - 查询类型：1-按运单查询，2-按订单查询
	 * @return List<AccountSheet>
	 */
	public List<AccountSheet> find(List<AccountSheet> accountSheets, String queryType);

	/**
	 * 保存对账单
	 *
	 * @param accountSheet - 对账单实体
	 */
	public void save(List<AccountSheet> main);

	/**
	 * 判断对账单是否存在
	 *
	 * @param tenantId - 租户ID
	 * @param orderNo - 订单号
	 * @param waybillNo - 运单编号
	 * @param center - 所属网点中心（所属财务中心）
	 * @return true or false
	 */
	public boolean exist(Integer tenantId, String orderNo, String waybillNo, String center);

	/**
	 * 网点货量统计查询
	 *
	 * @param branchShipmentsStatics 网点货量统计查询实体类
	 * @return
	 */
	public List<BranchShipmentsStatics> findBranchShipmentsStatics(BranchShipmentsStatics branchShipmentsStatics);

	/**
	 * 
	 * 查询对账单明细数据
	 *
	 * @param tenantId 租户id
	 * @param branchCode 下一站(网点编号)
	 * @param createStartTime 账单开始时间（查询条件）
	 * @param createEndTime 账单结束时间（查询条件）
	 * @param statustr 对账单状态，已签收或未签收
	 * @author infi.wang 2015-08-31
	 * @return 账单明细数据
	 */
	public List<AccountSheetDetail> findAccountSheetDetail(Integer tenantId, String branchCode, Date createStartTime, Date createEndTime,
			String statustr);

	/**
	 * 根据租户ID、订单编号更新确认状态
	 *
	 * @param accountSheets
	 */
	public List<AccountSheet> updateByorderNo(List<AccountSheet> accountSheets, Integer userId);

	/**
	 * 
	 * 修改签收人信息
	 *
	 * @param tenantId 租户id
	 * @param orderNo 订单编号
	 * @param signState 签收状态
	 * @param signBranch 签收网点
	 * @param signDate 签收时间
	 * @author infi.wang 2015-09-15
	 */
	public void updateSign(Integer tenantId, String orderNo, Integer signState, String signBranch, Date signDate);

	/**
	 * 网点货量统计按网点进行查询
	 *
	 * @param branchShipmentsStatics
	 * @return
	 */
	public List<BranchShipmentsStatics> findBranchShipmentsStaticsByBranch(BranchShipmentsStatics branchShipmentsStatics);

	/**
	 * 网点货量统计按日期进行查询
	 *
	 * @param branchShipmentsStatics
	 * @return
	 */
	public List<BranchShipmentsStatics> findBranchShipmentsStaticsByDate(BranchShipmentsStatics branchShipmentsStatics);

	/**
	 * 
	 * 根据订单表查询账单记录
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月25日-下午6:46:53
	 * @param tenantId
	 * @param orderNo
	 * @return AccountSheet
	 * @exception
	 */
	public AccountSheet findAccountSheetByOrderNo(Integer tenantId, String orderNo);

	/**
	 * 
	 * 批量修改签收人信息
	 *
	 * @param tenantId 租户id
	 * @param signState 签收状态
	 * @param signBranch 签收网点
	 * @param signBillList 签收实体集合
	 * @author infi.wang 2015-09-22
	 */
	public void batchUpdateSign(Integer tenantId, Integer signState, String signBranch, List<SignBill> signBillList);

	/**
	 * 账单统计查询
	 *
	 * @param tenantId 租户id
	 * @param accountSheetObj 账单统计实体类
	 */
	public List<AccountSheetObj> accountSheetstatisticsQuery(Integer tenantId, String queryType, AccountSheetObj accountSheetObj);

	/**
	 * 账单详细查询
	 *
	 * @param tenantId 租户id
	 * @param accountSheetObj 账单详细实体类
	 */
	public List<AccountSheet> accountSheetstatisticsDetailQuery(Integer tenantId, String queryType, AccountSheet accountSheet);
}
