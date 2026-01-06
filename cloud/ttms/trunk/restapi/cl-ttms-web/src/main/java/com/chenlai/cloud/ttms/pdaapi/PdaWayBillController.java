/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.ttms.pdaapi;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleItemService;
import com.chenlai.cloud.tms.waybill.IWayBillService;
import com.chenlai.cloud.tms.waybill.WayBill;
import com.chenlai.cloud.ttms.util.FormVaild;
import com.chenlai.cloud.ttms.util.MessageConstant;
import com.chenlai.cloud.ttms.utils.ResultMapUtils;

/**
 * 运单信息控制器
 *
 * @author Lance.Lin
 */
@RestController
public class PdaWayBillController {

	@Autowired(required = false)
	private IWayBillService wayBillService;

	@Autowired
	private ISequenceRuleItemService seqService;

	/**
	 * 获取运单子单号
	 *
	 * @param tenantId - 租户ID
	 * @return json
	 */
	@RequestMapping(value = "/pdawaybill/getchildno", method = RequestMethod.POST)
	public Map<String, Object> getWaybillChildNo(Integer tenantId) {

		Map<String, Object> resultMap = new HashMap<String, Object>();
		try {
			String rule = seqService.findWaybillChildNoRule(tenantId);
			if (StringUtils.isNotBlank(rule)) {
				resultMap.put("childNoRule", rule);
			} else {
				resultMap.put("result", "没找到对应的规则");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultMap;
	}

	/**
	 * PDA签收扫描接口
	 *
	 * @param exchangeEntity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/pdawaybill/find", method = RequestMethod.POST)
	public Map<String, Object> find(Integer tenantId, String waybillNo) {
		FormVaild.validNull(tenantId, MessageConstant.CODE_10000, "tenantId");
		FormVaild.validNull(waybillNo, MessageConstant.CODE_10000, "waybillNo");
		Map<String, Object> resultMap = ResultMapUtils.getSuccessMap(MessageHelper.getMessage("t1002"));
		try {
			List<WayBill> rows = wayBillService.findWayBillNo(tenantId, waybillNo);
			if (rows != null && rows.size() > 0) {
				WayBill wayBill = rows.get(0);
				resultMap.put("collectamount", wayBill.getCollectAmount());
				resultMap.put("goodspayment", wayBill.getGoodsPayment());
				resultMap.put("backbillno", wayBill.getBackBillNo());
				resultMap.put("backbillremark", wayBill.getBackBillRemark());
			} else {
				throw new CLException("9999", "运单不存在!");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return resultMap;
	}
}
