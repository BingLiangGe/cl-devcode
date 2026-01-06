/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tdzh.business;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.ttms.basedata.service.IBaseDataService;
import com.chenlai.cloud.ttms.business.service.IBusinessService;
import com.chenlai.cloud.ttms.singleton.WebServiceSingleton;

/**
 * 业务操作控制层
 * 
 * @author infi.wang
 */
@RestController
@RequestMapping("/business")
public class BusinessController {
	@Autowired
	private IBaseDataService baseDataService;

	@Autowired
	private IBusinessService businessService;

	/**
	 * 
	 * 操作记录登记
	 *
	 * @param jsonStr 操作记录JSON数据
	 * @param token 令牌（登陆时返回的token）
	 * @return 操作成功JSON数据
	 */
	@RequestMapping(value = "/savetranrecords", method = RequestMethod.POST)
	public String sniceTranRecords(String jsonStr, String token) {
		String result = businessService.sniceTranRecords(jsonStr, token);
		return result;
	}

	@RequestMapping(value = "/advance/cost/query")
	public String sniceTranNodeAdvanceCost(String tranNodeNO, String token) {
		token = getToken();
		return businessService.sniceTranNodeAdvanceCost(tranNodeNO, token);
	}

	@RequestMapping(value = "/waybill/query")
	public String sniceTranWaybill(String waybillNo, String tranNodeNO, String token) {
		token = getToken();
		return businessService.sniceTranWaybill(waybillNo, tranNodeNO, token);
	}

	@RequestMapping(value = "/waybill/save")
	public String sniceTranWaybillInsert(String jsonStr, String token) {
		token = getToken();
		return businessService.sniceTranWaybillInsert(jsonStr, token);
	}

	@SuppressWarnings("unchecked")
	private String getToken() {
		String tokenString = baseDataService.loginVerify("G1", "PDA001", "12345", "");
		String tokenJson = "[" + tokenString + "]";
		List<Object> tokenobjs = JSONObject.parseArray(tokenJson);
		Map<String, Object> tokenmMap = (Map<String, Object>) tokenobjs.get(0);
		String token = (String) tokenmMap.get("result");
		return token;
	}

	/**
	 * 
	 * 预付金余额查询
	 *
	 * @param TranNodeNO 网点编号
	 * @param Token 令牌
	 * @return 预付款金额
	 */
	@RequestMapping(value = "/advancecost", method = RequestMethod.POST)
	public String snicetranNodeAdvanceCost(String tranNodeNO, String token) {
		token = getToken();
		String result = WebServiceSingleton.getInstance().sniceTranNodeAdvanceCost(tranNodeNO, token);
		System.out.println(result);
		return result;
	}

	/**
	 * 线路报价查询
	 *
	 * @param BeginTranNodeNO ：起始网点编号
	 * @param EndTranNodeNO ：目的网点编号
	 * @param EndTranNodeDtlNO ：目的覆盖区域序号
	 * @param RecvType ：交货方式
	 * @param Weight ：货物总重量
	 * @param Volume ：货物总体积
	 * @param Token ：令牌
	 * @return 线路报价数据
	 */
	@RequestMapping(value = "/estimatecost", method = RequestMethod.POST)
	public String sniceEstimateCost(String BeginTranNodeNO, String EndTranNodeNO, String EndTranNodeDtlNO, String RecvType, String Weight,
			String Volume, String Token) {
		String token = getToken();
		String result = WebServiceSingleton.getInstance().sniceEstimateCost(BeginTranNodeNO, EndTranNodeNO, EndTranNodeDtlNO, RecvType, Weight,
				Volume, token);
		return result;
	};

	/**
	 * 问题件登记
	 *
	 * @param jSONStr :问题件JSON数据
	 * @param token ：令牌
	 * @return
	 */
	@RequestMapping(value = "/recordproblems", method = RequestMethod.POST)
	public String sniceRecordProblems(String jSONStr, String token) {
		token = getToken();
		String result = WebServiceSingleton.getInstance().sniceRecordProblems(jSONStr, token);
		return result;
	};

	/**
	 * 签收件登记
	 *
	 * @param jSONStr :签收件JSON数据
	 * @param token ：令牌
	 * @return
	 */
	@RequestMapping(value = "/recordsegmentsign", method = RequestMethod.POST)
	public String sniceRecordSegmentSign(String jSONStr, String token) {
		token = getToken();
		String result = WebServiceSingleton.getInstance().sniceRecordSegmentSign(jSONStr, token);
		return result;
	};

	/**
	 * 运单清单查询
	 *
	 * @param reportType :清单类型 (1.车标号对比清单 Param1 = CarMark_NO 2.到货预报清单 3.待到货操作清单 param1 = CarMark_NO ,param2 = Begin_node 4.待发货操作清单 param1 = end_node
	 *            5.待签收操作清单param1 = CarMark_NO ,param2 = Send_node)
	 * @param tranNodeNO :网点编号
	 * @param userID :用户ID
	 * @param param1 :参数1
	 * @param param2 :参数2
	 * @param token :令牌
	 * @return
	 */
	@RequestMapping(value = "/reportlist", method = RequestMethod.POST)
	public String sniceReportList(String reportType, String tranNodeNO, String userID, String param1, String param2, String token) {
		token = getToken();
		String result = WebServiceSingleton.getInstance().sniceReportList(reportType, tranNodeNO, userID, param1, param2, token);
		return result;
	};
}
