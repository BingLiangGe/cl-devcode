/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.collectionfee;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;

/**
 * 中心收款统计类
 * 
 * @author swing.luo
 */
public class CollectStatistics extends DynamicEntity {

	/**
	 * Comment for &lt;code&gt;serialVersionUID&lt;/code&gt;
	 */
	private static final long serialVersionUID = 3647079237423302417L;

	/**
	 * 
	 * 派件网点
	 *
	 * @return
	 */
	public String getDispatchBranch() {
		return this.getValue("dispatchBranch");
	}

	/**
	 * 
	 * 派件网点
	 *
	 * @param dispatchBranch
	 */
	public void setDispatchBranch(String dispatchBranch) {
		this.setValue("dispatchBranch", dispatchBranch);
	}

	/**
	 * 
	 * 现金票数
	 *
	 * @return
	 */
	public Integer getCashCount() {
		Integer cashCount = this.getValue("cashCount");
		if (cashCount == null) {
			cashCount = 0;
		}
		return cashCount;
	}

	/**
	 * 
	 * 现金票数
	 *
	 * @param cashCount
	 */
	public void setCashCount(Integer cashCount) {
		this.setValue("cashCount", cashCount);
	}

	/***
	 * 
	 * 现金金额
	 *
	 * @return
	 */
	public Double getCashAmount() {
		Double cashAmount = this.getValue("cashAmount");
		if (cashAmount == null) {
			cashAmount = 0d;
		}
		return cashAmount;
	}

	/**
	 * 
	 * 现金金额
	 *
	 * @param cashAmount
	 */
	public void setCashAmount(Double cashAmount) {
		this.setValue("cashAmount", cashAmount);
	}

	/**
	 * 
	 * 现金订单号
	 *
	 * @return
	 */
	public List<String> getCashbillNos() {
		return this.getValue("cashbillNos");
	}

	/**
	 * 
	 * 现金订单号
	 *
	 * @param cashbillNos
	 */
	public void setCashbillNos(List<String> cashbillNos) {
		this.setValue("cashbillNos", cashbillNos);
	}

	/**
	 * 
	 * pos机票数
	 *
	 * @return
	 */
	public Integer getPosCount() {
		Integer posCount = this.getValue("posCount");
		if (posCount == null) {
			posCount = 0;
		}
		return posCount;
	}

	/**
	 * 
	 * pos机票数
	 *
	 * @param posCount
	 */
	public void setPosCount(Integer posCount) {
		this.setValue("posCount", posCount);
	}

	/**
	 * 
	 * pos金额
	 *
	 * @return
	 */
	public Double getPosAmount() {
		Double posAmount = this.getValue("posAmount");
		if (posAmount == null) {
			posAmount = 0d;
		}
		return posAmount;
	}

	/**
	 * 
	 * pos金额
	 *
	 * @param posAmount
	 */
	public void setPosAmount(Double posAmount) {
		this.setValue("posAmount", posAmount);
	}

	/**
	 * 
	 * post订单号
	 *
	 * @return
	 */
	public List<String> getPosbillNos() {
		return this.getValue("posbillNos");
	}

	/**
	 * 
	 * post订单号
	 *
	 * @param posbillNos
	 */
	public void setPosbillNos(List<String> posbillNos) {
		this.setValue("posbillNos", posbillNos);
	}

	/**
	 * 
	 * 总票数
	 *
	 * @return
	 */
	public Integer getAllCount() {
		Integer allCount = this.getValue("allCount");
		if (allCount == null) {
			allCount = 0;
		}
		return allCount;
	}

	/**
	 * 
	 * 总票数
	 *
	 * @param allCount
	 */
	public void setAllCount(Integer allCount) {
		this.setValue("allCount", allCount);
	}

	/**
	 * 
	 * 总金额
	 *
	 * @return
	 */
	public Double getAllAmount() {
		Double allAmount = this.getValue("allAmount");
		if (allAmount == null) {
			allAmount = 0d;
		}
		return allAmount;
	}

	/**
	 * 
	 * 总金额
	 *
	 * @param allAmount
	 */
	public void setAllAmount(Double allAmount) {
		this.setValue("allAmount", allAmount);
	}

	/**
	 * 
	 * 所有的订单号
	 *
	 * @return
	 */
	public List<String> getAllbillNos() {
		return this.getValue("allbillNos");
	}

	/**
	 * 
	 * 所有的订单号
	 *
	 * @param allbillNos
	 */
	public void setAllbillNos(List<String> allbillNos) {
		this.setValue("allbillNos", allbillNos);
	}

	/**
	 * 
	 * 添加pos机数据
	 *
	 * @param orderNo
	 * @param amount
	 */
	public void addPosAmount(String orderNo, Double amount) {
		// 1. 当前pos总金额
		BigDecimal posAmount = new BigDecimal(this.getPosAmount()).setScale(2, BigDecimal.ROUND_HALF_UP);
		// 2. 当前项目金额
		BigDecimal damount = new BigDecimal(amount).setScale(2, BigDecimal.ROUND_HALF_UP);
		// 3. pos总金额总和
		BigDecimal posTotal = posAmount.add(damount).setScale(2, BigDecimal.ROUND_HALF_UP);

		if (amount != null) {
			this.setPosAmount(posTotal.doubleValue());
		}
		// 处理金额总数
		Integer posCount = this.getPosCount();
		posCount++;
		this.setPosCount(posCount);
		// 处理订单号
		List<String> posbillNos = this.getPosbillNos();
		if (posbillNos == null) {
			posbillNos = new ArrayList<String>();
			this.setPosbillNos(posbillNos);
		}
		posbillNos.add(orderNo);
		// 总数信息
		addTotal(orderNo, amount);
	}

	/**
	 * 
	 * 添加现金统计数据
	 *
	 * @param orderNo
	 * @param amount
	 */
	public void addCashAmount(String orderNo, Double amount) {
		// 1. 当前总金额
		BigDecimal cashAmount = new BigDecimal(this.getCashAmount()).setScale(2, BigDecimal.ROUND_HALF_UP);
		// 2. 当前项目金额
		BigDecimal damount = new BigDecimal(amount).setScale(2, BigDecimal.ROUND_HALF_UP);
		// 3. 当前金额总和
		BigDecimal total = cashAmount.add(damount).setScale(2, BigDecimal.ROUND_HALF_UP);

		if (amount != null) {
			this.setCashAmount(total.doubleValue());
		}
		// 处理金额总数
		Integer cashCount = this.getCashCount();
		cashCount++;
		this.setCashCount(cashCount);
		// 处理订单号
		List<String> cashbillNos = this.getCashbillNos();
		if (cashbillNos == null) {
			cashbillNos = new ArrayList<String>();
			this.setCashbillNos(cashbillNos);
		}
		cashbillNos.add(orderNo);
		// 总数信息
		addTotal(orderNo, amount);
	}

	/**
	 * 
	 * 添加总信息
	 *
	 * @param orderNo
	 * @param amount
	 */
	private void addTotal(String orderNo, Double amount) {
		// 1. 当前总金额
		BigDecimal allAmount = new BigDecimal(this.getAllAmount()).setScale(2, BigDecimal.ROUND_HALF_UP);
		// 2. 当前项目金额
		BigDecimal damount = new BigDecimal(amount).setScale(2, BigDecimal.ROUND_HALF_UP);
		// 3. 金额总和
		BigDecimal total = allAmount.add(damount).setScale(2, BigDecimal.ROUND_HALF_UP);

		if (amount != null) {
			this.setAllAmount(total.doubleValue());
		}
		// 处理金额总数
		Integer allCount = this.getAllCount();
		allCount++;
		this.setAllCount(allCount);
		// 处理订单号
		List<String> allbillNos = this.getAllbillNos();
		if (allbillNos == null) {
			allbillNos = new ArrayList<String>();
			this.setAllbillNos(allbillNos);
		}
		allbillNos.add(orderNo);
	}
}
