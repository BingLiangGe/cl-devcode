/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.biztemplate;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.util.StringUtil;

/**
 * 基础资料查询的工厂类
 *
 * @auther Terry.Zhong
 */
@Service("queryTemplateFactory")
public class QueryTemplateFactory {
	/**
	 * 用户定义的业务对象代码
	 */
	private final static String PUB_USER = "pub_user";

	/**
	 * 外部用户定义的业务对象代码
	 */
	private final static String PUB_USER_CUSTOMER = "pub_user_customer";

	/**
	 * 网点的业务对象代码
	 */
	private final static String PUB_BRANCH = "pub_branch";

	/**
	 * 员工的业务对象代码
	 */
	private final static String PUB_STAFF = "pub_staff";

	@Autowired
	private UserQueryTemplate userQueryTemplate;

	@Autowired
	private UserCustomerQueryTemplate userCustomerQueryTemplate;

	@Autowired
	private StaffQueryTemplate staffQueryTemplate;

	@Autowired
	private BranchQueryTemplate branchQueryTemplate;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 基础资料查询的方法入口
	 *
	 * @param tenantId 租户ID
	 * @param branchCode 当前用户所在网点编号
	 * @param productCodes 产品编码列表
	 * @param map 页面传入的参数列表
	 * @return
	 * @throws SQLException 数据库访问异常
	 */
	public List<? extends IDynamicEntity> process(Integer tenantId, String branchCode, List<String> productCodes, Map<String, Object> map)
			throws SQLException {
		// 请求参数
		Map<String, Object> params = new HashMap<String, Object>();

		// 添加租户过滤条件
		params.put("tenantId", tenantId);
		params.put("branchCode", branchCode);

		// 业务对象编码
		String boCode = "";

		// 读取请求参数
		if (map != null && !map.isEmpty()) {
			// 取得业务对象编码
			boCode = (String) map.get("bocode");

			// 前台若没有输入网点，默认以当前网点代替
			String string = (String) map.get("branchCode");
			if (!StringUtil.isNullOrEmpty(string)) {
				params.put("branchCode", string);
				params.put("single", "true");
			}

			// 把所有参数加入查询条件中
			params.putAll(map);

			// 过滤掉查询条件为空的字段
			Set<String> keys = params.keySet();
			List<String> deleteList = new ArrayList<String>();
			for (String key : keys) {
				Object value = params.get(key);
				if (value == null || "".equals(value.toString())) {
					deleteList.add(key);
				}
			}
			for (String deleteKey : deleteList) {
				params.remove(deleteKey);
			}
		}

		if (PUB_USER.equals(boCode)) {

			return userQueryTemplate.doQuery(tenantId, boCode, productCodes, params);
		} else if (PUB_USER_CUSTOMER.equals(boCode)) {

			return userCustomerQueryTemplate.doQuery(tenantId, boCode, productCodes, params);
		} else if (PUB_STAFF.equals(boCode)) {

			return staffQueryTemplate.doQuery(tenantId, boCode, productCodes, params);
		} else if (PUB_BRANCH.equals(boCode)) {

			return branchQueryTemplate.doQuery(tenantId, boCode, productCodes, params);
		} else {
			return dynamicEntityService.find(tenantId, boCode, params, true);
		}
	}
}
