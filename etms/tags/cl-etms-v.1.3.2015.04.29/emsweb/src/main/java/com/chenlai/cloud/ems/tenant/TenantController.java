/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.tenant;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.chenlai.cloud.ems.annotation.DisableAuth;
import com.chenlai.cloud.ems.basicdata.SessionUser;
import com.chenlai.cloud.ems.email.Email;
import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.MD5Utils;
import com.chenlai.cloud.ems.util.PropertiesUtils;
import com.chenlai.cloud.ems.util.RegexExpression;
import com.chenlai.cloud.ems.util.RegexUtils;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.enums.TenantEnum;
import com.chenlai.cloud.ems.util.enums.TenantEnum.LogoType;
import com.chenlai.cloud.ems.util.message.MessageConstant;
import com.chenlai.cloud.ems.util.message.MessageUtils;

/**
 * 租户管理-Controller
 * 
 * @auther swing.luo
 */
@RestController
@RequestMapping("/tenant/")
public class TenantController {

	/**
	 * log
	 */
	private Logger log = LoggerFactory.getLogger(this.getClass());

	/**
	 * 文件上传根目录
	 */
	private final static String LOGO_DIR = PropertiesUtils.getStringValue("logo.dir");

	/**
	 * 文件上传根目录
	 */
	private final static String LOGO_URL = PropertiesUtils.getStringValue("logo.url");

	@Autowired
	private ITenantService tenantService;

	// 将Email按照Service方式,注入到Controller中
	@Autowired(required = true)
	private Email simpleMail;

	/**
	 * 
	 * 修改租户状态
	 *
	 * @param ids 租户id，支持批量
	 * @param status 租户状态
	 * @return
	 */
	@RequestMapping(value = "/updateStatus", method = RequestMethod.POST)
	public Map<String, Object> updateStatus(Integer[] ids, Integer status) {
		if (log.isInfoEnabled()) {
			log.info("修改状态参数:" + "[ids:" + StringUtils.join(ids, ",") + "][status:" + status + "]");
		}
		// 租户id不能为空
		if (ids == null || ids.length < 1) {
			throw new ChenLaiException(MessageConstant.CODE_10000, MessageConstant.TENANT_ID);
		}
		// 状态不能为空
		if (status == null) {
			throw new ChenLaiException(MessageConstant.CODE_10000, MessageConstant.TENANT_STATUS);
		}
		tenantService.updateStatus(ids, status);
		// 记录日志
		if (log.isInfoEnabled()) {
			log.info("修改状态:" + "[ids:" + StringUtils.join(ids, ",") + "][status:" + status + "]");
		}
		return ResultMapUtils.getSuccessMap();
	}

	/**
	 * 
	 * 获取租户信息
	 *
	 * @param tenantId 租户id
	 * @return
	 */
	@RequestMapping(value = "/getTenantInfo", method = RequestMethod.POST)
	public Map<String, Object> getTenantInfo(Integer tenantId) {
		// 租户id不能为空
		FormVaild.validNull(tenantId, MessageConstant.CODE_10000, MessageConstant.TENANT_ID);
		Tenant data = tenantService.getById(tenantId);
		if (data == null) {
			if (log.isInfoEnabled()) {
				log.info("租户信息不存在。[tenantId:" + tenantId + "]");
			}
			// 租户信息不存在
			throw new ChenLaiException(MessageConstant.CODE_10004, MessageConstant.TENANT);
		}
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		jsonMap.put("data", data);
		return jsonMap;
	}

	/**
	 * 
	 * 获取租户列表
	 *
	 * @param tenantId 租户id
	 * @return
	 */
	@RequestMapping(value = "/dataList", method = RequestMethod.POST)
	public StaticExchangeEntity<Tenant> dataList(@RequestBody StaticExchangeEntity<Tenant> condition) {
		// 查询model
		TenantModel model = new TenantModel();
		model.getPager().setPageFlag(false);
		// 获取分页查询条件
		Map<String, Object> criteria = condition.getSimpleCriteria();
		if (criteria != null) {
			// 租户名称
			String tenantName = (String) criteria.get("tenantName");
			model.setTenantName(tenantName);
			// 状态
			String status = (String) criteria.get("status");
			if (StringUtils.isNotBlank(status)) {
				model.setStatus(Integer.valueOf(status));
			}
		}
		// 设置分页信息
		if (condition.getPageNo() > 0) {
			model.getPager().setCurPage(condition.getPageNo());
		}
		if (condition.getPageSize() > 0) {
			model.getPager().setPageSize(condition.getPageSize());
		}
		// 获取数据列表
		List<Tenant> rows = tenantService.getByPage(model);
		// 返回数据
		condition.setMain(rows);
		condition.setPageCount(model.getPager().getPageCount());
		return condition;
	}

	/**
	 * 
	 * 批量保存租户信息
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping("/saveDatas")
	public StaticExchangeEntity<Tenant> saveDatas(@RequestBody StaticExchangeEntity<Tenant> entities) {
		StaticExchangeEntity<Tenant> resp = new StaticExchangeEntity<Tenant>();
		try {
			Administrator admin = tenantService.findAdminUser();
			List<Tenant> tenants = entities.getMain();
			if (tenants != null && !tenants.isEmpty()) {
				for (Tenant tenant : tenants) {
					if (isAdmin(admin, tenant.getUserName())) {
						throw new ChenLaiException("1000018", tenant.getTenantName());
					}
				}
				this.tenantService.saves(tenants);
			}
			resp.setMain(tenants);
		} catch (ChenLaiException e) {
			resp.setErrorCode(e.getCode());
			resp.setErrorMessage(e.getMessage());
		} catch (Exception e) {
			log.error("租户信息保存失败。", e);
			resp.setErrorCode(MessageConstant.CODE_20002);
			resp.setErrorMessage(MessageUtils.getMessage(MessageConstant.CODE_20002));
		}
		return resp;
	}

	/**
	 * 
	 * 是否超级管理员
	 *
	 * @param admin
	 * @param userName
	 * @return
	 */
	private static boolean isAdmin(Administrator admin, String userName) {
		if (admin == null) {
			return false;
		}
		if (StringUtils.isBlank(userName)) {
			return false;
		}
		if (MD5Utils.encodeStr(userName).equalsIgnoreCase(admin.getUserName())) {
			return true;
		}
		return false;
	}

	/**
	 * 
	 * 获取所有的租户信息,无需登录鉴权
	 *
	 * @return
	 */
	@DisableAuth
	@RequestMapping(value = "/getAllTenant", method = RequestMethod.POST)
	public StaticExchangeEntity<Tenant> getAllTenant(@RequestBody StaticExchangeEntity<Tenant> condition) {
		List<Tenant> rows = tenantService.getAll();
		// 返回数据
		condition.setMain(rows);
		return condition;
	}

	/**
	 * 
	 * 获取所有的租户信息,无需登录鉴权
	 *
	 * @return
	 */
	@DisableAuth
	@RequestMapping(value = "/getAll", method = RequestMethod.POST)
	public Map<String, Object> getAll() {
		List<Tenant> rows = tenantService.getAll();
		// 返回数据
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap();
		resultMap.put("rows", rows);
		return resultMap;
	}

	/**
	 * 
	 * 修改租户账户信息，账号&密码
	 *
	 * @param tenantId 租户id
	 * @param oldPwd 旧密码
	 * @param userName 新账号
	 * @param password 新密码
	 * @return
	 */
	@RequestMapping("/modifyUser")
	public Map<String, Object> modifyUser(Integer tenantId, String oldPwd, String password, String repassword) {
		FormVaild.validNull(tenantId, MessageConstant.CODE_10000, MessageConstant.TENANT_ID);
		FormVaild.validNull(password, MessageConstant.CODE_10000, MessageConstant.LOGIN_PASSWORD);
		FormVaild.validNull(oldPwd, MessageConstant.CODE_10000, MessageConstant.LOGIN_OLD_PASSWORD);
		FormVaild.validEqual(password, repassword, MessageConstant.CODE_10006, MessageConstant.LOGIN_PASSWORD);
		if (oldPwd.trim().equals(password.trim())) {
			// 新密码不能与原密码一致
			throw new ChenLaiException(MessageConstant.CODE_1000015);
		}
		// 获取租户信息
		Tenant tenant = tenantService.getById(tenantId);
		// oldPwd = MD5Utils.decodeStr(MD5Utils.decodeStr(StringUtils.trim(oldPwd)));
		oldPwd = MD5Utils.encodeStr(oldPwd);
		password = MD5Utils.encodeStr(password);
		// 租户信息
		if (tenant == null) {
			log.error("[" + tenantId + "]租户信息不存在。");
			// 租户信息不存在
			throw new ChenLaiException(MessageConstant.CODE_1000010);
		}

		// 旧密码验证
		if (!StringUtils.equals(oldPwd, tenant.getPassword())) {
			// 旧密码输入错误
			throw new ChenLaiException(MessageConstant.CODE_10005, MessageConstant.LOGIN_OLD_PASSWORD);
		}
		tenantService.updateUser(tenantId, null, password);
		return ResultMapUtils.getSuccessMap();
	}

	/**
	 * 
	 * 获取Session中用户信息
	 *
	 * @return
	 */
	@RequestMapping(value = "/getSessionUser", method = RequestMethod.POST)
	public Map<String, Object> getSessionUser(HttpServletRequest request) {
		SessionUser user = CacheUtils.getUser(request);
		if (user == null) {
			throw new ChenLaiException(MessageConstant.CODE_9996);
		}
		// 返回数据
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap();
		resultMap.put("user", user);
		return resultMap;
	}

	/**
	 * 
	 * 租户Logo上传
	 *
	 * @param tenantId 租户id
	 * @param homeLogo 首页Logo
	 * @param bannerLogo 横幅Logo
	 * @return
	 */
	@RequestMapping(value = "/uplogo", method = RequestMethod.POST)
	public Map<String, Object> uplogo(Integer tenantId, MultipartFile homeLogo, MultipartFile bannerLogo) {
		FormVaild.validNull(tenantId, MessageConstant.CODE_10008, MessageConstant.TENANT);
		// 图片验证
		verifyPic(homeLogo, bannerLogo);
		// 上传首页图片
		String homeUrl = uplaodFile(homeLogo, tenantId, TenantEnum.LogoType.HOME);
		// 上传Banna图片
		String bannerUrl = uplaodFile(bannerLogo, tenantId, TenantEnum.LogoType.BANNER);
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap();
		resultMap.put("homeUrl", homeUrl);
		resultMap.put("bannerUrl", bannerUrl);
		return resultMap;
	}

	/**
	 * 
	 * 检查是否合法
	 *
	 * @param upfile
	 * @return
	 */
	public void verifyPic(MultipartFile homeFile, MultipartFile bannerFile) {
		if (homeFile == null && bannerFile == null) {
			log.error("租户上传图片：至少选择一张图片上传");
			// 至少选择一张图片上传
			throw new ChenLaiException(MessageConstant.CODE_11004);
		}
		// 判断图片大小 ，不能大于于指定kb
		// if(upfile.getSize() > (UPLOAD_PIC_MAXSIZE * KB)){
		// log.error(upfile.getOriginalFilename() +MessageUtils.getMessage(MessageConstant.CODE_11002,UPLOAD_PIC_MAXSIZE+"KB"));
		// //文件大小上传最大值，单位：kb
		// throw new ChenLaiException(MessageConstant.CODE_11002,UPLOAD_PIC_MAXSIZE+"KB");
		// }
		// 匹配文件格式
		if (homeFile != null && !RegexUtils.regex(RegexExpression.PIC_PNG, homeFile.getOriginalFilename())) {
			log.error(homeFile.getOriginalFilename() + MessageUtils.getMessage(MessageConstant.CODE_11001));
			// 文件名称不符合规范
			throw new ChenLaiException(MessageConstant.CODE_11005, "(PNG)");
		}

		// 匹配文件格式
		if (bannerFile != null && !RegexUtils.regex(RegexExpression.PIC_PNG, bannerFile.getOriginalFilename())) {
			log.error(homeFile.getOriginalFilename() + MessageUtils.getMessage(MessageConstant.CODE_11001));
			// 文件名称不符合规范
			throw new ChenLaiException(MessageConstant.CODE_11005, "(PNG)");
		}
	}

	/**
	 * 
	 * 文件上传
	 *
	 * @param file 图片文件流
	 * @param upPath 上传文件路径
	 */
	private String uplaodFile(MultipartFile file, Integer tenantId, TenantEnum.LogoType type) {
		// 为空则直接返回
		if (file == null) {
			return null;
		}
		OutputStream out = null;
		try {
			// 判断文件目录是否存在，不存在则创建。
			File upFile = new File(builderLogoPath(tenantId, type));
			if (!upFile.getParentFile().exists()) {
				synchronized (this) {
					if (!upFile.getParentFile().exists()) {
						upFile.getParentFile().mkdirs();
					}
				}
			}
			out = new FileOutputStream(upFile);
			IOUtils.write(file.getBytes(), out);
			// 上传成功，记录日志
			if (log.isInfoEnabled()) {
				log.info("[" + file.getOriginalFilename() + "]租户Logo上传成功.");
			}
		} catch (IOException e) {
			log.error("[" + file.getOriginalFilename() + "]租户Logo上传失败", e);
			// 文件上传失败
			throw new ChenLaiException(MessageConstant.CODE_11000);
		} finally {
			try {
				if (out != null) {
					out.flush();
					out.close();
				}
			} catch (IOException e) {
				log.error("租户上传Logo关闭文件流失败", e);
			}
		}
		return builderLogoURL(tenantId, type);
	}

	/**
	 * 
	 * 获取租户Logo
	 *
	 * @param tenantId 租户Id
	 * @return
	 */
	@RequestMapping(value = "/getLogo", method = RequestMethod.POST)
	public Map<String, Object> getLogo(Integer tenantId) {
		FormVaild.validNull(tenantId, MessageConstant.CODE_10008, MessageConstant.TENANT);
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap();
		// 租户图片路径
		String homePath = builderLogoPath(tenantId, LogoType.HOME);
		String bannerPath = builderLogoPath(tenantId, LogoType.BANNER);
		// 首页图片是否存在
		if (new File(homePath).exists()) {
			resultMap.put("homeUrl", builderLogoURL(tenantId, LogoType.HOME) + "?randomId=" + System.currentTimeMillis());
		}
		// 横幅图片是否存在
		if (new File(bannerPath).exists()) {
			resultMap.put("bannerUrl", builderLogoURL(tenantId, LogoType.BANNER) + "?randomId=" + System.currentTimeMillis());
		}
		return resultMap;
	}

	/**
	 * 
	 * 获取租户图片上传路径
	 *
	 * @param tenantId
	 * @return
	 */
	private static String builderLogoPath(Integer tenantId, LogoType type) {
		StringBuffer path = new StringBuffer();
		path.append(StringUtils.removeEnd(LOGO_DIR, "/")).append("/").append(tenantId).append(type.getValue()).append(".png");
		return path.toString();
	}

	/**
	 * 
	 * 获取租户图片上传URL
	 *
	 * @param tenantId
	 * @return
	 */
	private static String builderLogoURL(Integer tenantId, LogoType type) {
		StringBuffer path = new StringBuffer();
		path.append(StringUtils.removeEnd(LOGO_URL, "/")).append("/").append(tenantId).append(type.getValue()).append(".png");
		return path.toString();
	}

	/**
	 * 
	 * 忘记密码,找回密码 条件一:租户名称 条件二:注册时的邮箱
	 * 
	 * @author demo
	 * @param tenantName 租户名称
	 * @param email 注册时的邮箱
	 * @param request
	 * @return
	 */
	@DisableAuth
	@RequestMapping(value = "/forgetPass")
	@ResponseBody
	public Map<String, String> forgetPass(HttpServletRequest request, String tenantName, String email, HttpServletResponse response) {
		Map<String, String> map = new HashMap<String, String>();
		String msg = "";

		// 根据用户名称查询租户信息
		Tenant tenant = tenantService.getByName(tenantName);

		if (tenant == null) {
			map.put("msg", "请输入正确的公司名称");
			return map;
		}

		// 获取租户注册时的邮箱
		String register_email = tenant.getEmail();

		if (!register_email.equals(email)) {
			msg = "请输入正确的注册邮箱地址";
			map.put("msg", msg);
			return map;
		}

		/**
		 * 当租户名称和邮箱都正确的情况下,先生成一个随机数,发送给邮箱中
		 */
		// 生成4位随机数
		String randomFour = MD5Utils.randomFour(4);
		// 将4位随机数MD5存到库中
		String MD5_randomFour = MD5Utils.encodeStr(randomFour);

		// 取出MD5密码
		// String md5_password = tenant.getPassword();
		// 对MD5解码
		// String jm_password = MD5Utils.decodeStr(md5_password);
		// 将解码后的密码,通过邮件发送到邮箱
		// 在controller中,通过@Autowared,可以自动将Email,注入到controller中
		try {
			simpleMail.sendMail("快递物流管理系统密码找回", "尊敬的" + tenant.getTenantName() + "用户您好，快递物流管理系统，为您生成的随机登陆密码是:" + randomFour + ".请您登陆后及时更改密码.", email);
			msg = "密码已发至您的注册邮箱";

			// 将4位随机密码的MD5存入数据库中
			tenantService.updateUser(tenant.getTenantId(), null, MD5_randomFour);

		} catch (Exception e) {
			log.error("异常信息：", e);
			throw new ChenLaiException(MessageConstant.CODE_1000019);
		}

		map.put("msg", msg);
		return map;
	}

}
