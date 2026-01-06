/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.destination;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 目的地控制类
 *
 * @author Summer.Wu
 */
@RestController
public class DestinationController {
	@Autowired
	private IDestinationService destinationService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	private static Logger log = LoggerFactory.getLogger(DestinationController.class);

	/**
	 * 根据目的地编号查询网点编号
	 *
	 * @param destinationCode
	 * @param request
	 * @return resultMap
	 */
	@RequestMapping(value = "/destination/findBranchCode", method = RequestMethod.POST)
	public Map<String, String[]> findDestinationBranchCode(@RequestParam(value = "destinationCode[]") String[] destinationCode) {
		// 返回的结果集
		Map<String, String[]> resultMap = new HashMap<String, String[]>();

		// 将destinationCode[] 数组转化成集合 List<String> destinantiCodes
		List<String> destinantiCodes = new ArrayList<String>();
		for (int i = 0; i < destinationCode.length; i++) {
			destinantiCodes.add(destinationCode[i]);
		}

		UserSession userSession = UserSessionContext.getSessionContext();
		List<String> branchCodes = null;
		// 根据目的地编号查询网点编号
		try {
			branchCodes = destinationService.findBranchCodeByDestinantionCodes(destinantiCodes, userSession.getTenantId());
		} catch (CLException e) {
			log.error("预配载查询功能：通过目的地获取网点编号失败！", e.getMessage());
		}

		if (branchCodes != null) {
			// 将List<String> branchCodes 集合转化成数组 String[] branchCode
			String[] branchCode = new String[branchCodes.size()];
			for (int i = 0; i < branchCodes.size(); i++) {
				branchCode[i] = branchCodes.get(i);
			}
			resultMap.put("result", branchCode);
		}
		return resultMap;
	}

	/**
	 *
	 * 获取租户下面的目的地信息，构建成树形结构
	 *
	 * @return
	 */
	@RequestMapping(value = "/destination/destinationtree", method = RequestMethod.POST)
	public List<TreeNode> destinationData(@RequestBody StaticExchangeEntity<Destination> entities) {
		TreeUtil util = new TreeUtil();
		List<Destination> destinations = null;
		TreeNode node = null;
		try {
			// 读取会话信息
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			String branchCode = userSession.getBranchCode();

			// 验证参数
			Map<String, Object> map = entities.getSimpleCriteria();
			Destination destination = new Destination();
			destination.setTenantId(tenantId);
			if (map != null && map.size() > 0) {
				if (map.get("destinationName") != null && map.get("destinationName") != "") {
					destination.setDestinationName(map.get("destinationName").toString());
				}
				if (map.get("branchCode") != null && map.get("branchCode") != "") {
					destination.setBranchCode(map.get("branchCode").toString());
				}
				if (map.get("province") != null && map.get("province") != "") {
					destination.setProvince(map.get("province").toString());
				}
				if (map.get("city") != null && map.get("city") != "") {
					destination.setCity(map.get("city").toString());
				}
			} else {
				destination.setBranchCode(branchCode);
			}
			destinations = destinationService.findDestinationByEntity(destination);
			List<IDynamicEntity> companyAreas1 = dynamicEntityService.find(tenantId, "pub_companyarea");
			for (int i = 0; i < companyAreas1.size(); i++) {
				if (companyAreas1.get(i).get("areaLevel").toString().equals("20")) {
					node = new TreeNode();
					node.setId(companyAreas1.get(i).get("areaCode").toString());
					node.setText(companyAreas1.get(i).get("areaName").toString());
					node.setLeaf(false);
					node.setLast(false);
					util.addNode(node);
				} else if (companyAreas1.get(i).get("areaLevel").toString().equals("30")) {
					Map<String, Object> paramsMap = new HashMap<String, Object>();
					if (companyAreas1.get(i).get("parentArea") != null) {
						paramsMap.put("areaCode", companyAreas1.get(i).get("parentArea").toString());
						List<IDynamicEntity> companyAreas2 = dynamicEntityService.find(tenantId, "pub_companyarea", paramsMap);
						node = new TreeNode();
						node.setId(companyAreas1.get(i).get("areaCode").toString());
						node.setText(companyAreas1.get(i).get("areaName").toString());
						node.setParentId(companyAreas2.get(0).get("parentArea").toString());
						node.setLeaf(false);
						node.setLast(false);
						util.addNode(node);
					} else {
						node = new TreeNode();
						node.setId(companyAreas1.get(i).get("areaCode").toString());
						node.setText(companyAreas1.get(i).get("areaName").toString());
						node.setLeaf(false);
						node.setLast(false);
						util.addNode(node);
					}
				}
			}
			for (int i = 0; i < destinations.size(); i++) {
				if (destinations.get(i).getProvince() != null) {
					if (destinations.get(i).getCity() != null) {
						node = new TreeNode();
						node.setId("D" + destinations.get(i).getDestinationCode());
						node.setText(destinations.get(i).getDestinationName());
						node.setParentId(destinations.get(i).getCity());
						node.setLeaf(true);
						util.addNode(node);
						node.setLast(true);
					} else {
						node = new TreeNode();
						node.setId("D" + destinations.get(i).getDestinationCode());
						node.setText(destinations.get(i).getDestinationName());
						node.setParentId(destinations.get(i).getProvince());
						node.setLeaf(true);
						util.addNode(node);
						node.setLast(true);
					}
				} else {
					if (destinations.get(i).getCity() != null) {
						node = new TreeNode();
						node.setId("D" + destinations.get(i).getDestinationCode());
						node.setText(destinations.get(i).getDestinationName());
						node.setLeaf(true);
						node.setLast(true);
						util.addNode(node);
					}
				}
			}

			return util.buildCleanTree();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			// 释放资源
			util.release();
			node = null;
			destinations = null;
		}
		return null;
	}

	/**
	 * 保存目的地信息
	 *
	 * @param entities
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/destination/save", method = RequestMethod.POST)
	public StaticExchangeEntity<Destination> save(@RequestBody StaticExchangeEntity<Destination> entities) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		if (entities == null || entities.getMain() == null || entities.getMain().size() == 0) {
			entities.setInfo(MessageHelper.getMessage("t0012"));
		}

		destinationService.save(tenantId, entities);

		return entities;
	}

	/**
	 * 查询目的地并排序
	 *
	 * @param entities
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/destination/find", method = RequestMethod.POST)
	public StaticExchangeEntity<Destination> find(@RequestBody StaticExchangeEntity<Destination> entities) {
		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		// 验证参数
		Map<String, Object> map = entities.getSimpleCriteria();
		Destination destination = new Destination();
		destination.setTenantId(tenantId);
		destination.setBranchCode(branchCode);
		if (map != null && map.size() > 0) {
			if (map.get("destinationName") != null && map.get("destinationName") != "") {
				destination.setDestinationName(map.get("destinationName").toString());
			}
		}
		List<Destination> destinations = destinationService.findDestinationByEntity(destination);
		entities.setMain(destinations);
		return entities;
	}

	/**
	 * 查询租户下面所有目的地并排序
	 *
	 * @param entities
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/destination/findalldestination", method = RequestMethod.POST)
	public StaticExchangeEntity<Destination> find(HttpServletRequest request) {
		StaticExchangeEntity<Destination> entities = new StaticExchangeEntity<Destination>();
		// 读取会话信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();

		// 验证参数
		Destination destination = new Destination();
		destination.setTenantId(tenantId);
		List<Destination> destinations = destinationService.findDestinationByEntity(destination);
		entities.setMain(destinations);
		return entities;
	}
}
