/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.material;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.DateUtil;

/**
 * 物料发放Controller
 *
 * @author elvis.cai
 */
@RestController
@RequestMapping("/materialreleasequery")
public class MaterialReleaseQueryController {

	@Autowired
	private MaterialReleaseQueryServiceImpl materialReleaseQueryService;

	@Autowired
	private IMaterialReleaseService materialReleaseService;

	/**
	 * 
	 * 物料发放查询
	 *
	 * @param entity
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<MaterialRelease> queryRelease(@RequestBody StaticExchangeEntity<MaterialRelease> entity) {
		// 得到登录用户的信息
		UserSession userSession = UserSessionContext.getSessionContext();

		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();

		MaterialRelease materialRelease = new MaterialRelease();
		// 验证数据
		Map<String, Object> map = entity.getSimpleCriteria();
		if (map != null) {
			if (StringUtils.isNotEmpty((String) map.get("releaseNo"))) {
				// 运单编号
				String releaseNos = (String) map.get("releaseNo");

				String arrays[] = releaseNos.split("\n");
				List<String> conditionReleaseNo = new ArrayList<String>();
				for (String releaseno : arrays) {
					// 判断List集合中是否存再重复
					if (conditionReleaseNo.contains(releaseno)) {
						continue;
					}
					if (StringUtils.isNotEmpty(releaseno)) {
						conditionReleaseNo.add(releaseno.trim());
					}
				}
				materialRelease.setReleaseNos(conditionReleaseNo);
				materialRelease.setOperateBranch(branchCode);
			} else {
				if (map.get("operateTime") != null) {
					@SuppressWarnings("unchecked")
					List<String> createTimes = (List<String>) map.get("operateTime");
					String startTime = createTimes.get(0);
					materialRelease.setStartOperateTime(DateUtil.parseISODate(startTime));
					if (createTimes.size() > 1) {
						String endTime = createTimes.get(1);
						materialRelease.setEndOperateTime(DateUtil.parseISODate(endTime));
					}
				}
				materialRelease.setUseofBranch((String) map.get("useofBranch"));
				materialRelease.setMaterialId((Integer) map.get("materialId"));
				materialRelease.setReceiveState((Integer) map.get("receiveState"));
				if (map.get("operateBranch") == null) {
					materialRelease.setOperateBranch(branchCode);
					materialRelease.setBranchCode(branchCode);
				} else {
					materialRelease.setOperateBranch((String) map.get("operateBranch"));
					materialRelease.setBranchCode(branchCode);
				}
			}
			materialRelease.setTenantId(tenantId);
		}
		// 查询库存
		List<MaterialRelease> rows = materialReleaseQueryService.findMaRelease(materialRelease);
		StaticExchangeEntity<MaterialRelease> datas = new StaticExchangeEntity<MaterialRelease>();
		datas.setMain(rows);
		return datas;
	}

	/**
	 * 
	 * 物料发放删除
	 *
	 * @param releaseNo
	 * @param operateBranch
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public Map<String, Object> deleteRelease(String releaseNo, String operateBranch, String materialId, String quantity) throws Exception {
		Map<String, Object> result = new HashMap<String, Object>();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Integer quantityInt = Integer.parseInt(quantity);
		int stockQuantity = 0;// 库存里的数量

		// 查询库存
		List<DynamicEntity> list = new ArrayList<DynamicEntity>();
		IDynamicEntity main = new DynamicEntity();
		main.setValue("materialId", materialId);
		list.add((DynamicEntity) main);
		List<Map<String, Object>> stock = materialReleaseService.findMaStockById(tenantId, operateBranch, list);
		Map<String, Object> stockMap = stock.get(0);
		stockQuantity = Integer.parseInt(stockMap.get("quantity").toString()) + quantityInt;
		// 版本号
		int version = Integer.parseInt(stockMap.get("version").toString()) + 1;
		main.setValue("version", version);
		main.setValue("tenantId", tenantId);
		main.setValue("upQuantity", stockQuantity);
		main.setValue("updateTime", new Date());
		main.setValue("operateBranch", operateBranch);
		main.setValue("materialId", materialId);
		list.clear();
		list.add((DynamicEntity) main);
		materialReleaseQueryService.delete(tenantId, releaseNo, operateBranch, list);
		result.put("result", "success");
		return result;

	}
}
