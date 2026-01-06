/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.pdaapi;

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

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.ttms.express.entity.CollectBill;
import com.chenlai.cloud.ttms.express.entity.SignBill;
import com.chenlai.cloud.ttms.express.entity.TransitBill;
import com.chenlai.cloud.ttms.express.service.IExpressService;
import com.chenlai.cloud.ttms.util.MessageConstant;
import com.chenlai.cloud.ttms.util.ResultMapUtils;

/**
 * 快件跟踪,数据上传类
 *
 * @author swing.luo
 */
@RestController
public class ExpressController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Value("#{properties['batch.size']}")
	private String BATCH_SIZE;

	@Autowired
	private IExpressService expressService;

	/**
	 *
	 * 揽收件、扫描件、签收件保存
	 *
	 * @param paramData 快件信息
	 * @param type 快件类型
	 * @param request
	 * @return 保存结果
	 */
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/logistics/dataCommit")
	public Map<String, Object> dataCommit(String transitData, String signData, String collectData, Integer userId, String snNumber, Integer tenantId) {

		String logString = "PDA数据上传接口：[tenantId: " + tenantId + "] [userId:" + userId + "] [snNumber:" + snNumber + "] [transitData:" + transitData
				+ "] [signData:" + signData + "]" + " [collectData: ]" + collectData;

		System.out.println(logString);

		if (log.isInfoEnabled()) {
			log.info(logString);
		}

		if (StringUtils.isBlank(transitData) && StringUtils.isBlank(signData) && StringUtils.isBlank(collectData)) {
			throw new CLException("扫描数据为空! [transitData] = " + transitData + " [signData]=" + signData + " [collectData]=" + collectData);
		}

		try {
			List<TransitBill> transitBills = null;
			List<SignBill> signBills = null;
			List<CollectBill> collectBills = null;
			List<TransitBill> tbTransitBills = null;

			// 扫描件解析
			if (StringUtils.isNotBlank(transitData)) {
				transitBills = parseJson(transitData, TransitBill.class);
				tbTransitBills = parseJson(transitData, TransitBill.class);
			}
			// 签收件解析
			if (StringUtils.isNotBlank(signData)) {
				signBills = parseJson(signData, SignBill.class);
			}

			// 揽件扫描解析
			if (StringUtils.isNotBlank(collectData)) {
				collectBills = parseJson(collectData, CollectBill.class);
			}

			if (CollectionUtils.isNotEmpty(transitBills)) {
				for (TransitBill t : transitBills) {
					t.setDeviceNo(snNumber);
					t.setTenantId(tenantId);
				}
			}

			if (CollectionUtils.isNotEmpty(tbTransitBills)) {
				for (TransitBill t : tbTransitBills) {
					t.setDeviceNo(snNumber);
					t.setTenantId(tenantId);
				}
			}

			if (CollectionUtils.isNotEmpty(signBills)) {
				for (SignBill s : signBills) {
					s.setDeviceNo(snNumber);
					s.setTenantId(tenantId);
				}
			}

			if (CollectionUtils.isNotEmpty(collectBills)) {
				for (CollectBill s : collectBills) {
					s.setDeviceNo(snNumber);
					s.setTenantId(tenantId);
				}
			}

			// 保存到TTMS TTMS保存数据返回给TBMS使用 add by Hardy.cui 2015/12/14
			List<List<?>> pubList = expressService.saves(Integer.valueOf(BATCH_SIZE), userId, transitBills, signBills, collectBills);
			if (pubList != null && !pubList.isEmpty()) {
				List<CollectBill> collectBills2 = (List<CollectBill>) pubList.get(0);
				// 保存到TBMS
				expressService.save2Tbms(Integer.valueOf(BATCH_SIZE), userId, tbTransitBills, signBills, collectBills2);
			}
			return ResultMapUtils.getSuccessMap();
		} catch (CLException e) {
			e.printStackTrace();
			return getFaildMap();
		} catch (Exception e) {
			e.printStackTrace();
			return getFaildMap();
		}
	}

	/**
	 *
	 * 获取json数据
	 *
	 * @param paramData
	 * @param clazz
	 * @return
	 */
	private static <T> List<T> parseJson(String paramData, Class<T> clazz) {
		try {
			return JSON.parseArray(paramData, clazz);
		} catch (Exception e) {
			e.printStackTrace();
			throw new CLException(MessageConstant.CODE_9998);
		}
	}

	private Map<String, Object> getFaildMap() {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		resultMap.put("status", "fail");
		resultMap.put("message", "数据上传失败!");
		return resultMap;
	}
}
