package com.chenlai.cloud.dms.expresstrack.service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.order.dao.IOrderDao;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.signbill.dao.ISignBillDao;
import com.chenlai.cloud.dms.signbill.service.ISignBillService;
import com.chenlai.cloud.dms.transitbill.dao.ITransitBillDao;
import com.chenlai.cloud.dms.troublebill.dao.ITroublePackageDao;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.StringUtil;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;

/**
 * 快件跟踪 业务逻辑实现
 * 
 * @author arvin.yang
 *
 */

@Service("expresstrackService")
public class IExpresstrackServiceImpl implements IExpresstrackService {
	private static final Logger logger = LoggerFactory.getLogger(IExpresstrackServiceImpl.class);

//	@Autowired
//	private IBranchService branchService;

	@Autowired
	private IOrderDao orderDao;

	@Autowired
	private ITransitBillDao transitBillDao;

	@Autowired
	private ITroublePackageDao troublePackageDao;

	@Autowired
	private ISignBillDao signBillDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private ISignBillService signBillService;

	@Autowired
	private IUserService userService;

	/**
	 * 
	 * 获取问题件的原因名称
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月9日-下午2:43:10
	 * @param tenantId 租户ID
	 * @param TroubleTypeId 主键ID
	 * @throws Exception
	 * @return String 原因名称
	 * @exception
	 */
	private String findTroubleTypeNameById(Integer tenantId, Integer TroubleTypeId) throws Exception {
		String troubleTypeName = "";
		try {
			IDynamicEntity dynamicEntity = dynamicEntityService.findById(tenantId, "pub_troubletype", TroubleTypeId);
			if (dynamicEntity != null) {
				troubleTypeName = (String) dynamicEntity.get("troubleTypeName");
			}
		} catch (NumberFormatException e) {
			throw e;
		} catch (SQLException e) {
			throw e;
		}
		return troubleTypeName;
	}

	/**
	 * 根据多个订单编号查询订单信息
	 * 
	 * @param tenantId
	 * @param orderNos
	 * @return
	 */
	public List<Order> findByOrderNos(Integer tenantId, List<String> orderNos) {
		if (orderNos == null || orderNos.isEmpty()) {
			return new ArrayList<Order>();
		}
		List<Order> orders = orderDao.findByOrderNos(tenantId, trimOrderCodeList(orderNos));
		return orders;
	}

	/**
	 * 订单列表去除空格
	 *
	 * @param orderNos
	 */
	private List<String> trimOrderCodeList(List<String> orderNos) {
		List<String> orderList = new ArrayList<String>();
		for (String str : orderNos) {
			if (StringUtils.isNotBlank(str)) {
				orderList.add(str.trim());
			}
		}
		return orderList;
	}

	/**
	 * 获取订单最新状态
	 *
	 * @param tenantId
	 * @param orderNos
	 * @return
	 */
	@Override
	public List<OrderState> findStateByOrderNos(Integer tenantId, List<String> orderNos1) {
		if (orderNos1 == null || orderNos1.isEmpty()) {
			return new ArrayList<OrderState>();
		}
		List<String> orderNos = trimOrderCodeList(orderNos1);
		List<OrderState> orderOrderStates = orderDao.findStateOrderByOrderNos(tenantId, orderNos);
		List<OrderState> transitBillOrderStates = transitBillDao.findStateScanTrBillByOrderNos(tenantId, orderNos);
		List<OrderState> troubleorderStates = troublePackageDao.findStateTroubleByOrderNos(tenantId, orderNos);
		List<OrderState> signBillDaoorderStates = signBillDao.findStateScanBillByOrderNos(tenantId, orderNos);
		List<OrderState> orderStates = new ArrayList<OrderState>();
		List<String> branchList = new ArrayList<String>();
		// 订单状态Map
		LinkedHashMap<String, List<OrderState>> orderMap = new LinkedHashMap<String, List<OrderState>>();
		initOrderStateList(orderNos, branchList, orderMap, orderStates, orderOrderStates, transitBillOrderStates, troubleorderStates,
				signBillDaoorderStates);
		// 获取网点信息
		List<Branch> branchObjList = new ArrayList<Branch>();
		if (!branchList.isEmpty()) {
//			branchObjList = branchService.findBranchByCodeAndTenant(branchList, tenantId);
		}
		HashMap<String, String> branchNameMap = new HashMap<String, String>();
		for (Branch branch : branchObjList) {
			branchNameMap.put(branch.getBranchCode().trim(), branch.getBranchName() == null ? "" : branch.getBranchName());
		}
		// 获取用户信息数据集
		List<User> users = userService.findUserList(tenantId);
		HashMap<String, String> usersCodeNameMap = new HashMap<String, String>();
		HashMap<Integer, String> usersIdNameMap = new HashMap<Integer, String>();
		for (User user : users) {
			usersCodeNameMap.put(user.getUserCode().trim(), user.getUserName() == null ? "" : user.getUserName());
			usersIdNameMap.put(user.getUserId(), user.getUserName() == null ? "" : user.getUserName());
		}
		checkOrderState(usersCodeNameMap, usersIdNameMap, branchNameMap, tenantId, orderStates);
		return orderStates;
	}

	/**
	 * 获取订单最近状态
	 *
	 * @param orderNos
	 * @param orderMap
	 * @param orderStates
	 * @param orderOrderStates
	 * @param transitBillOrderStates
	 * @param troubleorderStates
	 * @param signBillDaoorderStates
	 */
	private void initOrderStateList(List<String> orderNos, List<String> branchList, LinkedHashMap<String, List<OrderState>> orderMap,
			List<OrderState> orderStates, List<OrderState> orderOrderStates, List<OrderState> transitBillOrderStates,
			List<OrderState> troubleorderStates, List<OrderState> signBillDaoorderStates) {
		for (String str : orderNos) {
			orderMap.put(str, new ArrayList<OrderState>());
		}
		for (OrderState orderState : orderOrderStates) {
			initBranchList(orderState, branchList);
			List<OrderState> tempList = (List<OrderState>) orderMap.get(orderState.getOrderNo());
			tempList.add(orderState);
			orderMap.put(orderState.getOrderNo(), tempList);
		}
		for (OrderState orderState : transitBillOrderStates) {
			initBranchList(orderState, branchList);
			List<OrderState> tempList = (List<OrderState>) orderMap.get(orderState.getOrderNo());
			tempList.add(orderState);
			orderMap.put(orderState.getOrderNo(), tempList);
		}
		for (OrderState orderState : troubleorderStates) {
			initBranchList(orderState, branchList);
			List<OrderState> tempList = (List<OrderState>) orderMap.get(orderState.getOrderNo());
			tempList.add(orderState);
			orderMap.put(orderState.getOrderNo(), tempList);
		}
		for (OrderState orderState : signBillDaoorderStates) {
			initBranchList(orderState, branchList);
			List<OrderState> tempList = (List<OrderState>) orderMap.get(orderState.getOrderNo());
			tempList.add(orderState);
			orderMap.put(orderState.getOrderNo(), tempList);
		}
		for (String str : orderMap.keySet()) {
			List<OrderState> tempList = orderMap.get(str);
			if (!tempList.isEmpty()) {
				Collections.sort(tempList);
				OrderState tempOrderState = tempList.get(tempList.size() - 1);
				OrderState orderStatel = new OrderState();
				orderStatel.setBookBranchCode(tempOrderState.getBookBranchCode());
				orderStatel.setBookTime(tempOrderState.getBookTime());
				orderStatel.setCreateDate(tempOrderState.getCreateDate());
				orderStatel.setCreator(tempOrderState.getCreator());
				orderStatel.setOrderDetailStates(tempOrderState.getOrderDetailStates());
				orderStatel.setOrderNo(tempOrderState.getOrderNo());
				orderStatel.setOrderTime(tempOrderState.getOrderTime());
				orderStatel.setPreOrNextStation(tempOrderState.getPreOrNextStation());
				orderStatel.setRs(tempOrderState.getRs());
				orderStatel.setScanDate(tempOrderState.getScanDate());
				orderStatel.setScanType(tempOrderState.getScanType());
				orderStatel.setSignName(tempOrderState.getSignName());
				orderStatel.setSiteCode(tempOrderState.getSiteCode());
				orderStatel.setSiteOperator(tempOrderState.getSiteOperator());
				orderStatel.setState(tempOrderState.getState());
				orderStatel.setTroubleTypeId(tempOrderState.getTroubleTypeId());
				orderStates.add(orderStatel);
			}
		}
	}

	/**
	 * 获取订单状态明细
	 *
	 * @param tenantId
	 * @param orderNos
	 * @return
	 */
	@Override
	public List<OrderState> findStateDetail(Integer tenantId, String orderNo) {
		if (orderNo == null || StringUtils.isBlank(orderNo)) {
			return new ArrayList<OrderState>();
		}
		List<OrderState> orderStates = new ArrayList<OrderState>();
		List<String> tempList = new ArrayList<String>();
		List<String> branchList = new ArrayList<String>();
		tempList.add(orderNo.trim());
		List<OrderState> orderOrderStates = orderDao.findStateOrderByOrderNos(tenantId, tempList);
		List<OrderState> transitBillOrderStates = transitBillDao.findStateScanTrBillByOrderNos(tenantId, tempList);
		List<OrderState> troubleorderStates = troublePackageDao.findStateTroubleByOrderNos(tenantId, tempList);
		List<OrderState> signBillDaoorderStates = signBillDao.findStateScanBillByOrderNos(tenantId, tempList);
		initOrderDetailList(orderStates, branchList, orderOrderStates, transitBillOrderStates, troubleorderStates, signBillDaoorderStates);
		// 获取网点信息
		List<Branch> branchObjList = new ArrayList<Branch>();
		if (!branchList.isEmpty()) {
//			branchObjList = branchService.findBranchByCodeAndTenant(branchList, tenantId);
		}
		HashMap<String, String> branchNameMap = new HashMap<String, String>();
		for (Branch branch : branchObjList) {
			branchNameMap.put(branch.getBranchCode().trim(), branch.getBranchName() == null ? "" : branch.getBranchName());
		}
		// 获取用户信息
		List<User> users = userService.findUserList(tenantId);
		HashMap<String, String> usersCodeNameMap = new HashMap<String, String>();
		HashMap<Integer, String> usersIdNameMap = new HashMap<Integer, String>();
		for (User user : users) {
			usersCodeNameMap.put(user.getUserCode().trim(), user.getUserName() == null ? "" : user.getUserName());
			usersIdNameMap.put(user.getUserId(), user.getUserName() == null ? "" : user.getUserName());
		}
		checkOrderState(usersCodeNameMap, usersIdNameMap, branchNameMap, tenantId, orderStates);
		return orderStates;
	}

	/**
	 * 获取订单详细状态
	 *
	 * @param orderStates
	 * @param orderOrderStates
	 * @param transitBillOrderStates
	 * @param troubleorderStates
	 * @param signBillDaoorderStates
	 */
	private void initOrderDetailList(List<OrderState> orderStates, List<String> branchList, List<OrderState> orderOrderStates,
			List<OrderState> transitBillOrderStates, List<OrderState> troubleorderStates, List<OrderState> signBillDaoorderStates) {
		for (OrderState orderState : orderOrderStates) {
			orderStates.add(orderState);
			initBranchList(orderState, branchList);
		}
		for (OrderState orderState : transitBillOrderStates) {
			orderStates.add(orderState);
			initBranchList(orderState, branchList);
		}
		for (OrderState orderState : troubleorderStates) {
			orderStates.add(orderState);
			initBranchList(orderState, branchList);
		}
		for (OrderState orderState : signBillDaoorderStates) {
			orderStates.add(orderState);
			initBranchList(orderState, branchList);
		}
		Collections.sort(orderStates);
	}

	/**
	 * 网点编号集合
	 *
	 * @param orderState
	 * @param branchList
	 */
	private void initBranchList(OrderState orderState, List<String> branchList) {
		if (!StringUtil.isNullOrEmpty(orderState.getSiteCode())) {
			branchList.add(orderState.getSiteCode().trim());
		}
		if (!StringUtil.isNullOrEmpty(orderState.getPreOrNextStation())) {
			branchList.add(orderState.getPreOrNextStation().trim());
		}
		if (!StringUtil.isNullOrEmpty(orderState.getBookBranchCode())) {
			branchList.add(orderState.getBookBranchCode().trim());
		}
	}

	/**
	 * 给订单设置状态
	 * 
	 * @param tenantId
	 * @param orderStates
	 * @return
	 */
	private void checkOrderState(HashMap<String, String> usersCodeNameMap, HashMap<Integer, String> usersIdNameMap,
			HashMap<String, String> branchNameMap, Integer tenantId, List<OrderState> orderStates) {
		for (OrderState orderState : orderStates) {
			// 扫描类型 操作网点 扫描员 上一站/下一站/问题原因id
			String scanType = orderState.getScanType();
			String siteCode = orderState.getSiteCode();
			String siteOperator = orderState.getSiteOperator();
			String preOrNextStation = orderState.getPreOrNextStation();
			// 根据编号获得扫描员名称
			if (StringUtils.isNotBlank(siteOperator)) {
				siteOperator = usersCodeNameMap.get(siteOperator) == null ? "" : usersCodeNameMap.get(siteOperator);
			}
			// 根据网点编号获得网点名称
			if (StringUtils.isNotBlank(siteCode)) {
				siteCode = branchNameMap.get(siteCode) == null ? "" : branchNameMap.get(siteCode);
			}
			if (orderState.getOrderTime() != null) {
				// 已下单
				if (StringUtils.isNotBlank(orderState.getCreator())) {
					String creator = usersIdNameMap.get(Integer.valueOf(orderState.getCreator())) == null ? "" : usersIdNameMap.get(Integer
							.valueOf(orderState.getCreator()));
					orderState.setState("已下单,操作员:" + creator);
				} else {
					orderState.setState("已下单,操作员:");
				}
			} else if (StringUtils.isNotBlank(orderState.getSignName())) {
				// 已签收
				orderState.setState("已签收,签收人:" + orderState.getSignName());
			} else if (orderState.getTroubleTypeId() != null) {
				// 问题件 问题原因
				try {
					String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), orderState.getTroubleTypeId());
					String bookBranch = branchNameMap.get(orderState.getBookBranchCode()) == null ? "" : branchNameMap.get(orderState
							.getBookBranchCode());
					orderState.setState("在" + bookBranch + "网点成为问题件,问题原因:" + troubleName);
				} catch (Exception e) {
					// 异常处理
					logger.error("问题原因查询失败！", e);
				}
			} else if (StringUtils.isNotBlank(scanType)) {
				// 订单扫描类型跟踪
				switch (scanType) {
				case DMSConstant.TRANSITBILL_SCANTYPE_ONE:
					// 已收件
					orderState.setState(siteCode + "已收件,扫描员:" + siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWO:
					// 已发件 下一站
					preOrNextStation = branchNameMap.get(preOrNextStation) == null ? "" : branchNameMap.get(preOrNextStation);
					orderState.setState(siteCode + "已发件,预计发往" + preOrNextStation + ",扫描员:" + siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_THREE:
					// 已到件
					orderState.setState("已到达" + siteCode + ",扫描员:" + siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_FOUR:
					// 已派件 將操作员编号改为名称
					preOrNextStation = usersCodeNameMap.get(preOrNextStation) == null ? "" : usersCodeNameMap.get(preOrNextStation);
					orderState.setState(siteCode + "正在派件,派件员:" + preOrNextStation);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_EIGHT:
					// 留仓件 留仓原因
					try {
						String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), Integer.parseInt(preOrNextStation));
						orderState.setState("在" + siteCode + "网点成为留仓件,留仓原因:" + troubleName);
					} catch (Exception e) {
						// 异常处理
						logger.error("留仓原因查询失败！", e);
					}
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_ELEVEN:
					// 已柜台到件
					orderState.setState("已柜台到达" + siteCode + ",扫描员:" + siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_THIRTEEN:
					// 退件发件扫描
					preOrNextStation = branchNameMap.get(preOrNextStation);
					orderState.setState(siteCode + "已退件发件,预计发往" + preOrNextStation + ",扫描员:" + siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_FOURTEEN:
					// 退件到件扫描
					orderState.setState("已退件到达" + siteCode + ",扫描员:" + siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWENTY:
					// 退件收件扫描
					orderState.setState(siteCode + "已退件收件,扫描员:" + siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWENTYONE:
					// 退件返件
					orderState.setState("已退件返件,扫描员:" + siteOperator);
					break;
				}
			}
		}
	}

	/*
	 * 获取订单最新状态与订单详细
	 */
	@Override
	public List<OrderState> findOrderStateAndDetail(Integer tenantId, List<String> orderNos1) {
		if (orderNos1 == null || orderNos1.isEmpty()) {
			return new ArrayList<OrderState>();
		}
		List<String> orderNos = trimOrderCodeList(orderNos1);
		List<OrderState> orderOrderStates = orderDao.findStateOrderByOrderNos(tenantId, orderNos);
		List<OrderState> transitBillOrderStates = transitBillDao.findStateScanTrBillByOrderNos(tenantId, orderNos);
		List<OrderState> troubleorderStates = troublePackageDao.findStateTroubleByOrderNos(tenantId, orderNos);
		List<OrderState> signBillDaoorderStates = signBillDao.findStateScanBillByOrderNos(tenantId, orderNos);
		List<OrderState> orderStates = new ArrayList<OrderState>();
		List<String> branchList = new ArrayList<String>();
		// 获取网点信息
		List<Branch> branchObjList = new ArrayList<Branch>();
		if (!branchList.isEmpty()) {
//			branchObjList = branchService.findBranchByCodeAndTenant(branchList, tenantId);
		}
		HashMap<String, String> branchNameMap = new HashMap<String, String>();
		for (Branch branch : branchObjList) {
			branchNameMap.put(branch.getBranchCode().trim(), branch.getBranchName() == null ? "" : branch.getBranchName());
		}
		// 获取用户信息数据集
		List<User> users = userService.findUserList(tenantId);
		HashMap<String, String> usersCodeNameMap = new HashMap<String, String>();
		HashMap<Integer, String> usersIdNameMap = new HashMap<Integer, String>();
		for (User user : users) {
			usersCodeNameMap.put(user.getUserCode().trim(), user.getUserName() == null ? "" : user.getUserName());
			usersIdNameMap.put(user.getUserId(), user.getUserName() == null ? "" : user.getUserName());
		}
		checkOrderState(usersCodeNameMap, usersIdNameMap, branchNameMap, tenantId, orderOrderStates);
		checkOrderState(usersCodeNameMap, usersIdNameMap, branchNameMap, tenantId, transitBillOrderStates);
		checkOrderState(usersCodeNameMap, usersIdNameMap, branchNameMap, tenantId, troubleorderStates);
		checkOrderState(usersCodeNameMap, usersIdNameMap, branchNameMap, tenantId, signBillDaoorderStates);
		// 订单状态Map
		LinkedHashMap<String, List<OrderState>> orderMap = new LinkedHashMap<String, List<OrderState>>();
		initOrderStateList(orderNos, branchList, orderMap, orderStates, orderOrderStates, transitBillOrderStates, troubleorderStates,
				signBillDaoorderStates);
		// 将订单详细状态有序的放到订单状态列表中
		for (OrderState orderState : orderStates) {
			orderState.setOrderDetailStates(orderMap.get(orderState.getOrderNo()));
		}
		return orderStates;
	}
}
