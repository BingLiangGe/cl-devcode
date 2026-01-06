/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.destination;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 
 * 树形构建工具类
 * 
 * @author swing.luo
 */
public class TreeUtil {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	private List<TreeNode> listTree = new ArrayList<TreeNode>();

	private Map<String, TreeNode> treeMap = new HashMap<String, TreeNode>();

	private Set<String> parentSet = new HashSet<String>();

	/**
	 * 添加节点
	 * 
	 * @param node
	 */
	public void addNode(TreeNode node) {
		listTree.add(node);
		treeMap.put(node.getId(), node);
		parentSet.add(node.getParentId());
	}

	/**
	 * 获取节点
	 * 
	 * @param id
	 * @return
	 */
	private TreeNode getNode(String id) {
		return treeMap.get(id);
	}

	/**
	 * 判断id是否存在。
	 * 
	 * @param id
	 * @return
	 */
	public boolean isExists(String id) {
		return treeMap.containsKey(id);
	}

	/**
	 * 
	 * 判断parentId是否存在子对象
	 *
	 * @param parentId
	 * @return 存在返回true，否则返回false
	 */
	public boolean isExistsParent(String parentId) {
		return parentSet.contains(parentId);
	}

	/**
	 * 
	 * 构建树形结构，并且清空没有叶子节点的节点, 注意使用此方法一定要设置叶子节点标识setLast属性
	 *
	 * @return
	 */
	public List<TreeNode> buildCleanTree() {
		List<TreeNode> resultList = buildTree();
		for (TreeNode node : listTree) {
			if (!node.isLast() && isEmpty(node)) {
				deleteByEmptyNode(resultList, node);
			}
		}
		return resultList;
	}

	/**
	 * 构建树形
	 * 
	 * @return 返回成树形的结构的List
	 */
	public List<TreeNode> buildTree() {
		List<TreeNode> resultList = new ArrayList<TreeNode>();
		for (TreeNode tree : listTree) {
			if (isExists(tree.getParentId())) {
				TreeNode node = getNode(tree.getParentId());
				if (node.getChildren() == null) {
					node.setChildren(new ArrayList<TreeNode>());
				}
				node.getChildren().add(tree);
			} else {
				resultList.add(tree);
			}
		}
		return resultList;
	}

	/**
	 * 
	 * 删除空节点
	 *
	 * @param node
	 */
	private void deleteByEmptyNode(List<TreeNode> resultList, TreeNode node) {
		TreeNode parentNode = getNode(node.getParentId());
		if (parentNode == null) {
			resultList.remove(node);
			return;
		}
		if (parentNode.getChildren() == null || parentNode.getChildren().isEmpty()) {
			return;
		}
		parentNode.getChildren().remove(node);
		if (isEmpty(parentNode)) {
			deleteByEmptyNode(resultList, parentNode);
		}
	}

	/**
	 * 
	 * 判断节点是否存在子节点
	 *
	 */
	private boolean isEmpty(TreeNode node) {
		if (node.getChildren() == null || node.getChildren().isEmpty()) {
			return true;
		}
		return false;
	}

	/**
	 * 
	 * 释放资源
	 *
	 */
	public void release() {
		try {
			// 释放listTree资源
			if (listTree != null) {
				listTree.clear();
				listTree = null;
			}
			// 释放treeMap资源
			if (treeMap != null) {
				treeMap.clear();
				treeMap = null;
			}
			// 释放parentSet资源
			if (parentSet != null) {
				parentSet.clear();
				parentSet = null;
			}
		} catch (Exception e) {
			log.error("TreeUtil release error:", e);
		}
	}
}
