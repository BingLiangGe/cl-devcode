/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.printvoucher;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;

/**
 * 打印模板
 *
 * @author vincent.deng
 */
@RestController
@RequestMapping(value = "/printvoucher")
public class PrintVoucherController {
	@Autowired
	private IPrintVoucherService printService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	/**
	 * add or edit 打印模板信息
	 *
	 * @param entity,request
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/savetemplet", method = RequestMethod.POST)
	public StaticExchangeEntity<Templet> saveTemplet(@RequestBody StaticExchangeEntity<Templet> condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		int userId = userSession.getUserId();

		Templet templet = condition.getMain().get(0);
		templet.setCreateTime(new Date());
		templet.setCreator(userId);
		Map<String, Object> extraInfo = printService.saveTemplet(templet);
		condition.setExtraInfo(extraInfo);
		return condition;
	}

	/**
	 * 查找已有打印模板所有信息
	 *
	 * @param templateName 可以为空
	 * @param brancode 可以为空
	 * @return StaticExchangeEntity
	 */
	@RequestMapping(value = "/findtemplet", method = RequestMethod.POST)
	public StaticExchangeEntity<Templet> findTemplet(@RequestBody StaticExchangeEntity<Templet> condition) {

		String templateName = null;
		Integer orderType = null;
		Integer isDefault = 0;
		Integer templateId = null;
		Integer tenantId = null;
		Map<String, Object> map = condition.getSimpleCriteria();
		// 模板名称
		if (map != null) {
			templateName = (String) map.get("templateName");
			orderType = (Integer) map.get("orderType");
			isDefault = (Integer) map.get("isDefault");
			templateId = (Integer) map.get("templateId");
			tenantId = (Integer) map.get("tenantId");
		}

		if (tenantId == null) {
			// 从会话中获取租户信息
			UserSession userSession = UserSessionContext.getSessionContext();
			tenantId = userSession.getTenantId();
		}
		List<Templet> templetList = printService.findTemplet(templateName, tenantId, orderType, isDefault, templateId);

		condition.setMain(templetList);
		return condition;
	}

	/**
	 * 删除已有打印模板所有信息
	 *
	 * @param templateName 可以为空
	 * @param brancode 可以为空
	 * @return StaticExchangeEntity
	 */
	@RequestMapping(value = "/deletetemplet", method = RequestMethod.POST)
	public StaticExchangeEntity<Templet> deleteTemplet(@RequestBody StaticExchangeEntity<Templet> condition) {

		Templet templet = condition.getMain().get(0);

		Map<String, Object> extraInfo = printService.deleteTemplet(templet);

		condition.setExtraInfo(extraInfo);
		return condition;
	}

	/**
	 * 查找打印模板信息
	 *
	 * @param request
	 * @param
	 * @return DynamicExchangeEntity
	 */
	@RequestMapping(value = "/findfields", method = RequestMethod.POST)
	public DynamicExchangeEntity query(@RequestBody DynamicExchangeEntity condition) throws SQLException {

		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		Integer businessType = (Integer) simpleCriteria.get("businessType");
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		paramsMap.put("businessType", businessType);
		// 租户ID设置为 0 因为 所有可打印字段都从 0 这个租户中取。无租户区分
		List<IDynamicEntity> printtempletEntity = dynamicEntityService.find(0, "bo_bizconfig", paramsMap, false);
		List<BizFieldMeta> bizFieldMetaBillList = bizFieldMetaService.find(0, "wb_waybill", 0);
		List<BizFieldMeta> bizFieldMetaGoodList = bizFieldMetaService.find(0, "wb_waybillgoods", 0);
		List<BizFieldMeta> BizFieldMetaList = bizFieldMetaService.find(0, "wb_waybillchildbills", 0);

		List<IDynamicEntity> retList = new ArrayList<IDynamicEntity>();
		if (printtempletEntity != null) {
			for (IDynamicEntity iDynamicEntity : printtempletEntity) {
				String fieldCode = (String) iDynamicEntity.get("fieldCode");
				if (bizFieldMetaBillList != null) {
					for (BizFieldMeta bizFieldMeta : bizFieldMetaBillList) {
						if (bizFieldMeta.getFieldCode().equals(fieldCode)) {
							iDynamicEntity.put("fieldName", bizFieldMeta.getFieldName());
						}
					}
				}
				if (bizFieldMetaGoodList != null) {
					for (BizFieldMeta bm : bizFieldMetaGoodList) {
						if (bm.getFieldCode().equals(fieldCode)) {
							iDynamicEntity.put("fieldName", bm.getFieldName());
						}
					}
				}
				if (BizFieldMetaList != null) {
					for (BizFieldMeta bizFieldMeta : BizFieldMetaList) {
						if (bizFieldMeta.getFieldCode().equals(fieldCode)) {
							iDynamicEntity.put("fieldName", bizFieldMeta.getFieldName());
						}
					}
				}
			}
			for (IDynamicEntity iDynamicEntity : printtempletEntity) {
				String fieldName = (String) iDynamicEntity.get("fieldName");
				if (fieldName != null && !"".equals(fieldName)) {
					retList.add(iDynamicEntity);
				}
			}
		}

		DynamicExchangeEntity reEntity = new DynamicExchangeEntity();
		reEntity.setMain(retList);
		return reEntity;
	}

}
