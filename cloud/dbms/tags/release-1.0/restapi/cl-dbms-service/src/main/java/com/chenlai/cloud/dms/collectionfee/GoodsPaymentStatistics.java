/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee;

import java.util.ArrayList;
import java.util.List;

import com.chenlai.cloud.dms.common.DMSConstant;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 货款查询统计实体类
 * 
 * @author swing.luo
 */
public class GoodsPaymentStatistics extends DynamicEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 3647079237423302417L;

	public GoodsPaymentStatistics() {
		this.setBillNo(TYPE_NOT_REGISTERED, DEFAULT_NO);
		this.setBillNo(TYPE_REGISTERED, DEFAULT_NO);
		this.setBillNo(TYPE_BRANCH_RETURN, DEFAULT_NO);
		this.setBillNo(TYPE_CENTER_CASH, DEFAULT_NO);
		this.setBillNo(TYPE_ALL, DEFAULT_NO);

		this.setGoodsPay(TYPE_NOT_REGISTERED, DEFAULT_AMOUNT);
		this.setGoodsPay(TYPE_REGISTERED, DEFAULT_AMOUNT);
		this.setGoodsPay(TYPE_BRANCH_RETURN, DEFAULT_AMOUNT);
		this.setGoodsPay(TYPE_CENTER_CASH, DEFAULT_AMOUNT);
		this.setGoodsPay(TYPE_ALL, DEFAULT_AMOUNT);

		this.setPosGoodsPay(TYPE_NOT_REGISTERED, DEFAULT_AMOUNT);
		this.setPosGoodsPay(TYPE_REGISTERED, DEFAULT_AMOUNT);
		this.setPosGoodsPay(TYPE_BRANCH_RETURN, DEFAULT_AMOUNT);
		this.setPosGoodsPay(TYPE_CENTER_CASH, DEFAULT_AMOUNT);
		this.setPosGoodsPay(TYPE_ALL, DEFAULT_AMOUNT);

		this.setCashGoodsPay(TYPE_NOT_REGISTERED, DEFAULT_AMOUNT);
		this.setCashGoodsPay(TYPE_REGISTERED, DEFAULT_AMOUNT);
		this.setCashGoodsPay(TYPE_BRANCH_RETURN, DEFAULT_AMOUNT);
		this.setCashGoodsPay(TYPE_CENTER_CASH, DEFAULT_AMOUNT);
		this.setCashGoodsPay(TYPE_ALL, DEFAULT_AMOUNT);
	}

	/**
	 * 默认金额
	 */
	private static final double DEFAULT_AMOUNT = 0d;

	/**
	 * 默认数量
	 */
	private static final int DEFAULT_NO = 0;

	/**
	 * 派件网点 key
	 */
	private static final String DISPATCH_BRANCH = "dispatchBranch";

	/**
	 * 未登记key
	 */
	private static final String TYPE_NOT_REGISTERED = "notregistered";

	/**
	 * 派方已收
	 */
	private static final String TYPE_REGISTERED = "registered";

	/**
	 * 网点已返
	 */
	private static final String TYPE_BRANCH_RETURN = "branchreturn";

	/**
	 * 中心收款
	 */
	private static final String TYPE_CENTER_CASH = "centercash";

	/**
	 * 全部
	 */
	private static final String TYPE_ALL = "all";

	/**
	 * 票数
	 */
	private static final String FIELD_BILLNO = "billNo";

	/**
	 * 订单编号集合
	 */
	private static final String FIELD_BILLNOS = "billNos";

	/**
	 * 货款
	 */
	private static final String FIELD_GOODSPAY = "goodsPay";

	/**
	 * pos货款
	 */
	private static final String FIELD_POS_GOODSPAY = "posgoodsPay";

	/**
	 * pos订单号
	 */
	private static final String FIELD_POS_BILLNOS = "posbillNos";

	/**
	 * 现金货款
	 */
	private static final String FIELD_CASH_GOODSPAY = "cashgoodsPay";

	/**
	 * 现金订单号
	 */
	private static final String FIELD_CASH_BILLNOS = "cashbillNos";

	/**
	 * 
	 * 派件网点
	 *
	 * @return
	 */
	public String getDispatchBranch() {
		return this.getValue(DISPATCH_BRANCH);
	}

	/**
	 * 
	 * 派件网点
	 *
	 * @param dispatchBranch
	 */
	public void setDispatchBranch(String dispatchBranch) {
		this.setValue(DISPATCH_BRANCH, dispatchBranch);
	}

	/**
	 * 
	 * 票数
	 *
	 * @param type
	 * @param billNo
	 */
	public void setBillNo(String type, Integer billNo) {
		String fieldName = builderField(type, FIELD_BILLNO);
		this.setValue(fieldName, billNo);
	}

	/**
	 * 
	 * 票数
	 *
	 * @param type
	 * @param billNo
	 */
	public Integer getBillNo(String type) {
		String fieldName = builderField(type, FIELD_BILLNO);
		Integer billNo = this.getValue(fieldName);
		if (billNo == null) {
			billNo = 0;
		}
		return billNo;
	}

	/**
	 * 
	 * 单号集合
	 *
	 * @param type
	 * @param billNo
	 */
	public void setBillNos(String type, List<String> billNos) {
		String fieldName = builderField(type, FIELD_BILLNOS);
		this.setValue(fieldName, billNos);
	}

	/**
	 * 
	 * 单号集合
	 *
	 * @param type
	 * @param billNo
	 */
	public List<String> getBillNos(String type) {
		String fieldName = builderField(type, FIELD_BILLNOS);
		return this.getValue(fieldName);
	}

	/**
	 * 
	 * 获取货款
	 *
	 * @return
	 */
	public Double getGoodsPay(String type) {
		String fieldName = builderField(type, FIELD_GOODSPAY);
		Double goodsPay = this.getValue(fieldName);
		if (goodsPay == null) {
			goodsPay = 0d;
		}
		return goodsPay;
	}

	/**
	 * 
	 * 设置货款
	 *
	 * @param type
	 * @param goodsPay
	 */
	public void setGoodsPay(String type, Double goodsPay) {
		String fieldName = builderField(type, FIELD_GOODSPAY);
		this.setValue(fieldName, goodsPay);
	}

	/**
	 * 
	 * 获取POS货款
	 *
	 * @return
	 */
	public Double getPosGoodsPay(String type) {
		String fieldName = builderField(type, FIELD_POS_GOODSPAY);
		Double posGoodsPay = this.getValue(fieldName);
		if (posGoodsPay == null) {
			posGoodsPay = 0d;
		}
		return posGoodsPay;
	}

	/**
	 * 
	 * 设置POS货款
	 *
	 * @param type
	 * @param goodsPay
	 */
	public void setPosGoodsPay(String type, Double posGoodsPay) {
		String fieldName = builderField(type, FIELD_POS_GOODSPAY);
		this.setValue(fieldName, posGoodsPay);
	}

	/**
	 * 
	 * 获取POS货款
	 *
	 * @return
	 */
	public Double getCashGoodsPay(String type) {
		String fieldName = builderField(type, FIELD_CASH_GOODSPAY);
		Double cashGoodsPay = this.getValue(fieldName);
		if (cashGoodsPay == null) {
			cashGoodsPay = 0d;
		}
		return cashGoodsPay;
	}

	/**
	 * 
	 * 设置POS货款
	 *
	 * @param type
	 * @param goodsPay
	 */
	public void setCashGoodsPay(String type, Double cashGoodsPay) {
		String fieldName = builderField(type, FIELD_CASH_GOODSPAY);
		this.setValue(fieldName, cashGoodsPay);
	}

	/**
	 * 
	 * 设置 POS单号集合
	 *
	 * @param type
	 * @param posBillNos
	 */
	public void setPosBillNos(String type, List<String> posBillNos) {
		String fieldName = builderField(type, FIELD_POS_BILLNOS);
		this.setValue(fieldName, posBillNos);
	}

	/**
	 * 
	 * 获取POS单号集合
	 *
	 * @param type
	 * @return
	 */
	public List<String> getPosBillNos(String type) {
		String fieldName = builderField(type, FIELD_POS_BILLNOS);
		return this.getValue(fieldName);
	}

	/**
	 * 
	 * 设置 现金单号集合
	 *
	 * @param type
	 * @param posBillNos
	 */
	public void setCashBillNos(String type, List<String> cashBillNos) {
		String fieldName = builderField(type, FIELD_CASH_BILLNOS);
		this.setValue(fieldName, cashBillNos);
	}

	/**
	 * 
	 * 获取现金单号集合
	 *
	 * @param type
	 * @return
	 */
	public List<String> getCashBillNos(String type) {
		String fieldName = builderField(type, FIELD_CASH_BILLNOS);
		return this.getValue(fieldName);
	}

	/**
	 * 
	 * 填充数据
	 *
	 * @param orderNo
	 * @param collectState
	 * @param payMethod
	 * @param amount
	 */
	public void push(String orderNo, Integer collectState, Integer payMethod, Double amount) {
		// 根据状态获取类型
		String type = getType(collectState);
		if (type == null) {
			return;
		}
		// 现金
		if (payMethod.equals(DMSConstant.PAYMENT_CASH)) {
			addCashBillNos(type, orderNo);
			addCashGoodsPay(type, amount);
			addAllCashGoodsPay(amount);
			addAllCashBillNos(orderNo);
		} else if (payMethod.equals(DMSConstant.PAYMENT_POS)) {// POS
			addPosBillNos(type, orderNo);
			addPosGoodsPay(type, amount);
			addAllPosGoodsPay(amount);
			addAllPosBillNos(orderNo);
		} else {
			return;
		}
		addBillNo(type);
		addBillNos(type, orderNo);
		addGoodsPay(type, amount);
		// 添加合计数量
		addBillNo(TYPE_ALL);
		addBillNos(TYPE_ALL, orderNo);
		addGoodsPay(TYPE_ALL, amount);
	}

	// 添加数量
	private void addBillNo(String type) {
		Integer billNo = getBillNo(type);
		billNo++;
		setBillNo(type, billNo);
	}

	// 添加单号
	private void addBillNos(String type, String orderNo) {
		List<String> billNos = getBillNos(type);
		if (billNos == null) {
			billNos = new ArrayList<String>();
			setBillNos(type, billNos);
		}
		billNos.add(orderNo);
	}

	// 添加POS单号
	private void addPosBillNos(String type, String orderNo) {
		List<String> billNos = getPosBillNos(type);
		if (billNos == null) {
			billNos = new ArrayList<String>();
			setPosBillNos(type, billNos);
		}
		billNos.add(orderNo);
	}

	// 添加现金单号
	private void addCashBillNos(String type, String orderNo) {
		List<String> billNos = getCashBillNos(type);
		if (billNos == null) {
			billNos = new ArrayList<String>();
			setCashBillNos(type, billNos);
		}
		billNos.add(orderNo);
	}

	/**
	 * 
	 * 货款
	 *
	 * @param type
	 */
	private void addGoodsPay(String type, Double amount) {
		Double goodsPay = getGoodsPay(type);
		if (amount != null) {
			goodsPay += amount;
		}
		setGoodsPay(type, goodsPay);
	}

	/**
	 * 
	 * 统计所有Pos机金额
	 *
	 * @param type
	 */
	private void addAllPosGoodsPay(Double amount) {
		addPosGoodsPay(TYPE_ALL, amount);
	}

	/**
	 * 
	 * 统计所有现金金额
	 *
	 * @param type
	 */
	private void addAllCashGoodsPay(Double amount) {
		addCashGoodsPay(TYPE_ALL, amount);
	}

	/**
	 * 
	 * 统计所有现金订单号
	 *
	 * @param type
	 */
	private void addAllCashBillNos(String orderNo) {
		addCashBillNos(TYPE_ALL, orderNo);
	}

	/**
	 * 
	 * 统计所有Pos订单号
	 *
	 * @param type
	 */
	private void addAllPosBillNos(String orderNo) {
		addPosBillNos(TYPE_ALL, orderNo);
	}

	/**
	 * 
	 * 货款
	 *
	 * @param type
	 */
	private void addPosGoodsPay(String type, Double amount) {
		Double goodsPay = getPosGoodsPay(type);
		if (amount != null) {
			goodsPay += amount;
		}
		setPosGoodsPay(type, goodsPay);
	}

	/**
	 * 
	 * 货款
	 *
	 * @param type
	 */
	private void addCashGoodsPay(String type, Double amount) {
		Double goodsPay = getCashGoodsPay(type);
		if (amount != null) {
			goodsPay += amount;
		}
		setCashGoodsPay(type, goodsPay);
	}

	/**
	 * 
	 * 获取类型
	 *
	 * @param collectState
	 * @return
	 */
	private static String getType(Integer collectState) {
		if (collectState.equals(0)) {
			return TYPE_NOT_REGISTERED;
		} else if (collectState.equals(1)) {
			return TYPE_REGISTERED;
		}
		if (collectState.equals(2)) {
			return TYPE_BRANCH_RETURN;
		}
		if (collectState.equals(3)) {
			return TYPE_CENTER_CASH;
		}
		return null;
	}

	/**
	 * 
	 * 构建字段名称
	 *
	 * @param type
	 * @param key
	 * @return
	 */
	private static String builderField(String type, String fieldName) {
		return type + fieldName;
	}
}
