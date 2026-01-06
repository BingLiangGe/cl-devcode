/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.api;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.ems.annotation.DisableAuth;
import com.chenlai.cloud.ems.device.IDeviceService;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.role.IRoleService;
import com.chenlai.cloud.ems.role.Role;
import com.chenlai.cloud.ems.roleprivilege.IRolePrivilegeService;
import com.chenlai.cloud.ems.rule.IRuleService;
import com.chenlai.cloud.ems.rule.Rule;
import com.chenlai.cloud.ems.site.ISiteService;
import com.chenlai.cloud.ems.site.Site;
import com.chenlai.cloud.ems.tenant.ITenantService;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.user.IUserService;
import com.chenlai.cloud.ems.user.User;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.CommonContains;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;

/**
 * PDA登录、版本更新检查
 * 
 * @author
 */
@RestController("ApiUserController")
public class UserController {

	@Autowired
	private IUserService userService;

	@Autowired
	private IDeviceService deviceService;

	@Autowired
	private ITenantService tenantService;

	@Autowired
	private IRuleService ruleService;

	@Autowired
	private ISiteService iSiteService;

	@Autowired
	private IRoleService roleService;

	@Autowired
	private IRolePrivilegeService rolePrivilegeService;

	private static SimpleDateFormat systemTimeFormat = new SimpleDateFormat("yyyyMMddHHmmss");

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Value("#{properties['push.api.key']}")
	private String baiduSecretKey;

	@Value("#{properties['image.server.url']}")
	private String imageserverurl;

	@Value("#{properties['multitenant']}")
	private String isMultitenant;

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
	 * 
	 * @return 登录结果、登录消息
	 */
	@DisableAuth
	@RequestMapping(value = "/auth/login", method = RequestMethod.POST)
	public Map<String, Object> login(String tenantId, String snNumber, String userId, String password, String appVersion, String siteCode,
			String ruleVersion, HttpServletRequest request) {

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
		// FormVaild.validNull(pushAccount,MessageConstant.CODE_100003);

		User user = userService.getUserByIdAndCode(tenantId, userId);
		if (user == null) {
			// 登录失败,用户名不存在
			if (log.isInfoEnabled()) {
				log.info("登录失败,用户名不存在：" + userId);
			}
			throw new ChenLaiException(MessageConstant.CODE_100004);
		}
		if (!user.getPassword().equals(password)) {
			// 密码不正确
			if (log.isInfoEnabled()) {
				log.info("密码不正确:" + password);
			}
			throw new ChenLaiException(MessageConstant.CODE_100005);
		}

		Tenant tenant = tenantService.getById(Integer.valueOf(tenantId));
		if (tenant == null) {
			// 租户信息不存在
			if (log.isInfoEnabled()) {
				log.info("租户信息不存在:" + tenantId);
			}
			throw new ChenLaiException(MessageConstant.CODE_1000010);
		}

		Site site = iSiteService.getNameByCode(siteCode, tenant.getTenantId());

		if (site == null) {
			if (log.isInfoEnabled()) {
				log.info("网点设置错误:" + siteCode);
			}
			throw new ChenLaiException(MessageConstant.CODE_1000016);
		}

		if (!siteCode.equals(user.getSiteCode())) {
			if (log.isInfoEnabled()) {
				log.info("用户不属于这个网点:" + siteCode);
			}
			throw new ChenLaiException(MessageConstant.CODE_1000017);
		}

		// 操作成功
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();

		// 检测有无版本更新
		if (tenant.getAppVersion() > Integer.valueOf(appVersion)) {
			if (log.isInfoEnabled()) {
				log.info("版本比此次传入的版本号要大，需要更新:" + appVersion);
			}
			// 版本比此次传入的版本号要大，需要更新
			jsonMap.put("appLink", tenant.getAppLink());
		}
		if (log.isInfoEnabled()) {
			log.info("用户认证成功");
			// log.info("session.expire.time:::" + PropertiesUtils.getIntegerValue("session.expire.time"));
			log.info("session id::" + request.getSession().getId());
		}

		if (Integer.parseInt(ruleVersion) < tenant.getRuleVersion()) {
			if (log.isInfoEnabled()) {
				log.info("获取最新的单号规则");
				Rule rule = new Rule();
				rule.setTenantId(Integer.parseInt(tenantId));
				List<Rule> rules = ruleService.findAllRule(rule);

				List<Map<String, String>> list = new ArrayList<Map<String, String>>();
				for (Rule ruleItem : rules) {
					Map<String, String> map = new HashMap<String, String>();
					map.put("checknum", String.valueOf(ruleItem.getCheckSum()));
					map.put("express", ruleItem.getExpression());
					map.put("formular", ruleItem.getRegex());
					map.put("ruleType", String.valueOf(ruleItem.getRuleType()));
					list.add(map);
				}
				String jsonString = JSON.toJSONString(list);
				jsonMap.put("rules", jsonString);
				jsonMap.put("ruleVersion", tenant.getRuleVersion());

			}
		}

		if (StringUtils.isNotBlank(user.getRoleName())) {
			Role role = roleService.findByName(Integer.valueOf(tenantId), user.getRoleName());
			if (role != null) {
				jsonMap.put("privileges", StringUtils.join(role.getPrivilegeIds(), ","));
			}
		}

		String token = CommonContains.ESA + tenant.getTenantId() + ":M:" + CommonContains.SESSION + request.getSession().getId();

		if (log.isInfoEnabled()) {
			log.info("token:" + token);
		}
		CacheUtils.setAttr(token, Integer.valueOf(sessionExpireTime), request.getSession().getId());
		jsonMap.put("systemtime", systemTimeFormat.format(new Date()));
		jsonMap.put("token", token);
		return jsonMap;
	}

	/**
	 * 用户登录后解锁时检查版本的更新
	 * 
	 * @param snNumber PDA串号
	 * @param appVersion 应用版本
	 * @return 版本比较结果、app包新地址
	 */
	@DisableAuth
	@RequestMapping(value = "/auth/slideCheck", method = RequestMethod.POST)
	public Map<String, Object> slideCheck(String snNumber, String appVersion) {

		if (log.isInfoEnabled()) {
			log.info("解锁版本更新检查");
		}

		if (log.isInfoEnabled()) {
			log.info("参数验证:" + snNumber + "," + appVersion);
		}
		// 参数验证
		FormVaild.validNull(snNumber, MessageConstant.CODE_100003);
		FormVaild.validNull(appVersion, MessageConstant.CODE_100003);

		Integer tenantId = deviceService.findTenanatIdByDeviceNo(snNumber);
		if (tenantId == null) {
			if (log.isInfoEnabled()) {
				log.info("PDA信息不存在");
			}
			// PDA信息不存在
			throw new ChenLaiException(MessageConstant.CODE_100009);
		}
		Tenant tenant = tenantService.getById(tenantId);
		if (tenant == null) {
			if (log.isInfoEnabled()) {
				log.info("租户信息不存在");
			}
			// 租户信息不存在
			throw new ChenLaiException(MessageConstant.CODE_1000010);
		}

		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();

		if (tenant.getAppVersion() > Integer.valueOf(appVersion)) {
			if (log.isInfoEnabled()) {
				log.info("版本比此次传入的版本号要大，需要更新");
			}
			// 版本比此次传入的版本号要大，需要更新
			jsonMap.put("appLink", tenant.getAppLink());
			jsonMap.put("systemtime", systemTimeFormat.format(new Date()));
		}
		return jsonMap;
	}

	/**
	 * 
	 * PAD测试系统接口，确保程序是否正常联通
	 *
	 * @return
	 */
	@DisableAuth
	@RequestMapping(value = "/test")
	public Map<String, Object> test(String snNumber) {
		if (log.isInfoEnabled()) {
			log.info("测试系统接口运行:参数验证:" + snNumber);
		}
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		Boolean multitenant = new Boolean(isMultitenant);
		Integer tenantId = null;
		if (multitenant) {
			tenantId = deviceService.findTenanatIdByDeviceNo(snNumber);
		} else {
			List<Tenant> tenants = tenantService.getAll();
			if (tenants != null && tenants.size() > 0) {
				tenantId = tenants.get(0).getTenantId();
			} else {
				tenantId = null;
			}
		}
		if (tenantId == null) {
			// 登录失败,用户名不存在
			if (log.isInfoEnabled()) {
				log.info("租户不存在 snNumber：" + snNumber);
			}
			throw new ChenLaiException(MessageConstant.CODE_1000010);
		}
		// String baiduSecretKey = PropertiesUtils.getStringValue("push.api.key");
		// String imageserverurl = PropertiesUtils.getStringValue("image.server.url");
		jsonMap.put("tenantId", tenantId);
		jsonMap.put("status", "1");
		jsonMap.put("secretKey", baiduSecretKey);
		jsonMap.put("imageserverurl", imageserverurl);
		return jsonMap;
	}

	/**
	 * 
	 * PDA端返回从百度云的key
	 *
	 * @param userId
	 * @param pushAccount
	 * @param request
	 * @return
	 */
	@DisableAuth
	@RequestMapping(value = "/message/pdaNotify", method = RequestMethod.POST)
	public Map<String, Object> pdaNotify(String tenantId, String userId, String pushAccount, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("测试系统接口运行:参数验证:tenantId:" + tenantId + ";pushAccount:" + pushAccount);
		}
		FormVaild.validNull(tenantId, MessageConstant.CODE_100003);
		FormVaild.validNull(userId, MessageConstant.CODE_100003);
		FormVaild.validNull(userId, MessageConstant.CODE_100003);

		if (log.isInfoEnabled()) {
			log.info("PDA端返回从百度云的key");
		}

		if (log.isInfoEnabled()) {
			log.info("参数验证:tenantId:" + tenantId + " userId:" + userId + " pushAccount:" + pushAccount);
		}

		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();

		User user = userService.getUserById(userId, Integer.parseInt(tenantId));
		if (user == null) {
			// 登录失败,用户名不存在
			if (log.isInfoEnabled()) {
				log.info("用户名不存在：" + userId);
			}
			throw new ChenLaiException(MessageConstant.CODE_100004);
		}

		if (log.isInfoEnabled()) {
			log.info("绑定百度推送帐号:" + pushAccount);
		}

		user.setPushAccount(pushAccount);
		userService.updateUserPushAccount(user);

		jsonMap.put("status", "1");
		return jsonMap;
	}
}
