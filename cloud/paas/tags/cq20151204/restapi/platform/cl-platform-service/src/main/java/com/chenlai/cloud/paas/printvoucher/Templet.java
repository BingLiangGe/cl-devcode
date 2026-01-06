/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.printvoucher;

import java.util.Date;
import java.util.List;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

//@@check 注释不规范或缺失（类和方法） - Tony
/**
 * TODO
 *
 * @author vincent
 */
public class Templet extends AbstractStaticEntity {

	private static final long serialVersionUID = 8728385668670984995L;

	private Integer tenantId;

	private Integer templateId;

	private String templateName;

	private String backimageName;

	private String backimageNameUrl;

	private Integer pageHeight;

	private Integer pageWidth;

	private Integer rows;

	private Integer columns;

	private Integer rowSpace;

	private Integer columnSpace;

	private Integer topMargin;

	private Integer leftMargin;

	private Integer bWidth;

	private Integer bHeight;

	private Integer isLabel;

	private String interfaceVersion;

	private Integer orderType;

	private Integer isdefault;

	private String remark;

	private Integer creator;

	private Date createTime;

	private List<TempletFields> templetFieldsList;

	public Integer getTenantId() {
		return tenantId;
	}

	public void setTenantId(Integer tenantId) {
		this.tenantId = tenantId;
	}

	public Integer getTemplateId() {
		return templateId;
	}

	public void setTemplateId(Integer templateId) {
		this.templateId = templateId;
	}

	public String getBackimageName() {
		return backimageName;
	}

	public void setBackimageName(String backimageName) {
		this.backimageName = backimageName;
	}

	public String getBackimageNameUrl() {
		return backimageNameUrl;
	}

	public void setBackimageNameUrl(String backimageNameUrl) {
		this.backimageNameUrl = backimageNameUrl;
	}

	public Integer getOrderType() {
		return orderType;
	}

	public void setOrderType(Integer orderType) {
		this.orderType = orderType;
	}

	public Integer getIsdefault() {
		return isdefault;
	}

	public void setIsdefault(Integer isdefault) {
		this.isdefault = isdefault;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public Integer getCreator() {
		return creator;
	}

	public void setCreator(Integer creator) {
		this.creator = creator;
	}

	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	public List<TempletFields> getTempletFieldsList() {
		return templetFieldsList;
	}

	public void setTempletFieldsList(List<TempletFields> templetFieldsList) {
		this.templetFieldsList = templetFieldsList;
	}

	public Integer getPageHeight() {
		return pageHeight;
	}

	public void setPageHeight(Integer pageHeight) {
		this.pageHeight = pageHeight;
	}

	public Integer getPageWidth() {
		return pageWidth;
	}

	public void setPageWidth(Integer pageWidth) {
		this.pageWidth = pageWidth;
	}

	public String getInterfaceVersion() {
		return interfaceVersion;
	}

	public void setInterfaceVersion(String interfaceVersion) {
		this.interfaceVersion = interfaceVersion;
	}

	public Integer getRows() {
		return rows;
	}

	public void setRows(Integer rows) {
		this.rows = rows;
	}

	public Integer getColumns() {
		return columns;
	}

	public void setColumns(Integer columns) {
		this.columns = columns;
	}

	public Integer getRowSpace() {
		return rowSpace;
	}

	public void setRowSpace(Integer rowSpace) {
		this.rowSpace = rowSpace;
	}

	public Integer getColumnSpace() {
		return columnSpace;
	}

	public void setColumnSpace(Integer columnSpace) {
		this.columnSpace = columnSpace;
	}

	public Integer getTopMargin() {
		return topMargin;
	}

	public void setTopMargin(Integer topMargin) {
		this.topMargin = topMargin;
	}

	public Integer getLeftMargin() {
		return leftMargin;
	}

	public void setLeftMargin(Integer leftMargin) {
		this.leftMargin = leftMargin;
	}

	public Integer getbWidth() {
		return bWidth;
	}

	public void setbWidth(Integer bWidth) {
		this.bWidth = bWidth;
	}

	public Integer getbHeight() {
		return bHeight;
	}

	public void setbHeight(Integer bHeight) {
		this.bHeight = bHeight;
	}

	public Integer getIsLabel() {
		return isLabel;
	}

	public void setIsLabel(Integer isLabel) {
		this.isLabel = isLabel;
	}

}
