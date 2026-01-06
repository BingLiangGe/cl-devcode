/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.api;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.annotation.DisableAuth;
import com.chenlai.cloud.ems.area.Area;
import com.chenlai.cloud.ems.area.IAreaService;
import com.chenlai.cloud.ems.biz.BizContent;
import com.chenlai.cloud.ems.biz.BizRecord;
import com.chenlai.cloud.ems.biz.IBizCacheVersionService;
import com.chenlai.cloud.ems.exchangedata.ITableData;
import com.chenlai.cloud.ems.site.ISiteService;
import com.chenlai.cloud.ems.tenant.ITenantService;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;

/**
 * TODO
 * 
 * @auther piano.pi
 */
@RestController
public class BizCacheController {

	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IBizCacheVersionService bizCacheVersionService;

	@Autowired
	private ISiteService siteService;

	@Autowired
	private ITenantService tenantService;

	@Autowired
	private IAreaService areaService;

	@Autowired
	private ITableData exchangeWSDataService;

	public ITenantService getTenantService() {
		return tenantService;
	}

	public void setTenantService(ITenantService tenantService) {
		this.tenantService = tenantService;
	}

	public IAreaService getAreaService() {
		return areaService;
	}

	public void setAreaService(IAreaService areaService) {
		this.areaService = areaService;
	}

	@RequestMapping(value = "/biz/bizcache")
	public Map<String, Object> bizcache(String tenantId, String version, String tableName, HttpServletRequest request) {
		// 参数验证
		if (log.isInfoEnabled()) {
			log.info("参数验证:" + tenantId + "," + version + "," + tableName);
		}
		FormVaild.validNull(tenantId, "10000");
		FormVaild.validNull(version, "10000");
		FormVaild.validNull(tableName, "10000");
		FormVaild.validInt(tenantId, "10003");
		FormVaild.validInt(version, "10003");
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		try {
			if (log.isInfoEnabled()) {
				log.info("业务数据查询");
			}
			List<BizRecord> bizRecords = bizCacheVersionService.findBizCacheRecordVersion(Integer.valueOf(tenantId), Integer.valueOf(version),
					tableName);
			jsonMap.put("bizRecords", bizRecords);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if (log.isInfoEnabled()) {
			log.info("业务数据查询成功并返回");
		}
		return jsonMap;
	}

	@RequestMapping(value = "/sysdata/updateall")
	public Map<String, Object> baseUpdate(String tenantId, String tableName) {
		// 参数验证
		if (log.isInfoEnabled()) {
			log.info("参数验证" + tenantId + "," + tableName);
		}
		FormVaild.validNull(tenantId, "10000");
		FormVaild.validNull(tableName, "10000");
		FormVaild.validInt(tenantId, "10003");
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		if (log.isInfoEnabled()) {
			log.info("全表更新数据查询");
		}
		BizContent bizContent = bizCacheVersionService.findBizSiteContentByTenantId(Integer.valueOf(tenantId), tableName);
		jsonMap.put("bizContent", bizContent);
		if (log.isInfoEnabled()) {
			log.info("全表更新数据查询并返回");
		}
		return jsonMap;
	}

	// /**
	// * PDA更新省市联动接口
	// * @author demo
	// * @param version
	// * @return
	// */
	// @RequestMapping("/sysdata/updateareas/{version}")
	// public Map<String, Object> updateareas(@PathVariable int version,HttpServletRequest request) {
	// Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
	// //获取Area表中的proviceversion大小
	// Tenant tenant = tenantService.getProviceversion();
	// int proviceVersion = tenant.getProviceVersion();
	// //当库中的版本大于pda时,调用接口
	// if( proviceVersion > version){
	// List<Area> list = areaService.findArea();
	// jsonMap.put("areas", list);
	// return jsonMap;
	// }else {
	// jsonMap.put("areas", "");
	// return jsonMap;
	// }
	//
	// }

	/**
	 * PDA更新省市联动接口
	 * 
	 * @author demo
	 * @param version http://192.168.1.150:8080/cl-ems/sysdata/updateareas.do?version=4&token=C5B530CCA0A30485C4351CFFF10B6C8F
	 * @return
	 */
	@RequestMapping(value = "/sysdata/updateareas")
	public Map<String, Object> updateareas(Integer version) {
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		if (log.isInfoEnabled()) {
			log.info("PDA传来的version:" + version);
		}
		if (version == null) {
			version = 0;
		}
		// 获取Area表中的proviceversion大小
		List<Tenant> tenant_list = tenantService.getProviceversion();
		Tenant tenant = tenant_list.get(0);
		int proviceVersion = 0;
		if (tenant != null) {
			proviceVersion = tenant.getProviceVersion();

			if (log.isInfoEnabled()) {
				log.info("数据库中可取到的tenant表的proviceVersion字段为:" + proviceVersion);
			}

			// 当库中的版本大于pda时,调用接口
			if (proviceVersion > version) {
				List<Area> list = areaService.findArea();
				jsonMap.put("version", proviceVersion);
				jsonMap.put("areas", list);
			} else {
				if (log.isInfoEnabled()) {
					log.info("PDA传来的版本大小:" + version + "数据库中可取到的tenant表的proviceVersion字段大小:" + proviceVersion + "是一致的,不返回areas的数据");
				}
				jsonMap.put("areas", "");
			}
		} else {
			if (log.isInfoEnabled()) {
				log.info("数据库中的tenant表未查到任何一条数据");
			}
			jsonMap.put("areas", MessageConstant.CODE_9999);
		}
		return jsonMap;

	}
}
