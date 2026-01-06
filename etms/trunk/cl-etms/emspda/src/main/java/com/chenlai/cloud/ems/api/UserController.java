/*
、 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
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
import org.apache.commons.lang.math.NumberUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.ems.annotation.DisableAuth;
import com.chenlai.cloud.ems.db.XFCallProc;
import com.chenlai.cloud.ems.device.IDeviceService;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.role.IRoleService;
import com.chenlai.cloud.ems.role.Role;
import com.chenlai.cloud.ems.roleprivilege.IRolePrivilegeService;
import com.chenlai.cloud.ems.rule.IRuleService;
import com.chenlai.cloud.ems.rule.Rule;
import com.chenlai.cloud.ems.site.ISiteService;
import com.chenlai.cloud.ems.tenant.ITenantService;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.user.IUserService;
import com.chenlai.cloud.ems.user.User;
import com.chenlai.cloud.ems.util.CommonContains;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.RedisTemplateUtil;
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
	private ISiteService siteService;

	@Autowired
	private IRoleService roleService;

	@Autowired
	private IRolePrivilegeService rolePrivilegeService;

	/**
	 * 调用信丰的service
	 */
	@Autowired
	private XFCallProc xfcallService;

	@Autowired
	private RedisTemplateUtil redisTemplate;

	private static SimpleDateFormat systemTimeFormat = new SimpleDateFormat("yyyyMMddHHmmss");

	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 存入redis的有效时间
	 */
	@Value("#{properties['session.expire.time']}")
	private int session_expire_time;

	/**
	 * 是否多租户
	 */
	@Value("#{properties['multi.tenant']}")
	private String MultiTenant;

	@Value("#{properties['push.api.key']}")
	private String baiduSecretKey;

	@Value("#{properties['image.server.url']}")
	private String imageserverurl;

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
	public Map<String, Object> login(Integer tenantId, String snNumber, String userCode, String password, String appVersion, String siteCode,
			String ruleVersion, HttpServletRequest request) {
		// 参数验证
		if (log.isInfoEnabled()) {
			log.info("登录参数验证:" + tenantId + "," + snNumber + "," + userCode + "," + appVersion + "," + siteCode + "," + ruleVersion);
		}
		FormVaild.validNull(snNumber, MessageConstant.CODE_100003);
		FormVaild.validNull(userCode, MessageConstant.CODE_100003);
		FormVaild.validNull(password, MessageConstant.CODE_100003);
		FormVaild.validNull(appVersion, MessageConstant.CODE_100003);
		// 获取的用户信息
		User user = xfcallService.getUserInfo(siteCode, userCode);
		if (user == null) {
			// 登录失败,用户名不存在
			if (log.isInfoEnabled()) {
				log.info("登录失败,用户名不存在：" + userCode);
			}
			throw new ChenLaiException(MessageConstant.CODE_100004);
		}
		// 效验用户密码
		if (!StringUtils.equals(user.getPassword(), password)) {
			// 密码不正确
			if (log.isInfoEnabled()) {
				log.info("密码不正确:" + password);
			}
			throw new ChenLaiException(MessageConstant.CODE_100005);
		}
		// 操作成功
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();

		Tenant tenant = tenantService.getById(Integer.valueOf(tenantId));

		// 判断版本号是否为空
		if (tenant.getRuleVersion() == null) {
			tenant.setRuleVersion(NumberUtils.INTEGER_ZERO);
		}
		// 判断版本号是否为空
		if (tenant.getAppVersion() == null) {
			tenant.setAppVersion(NumberUtils.INTEGER_ZERO);
		}
		// 检测有无版本更新
		if (NumberUtils.toInt(appVersion) < tenant.getAppVersion()) {
			if (log.isInfoEnabled()) {
				log.info("版本比此次传入的版本号要大，需要更新:" + appVersion);
			}
			// 版本比此次传入的版本号要大，需要更新
			jsonMap.put("appLink", tenant.getAppLink());
			jsonMap.put("appVersion", tenant.getAppVersion());
		}
		if (log.isInfoEnabled()) {
			log.info("用户认证成功");
			log.info("session.expire.time:::" + session_expire_time);
			log.info("session id::" + request.getSession().getId());
		}
		// 单号规则
		if (NumberUtils.toInt(ruleVersion) < 1) {
			Rule rule = new Rule();
			rule.setTenantId(tenantId);
			List<Rule> rules = xfcallService.getRuleExp(siteCode);
			List<Map<String, String>> list = new ArrayList<Map<String, String>>();
			for (Rule ruleItem : rules) {
				Map<String, String> map = new HashMap<String, String>();
				map.put("checknum", String.valueOf(ruleItem.getCheckSum()));
				map.put("express", ruleItem.getExpression());
				map.put("formular", ruleItem.getRegex());
				map.put("ruleType", String.valueOf(ruleItem.getRuleType()));
				map.put("truncFlag", String.valueOf(ruleItem.getTruncFlag()));
				list.add(map);
			}
			String jsonString = JSON.toJSONString(list);
			jsonMap.put("rules", jsonString);
			jsonMap.put("ruleVersion", 0); // 返回的版本号为0，表示永远都需要获取规则
			if (log.isDebugEnabled()) {
				StringBuffer logInfo = new StringBuffer();
				String T = "\t";
				String N = "\n";
				logInfo.append("单号规则： 用户【").append(userCode).append("】网点【").append(siteCode).append("】\n");
				for (Rule role : rules) {
					logInfo.append(role.getRuleType()).append(T).append(role.getPrefix()).append(T).append(role.getMaxLen()).append(T)
							.append(role.getTruncFlag()).append(N);
				}
				log.debug(logInfo.toString());
			}
		}

		if (StringUtils.isNotBlank(user.getRoleName())) {
			Role role = roleService.findByName(tenantId, user.getRoleName());
			if (role != null) {
				jsonMap.put("privileges", StringUtils.join(role.getPrivilegeIds(), ","));
			}
		}
		String token = CommonContains.ESA + tenantId + ":M:" + CommonContains.SESSION + request.getSession().getId();
		if (log.isInfoEnabled()) {
			log.info("token:" + token);
		}
		redisTemplate.setValue(token, request.getSession().getId(), session_expire_time);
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
		Boolean multitenant = new Boolean(MultiTenant);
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
