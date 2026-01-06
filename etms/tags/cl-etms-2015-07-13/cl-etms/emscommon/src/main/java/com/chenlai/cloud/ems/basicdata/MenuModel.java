/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.basicdata;

/**
 *  菜单Model
 * 
 * @auther swing.luo	
 */
public class MenuModel {

	public MenuModel(){}
	
	/**
	 * 
	 * MenuModel 构造方法. 
	 *
	 * @param id    菜单id
	 * @param pid	菜单父id
	 * @param name	 菜单名称
	 * @param url	菜单URL
	 */
	public MenuModel(String id, String pid, String name, String url) {
		this.id = id;
		this.pid = pid;
		this.name = name;
		this.url = url;
	}

	/**
	 * 菜单id
	 */
	private String id;
	
	/**
	 * 菜单父id
	 */
	private String pid;
	
	/**
	 * 菜单名称
	 */
	private String name;
	
	/**
	 * 菜单URL
	 */
	private String url;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPid() {
		return pid;
	}

	public void setPid(String pid) {
		this.pid = pid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	@Override
	public String toString() {
		return "MenuModel [id=" + id + ", pid=" + pid + ", name=" + name
				+ ", url=" + url + "]";
	}
	
	
	
}

