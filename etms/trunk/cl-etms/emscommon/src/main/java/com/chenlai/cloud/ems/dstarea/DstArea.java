/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dstarea;

import com.alibaba.fastjson.annotation.JSONField;
import com.chenlai.cloud.ems.basicdata.BasicCacheBiz;

/**
 * 目的地派送区域
 * 
 * @author swing.luo
 */
public class DstArea extends BasicCacheBiz {

	/**
	 * ID号
	 * 
	 */
	private Integer id;

	/**
	 * 所属网点编号
	 */
	private String ofSites;

	/**
	 * 目的地编号
	 */
	private String ofAreas;

	/**
	 * 超区信息
	 */
	private String outRegions;

	/**
	 * 可派区域信息
	 */
	private String regions;

	/**
	 * 联系方式
	 */
	private String tel;

	/**
	 * 传真号
	 */
	private String faxs;

	/**
	 * 负责人电话
	 */
	private String mobiles;

	/**
	 * 需加工作日派送区
	 */
	private String addDayRegions;

	/**
	 * 负责人
	 */
	private String owners;

	/**
	 * 更新日期
	 */
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	private java.util.Date updateTime;

	/**
	 * 不显示标识,0:显示,1不显示
	 */
	private Integer hided;

	/**
	 * 站点详细地址
	 */
	private String addresss;

	/**
	 * 运作方式
	 */
	private String runTypes;

	/**
	 * 到付标识
	 */
	private Integer daoFuFlag;

	/**
	 * 代收标识
	 */
	private Integer daiShouFlag;

	/**
	 * 即日件标识
	 */
	private Integer jiriFlag;

	/**
	 * 代签标识
	 */
	private Integer daiQianFlag;

	/**
	 * 所属网点名称,对应fldofsites
	 */
	private String ofSite;

	/**
	 * 所属目的地名称,对应fldOfAreaS
	 */
	private String ofArea;

	/**
	 * 所属省
	 */
	private String ofRegion;

	/**
	 * 所属市
	 */
	private String ofCity;

	/**
	 * 最大代收额
	 */
	private String daishouMax;

	/**
	 * 状态正常,暂停，停止
	 */
	private String runStatus;

	/**
	 * 设置ID号
	 *
	 * @param Id ID号
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * 获取ID号
	 *
	 * @return Id ID号
	 */
	public Integer getId() {
		return this.id;
	}

	/**
	 * 设置所属网点编号
	 *
	 * @param ofSites 所属网点编号
	 */
	public void setOfSites(String ofSites) {
		this.ofSites = ofSites;
	}

	/**
	 * 获取所属网点编号
	 *
	 * @return ofSites 所属网点编号
	 */
	public String getOfSites() {
		return this.ofSites;
	}

	/**
	 * 设置目的地编号
	 *
	 * @param ofAreas 目的地编号
	 */
	public void setOfAreas(String ofAreas) {
		this.ofAreas = ofAreas;
	}

	/**
	 * 获取目的地编号
	 *
	 * @return ofAreas 目的地编号
	 */
	public String getOfAreas() {
		return this.ofAreas;
	}

	/**
	 * 设置超区信息
	 *
	 * @param outRegions 超区信息
	 */
	public void setOutRegions(String outRegions) {
		this.outRegions = outRegions;
	}

	/**
	 * 获取超区信息
	 *
	 * @return outRegions 超区信息
	 */
	public String getOutRegions() {
		return this.outRegions;
	}

	/**
	 * 设置可派区域信息
	 *
	 * @param Regions 可派区域信息
	 */
	public void setRegions(String regions) {
		this.regions = regions;
	}

	/**
	 * 获取可派区域信息
	 *
	 * @return Regions 可派区域信息
	 */
	public String getRegions() {
		return this.regions;
	}

	/**
	 * 设置联系方式
	 *
	 * @param Tel 联系方式
	 */
	public void setTel(String tel) {
		this.tel = tel;
	}

	/**
	 * 获取联系方式
	 *
	 * @return Tel 联系方式
	 */
	public String getTel() {
		return this.tel;
	}

	/**
	 * 设置传真号
	 *
	 * @param Faxs 传真号
	 */
	public void setFaxs(String faxs) {
		this.faxs = faxs;
	}

	/**
	 * 获取传真号
	 *
	 * @return Faxs 传真号
	 */
	public String getFaxs() {
		return this.faxs;
	}

	/**
	 * 设置负责人电话
	 *
	 * @param Mobiles 负责人电话
	 */
	public void setMobiles(String mobiles) {
		this.mobiles = mobiles;
	}

	/**
	 * 获取负责人电话
	 *
	 * @return Mobiles 负责人电话
	 */
	public String getMobiles() {
		return this.mobiles;
	}

	/**
	 * 设置需加工作日派送区
	 *
	 * @param AdddayRegions 需加工作日派送区
	 */
	public void setAddDayRegions(String addDayRegions) {
		this.addDayRegions = addDayRegions;
	}

	/**
	 * 获取需加工作日派送区
	 *
	 * @return AdddayRegions 需加工作日派送区
	 */
	public String getAddDayRegions() {
		return this.addDayRegions;
	}

	/**
	 * 设置负责人
	 *
	 * @param Owners 负责人
	 */
	public void setOwners(String owners) {
		this.owners = owners;
	}

	/**
	 * 获取负责人
	 *
	 * @return Owners 负责人
	 */
	public String getOwners() {
		return this.owners;
	}

	/**
	 * 设置更新日期
	 *
	 * @param upDatet 更新日期
	 */
	public void setUpdateTime(java.util.Date updateTime) {
		this.updateTime = updateTime;
	}

	/**
	 * 获取更新日期
	 *
	 * @return upDatet 更新日期
	 */
	public java.util.Date getUpdateTime() {
		return this.updateTime;
	}

	/**
	 * 设置不显示标识,0:显示,1不显示
	 *
	 * @param Hided 不显示标识,0:显示,1不显示
	 */
	public void setHided(Integer hided) {
		this.hided = hided;
	}

	/**
	 * 获取不显示标识,0:显示,1不显示
	 *
	 * @return Hided 不显示标识,0:显示,1不显示
	 */
	public Integer getHided() {
		return this.hided;
	}

	/**
	 * 设置站点详细地址
	 *
	 * @param Addresss 站点详细地址
	 */
	public void setAddresss(String addresss) {
		this.addresss = addresss;
	}

	/**
	 * 获取站点详细地址
	 *
	 * @return Addresss 站点详细地址
	 */
	public String getAddresss() {
		return this.addresss;
	}

	/**
	 * 设置运作方式
	 *
	 * @param runTypes 运作方式
	 */
	public void setRunTypes(String runTypes) {
		this.runTypes = runTypes;
	}

	/**
	 * 获取运作方式
	 *
	 * @return runTypes 运作方式
	 */
	public String getRunTypes() {
		return this.runTypes;
	}

	/**
	 * 设置到付标识
	 *
	 * @param DaoFuFlag 到付标识
	 */
	public void setDaoFuFlag(Integer daoFuFlag) {
		this.daoFuFlag = daoFuFlag;
	}

	/**
	 * 获取到付标识
	 *
	 * @return DaoFuFlag 到付标识
	 */
	public Integer getDaoFuFlag() {
		return this.daoFuFlag;
	}

	/**
	 * 设置代收标识
	 *
	 * @param DaiShouFlag 代收标识
	 */
	public void setDaiShouFlag(Integer daiShouFlag) {
		this.daiShouFlag = daiShouFlag;
	}

	/**
	 * 获取代收标识
	 *
	 * @return DaiShouFlag 代收标识
	 */
	public Integer getDaiShouFlag() {
		return this.daiShouFlag;
	}

	/**
	 * 设置即日件标识
	 *
	 * @param JiriFlag 即日件标识
	 */
	public void setJiriFlag(Integer jiriFlag) {
		this.jiriFlag = jiriFlag;
	}

	/**
	 * 获取即日件标识
	 *
	 * @return JiriFlag 即日件标识
	 */
	public Integer getJiriFlag() {
		return this.jiriFlag;
	}

	/**
	 * 设置代签标识
	 *
	 * @param DaiQianFlag 代签标识
	 */
	public void setDaiQianFlag(Integer daiQianFlag) {
		this.daiQianFlag = daiQianFlag;
	}

	/**
	 * 获取代签标识
	 *
	 * @return DaiQianFlag 代签标识
	 */
	public Integer getDaiQianFlag() {
		return this.daiQianFlag;
	}

	/**
	 * 设置所属网点名称,对应fldofsites
	 *
	 * @param ofSite 所属网点名称,对应fldofsites
	 */
	public void setOfSite(String ofSite) {
		this.ofSite = ofSite;
	}

	/**
	 * 获取所属网点名称,对应fldofsites
	 *
	 * @return ofSite 所属网点名称,对应fldofsites
	 */
	public String getOfSite() {
		return this.ofSite;
	}

	/**
	 * 设置所属目的地名称,对应fldOfAreaS
	 *
	 * @param ofArea 所属目的地名称,对应fldOfAreaS
	 */
	public void setOfArea(String ofArea) {
		this.ofArea = ofArea;
	}

	/**
	 * 获取所属目的地名称,对应fldOfAreaS
	 *
	 * @return ofArea 所属目的地名称,对应fldOfAreaS
	 */
	public String getOfArea() {
		return this.ofArea;
	}

	/**
	 * 设置所属省
	 *
	 * @param ofRegion 所属省
	 */
	public void setOfRegion(String ofRegion) {
		this.ofRegion = ofRegion;
	}

	/**
	 * 获取所属省
	 *
	 * @return ofRegion 所属省
	 */
	public String getOfRegion() {
		return this.ofRegion;
	}

	/**
	 * 设置所属市
	 *
	 * @param ofCity 所属市
	 */
	public void setOfCity(String ofCity) {
		this.ofCity = ofCity;
	}

	/**
	 * 获取所属市
	 *
	 * @return ofCity 所属市
	 */
	public String getOfCity() {
		return this.ofCity;
	}

	/**
	 * 设置最大代收额
	 *
	 * @param daishouMax 最大代收额
	 */
	public void setDaishouMax(String daishouMax) {
		this.daishouMax = daishouMax;
	}

	/**
	 * 获取最大代收额
	 *
	 * @return daishouMax 最大代收额
	 */
	public String getDaishouMax() {
		return this.daishouMax;
	}

	public String getRunStatus() {
		return runStatus;
	}

	public void setRunStatus(String runStatus) {
		this.runStatus = runStatus;
	}
}
