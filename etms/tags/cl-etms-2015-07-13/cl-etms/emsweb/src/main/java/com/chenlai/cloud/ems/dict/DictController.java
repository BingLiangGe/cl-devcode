/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dict;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.util.CacheUtils;

/**
 * 用户管理控制器
 * 
 * @author infi.wang
 */
@RestController
public class DictController {
	@Autowired
	private IDictService dictService;

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 
	 * 根据查询条件获取字典列表.
	 *
	 * @param condition 查询条件
	 * @return 字典信息表
	 */
	@RequestMapping(value = "/dict/getdicts", method = RequestMethod.POST)
	public StaticExchangeEntity<Dict> getDictsByWhere(@RequestBody StaticExchangeEntity<Dict> condition, HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("查询参数验证" + condition.toString());
		}
		Dict dict = new Dict();
		dict.setTenantId(CacheUtils.getTenantId(request));
		if (condition != null && condition.getSimpleCriteria() != null) {
			dict.setDictName((String) condition.getSimpleCriteria().get("dictName"));
			dict.setTenantName((String) condition.getSimpleCriteria().get("tenantName"));
		}
		List<Dict> rows = dictService.getDictsByWhere(dict);
		StaticExchangeEntity<Dict> dicts = new StaticExchangeEntity<Dict>();
		dicts.setMain(rows);
		return dicts;
	}

	/**
	 * 
	 * 根据查询条件获取字典列表.
	 *
	 * @param condition 查询条件
	 * @return 字典信息表
	 */
	@RequestMapping(value = "/dict/getdictitems", method = RequestMethod.POST)
	public StaticExchangeEntity<DictItem> getDictsItemByWhere(String dictCode, Integer tenantId, HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("查询参数验证:dictCode:" + dictCode + "tenantId:" + tenantId);
		}
		DictItem dictitem = new DictItem();
		dictitem.setDictCode(dictCode);
		dictitem.setTenantId(tenantId);
		List<DictItem> rows = dictService.getDictsItemByWhere(dictitem);
		StaticExchangeEntity<DictItem> dictitems = new StaticExchangeEntity<DictItem>();
		dictitems.setMain(rows);
		return dictitems;
	}
}
