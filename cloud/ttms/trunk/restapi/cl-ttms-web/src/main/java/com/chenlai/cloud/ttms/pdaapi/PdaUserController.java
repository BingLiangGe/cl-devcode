/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.pdaapi;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.staff.entity.Staff;
import com.chenlai.cloud.paas.staff.service.IStaffService;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.ITenantService;
import com.chenlai.cloud.ttms.device.Device;
import com.chenlai.cloud.ttms.device.IDeviceService;
import com.chenlai.cloud.ttms.privilege.entity.PdaRole;
import com.chenlai.cloud.ttms.privilege.service.IPdaRoleService;
import com.chenlai.cloud.ttms.rule.entity.Rule;
import com.chenlai.cloud.ttms.rule.service.IRuleService;
import com.chenlai.cloud.ttms.util.FormVaild;
import com.chenlai.cloud.ttms.util.MessageConstant;
import com.chenlai.cloud.ttms.util.ResultMapUtils;

/**
 * 用户登录，鉴权等入口
 *
 * @author swing.luo
 */
@RestController
public class PdaUserController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IStaffService staffService;

	@Autowired
	private ITenantService tenantService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IRuleService ruleService;

	@Autowired
	private IPdaRoleService pdaRoleService;

	@Autowired
	private IDeviceService deviceService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Value("#{properties['multi.tenant']}")
	private String multiTenant;

	@Value("#{properties['session.expire.time']}")
	private String sessionExpireTime;

	/**
	 *
	 * PDA用户登录认证
	 *
	 * (业务流程：匹配PDA端传入的用户名、密码。 匹配成功后，比较租户当前传入的app版本号， 如传入的版本号小于数据库中配置的版本号， 则提示更新并返还app下载链接)
	 *
	 * @param tenantid 租户编号
	 * @param userId 用户编号
	 * @param password 用户密码
	 * @param snNumber PDA串号
	 * @param appVersion 应用版本
	 * @return 登录结果、登录消息
	 * @throws SQLException
	 */
	@DisableAuth
	@RequestMapping(value = "/auth/login")
	public Map<String, Object> login(String tenantId, String snNumber, String userId, String password, String appVersion, String siteCode,
			String ruleVersion) throws SQLException {
		// 参数验证
		if (log.isInfoEnabled()) {
			log.info("登录参数验证:" + tenantId + "," + snNumber + "," + userId + "," + appVersion + "," + siteCode + "," + ruleVersion);
		}
		FormVaild.validNull(tenantId, MessageConstant.CODE_100003);
		FormVaild.validNull(snNumber, MessageConstant.CODE_100003);
		FormVaild.validNull(userId, MessageConstant.CODE_100003);
		FormVaild.validNull(password, MessageConstant.CODE_100003);
		FormVaild.validNull(appVersion, MessageConstant.CODE_100003);
		FormVaild.validNull(ruleVersion, MessageConstant.CODE_100003);

		// 此处检测该PDA在多租户环境下是否登记
		Boolean multitenant = new Boolean(multiTenant);
		if (multitenant) {
			Device device = deviceService.findByDeviceNo(snNumber);
			// 如果device为空，或者对应的租户为空，则说明没有登记
			if (device == null || device.getTenantId() == null) {
				if (log.isInfoEnabled()) {
					log.info("租户不存在 snNumber：" + snNumber);
				}
				throw new CLException(MessageConstant.CODE_1000010);
			}
		}

		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();

		Staff user = null;
		user = staffService.findByCode(Integer.valueOf(tenantId), userId);
		if (user == null) {
			// 登录失败,用户名不存在
			if (log.isInfoEnabled()) {
				log.info("登录失败,用户名不存在：" + userId);
			}
			throw new CLException(MessageConstant.CODE_100004);
		}
		// 验证密码
		if (!StringUtils.equals(user.getPdaPwd(), password)) {
			// 密码不正确
			if (log.isInfoEnabled()) {
				log.info("密码不正确:" + password);
			}
			throw new CLException(MessageConstant.CODE_100005);
		}

		if (user.getState() == 0) {
			// 员工已离职
			if (log.isInfoEnabled()) {
				log.info("员工已离职:" + user.getState());
			}
			throw new CLException(MessageConstant.CODE_100004);
		}

		Tenant tenant = tenantService.findById(Integer.valueOf(tenantId));
		if (tenant == null) {
			// 租户信息不存在
			if (log.isInfoEnabled()) {
				log.info("租户信息不存在:" + tenantId);
			}
			throw new CLException(MessageConstant.CODE_1000010);
		}
		//
		Branch site = branchService.findByCode(tenant.getTenantId(), siteCode);
		if (site == null) {
			if (log.isInfoEnabled()) {
				log.info("网点设置错误:" + siteCode);
			}
			throw new CLException(MessageConstant.CODE_1000016);
		}
		if (!user.getBranchCode().equals(siteCode)) {
			if (log.isInfoEnabled()) {
				log.info("用户不属于这个网点:" + siteCode);
			}
			throw new CLException(MessageConstant.CODE_1000017);
		}

		// 获取租户配置记录 add by terry 2015-07-14
		IDynamicEntity dynamicEntity = dynamicEntityService.findById(tenant.getTenantId(), "pub_tenantsetting", tenant.getTenantId());
		Integer dbVersion = null;
		String dbAppLink = null;
		Integer dbRuleVersion = null;
		if (dynamicEntity != null && !dynamicEntity.isEmpty()) {
			dbVersion = dynamicEntity.getValue("appVersion");
			dbAppLink = dynamicEntity.getValue("appLink");
			dbRuleVersion = dynamicEntity.getValue("ruleVersion");
		}

		// 检测有无版本更新
		if (dbVersion != null && dbVersion > Integer.valueOf(appVersion)) {
			if (log.isInfoEnabled()) {
				log.info("版本比此次传入的版本号要大，需要更新:" + appVersion);
			}
			// 版本比此次传入的版本号要大，需要更新
			jsonMap.put("appLink", dbAppLink);
		}
		if (log.isInfoEnabled()) {
			log.info("用户认证成功");
			log.info("session.expire.time:::" + sessionExpireTime);
		}
		//
		if (dbRuleVersion != null && Integer.parseInt(ruleVersion) < dbRuleVersion) {
			if (log.isInfoEnabled()) {
				log.info("获取最新的单号规则");
				Rule rule = new Rule();
				rule.setTenantId(Integer.parseInt(tenantId));
				List<Rule> rules = ruleService.findByTenantId(tenant.getTenantId());

				List<Map<String, String>> list = new ArrayList<Map<String, String>>();
				for (Rule ruleItem : rules) {
					Map<String, String> map = new HashMap<String, String>();
					map.put("checknum", String.valueOf(ruleItem.getChecksum()));
					map.put("express", ruleItem.getExpression());
					map.put("formular", ruleItem.getRegex());
					map.put("ruleType", String.valueOf(ruleItem.getRuleType()));
					list.add(map);
				}
				String jsonString = JSON.toJSONString(list);
				jsonMap.put("rules", jsonString);
				jsonMap.put("ruleVersion", dbRuleVersion);
			}
		}
		// 查询pda用户角色权限
		if (StringUtils.isNotBlank(user.getRoleName())) {
			PdaRole role = pdaRoleService.findByName(Integer.valueOf(tenantId), user.getRoleName());
			if (role != null) {
				jsonMap.put("privileges", StringUtils.join(role.getPrivilegeIds(), ","));
			}
		}

		// 此处为了PDA在上传图片的时候根据KEY能拿到值，将会在下一个版本中删掉，统一使用平台的方法
		// 修改统一认证时注释 - Tony
		// String token = CommonContains.TSA + tenant.getTenantId() + ":M:" + CommonContains.SESSION + request.getSession().getId();
		// RedisCacheUtils.setAttr(token, 7200, request.getSession().getId());
		// // 统一使用平台的时候删除掉上面两行即可
		//
		// SessionUser sessionUser = new SessionUser();
		// RedisCacheUtils.setUser(request, sessionUser);

		// jsonMap.put("systemtime", systemTimeFormat.format(new Date()));
		// jsonMap.put("token", token);
		return jsonMap;
	}
}
