/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.pdaapi;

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
import com.chenlai.cloud.paas.common.exception.CLException;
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
	@RequestMapping(value = "/logistics/dataCommit")
	public Map<String, Object> dataCommit(String transitData, String signData, Integer userId) {

		if (log.isInfoEnabled()) {
			log.info("数据上传接口：[transitData:" + transitData + "][signData:" + signData + "]");
		}

		if (StringUtils.isBlank(transitData) && StringUtils.isBlank(signData)) {
			throw new CLException(MessageConstant.CODE_20001);
		}

		try {
			List<TransitBill> transitBills = null;
			List<SignBill> signBills = null;
			// 扫描件解析
			if (StringUtils.isNotBlank(transitData)) {
				transitBills = parseJson(transitData, TransitBill.class);
			}
			// 签收件解析
			if (StringUtils.isNotBlank(signData)) {
				signBills = parseJson(signData, SignBill.class);
			}

			// 保存到TTMS
			expressService.saves(Integer.valueOf(BATCH_SIZE), userId, transitBills, signBills);
			// 保存到TBMS
			expressService.save2Tbms(Integer.valueOf(BATCH_SIZE), userId, transitBills, signBills);
		} catch (CLException e) {
		} catch (Exception e) {
		}
		return ResultMapUtils.getSuccessMap();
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
			throw new CLException(MessageConstant.CODE_9998);
		}
	}
}
