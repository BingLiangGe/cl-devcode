/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.biztemplate.BizTemplateFactory;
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

			// 调用业务方法进行数据验证
			list = bizTemplateFactory.process(tenantId, boCode, list);
			if (!bizTemplateFactory.isContinue(boCode)) {
				entity.setErrorCode(null);
				entity.setErrorMessage(MessageHelper.getMessage("p1004"));
				return entity;
			}

			// 其他的基础资料调用动态接口保存
			boolean result = dynamicEntityService.save(tenantId, boCode, list);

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

			// 请求参数
			Map<String, Object> params = new HashMap<String, Object>();
			// 添加租户过滤条件
			params.put("tenantId", tenantId);

			// 业务对象编码
			String boCode = "";

			// 读取请求参数
			Map<String, Object> map = entity.getSimpleCriteria();
			if (map != null) {
				// 取得业务对象编码
				boCode = (String) map.get("bocode");

				// @@check 公共的查询方法里不能有具体的业务逻辑，需移到具体业务类去 - Tony
				// 取得是否输入所属网点的标识
				String branchCodeBackup = (String) map.get("branchCodeBackup");
				if ("0".equals(branchCodeBackup)) {
					params.put("branchCode", userSession.getBranchCode());
				}

				// 把所有参数加入查询条件中
				params.putAll(map);

				// 过滤掉查询条件为空的字段
				Set<String> keys = params.keySet();
				List<String> deleteList = new ArrayList<String>();
				for (String key : keys) {
					Object value = params.get(key);
					if (value == null) {
						deleteList.add(key);
					}
				}
				for (String deleteKey : deleteList) {
					params.remove(deleteKey);
				}
			}

			// 查询数据
			List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, boCode, params, true);
			if (entities == null || entities.size() == 0) {
				entity.setMain(entities);
				return entity;
			}

			// @@check 公共的查询方法里不能有具体的业务逻辑，需移到具体业务类去 - Tony
			if ("pub_branch".equals(boCode)) {

				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.setValue("parentBranchOld", dynamicEntity.getValue("parentBranch"));
				}

				// 合并网点维护和网点参数设置数据 add by jerry.chen

				Map<String, Object> branchSettingParams = new HashMap<String, Object>();
				// 添加租户过滤条件
				branchSettingParams.put("tenantId", tenantId);

				List<IDynamicEntity> branchSettingEntities = dynamicEntityService.find(tenantId, "pub_branchsetting", branchSettingParams, true);
				if (branchSettingEntities != null && branchSettingEntities.size() > 0) {
					for (IDynamicEntity dynamicEntity : entities) {
						for (IDynamicEntity branchSettingEntity : branchSettingEntities) {
							if (dynamicEntity.get("branchCode").equals(branchSettingEntity.get("branchCode"))) {
								dynamicEntity.setValue("dispatchRange", branchSettingEntity.getValue("dispatchRange"));
								dynamicEntity.setValue("isFreightCollect", branchSettingEntity.getValue("isFreightCollect"));
								dynamicEntity.setValue("isPaymentCollect", branchSettingEntity.getValue("isPaymentCollect"));
								dynamicEntity.setValue("paymentCollectLimit", branchSettingEntity.getValue("paymentCollectLimit"));
								dynamicEntity.setValue("stowageRights", branchSettingEntity.getValue("stowageRights"));
								dynamicEntity.setValue("defaultDestination", branchSettingEntity.getValue("defaultDestination"));
							}
						}
					}// End 合并网点维护和网点参数设置数据 add by jerry.chen
				}

			}
			// 查询用户信息并把密码设置为‘****’
			if ("pub_user".equals(boCode) || "pub_user_customer".equals(boCode)) {
				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.setValue("password", "****");
				}
			}
			entity.setMain(entities);
		} catch (SQLException e) {
			logger.error("查询动态实体类出错:", e);
			e.printStackTrace();
			entity.setMain(null);
		}

		return entity;
	}
}
