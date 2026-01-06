/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util;

import org.apache.commons.lang.StringUtils;

/**
 *  分页公共工具类
 * 
 * @auther swing.luo	
 */
public class Pager {
	
	/**
	 * 当前页
	 */
	private int curPage = 1; 
	
	/**
	 *  总行数
	 */
	private int rowCount = 0; 

	/**
	 * 页大小
	 */
	private int pageSize = 10;
	
	/**
	 * 总页数
	 */
	private int pageCount = 0; 
	
	/**
	 *  当前页起始记录
	 */
	private int pageOffset = 0;
	
	/**
	 * 当前页到达的记录
	 */
	private int pageTail = 0; 
	

	
	/**
	 * 排序方式 : desc(倒序) or asc（顺序）
	 */
	private String order; 
	
	/**
	 * 排序字段
	 */
	private String sort; 
	
	/**
	 * 是否分页 
	 */
	private boolean pageFlag = true;



	/**
	 * 
	 * 分页计算
	 *
	 */
	private void doPage() {
		this.pageCount = this.rowCount / this.pageSize + 1;
		// 如果模板==0，且总数大于1，则减一
		if ((this.rowCount % this.pageSize == 0) && pageCount > 1)
			this.pageCount--;
		if(curPage < 1){
			curPage = 1;
		}
		// Mysql 算法
		this.pageOffset = (this.curPage - 1) * this.pageSize;
		this.pageTail = this.pageOffset + this.pageSize;
		if ((this.pageOffset + this.pageSize) > this.rowCount)
			this.pageTail = this.rowCount;
	}


	/**
	 * 返回排序字符串  order by id desc;
	 * @return
	 */
	public String getOrderSQL(){
		if(StringUtils.isNotBlank(sort)){
			return  " order by " + sort + " "+getOrder();
		}
		return "";
	}
	
	/**
	 * 排序方式 : desc(倒序) or asc（顺序）</br>默认为：asc（顺序）
	 * @return
	 */
	private String getOrder() {
		if(order == null || order == ""){
			return "asc";
		}
		if("desc".equals(order.trim().toLowerCase()) || "asc".equals(order.trim().toLowerCase())){
			return order;
		}
		return "asc";
	}

	/**
	 * 获取分页SQL
	 * @return
	 */
	public String getLimitSQL() {
		String condition = "";
		if(pageSize > 0  && pageFlag){
			condition = " limit " + pageOffset + "," + pageSize;
		}
		return condition;
	}

	
	
	

	public void setPageCount(int pageCount) {
		this.pageCount = pageCount;
	}

	public int getPageCount() {
		return pageCount;
	}

	

	public int getCurPage() {
		return curPage;
	}

	public void setCurPage(int curPage) {
		this.curPage = curPage;
	}

	public void setPageOffset(int pageOffset) {
		this.pageOffset = pageOffset;
	}

	public int getPageOffset() {
		return pageOffset;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageTail(int pageTail) {
		this.pageTail = pageTail;
	}

	public int getPageTail() {
		return pageTail;
	}

	public void setRowCount(int rowCount) {
		this.rowCount = rowCount;
		this.doPage();
	}

	public int getRowCount() {
		return rowCount;
	}

	public boolean isPageFlag() {
		return pageFlag;
	}


	public void setPageFlag(boolean pageFlag) {
		this.pageFlag = pageFlag;
	}


	public void setOrder(String order) {
		this.order = order;
	}

	public String getSort() {
		return sort;
	}

	public void setSort(String sort) {
		this.sort = sort;
	}
	
}

