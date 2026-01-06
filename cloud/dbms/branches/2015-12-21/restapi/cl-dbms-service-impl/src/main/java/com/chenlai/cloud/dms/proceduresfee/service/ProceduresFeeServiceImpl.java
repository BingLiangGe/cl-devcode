/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.proceduresfee.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.proceduresfee.dao.IProceduresFeeDao;
import com.chenlai.cloud.dms.proceduresfee.service.IProceduresFeeService;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 手续费计算
 * 
 * @author lance.lin
 */
@Service("proceduresFeeService")
public class ProceduresFeeServiceImpl implements IProceduresFeeService {

	@Autowired
	private IProceduresFeeDao proceduresFeeDao;

	@Override
	public double findFeeByFeeCode(Integer tenantId, String branchCode, String feeCode, double value) {
		Map<String, Object> simpleCriteria = new HashMap<String, Object>();
		simpleCriteria.put("tenantId", tenantId);
		simpleCriteria.put("branchCode", branchCode);
		simpleCriteria.put("feeCode", feeCode);
		List<Map<String, Object>> serviceFeeByFeeCode = proceduresFeeDao.findFeeByFeeCode(simpleCriteria);
		if (serviceFeeByFeeCode == null) {
			throw new CLException("p0008");// p0008=当前网点所在的财务中心无费率记录，请联系财务中心维护费率信息！
		}
		Map<String, Object> serviceFee = serviceFeeByFeeCode.get(0);
		double rate = Double.parseDouble(String.valueOf(serviceFee.get("rate")));// 取出费率
		BigDecimal result = new BigDecimal(value * rate);// 计算费率
		return result.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();// 计算结果(保留二位小数)
	}
}
