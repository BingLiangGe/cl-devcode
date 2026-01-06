/*


 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.auth;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.util.WebUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.staff.service.IStaffService;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.ITenantService;
import com.chenlai.cloud.paas.user.IUserService;
import com.chenlai.cloud.paas.user.User;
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

	/**
	 * 登录.
	 *
	 * @param tenantCode 租户代号
	 * @param userCode 用户编码
	 * @param password 密码
	 * @param isExpire 是否验证随机码
	 * @param clientType 1:Browser 2:其它终端
	 * @param request
	 * @return 返回主页URL
	 */
	@DisableAuth
	@RequestMapping(value = "login", method = RequestMethod.POST)
	public Map<String, Object> login(String tenantCode, String userCode, String password, String productCode, Boolean isExpire, String clientType,
			String appCode, String appVersion, String branchCode, HttpServletRequest request, HttpServletResponse response) throws Exception {
		if (log.isInfoEnabled()) {
			log.info("[tenantCode:" + tenantCode + "][userCode:" + userCode + "][productCode:" + productCode + "][isExpire:" + isExpire
					+ "][clientType:" + clientType + "][appCode:" + appCode + "][appVersion:" + appVersion + "]登录请求.");
		}

		Map<String, Object> resultMap = new HashMap<String, Object>();
		if ("yp".equals(tenantCode) || "1".equals(tenantCode)) {
			// 通过设置此开发以屏蔽校验码的检查，正式发布时，需注释此行代码
			isExpire = true;
		}

		if (!isExpire) {
			// 验证码

			String submitCode = WebUtils.getCleanParam(request, "validateCode");
			String code = RedisCacheUtils.getValidateCode(submitCode);

			if (StringUtils.isEmpty(submitCode) || !submitCode.equalsIgnoreCase(code)) {
				resultMap.put("status", "0");
				resultMap.put("message", MessageHelper.getMessage("p3003")); // 验证码不正确;
				return resultMap;
			}

			RedisCacheUtils.removeValidateCode(submitCode);
		}

		// 1.根据租户代号查询公司信息
		Tenant tenant = tenantService.findByTenantShortCode(tenantCode);
		if (tenant == null) {
			resultMap.put("status", "0");
			resultMap.put("message", MessageHelper.getMessage("p3004")); // 无此公司信息;
			return resultMap;
		}
		if (tenant.getStatus() != 0) {
			resultMap.put("status", "0");
			resultMap.put("message", MessageHelper.getMessage("p3010")); // 此公司状态不正常;
			return resultMap;
		}

		// 2.根据租户ID、用户名查询用户信息
		User user = userService.findByUserName(tenant.getTenantId(), userCode);
		if (user == null) {
			resultMap.put("status", "0");
			resultMap.put("message", MessageHelper.getMessage("p3005")); // 无此用户信息;
			return resultMap;
		}

		// 3.判断用户是否被禁用
		if (user.getIsEnabled() == 0) {
			resultMap.put("status", "0");
			resultMap.put("message", MessageHelper.getMessage("p3008")); // 用户被禁用;
			return resultMap;
		}

		// 4.将tenantID,userCode,password查询用户交给shiro验证
		Subject currentUser = SecurityUtils.getSubject();
		if (currentUser.isAuthenticated()) {
			currentUser.logout();
		}

		// add by jerry.chen 2015/06/09,验证用户是否属于该网点
		if (org.apache.commons.lang.StringUtils.isNotBlank(branchCode)) {
			if (!branchCode.equals(user.getBranchCode())) {
				resultMap.put("status", "0");
				resultMap.put("message", MessageHelper.getMessage("p3005")); // 无此用户信息;
				return resultMap;
			}
		}

		// 5.根据登录用户所属网点编号获取网点详细信息
		Branch branch = null;
		if (user.getBranchCode() != null) {
			branch = branchService.findByCode(tenant.getTenantId(), user.getBranchCode());
			if (branch == null) {
				resultMap.put("status", "0");
				resultMap.put("message", MessageHelper.getMessage("p3009")); // 此用户所在的网点已被禁用，无法登陆！;
				return resultMap;
			}
		}

		// 6.验证用户、密码的合法性
		String result = authentication.login(tenant.getTenantId(), userCode, password);
		if (result.equals("success")) {
			// 保存用户信息到session
			SessionUser sessionUser = new SessionUser();
			sessionUser.setTenantId(tenant.getTenantId());
			sessionUser.setStaffId(user.getStaffId());
			sessionUser.setBranchCode(user.getBranchCode());
			sessionUser.setBranchName(branch.getBranchName());
			sessionUser.setBranchType(branch.getBranchType());
			sessionUser.setTenantName(tenant.getTenantName());
			sessionUser.setUserName(user.getUserName());
			sessionUser.setUserCode(user.getUserCode());
			sessionUser.setLoginUser(user.getUserName());
			sessionUser.setUserId(user.getUserId());
			sessionUser.setClientType(clientType);
			sessionUser.setPassword(user.getPassword());
			sessionUser.setInnerCode(user.getInnerCode());// 内部区域编码
			sessionUser.setProductCode(productCode);
			sessionUser.setIsSettlementCenter(branch.getIsSettlementCenter());
			sessionUser.setUserType(user.getUserType());
			sessionUser.setCustomerId(user.getCustomerId());

			// 查询当前租户的子单号配置信息
			sessionUser.setAsChildBill(0);
			List<IDynamicEntity> list = dynamicEntityService.find(tenant.getTenantId(), "pub_childbillstart");
			if (list != null && list.size() > 0) {
				boolean asChildBill = list.get(0).getValue("asChildBill");
				if (asChildBill) {
					sessionUser.setAsChildBill(1);
				}
			}

			// 保存登录用户的所属财务中心
			if (branch != null && branch.getIsSettlementCenter() == 1) {
				sessionUser.setSettlementCenter(branch.getBranchCode());
			} else if (branch != null && branch.getIsSettlementCenter() == 0) {
				sessionUser.setSettlementCenter(branch.getSettlementCenter());
			}

			// 设置用户管理员标识
			boolean isAdmin = false;
			if (user.getIsAdmin() != null && user.getIsAdmin().equals(1)) {
				isAdmin = true;
			}
			sessionUser.setAdmin(isAdmin);

			String token = RedisCacheUtils.setUser(sessionUser);

			// // 浏览器登录
			if ("B".equalsIgnoreCase(clientType)) {
				Cookie userCookie = new Cookie(RedisCacheUtils.CHENLAISESSION, token);
				response.addCookie(userCookie);

			} else {
				// 其它终端登录
				resultMap.put("token", token);
			}

			// 此处处理PDA登录的版本号问题
			if (appCode != null && !"".equals(appCode)) {
				if (appVersion != null && !"".equals(appVersion)) {
					VendorApp vendorApp = vendorAppService.getVendorAppByCode(appCode);
					if (Integer.parseInt(vendorApp.getAppVersion())>Integer.parseInt(appVersion)) {
						resultMap.put("appLink", vendorApp.getAppLink());
					}
				}
			}

			// PDA端也需要登陆用户ID，所以也返回给PDA
			resultMap.put("sessionUser", sessionUser);
			resultMap.put("status", "1");
			resultMap.put("message", MessageHelper.getMessage("p3006")); // 登录成功;

			return resultMap;
		} else {
			resultMap.put("status", "0");
			resultMap.put("message", result);
			return resultMap;
		}
	}

	/**
	 * 退出
	 *
	 * @return
	 */
	@DisableAuth
	@RequestMapping(value = "logout", method = RequestMethod.POST)
	public String logout(HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("用户登出请求！");
		}
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		if (sessionUser != null) {
			userService.deletePushAccount(sessionUser.getUserCode(), sessionUser.getTenantId());
		}
		RedisCacheUtils.removeUser(request);

		authentication.logOut();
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

		RedisCacheUtils.setValidateCode(request, verifyCode);

		Cookie cookie = new Cookie(RedisCacheUtils.SESSION_VALIDATECODE + verifyCode, verifyCode);
		response.addCookie(cookie);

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
		SessionUser sessionUser = RedisCacheUtils.getUser(request);
		sessionUser.setProductCode(productCode);
		RedisCacheUtils.setUser(request, sessionUser);
		resultMap.put("productCode", productCode);
		return resultMap;
	}
}
