/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.login;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.annotation.DisableAuth;
import com.chenlai.cloud.ems.basicdata.MenuModel;
import com.chenlai.cloud.ems.basicdata.SessionUser;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.tenant.ITenantService;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.MD5Utils;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.enums.TenantEnum;
import com.chenlai.cloud.ems.util.message.MessageConstant;

/**
 * 租户登录，超级管理员登录
 * 
 * @auther swing.luo
 */
@RestController
public class LoginController {

	/**
	 * log
	 */
	// private Logger log = Logger.getLogger(this.getClass());
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private ITenantService tenantService;

	@Value("#{properties['session.expire.time']}")
	private String sessionTime;

	/**
	 * 
	 * 租户登录
	 *
	 * @param tenant 租户Id或名称
	 * @param userName 用户名
	 * @param password 密码
	 * @param code 验证码
	 */
	@DisableAuth
	@RequestMapping("doLogin")
	public Map<String, Object> doLogin(String tenant, String userName, String password, String verifycode, HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("[tenant:" + tenant + "][userName:" + userName + "]登录请求.");
		}
		SessionUser user = null;

		FormVaild.validNull(userName, MessageConstant.CODE_10000, MessageConstant.LOGIN_USERNAME);
		FormVaild.validNull(password, MessageConstant.CODE_10000, MessageConstant.LOGIN_PASSWORD);
		FormVaild.validNull(verifycode, MessageConstant.CODE_10000, MessageConstant.LOGIN_CODE);
		// 判断验证码
		String sessionCode = CacheUtils.getValidateCode(request);
		FormVaild.validNull(sessionCode, MessageConstant.CODE_10000, MessageConstant.LOGIN_CODE);
		FormVaild.validEqual(sessionCode, verifycode.toUpperCase(), MessageConstant.CODE_100002);
		// 清楚验证码session
		CacheUtils.removeValidateCode(request);
		boolean isAdmin = false;
		boolean manageDevice = false;
		Tenant tenantInfo = new Tenant();
		// 判断是否超级管理员
		if (tenantService.findAdmin(MD5Utils.encodeStr(userName), MD5Utils.encodeStr(password), 0) != null) {
			isAdmin = true;
			manageDevice = true;
			// 超级管理员，并且tenantId为空，则直接返回
			user = new SessionUser();
			user.setLoginUser(userName);
			if (StringUtils.isBlank(tenant)) {
				// 设置sesion的用户信息s
				user.setAdmin(true);
				user.setManageDevice(true);
			} else {
				// 获取租户信息
				tenantInfo = tenantService.getByName(StringUtils.trim(tenant));
				if (tenantInfo == null) {
					log.error("[" + tenant + "]租户信息不存在。");
					// 租户信息不存在
					throw new ChenLaiException(MessageConstant.CODE_1000010);
				}
				user.setAdmin(false);
				user.setManageDevice(false);
				user.setTenantId(tenantInfo.getTenantId());
				user.setTenantName(tenantInfo.getTenantName());
			}

			// 用户信息存redis中
			CacheUtils.setUser(request, user, Integer.parseInt(sessionTime));

			return ResultMapUtils.getSuccessMap();
		}

		// 判断tenantId是否为空
		FormVaild.validNull(tenant, MessageConstant.CODE_100001);
		tenantInfo = tenantService.getByName(StringUtils.trim(tenant));
		if (tenantInfo == null) {
			log.error("[" + tenant + "]租户信息不存在。");
			// 租户信息不存在
			throw new ChenLaiException(MessageConstant.CODE_1000010);
		}
		if (!isAdmin) {
			// 匹配用户名
			if (!StringUtils.equals(tenantInfo.getUserName(), userName)) {
				// 用户名不存正
				throw new ChenLaiException(MessageConstant.CODE_100004);
			}
			// 匹配密码
			if (!StringUtils.equals(tenantInfo.getPassword(), MD5Utils.encodeStr(password))) {
				// 密码错误
				throw new ChenLaiException(MessageConstant.CODE_100005);
			}
			// 是否被禁用
			if (TenantEnum.Status.DISABLE.equals(tenantInfo.getStatus())) {
				throw new ChenLaiException(MessageConstant.CODE_1000013);
			}
			// 设备管理
			if (TenantEnum.ManageDevice.ENABLE.equals(tenantInfo.getManageDevice())) {
				manageDevice = true;
			}
		}
		// 设置sesion的用户信息
		user = new SessionUser();
		user.setTenantId(tenantInfo.getTenantId());
		user.setTenantName(tenantInfo.getTenantName());
		user.setUserName(tenantInfo.getUserName());
		user.setLoginUser(userName);
		user.setAdmin(isAdmin);
		user.setManageDevice(manageDevice);

		// 用户信息存redis中
		CacheUtils.setUser(request, user, Integer.parseInt(sessionTime));
		return ResultMapUtils.getSuccessMap();
	}

	/**
	 * 
	 * 用户退出
	 * 
	 * @param request
	 * @return
	 */
	@DisableAuth
	@RequestMapping("logout")
	public Map<String, Object> logout(HttpServletRequest request) {
		CacheUtils.removeUser(request);
		return ResultMapUtils.getSuccessMap();
	}

	/**
	 * 
	 * 获取管理员菜单
	 * 
	 * @param request
	 * @return
	 */
	@RequestMapping("getMenus")
	private Map<String, Object> getMenus(HttpServletRequest request) {
		SessionUser user = CacheUtils.getUser(request);
		List<MenuModel> list = new ArrayList<MenuModel>();
		if (user.getTenantId() != null) {
			// 异常监控
			list.add(new MenuModel("001", "0", "异常监控", null));
			list.add(new MenuModel("0010", "001", "异常监控", "exportscan/exportscan.html"));
			// PDA管理
			list.add(new MenuModel("002", "0", "PDA管理功能", null));
			// 是否拥有设备管理权限
			if (user.isManageDevice()) {
				list.add(new MenuModel("0020", "002", "设备管理", "device/device.html"));
			}
			list.add(new MenuModel("0021", "002", "设备领用", "device/device_get.html"));
			list.add(new MenuModel("0022", "002", "维修管理", "device/device_fix.html"));
			list.add(new MenuModel("0023", "002", "设备监控", "device/devicemonitor.html"));
			// 基础资料同步
			list.add(new MenuModel("003", "0", "基础资料同步", null));
			list.add(new MenuModel("0030", "003", "员工信息管理", "user/userinfo.html"));
			list.add(new MenuModel("0031", "003", "网点更新", "site/site.html"));
			list.add(new MenuModel("0032", "003", "目的地更新", "destination/destination.html"));
			list.add(new MenuModel("0033", "003", "客户信息", "customer/customerinfo.html"));
			list.add(new MenuModel("0034", "003", "其它资料", "dict/dictdetail.html"));
			// 推送
			list.add(new MenuModel("006", "0", "推送消息", null));
			list.add(new MenuModel("0060", "006", "推送消息", "push/pushList.html"));
			// 安全设置
			list.add(new MenuModel("004", "0", "安全设置", null));
			list.add(new MenuModel("0040", "004", "密码管理", "tenant/modifyUser.html"));

			list.add(new MenuModel("007", "0", "权限管理", null));
			list.add(new MenuModel("0070", "007", "角色管理", "role/role.html"));
			list.add(new MenuModel("0071", "007", "用户授权", "user/userrole.html"));

		}
		// 是否超级管理员
		if (user.isAdmin()) {
			// 超级管理员
			if (user.getTenantId() == null) {
				list.add(new MenuModel("002", "0", "PDA管理功能", null));
				list.add(new MenuModel("0020", "002", "设备管理", "device/device.html"));
			}
			// 租户管理
			list.add(new MenuModel("005", "0", "租户管理", null));
			list.add(new MenuModel("0050", "005", "租户管理", "tenant/tenantList.html"));
			list.add(new MenuModel("0051", "005", "租户图标", "tenant/tenantLogo.html"));
			list.add(new MenuModel("0052", "005", "单号规则", "rule/ruleList.html"));

			list.add(new MenuModel("006", "0", "权限管理", null));
			list.add(new MenuModel("0060", "006", "权限管理", "pdaprivilege/privilege.html"));
			list.add(new MenuModel("0061", "006", "租户授权", "pdaprivilege/auth.html"));

		}
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap();

		resultMap.put("menus", list);
		resultMap.put("user", user);
		return resultMap;
	}
}
