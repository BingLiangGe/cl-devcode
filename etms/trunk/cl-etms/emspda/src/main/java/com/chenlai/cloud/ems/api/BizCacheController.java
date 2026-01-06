/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.api;

import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.area.Area;
import com.chenlai.cloud.ems.area.IAreaService;
import com.chenlai.cloud.ems.bizcache.CacheRecord;
import com.chenlai.cloud.ems.bizcache.CacheService;
import com.chenlai.cloud.ems.db.XFCallProc;
import com.chenlai.cloud.ems.dstarea.IDstAreaService;
import com.chenlai.cloud.ems.tenant.ITenantService;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.util.DateUtils;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;

/**
 * 缓存更新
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
	private CacheService cacheService;

	@Autowired
	private ITenantService tenantService;

	@Autowired
	private IAreaService areaService;

	@Autowired
	private IDstAreaService dstAreaService;

	/**
	 * 调用信丰的service
	 */
	@Autowired
	private XFCallProc xfcallService;

	@RequestMapping(value = "/biz/bizcache")
	public Map<String, Object> bizcache(Integer tenantId, String siteCode, String version, String tableName, HttpServletRequest request) {
		// 参数验证
		if (log.isInfoEnabled()) {
			log.info("参数验证:" + tenantId + "," + version + "," + tableName);
		}
		FormVaild.validNull(tenantId, "10000", "tenantId");
		FormVaild.validNull(tableName, "10000", "tableName");
		FormVaild.validNull(version, "10000", "version");
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		List<CacheRecord> bizRecords = null;
		Date synTime = null;
		try {
			if (log.isInfoEnabled()) {
				log.info("业务数据查询");
			}
			// 版本号为0则更新全部，将版本号设置为空
			if (version.equals("0")) {
				version = null;
			} else {
				// 将版本号转换为时间
				synTime = DateUtils.strToDate(version);
			}
			bizRecords = cacheService.findBizCacheRecordVersion(tenantId, siteCode, synTime, tableName);
			jsonMap.put("bizRecords", bizRecords);
			jsonMap.put("version", DateUtils.DateToStr(new Date(), "yyyyMMddHHmmss"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		if (log.isInfoEnabled()) {
			log.info("业务数据查询成功并返回");
		}
		return jsonMap;
	}

	/**
	 * PDA更新省市联动接口
	 * 
	 * @author demo
	 * @param version http://192.168.1.150:8080/cl-ems/sysdata/updateareas.do?version=4&token=C5B530CCA0A30485C4351CFFF10B6C8F
	 * @return
	 */
	@RequestMapping(value = "/sysdata/updateareas")
	public Map<String, Object> updateareas(int version) {

		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();

		if (log.isInfoEnabled()) {
			log.info("PDA传来的version:" + version);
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
