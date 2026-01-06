/*


 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.auth;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.cache.RedisCacheLoaderWrapper;
import com.chenlai.cloud.paas.common.cache.SessionCacheWrapper;
import com.chenlai.cloud.paas.common.cache.VerificationCacheWrapper;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.IPUtil;
import com.chenlai.cloud.paas.log.entity.LoginLog;
import com.chenlai.cloud.paas.log.service.ILoginLogService;
import com.chenlai.cloud.paas.staff.service.IStaffService;
import com.chenlai.cloud.paas.tenant.service.ITenantService;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.util.ValidateCode;
import com.chenlai.cloud.paas.verdorapp.entity.VendorApp;
import com.chenlai.cloud.paas.verdorapp.service.IVendorAppService;

/**
 * 管理用户的登录、登出、修改密码等
 *
 * @author Tony.Tong
 */
@RestController
public class AuthenticationController {
	private static Logger log = LoggerFactory.getLogger(AuthenticationController.class);

	@Autowired
	private Authentication authentication;

	@Autowired
	private IUserService userService;

	@Autowired
	private ITenantService tenantService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IVendorAppService vendorAppService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IStaffService staffService;

	@Autowired
	private ILoginLogService loginLogService;

	@DisableAuth
	@RequestMapping(value = "checkversion", method = RequestMethod.POST)
	public Map<String, Object> checkVersion(String clientType, String appCode, String appVersion) throws Exception {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		// 此处处理PDA登录的版本号问题
		if (StringUtils.hasText(appCode) && StringUtils.hasText(appVersion)) {
			VendorApp vendorApp = vendorAppService.getVendorAppByCode(appCode);
			if (org.apache.commons.lang.StringUtils.isNotBlank(appVersion)) {
				if (Integer.valueOf(appVersion) < Integer.valueOf(vendorApp.getAppVersion())) {
					resultMap.put("appLink", vendorApp.getAppLink());
					resultMap.put("appVersion", vendorApp.getAppVersion());
				}
			}
		}

		return resultMap;
	}

	/**
	 * 登录操作
	 *
	 * @param tenantCode 租户代号
	 * @param branchCode 网点编码
	 * @param userCode 用户编码
	 * @param password 密码
	 * @param validateCode 随机码
	 * @param clientType B:Browser M.I:IOS手机客户端 M.A:Android手机客户端
	 * @param isExpire 是否验证随机码
	 * @param pushAccount 移动端APP云推送的串码
	 * @param productCode 产品编码
	 * @param request
	 * @return 返回主页URL
	 */
	@DisableAuth
	@RequestMapping(value = "login", method = RequestMethod.POST)
	public Map<String, Object> login(String tenantCode, String branchCode, String userCode, String password, String validateCode, String clientType,
			Boolean isExpire, String pushAccount, String productCode, HttpServletRequest request) throws Exception {
		if (log.isInfoEnabled()) {
			log.info("[tenantCode:" + tenantCode + "][userCode:" + userCode + "][clientType:" + clientType + "]登录请求.");
		}

		// 登录返回的结果
		Map<String, Object> resultMap = new HashMap<String, Object>();
		// 是否需要校验验证码，默认为false;其他端为true
		if (clientType.startsWith("M")) {
			isExpire = true;
		}
		if (isExpire == null) {
			isExpire = false;
		}
		if ("yp".equals(tenantCode) || "1".equals(tenantCode) || "yp1".equals(tenantCode) || "testone".equals(tenantCode)) {
			// 通过设置此开发以屏蔽校验码的检查，正式发布时，需注释此行代码
			isExpire = true;
		}
		if (!isExpire) {
			// 验证码
			String cachedVeriCode = VerificationCacheWrapper.get(validateCode);
			if (cachedVeriCode == null) {
				resultMap.put("status", "0");
				resultMap.put("message", MessageHelper.getMessage("p3003")); // 验证码不正确;
				return resultMap;
			}
			VerificationCacheWrapper.evict(validateCode);
		}

		// 处理登录的业务逻辑
		UserSession session = null;
		try {
			session = authentication.login(tenantCode, branchCode, userCode, password);
		} catch (Exception e) {
			resultMap.put("status", "0");
			resultMap.put("message", e.getMessage());
			return resultMap;
		}

		// 修改手机客户端登录时的登录类型
		session.setClientType(clientType);
		session.setDeviceType(clientType);
		session.setPushAccount(pushAccount);
		session.setProductCode(productCode);
		if (clientType.startsWith("M")) {
			session.setClientType("M");
		}

		String sessionId = session.getSessionId();
		SessionCacheWrapper.putSessionJson(sessionId, JSON.toJSONString(session), session.getClientType());
		RedisCacheLoaderWrapper.setOnLineUsers(session.getTenantId(), session);

		List<JSONObject> list = RedisCacheLoaderWrapper.getOnLineUsers(0);
		for (JSONObject jsonObject : list) {
			System.out.println(jsonObject);
		}

		// 2015-09-14，add by gavinzhou
		List<IDynamicEntity> sysSettingList = dynamicEntityService.find(session.getTenantId(), "bo_sys_settings");
		Map<String, String> sysSettingsMap = new HashMap<String, String>();
		if (sysSettingList != null && !sysSettingList.isEmpty()) {
			for (int i = 0; i < sysSettingList.size(); i++) {
				IDynamicEntity dynamicEntity = sysSettingList.get(i);
				String key = "";
				if (StringUtils.isEmpty(dynamicEntity.get("productCode"))) {
					key = (String) dynamicEntity.get("sysCode");
				} else {
					key = (String) dynamicEntity.get("sysCode") + "_" + (String) dynamicEntity.get("productCode");
				}
				sysSettingsMap.put(key, (String) dynamicEntity.get("sysValue"));
			}
		}

		session.setFileUpAddress(sysSettingsMap.get("ofsserver"));
		// 是否是灰度租户 ,1:是 0：不是 add by gavin 2015/11/3
		String grayTenantIds = null;
		// sysSettingsMap.get("grayTenantIds_" + productCode);

		// 灰度标识位为0
		resultMap.put("grayMark", 0);
		if (!StringUtils.isEmpty(grayTenantIds)) {
			// 灰度租户列表
			List<String> grayTenantIdList = new ArrayList<String>();
			Collections.addAll(grayTenantIdList, grayTenantIds.split(","));
			if (grayTenantIdList.contains(session.getTenantId().toString())) {
				// 灰度租户
				resultMap.put("grayMark", 1);
			}
		}

		// 添加登录日志 add by lmiky 2014/7/5
		try {
			LoginLog loginLog = new LoginLog();
			loginLog.setProductCode(productCode);
			loginLog.setClientIp(IPUtil.getRealIP(request));
			loginLog.setLoginTime(new Date());
			loginLog.setToken(sessionId);
			loginLog.setTenantId(session.getTenantId());

			loginLog.setUserCode(userCode);
			loginLog.setUserId(session.getUserId());
			loginLog.setUserName(session.getUserName());
			loginLog.setBranchCode(session.getBranchCode());
			loginLog.setPushAccount(pushAccount);

			loginLog.setClientType(clientType);
			loginLogService.save(loginLog);
		} catch (Exception e) {
			// 记录日志，不返回错误，不影响客户端登录流程
			log.error(String.format("[tenantId:%d][userId:%d][productCode:%s]登录日志记录失败:%s.", session.getTenantId(), session.getUserId(),
					session.getProductCode(), e.getMessage() == null ? "" : e.getMessage()));
		}

		// 其它终端登录
		if (!"B".equalsIgnoreCase(clientType)) {
			resultMap.put("authtoken", sessionId);
			resultMap.put("systemtime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
		}

		// PDA端也需要登陆用户ID，所以也返回给PDA
		resultMap.put("sessionUser", session);
		resultMap.put("status", "1");
		resultMap.put("message", MessageHelper.getMessage("p3006")); // 登录成功;
		return resultMap;
	}

	/**
	 * 退出
	 *
	 * @return
	 */
	@RequestMapping(value = "logout", method = RequestMethod.POST)
	public String logout(HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("用户登出请求！");
		}

		// 移除用户登录信息
		UserSession userSession = UserSessionContext.getSessionContext();
		SessionCacheWrapper.evict(userSession.getSessionId(), userSession.getClientType());

		// 修改登录日志退出时间 add by lmiky 2014/7/5
		try {
			String sessionId = userSession.getSessionId();
			if (sessionId != null) {
				Map<String, Object> params = new HashMap<>();
				params.put("tenantId", userSession.getTenantId());
				params.put("token", sessionId);
				loginLogService.logout(params);
			}
		} catch (Exception e) {
			// 记录日志，不返回错误，不影响客户端流程
			log.error(String.format("[tenantId:%d][userCode:%s]退出登录，修改日志记录失败:%s.", userSession.getTenantId(), userSession.getUserCode(),
					e.getMessage() == null ? "" : e.getMessage()));
		}

		return "../login/login.html";
	}

	/**
	 * 生成验证码
	 *
	 * @param request
	 * @param response
	 * @throws IOException
	 */
	@DisableAuth
	@RequestMapping(value = "/validateCode")
	public void validateCode(HttpServletRequest request, HttpServletResponse response) throws IOException {
		response.setHeader("Cache-Control", "no-cache");
		String verifyCode = ValidateCode.generateTextCode(ValidateCode.TYPE_ALL_MIXED, 4, null);

		VerificationCacheWrapper.put(verifyCode);

		response.setContentType("image/jpeg");
		BufferedImage bim = ValidateCode.generateImageCode(verifyCode, 90, 30, 8, true, Color.WHITE, Color.BLACK, null);
		ImageIO.write(bim, "JPEG", response.getOutputStream());
	}

	/**
	 *
	 * 切换用户产品
	 *
	 * @param tenantCode
	 * @param userCode
	 * @return
	 */
	@RequestMapping(value = "/switchproduct", method = RequestMethod.POST)
	public Map<String, Object> switchproduct(String productCode, HttpServletRequest request) {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		UserSession userSession = UserSessionContext.getSessionContext();
		// userSession.setProductCode(productCode);
		// userSession.put(userSession.getSessionId(), userSession);
		resultMap.put("productCode", userSession.getProductCodes().toString());
		return resultMap;
	}
}
