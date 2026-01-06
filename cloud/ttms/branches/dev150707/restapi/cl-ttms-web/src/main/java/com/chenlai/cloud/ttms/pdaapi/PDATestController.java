package com.chenlai.cloud.ttms.pdaapi;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.authentication.annotation.DisableAuth;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.tenant.entity.Tenant;
import com.chenlai.cloud.paas.tenant.service.ITenantService;
import com.chenlai.cloud.ttms.device.Device;
import com.chenlai.cloud.ttms.device.IDeviceService;
import com.chenlai.cloud.ttms.util.FormVaild;
import com.chenlai.cloud.ttms.util.MessageConstant;
import com.chenlai.cloud.ttms.util.ResultMapUtils;

@RestController
public class PDATestController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private ITenantService tenantService;

	@Autowired
	private IDeviceService deviceService;

	@Value("#{properties['multi.tenant']}")
	private String multiTenant;

	@Value("#{properties['push.api.key']}")
	private String baiduSecretKey;

	@Value("#{properties['image.server.url']}")
	private String imageserverurl;

	@DisableAuth
	@RequestMapping("/test")
	public Map<String, Object> test(String snNumber) {
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		Boolean multitenant = new Boolean(multiTenant);
		// 设备号不能为空
		FormVaild.validNull(snNumber, MessageConstant.CODE_10000, "snNumber");
		Integer tenantId = null;
		String tenantCode = null;
		if (multitenant) {
			Device device = deviceService.findByDeviceNo(snNumber);
			if (device != null) {
				tenantId = device.getTenantId();
				Tenant tenant = tenantService.findById(tenantId);
				if (tenant != null) {
					tenantCode = tenant.getTenantShortCode();
				}
				// 清空对象，释放内存
				device = null;
			}
		} else {
			// 单租户查询，查询全部，返回第一条
			List<Tenant> tenants = tenantService.findByTenant(new Tenant());
			if (tenants != null && tenants.size() > 0) {
				tenantId = tenants.get(0).getTenantId();
				Tenant tenant = tenantService.findById(tenantId);
				if (tenant != null) {
					tenantCode = tenant.getTenantShortCode();
				}
			} else {
				tenantId = null;
			}
		}
		if (tenantId == null) {
			// 登录失败,用户名不存在
			if (log.isInfoEnabled()) {
				log.info("租户不存在 snNumber：" + snNumber);
			}
			throw new CLException(MessageConstant.CODE_1000010);
		}

		Tenant tenant = tenantService.findById(tenantId);
		jsonMap.put("tenantId", tenantId);
		jsonMap.put("tenantCode", tenantCode);
		jsonMap.put("status", "1");
		jsonMap.put("secretKey", baiduSecretKey);
		jsonMap.put("imageserverurl", imageserverurl);
		jsonMap.put("loginLogo", tenant.getLoginLogo());
		jsonMap.put("statusBarLogo", tenant.getStatusBarLogo());
		return jsonMap;
	}
}
