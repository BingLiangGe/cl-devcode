/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.destination;

import java.util.List;

/**
 * 树形节点类
 * 
 * @author swing.luo
 */
public class TreeNode {

	private String id;

	private String text;

	private String parentId;

	private List<TreeNode> children;

	private Boolean expanded = true;

	private Boolean checked;

	private Boolean root;

	private String type;

	private String status;

	private String cls;

	private boolean isLast = false;

	private boolean leaf;

	/**
	 * 选择状态：已选择
	 */
	public final static String CHECKED = "checked";

	/**
	 * 选择状态：未选择
	 */
	public final static String UNCHECKED = "unchecked";

	/**
	 * 选择状态：已选择
	 */
	public final static String CLS_USER = "tree-icon-user";

	/**
	 * 选择状态：未选择
	 */
	public final static String CLS_BRANCH = "tree-icon-branch";

	public TreeNode() {
	}

	/**
	 * 
	 * TreeNode 构造方法
	 *
	 * @param id 节点id
	 * @param text 显示文本
	 * @param parentId 父节点id
	 */
	public TreeNode(String id, String text, String parentId) {
		this.id = id;
		this.text = text;
		this.parentId = parentId;
	}

	/**
	 * 获取 节点id
	 *
	 * @return id 节点id
	 */
	public String getId() {
		return id;
	}

	/**
	 * 设置 节点id
	 *
	 * @param id 节点id
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * 获取 显示文本
	 *
	 * @return text 显示文本
	 */
	public String getText() {
		return text;
	}

	/**
	 * 设置 显示文本
	 *
	 * @param text 显示文本
	 */
	public void setText(String text) {
		this.text = text;
	}

	/**
	 * 获取 父节点id
	 *
	 * @return parentId 父节点id
	 */
	public String getParentId() {
		return parentId;
	}

	/**
	 * 设置 父节点id
	 *
	 * @param parentId 父节点id
	 */
	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	/**
	 * 获取 子节点集合
	 *
	 * @return children 子节点集合
	 */
	public List<TreeNode> getChildren() {
		return children;
	}

	/**
	 * 设置 子节点集合
	 *
	 * @param children 子节点集合
	 */
	public void setChildren(List<TreeNode> children) {
		this.children = children;
	}

	/**
	 * 获取/ 是否展开子节点
	 *
	 * @return expanded / 是否展开子节点
	 */
	public Boolean getExpanded() {
		return expanded;
	}

	/**
	 * 设置/ 是否展开子节点
	 *
	 * @param expanded / 是否展开子节点
	 */
	public void setExpanded(boolean expanded) {
		this.expanded = expanded;
	}

	/**
	 * 获取是否选中
	 *
	 * @return checked 是否选中
	 */
	public Boolean getChecked() {
		return checked;
	}

	/**
	 * 设置是否选中
	 *
	 * @param checked 是否选中
	 */
	public void setChecked(boolean checked) {
		this.checked = checked;
	}

	/**
	 * 获取是否根节点
	 *
	 * @return root 是否根节点
	 */
	public Boolean getRoot() {
		return root;
	}

	/**
	 * 设置是否根节点
	 *
	 * @param root 是否根节点
	 */
	public void setRoot(Boolean root) {
		this.root = root;
	}

	/**
	 * 获取数据类型
	 *
	 * @return type 数据类型
	 */
	public String getType() {
		return type;
	}

	/**
	 * 设置数据类型
	 *
	 * @param type 数据类型
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * 获取/选择状态:未选择 = unchecked,选中=checked
	 *
	 * @return status /选择状态:未选择 = unchecked,选中=checked
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * 设置/选择状态:未选择 = unchecked,选中=checked
	 *
	 * @param status /选择状态:未选择 = unchecked,选中=checked
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	/**
	 * 获取 节点样式
	 *
	 * @return cls 节点样式
	 */
	public String getCls() {
		return cls;
	}

	/**
	 * 设置 节点样式
	 *
	 * @param cls 节点样式
	 */
	public void setCls(String cls) {
		this.cls = cls;
	}

	/**
	 * 
	 * 获取节点是否叶子节点标识
	 *
	 * @return
	 */
	public boolean isLast() {
		return isLast;
	}

	/**
	 * 
	 * 设置是否叶子节点标识
	 *
	 * @param isLast
	 */
	public void setLast(boolean isLast) {
		this.isLast = isLast;
	}

	/**
	 * 
	 * 获取是否叶子节点标识
	 *
	 * @return
	 */
	public boolean getLeaf() {
		return leaf;
	}

	/**
	 * 
	 * 设置是否叶子节点标识
	 *
	 * @param isLast
	 */
	public void setLeaf(boolean Leaf) {
		this.leaf = Leaf;
	}
}
