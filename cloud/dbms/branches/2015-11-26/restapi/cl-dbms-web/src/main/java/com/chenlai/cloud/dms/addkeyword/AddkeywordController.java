/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.addkeyword;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.dms.addkeyword.entity.AddKeyword;
import com.chenlai.cloud.dms.addkeyword.service.IAddKeywordService;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.Plupload;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.PluploadUtil;
import com.chenlai.cloud.paas.orderimport.IOrderImportDataService;

/**
 * 
 * 地址关键字
 * 
 * @author swing.luo
 */
@RestController
@RequestMapping("/addkeyword")
public class AddkeywordController {

	@Autowired
	private IAddKeywordService addKeywordService;

	@Autowired
	private IOrderImportDataService orderImportDataService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 预分拣订单
	 *
	 * @param condition jslet传递的查询条件
	 * @return entity静态实体类
	 */
	@RequestMapping(value = "/querylist", method = RequestMethod.POST)
	public StaticExchangeEntity<AddKeyword> queryList(@RequestBody StaticExchangeEntity<AddKeyword> condition) throws Exception {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		StaticExchangeEntity<AddKeyword> entity = new StaticExchangeEntity<AddKeyword>();
		Map<String, Object> criteriaMap = condition.getSimpleCriteria();
		AddKeyword queryParam = null;
		Integer tenantId = null;
		List<AddKeyword> addKeywordList = null;
		try {
			// 处理查询条件
			tenantId = userSession.getTenantId();
			queryParam = new AddKeyword();
			queryParam.setTenantId(tenantId);
			if (criteriaMap != null && !criteriaMap.isEmpty()) {
				queryParam.setProvinceCode((String) criteriaMap.get("provinceCode"));
				queryParam.setCityCode((String) criteriaMap.get("cityCode"));
				queryParam.setDistrictCode((String) criteriaMap.get("districtCode"));
				queryParam.setBranchCode((String) criteriaMap.get("branchCode"));
				queryParam.setDestinationCode((String) criteriaMap.get("destinationCode"));
				queryParam.setKeyword1((String) criteriaMap.get("keyword1"));
			}
			// 查询订单
			addKeywordList = addKeywordService.queryList(queryParam);
			entity.setMain(addKeywordList);
			return entity;
		} catch (Exception e) {
			throw e;
		} finally {
			queryParam = null;
			userSession = null;
			entity = null;
			criteriaMap = null;
			tenantId = null;
			addKeywordList = null;
		}
	}

	/**
	 * 预分拣订单
	 *
	 * @param condition jslet传递的查询条件
	 * @return entity静态实体类
	 */
	@RequestMapping(value = "/savelist", method = RequestMethod.POST)
	public StaticExchangeEntity<AddKeyword> saveList(@RequestBody StaticExchangeEntity<AddKeyword> requestEntity) throws Exception {
		UserSession userSession = UserSessionContext.getSessionContext();
		List<AddKeyword> addKeywordList = null;
		Integer tenantId = null;
		try {
			addKeywordList = requestEntity.getMain();
			if (addKeywordList != null && !addKeywordList.isEmpty()) {
				tenantId = userSession.getTenantId();
				for (AddKeyword addKeyword : addKeywordList) {
					// 省份，城市不能为空
					if (StringUtils.isBlank(addKeyword.getProvinceCode()) || StringUtils.isBlank(addKeyword.getCityCode())) {
						throw new CLException("d3002");
					}
					addKeyword.setTenantId(tenantId);
				}
				addKeywordService.saveList(addKeywordList);
			}
			return requestEntity;
		} catch (Exception e) {
			throw e;
		} finally {
			userSession = null;
			tenantId = null;
			addKeywordList = null;
		}
	}

	/**
	 *
	 * 导入Excel数据
	 *
	 * @param plupload 导入的文件
	 * @param request
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/importfile", method = RequestMethod.POST)
	public List<DynamicEntity> importExcelData(Plupload plupload, Integer importId, String bocode, String keybocode, HttpServletRequest request)
			throws Exception {

		plupload.setRequest(request);
		String fileName = plupload.getName();
		InputStream in = PluploadUtil.uploadStream(plupload);
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		// 如果模板id为空，就要用bocode来查询到模板id
		if (importId == null) {
			// 根据业务对象，去模板配置表中查询模板编号dx_importtemplate
			Map<String, Object> paramsMap = new HashMap<String, Object>();
			paramsMap.put("boCode", bocode);
			List<IDynamicEntity> templateList = dynamicEntityService.find(tenantId, "p_dx_importtemplate", paramsMap);
			// 如果没有查询到importId，就表示配置有错误，终止导入程序
			if (templateList == null || templateList.size() == 0) {
				// log.error("没有查询到importId，就表示配置有错误，终止导入程序");
				throw new CLException("d1055");
			}
			Object importIdObj = templateList.get(0).get("importId");
			// 得到模板编号
			if (importId == null && importIdObj != null) {
				importId = NumberUtils.toInt(importIdObj.toString());
			}
		}

		// 校验上传的数据
		List<DynamicEntity> result = orderImportDataService.importSimple(in, fileName, tenantId, importId, bocode, keybocode);
		for (int i = 0, len = result.size(); i < len; i++) { // 标记是否存在错误信息，校验保存的时候需要用到
			DynamicEntity dynamicEntity = result.get(i);
			Object errMsg = dynamicEntity.getValue("errMsg");
			Object colErrMsg = dynamicEntity.getValue("colErrMsg");
			if (colErrMsg != null) {
				throw new CLException("d5000", new String[] { (String) colErrMsg });
			}
			if (errMsg != null && StringUtils.isNotEmpty(errMsg.toString())) {
				// d5001：订单导入失败！
				throw new CLException("d5001");
			}
		}
		return result;
	}
}
