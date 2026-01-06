/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizcache.service.IBizCacheService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.biztemplate.BizTemplateFactory;
import com.chenlai.cloud.paas.biztemplate.QueryTemplateFactory;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 动态实体对象的操作入口类
 *
 * @auther Terry.Zhong
 */
@RestController
@RequestMapping("/dynamicentity")
public class DynamicEntityController {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(DynamicEntityController.class);

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private BizTemplateFactory bizTemplateFactory;

	@Autowired
	private QueryTemplateFactory queryTemplateFactory;

	@Autowired
	private IBizCacheService bizCacheService;

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(@RequestBody DynamicExchangeEntity entity) {
		try {
			entity.setErrorCode("p1005");
			entity.setErrorMessage(MessageHelper.getMessage("p1005"));

			// 从会话中获取租户ID
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();

			// 前台传入的额外参数，必填参数
			String boCode = "";
			if (entity.getExtraInfo() != null) {
				boCode = entity.getExtraInfo().get("bocode").toString();
			}

			// 如果当前是用户业务对象的保存,则生成初始化密码
			List<? extends IDynamicEntity> list = entity.getMain();
			String productCode = userSession.getProductCode();
			// 调用业务方法进行数据验证
			list = bizTemplateFactory.process(tenantId, boCode, productCode, list);
			if (!bizTemplateFactory.isContinue(boCode)) {
				entity.setErrorCode(null);
				entity.setErrorMessage(MessageHelper.getMessage("p1004"));
				return entity;
			}

			// 其他的基础资料调用动态接口保存
			boolean result = dynamicEntityService.save(tenantId, boCode, list);
			// 更新缓存
			bizCacheService.saveServerCacheDate(tenantId, productCode, boCode);
			if (result) {
				entity.setErrorCode(null);
				entity.setErrorMessage(MessageHelper.getMessage("p1004"));
			}
		} catch (SQLException e) {
			logger.error("保存动态实体类出错:", e);
			e.printStackTrace();

			entity.setErrorCode("p1006");
			entity.setErrorMessage(MessageHelper.getMessage("p1006"));
		} catch (CLException e) {
			logger.error("保存动态实体类出错:", e);
			e.printStackTrace();

			entity.setErrorCode(e.getCode());
			entity.setErrorMessage(e.getMessage());
		}

		return entity;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity entity) {
		try {
			// 从会话中获取租户ID
			UserSession userSession = UserSessionContext.getSessionContext();
			Integer tenantId = userSession.getTenantId();
			String branchCode = userSession.getBranchCode();
			String productCode = userSession.getProductCode();

			// 页面传入的参数
			Map<String, Object> map = entity.getSimpleCriteria();

			// 发起查询请求
			List<? extends IDynamicEntity> entities = queryTemplateFactory.process(tenantId, branchCode, productCode, map);
			entity.setMain(entities);
		} catch (SQLException e) {
			logger.error("查询动态实体类出错:", e);
			e.printStackTrace();
			entity.setMain(null);
		}

		return entity;
	}
}
