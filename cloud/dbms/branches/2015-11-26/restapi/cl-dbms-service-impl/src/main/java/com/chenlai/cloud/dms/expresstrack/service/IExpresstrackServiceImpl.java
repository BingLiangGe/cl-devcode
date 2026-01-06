package com.chenlai.cloud.dms.expresstrack.service;

import java.sql.SQLException;
import java.util.List;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.dms.expresstrack.dao.IExpresstrackDao;
import com.chenlai.cloud.dms.expresstrack.entity.ExpressModel;
import com.chenlai.cloud.dms.expresstrack.entity.OrderState;
import com.chenlai.cloud.dms.order.entity.Order;
import com.chenlai.cloud.dms.signbill.entity.SignBill;
import com.chenlai.cloud.dms.signbill.service.ISignBillService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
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
	@Autowired
	private IBranchService branchService;

	@Autowired
	private IExpresstrackDao expresstrackDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private ISignBillService signBillService;

	@Autowired
	private IUserService userService;
	
	@Override
	public List<ExpressModel> findByOrderNo(String tenantId, String orderNo) throws Exception {
		List<ExpressModel> list = expresstrackDao.findByOrderNo(tenantId, orderNo);
		for (ExpressModel expressModel : list) {
			String sanType = expressModel.getScanType();
			// 扫描网点
			String address = expressModel.getAddress();
			expressModel.setAddress(findBranhNameByCode(Integer.valueOf(tenantId), address));
			String preOrNextStation = expressModel.getPreOrNextStation();
			// 上一站 下一站
			if (DMSConstant.TRANSITBILL_SCANTYPE_SEVEN.equals(sanType)) {
				// 问题件
				try {
					String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), Integer.parseInt(preOrNextStation));
					expressModel.setPreOrNextStation(troubleName);
				} catch (Exception e) {
					throw e;
				}
			} else if (DMSConstant.TRANSITBILL_SCANTYPE_EIGHT.equals(sanType)) {
				// 留仓件
				try {
					String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), Integer.parseInt(preOrNextStation));
					expressModel.setPreOrNextStation(troubleName);
				} catch (Exception e) {
					throw e;
				}
			} else {
				expressModel.setPreOrNextStation(findBranhNameByCode(Integer.valueOf(tenantId), preOrNextStation));
			}
		}
		// 签收数据
		List<SignBill> signBills = signBillService.findSignBillByOrderNo(Integer.parseInt(tenantId), orderNo);
		if (signBills != null && !signBills.isEmpty()) {
			for (int i = 0; i < signBills.size(); i++) {
				SignBill signBill = signBills.get(i);
				ExpressModel expressModel = new ExpressModel();
				String branchName = findBranhNameByCode(Integer.valueOf(tenantId), signBill.getBranchCode());
				expressModel.setAddress(branchName);
				expressModel.setOrderNo(orderNo);
				expressModel.setPhotograph(signBill.getPhotograph());
				expressModel.setScanDate(signBill.getCreateDate());
				expressModel.setScanType(DMSConstant.TRANSITBILL_SCANTYPE_ELEVEN);
				expressModel.setSignName(signBill.getSignName());
				list.add(expressModel);
			}
		}
		return list;
	}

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
	 * 
	 * 根据网点code获取网点name
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年9月9日-下午3:13:42
	 * @param tenantId 租户ID
	 * @param branchCode 网点编码
	 * @return String 网点名称
	 * @exception
	 */
	private String findBranhNameByCode(Integer tenantId, String branchCode) {
		String branchName = "";
		Branch preOrNextbranch = branchService.findByCode(tenantId, branchCode);
		if (preOrNextbranch != null) {
			branchName = preOrNextbranch.getBranchName();
		}
		return branchName;
	}
	
	@Override
	public List<Order> findByOrderNos(Integer tenantId,List<String> orderNos) {
		List<Order> orders = expresstrackDao.findByOrderNos(tenantId,orderNos);
		return orders;
	}
	
	/**
	 * 通过用户编号获得用户名称
	 * @param staffCode
	 * @param staffs
	 * @return
	 */
	public String findUserNameByCode(String userCode,List<User> users){
		String userName = "";
		for(User user : users){
			if(user.getUserCode().toString().equals(userCode)){
				userName = user.getUserName();
				break;
			}
		}
		return userName;
	}
	
	/**
	 * 通过用户ID获得用户名称
	 * @param staffCode
	 * @param staffs
	 * @return
	 */
	public String findUserNameById(String userId,List<User> users){
		String userName = "";
		for(User user : users){
			if(user.getUserId().toString().equals(userId)){
				userName = user.getUserName();
				break;
			}
		}
		return userName;
	}
	@Override
	public List<OrderState> findStateByOrderNos(Integer tenantId,
			List<String> orderNos) {
		List<OrderState> orderStates = expresstrackDao.findStateByOrderNos(tenantId,orderNos);
		//获取用户信息数据集
		List<User> users = userService.findUserList(tenantId);
		//list所有订单的信息  过滤数据
		for(OrderState orderState : orderStates){
			//扫描类型    操作网点  扫描员  上一站/下一站/问题原因id
			String scanType = orderState.getScanType();
			String siteCode = orderState.getSiteCode();
			String siteOperator = orderState.getSiteOperator();
			String preOrNextStation = orderState.getPreOrNextStation();
			//根据编号获得扫描员名称
			if(StringUtils.isNotBlank(siteOperator)){
				siteOperator = findUserNameByCode(siteOperator, users);
			}
			//根据网点编号获得网点名称
			if(StringUtils.isNotBlank(siteCode)){
				siteCode = findBranhNameByCode(Integer.valueOf(tenantId), siteCode);
			}
			//刚下单
			if(orderState.getOrderTime() != null){
				//將操作员编号改为名称
				String creator = orderState.getCreator();
				creator = findUserNameById(creator, users);
				orderState.setState("已下单,操作员:"+creator);
			} else if(orderState.getSignName() != null){
				//签收件
				orderState.setState("已签收,签收人:"+orderState.getSignName());
			} else if(orderState.getTroubleTypeId() != null){
				//留仓件  留仓原因
				try {
					String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), orderState.getTroubleTypeId());
					String bookBranch = findBranhNameByCode(Integer.valueOf(tenantId),orderState.getBookBranchCode());
					orderState.setState("在"+bookBranch+"网点成为问题件,问题原因:"+troubleName);
				} catch (Exception e) {
					//异常处理
					logger.error("问题原因查询失败！",e);
				}
			} else if(StringUtils.isNotBlank(scanType)){
				// 订单扫描类型跟踪
				switch (scanType) {
				case DMSConstant.TRANSITBILL_SCANTYPE_ONE:
					//已收件
					orderState.setState(siteCode+"已收件,扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWO:
					//已发件  下一站
				    preOrNextStation = findBranhNameByCode(Integer.valueOf(tenantId), preOrNextStation);
					orderState.setState(siteCode+"已发件,预计发往"+preOrNextStation+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_THREE:
					//已到件
					orderState.setState("已到达"+siteCode+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_FOUR:
					//已派件   將操作员编号改为名称
					preOrNextStation = findUserNameByCode(preOrNextStation, users);
					orderState.setState(siteCode+"正在派件,派件员:"+preOrNextStation);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_SEVEN:
					//问题件   问题原因
					try {
						String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), Integer.parseInt(preOrNextStation));
						orderState.setState("在"+siteCode+"网点成为问题件,问题原因:"+troubleName);
					} catch (Exception e) {
						//异常处理
						logger.error("问题原因查询失败！",e);
					}
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_EIGHT:
					//留仓件   留仓原因
					try {
						String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), Integer.parseInt(preOrNextStation));
						orderState.setState("在"+siteCode+"网点成为留仓件,留仓原因:"+troubleName);
					} catch (Exception e) {
						//异常处理
						logger.error("留仓原因查询失败！",e);
					}
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_ELEVEN:
					//已柜台到件
					orderState.setState("已柜台到达"+siteCode+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_THIRTEEN:
					//退件发件扫描
					preOrNextStation = findBranhNameByCode(Integer.valueOf(tenantId), preOrNextStation);
					orderState.setState(siteCode+"已退件发件,预计发往"+preOrNextStation+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_FOURTEEN:
					//退件到件扫描
					orderState.setState("已退件到达"+siteCode+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWENTY:
					//退件收件扫描
					orderState.setState(siteCode+"已退件收件,扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWENTYONE:
					//退件返件
					orderState.setState("已退件返件,扫描员:"+siteOperator);
					break;
				}
			}
		}
		return orderStates;
	}

	@Override
	public List<OrderState> findStateDetail(Integer tenantId, String orderNo) {
		List<OrderState> orderStates = expresstrackDao.findStateDetail(tenantId, orderNo);
		//获取用户信息数据集
		List<User> users = userService.findUserList(tenantId);
		for(OrderState orderState : orderStates){
			//扫描类型    操作网点  扫描员   上一站/下一站/问题原因id
			String scanType = orderState.getScanType();
			String siteCode = orderState.getSiteCode();
			String siteOperator = orderState.getSiteOperator();
			String preOrNextStation = orderState.getPreOrNextStation();
			//根据编号获得扫描员名称
			if(StringUtils.isNotBlank(siteOperator)){
				siteOperator = findUserNameByCode(siteOperator, users);
			}
			//根据网点编号获得网点名称
			if(StringUtils.isNotBlank(siteCode)){
				siteCode = findBranhNameByCode(Integer.valueOf(tenantId), siteCode);
			}
			if(orderState.getOrderTime() != null){
				// 已下单
				String creator = orderState.getCreator();
				creator = findUserNameById(creator, users);
				orderState.setState("已下单,操作员:"+creator);
			} else if (StringUtils.isNotBlank(orderState.getSignName())){
				// 已签收
				orderState.setState("已签收,签收人:"+orderState.getSignName());
			} else if(orderState.getTroubleTypeId() != null){
				// 问题件  问题原因
				try {
					String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), orderState.getTroubleTypeId());
					String bookBranch = findBranhNameByCode(Integer.valueOf(tenantId),orderState.getBookBranchCode());
					orderState.setState("在"+bookBranch+"网点成为问题件,问题原因:"+troubleName);
				} catch (Exception e) {
					//异常处理
					logger.error("问题原因查询失败！",e);
				}
			} else if(StringUtils.isNotBlank(scanType)){
				// 订单扫描类型跟踪
				switch (scanType) {
				case DMSConstant.TRANSITBILL_SCANTYPE_ONE:
					//已收件
					orderState.setState(siteCode+"已收件,扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWO:
					//已发件  下一站
				    preOrNextStation = findBranhNameByCode(Integer.valueOf(tenantId), preOrNextStation);
					orderState.setState(siteCode+"已发件,预计发往"+preOrNextStation+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_THREE:
					//已到件
					orderState.setState("已到达"+siteCode+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_FOUR:
					//已派件   將操作员编号改为名称
					preOrNextStation = findUserNameByCode(preOrNextStation, users);
					orderState.setState(siteCode+"正在派件,派件员:"+preOrNextStation);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_SEVEN:
					//问题件   问题原因
					try {
						String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), Integer.parseInt(preOrNextStation));
						orderState.setState("在"+siteCode+"网点成为问题件,问题原因:"+troubleName);
					} catch (Exception e) {
						//异常处理
						logger.error("问题原因查询失败！",e);
					}
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_EIGHT:
					//留仓件   留仓原因
					try {
						String troubleName = findTroubleTypeNameById(Integer.valueOf(tenantId), Integer.parseInt(preOrNextStation));
						orderState.setState("在"+siteCode+"网点成为留仓件,留仓原因:"+troubleName);
					} catch (Exception e) {
						//异常处理
						logger.error("留仓原因查询失败！",e);
					}
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_ELEVEN:
					//已柜台到件
					orderState.setState("已柜台到达"+siteCode+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_THIRTEEN:
					//退件发件扫描
					preOrNextStation = findBranhNameByCode(Integer.valueOf(tenantId), preOrNextStation);
					orderState.setState(siteCode+"已退件发件,预计发往"+preOrNextStation+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_FOURTEEN:
					//退件到件扫描
					orderState.setState("已退件到达"+siteCode+",扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWENTY:
					//退件收件扫描
					orderState.setState(siteCode+"已退件收件,扫描员:"+siteOperator);
					break;
				case DMSConstant.TRANSITBILL_SCANTYPE_TWENTYONE:
					//退件返件
					orderState.setState("已退件返件,扫描员:"+siteOperator);
					break;
				}
			}
		}
		return orderStates;
	}

}
