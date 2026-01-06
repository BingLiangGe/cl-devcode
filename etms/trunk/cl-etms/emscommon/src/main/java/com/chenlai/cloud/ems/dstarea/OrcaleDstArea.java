/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dstarea;

import java.util.Date;

/**
 * 区域表
 * 
 * @author gavinzhou
 */
public class OrcaleDstArea {

	private Integer Id;

	private String ofSites;

	private String ofAreas;

	private String faxs;

	private String mobiles;

	private String owners;

	private Date update;

	private Integer hided;

	private String addresss;

	private String runTypes;

	private Integer daoFuFlag;

	private Integer daiShouFlag;

	private Integer jiRiFlag;

	private Integer daiQianFlag;

	private String ofSite;

	private String ofArea;

	private String ofRegion;

	private String ofCity;

	private String daiShouMax;

	private Date synTime;

	private Integer deleteFlag;

	private Object outRegions;

	private Object regions;

	private Object tel;

	private Object fldAddDayRegions;

	private String runStatus;

	/**
	 * 
	 * 主键ID
	 *
	 * @return
	 */
	public Integer getId() {
		return Id;
	}

	/**
	 * 
	 * 主键ID
	 *
	 * @param id
	 */
	public void setId(Integer id) {
		Id = id;
	}

	/**
	 * 
	 * 所属网点编号
	 *
	 * @return
	 */
	public String getOfSites() {
		return ofSites;
	}

	/**
	 * 
	 * 所属网点编号
	 *
	 * @param ofSites
	 */
	public void setOfSites(String ofSites) {
		this.ofSites = ofSites;
	}

	/**
	 * 
	 * 目的地编号
	 *
	 * @return
	 */
	public String getOfAreas() {
		return ofAreas;
	}

	/**
	 * 
	 * 目的地编号
	 *
	 * @param ofAreas
	 */
	public void setOfAreas(String ofAreas) {
		this.ofAreas = ofAreas;
	}

	/**
	 * 
	 * 传真号
	 *
	 * @return
	 */
	public String getFaxs() {
		return faxs;
	}

	/**
	 * 
	 * 传真号
	 *
	 * @param faxs
	 */
	public void setFaxs(String faxs) {
		this.faxs = faxs;
	}

	/**
	 * 
	 * 负责人电话
	 *
	 * @return
	 */
	public String getMobiles() {
		return mobiles;
	}

	/**
	 * 
	 * 负责人电话
	 *
	 * @param mobiles
	 */
	public void setMobiles(String mobiles) {
		this.mobiles = mobiles;
	}

	/**
	 * 
	 * 负责人
	 *
	 * @return
	 */
	public String getOwners() {
		return owners;
	}

	/**
	 * 
	 * 负责人
	 *
	 * @param owners
	 */
	public void setOwners(String owners) {
		this.owners = owners;
	}

	/**
	 * 
	 * 更新日期
	 *
	 * @return
	 */
	public Date getUpdate() {
		return update;
	}

	/**
	 * 
	 * 更新日期
	 *
	 * @param update
	 */
	public void setUpdate(Date update) {
		this.update = update;
	}

	/**
	 * 
	 * 不显示标识,0:显示,1不显示
	 *
	 * @return
	 */
	public Integer getHided() {
		return hided;
	}

	/**
	 * 
	 * 不显示标识,0:显示,1不显示
	 *
	 * @param hided
	 */
	public void setHided(Integer hided) {
		this.hided = hided;
	}

	/**
	 * 
	 * 站点详细地址
	 *
	 * @return
	 */
	public String getAddresss() {
		return addresss;
	}

	/**
	 * 
	 * 站点详细地址
	 *
	 * @param addresss
	 */
	public void setAddresss(String addresss) {
		this.addresss = addresss;
	}

	/**
	 * 
	 * 运作方式
	 *
	 * @return
	 */
	public String getRunTypes() {
		return runTypes;
	}

	/**
	 * 
	 * 运作方式
	 *
	 * @param runTypes
	 */
	public void setRunTypes(String runTypes) {
		this.runTypes = runTypes;
	}

	/**
	 * 
	 * 到付标识
	 *
	 * @return
	 */
	public Integer getDaoFuFlag() {
		return daoFuFlag;
	}

	/**
	 * 
	 * 到付标识
	 *
	 * @param daoFuFlag
	 */
	public void setDaoFuFlag(Integer daoFuFlag) {
		this.daoFuFlag = daoFuFlag;
	}

	/**
	 * 
	 * 代收标识
	 *
	 * @return
	 */
	public Integer getDaiShouFlag() {
		return daiShouFlag;
	}

	/**
	 * 
	 * 代收标识
	 *
	 * @param daiShouFlag
	 */
	public void setDaiShouFlag(Integer daiShouFlag) {
		this.daiShouFlag = daiShouFlag;
	}

	/**
	 * 
	 * 即日件标识
	 *
	 * @return
	 */
	public Integer getJiRiFlag() {
		return jiRiFlag;
	}

	/**
	 * 
	 * 即日件标识
	 *
	 * @param jiRiFlag
	 */
	public void setJiRiFlag(Integer jiRiFlag) {
		this.jiRiFlag = jiRiFlag;
	}

	/**
	 * 
	 * 代签标识
	 *
	 * @return
	 */
	public Integer getDaiQianFlag() {
		return daiQianFlag;
	}

	/**
	 * 
	 * 代签标识
	 *
	 * @param daiQianFlag
	 */
	public void setDaiQianFlag(Integer daiQianFlag) {
		this.daiQianFlag = daiQianFlag;
	}

	/**
	 * 
	 * 所属网点名称,对应fldofsites
	 *
	 * @return
	 */
	public String getOfSite() {
		return ofSite;
	}

	/**
	 * 
	 * 所属网点名称,对应fldofsites
	 *
	 * @param ofSite
	 */
	public void setOfSite(String ofSite) {
		this.ofSite = ofSite;
	}

	/**
	 * 
	 * 所属目的地名称,对应fldOfAreaS
	 *
	 * @return
	 */
	public String getOfArea() {
		return ofArea;
	}

	/**
	 * 
	 * 所属目的地名称,对应fldOfAreaS
	 *
	 * @param ofArea
	 */
	public void setOfArea(String ofArea) {
		this.ofArea = ofArea;
	}

	/**
	 * 
	 * 所属省
	 *
	 * @return
	 */
	public String getOfRegion() {
		return ofRegion;
	}

	/**
	 * 
	 * 所属省
	 *
	 * @param ofRegion
	 */
	public void setOfRegion(String ofRegion) {
		this.ofRegion = ofRegion;
	}

	/**
	 * 
	 * 所属市
	 *
	 * @return
	 */
	public String getOfCity() {
		return ofCity;
	}

	/**
	 * 
	 * 所属市
	 *
	 * @param ofCity
	 */
	public void setOfCity(String ofCity) {
		this.ofCity = ofCity;
	}

	/**
	 * 
	 * 最大代收额
	 *
	 * @return
	 */
	public String getDaiShouMax() {
		return daiShouMax;
	}

	/**
	 * 
	 * 最大代收额
	 *
	 * @param daiShouMax
	 */
	public void setDaiShouMax(String daiShouMax) {
		this.daiShouMax = daiShouMax;
	}

	/**
	 * 
	 * 同步时间
	 *
	 * @return
	 */
	public Date getSynTime() {
		return synTime;
	}

	/**
	 * 
	 * 同步时间
	 *
	 * @param synTime
	 */
	public void setSynTime(Date synTime) {
		this.synTime = synTime;
	}

	/**
	 * 
	 * 删除状态：默认0=不删除 1=删除
	 *
	 * @return
	 */
	public Integer getDeleteFlag() {
		return deleteFlag;
	}

	/**
	 * 
	 * 删除状态：默认0=不删除 1=删除
	 *
	 * @param deleteFlag
	 */
	public void setDeleteFlag(Integer deleteFlag) {
		this.deleteFlag = deleteFlag;
	}

	/**
	 * 
	 * 超区信息
	 *
	 * @return
	 */
	public Object getOutRegions() {
		return outRegions;
	}

	/**
	 * 
	 * 超区信息
	 *
	 * @param outRegions
	 */
	public void setOutRegions(Object outRegions) {
		this.outRegions = outRegions;
	}

	/**
	 * 
	 * 可派区域信息
	 *
	 * @return
	 */
	public Object getRegions() {
		return regions;
	}

	/**
	 * 
	 * 可派区域信息
	 *
	 * @param regions
	 */
	public void setRegions(Object regions) {
		this.regions = regions;
	}

	/**
	 * 
	 * 联系方式
	 *
	 * @return
	 */
	public Object getTel() {
		return tel;
	}

	/**
	 * 
	 * 联系方式
	 *
	 * @param tel
	 */
	public void setTel(Object tel) {
		this.tel = tel;
	}

	/**
	 * 
	 * 需加工作日派送区
	 *
	 * @return
	 */
	public Object getFldAddDayRegions() {
		return fldAddDayRegions;
	}

	/**
	 * 
	 * 需加工作日派送区
	 *
	 * @param fldAddDayRegions
	 */
	public void setFldAddDayRegions(Object fldAddDayRegions) {
		this.fldAddDayRegions = fldAddDayRegions;
	}

	/**
	 * 
	 * 运行状态
	 *
	 * @return
	 */
	public String getRunStatus() {
		return runStatus;
	}

	/**
	 * 
	 * 运行状态
	 *
	 * @param runStatus
	 */
	public void setRunStatus(String runStatus) {
		this.runStatus = runStatus;
	}

}
