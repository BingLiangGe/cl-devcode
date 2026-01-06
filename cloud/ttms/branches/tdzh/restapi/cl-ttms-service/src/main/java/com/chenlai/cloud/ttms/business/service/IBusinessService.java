/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.business.service;

/**
 * 业务操作接口层
 * 
 * @author infi.wang
 */
public interface IBusinessService {
	/**
	 * 
	 * 预付金余额查询
	 *
	 * @param TranNodeNO 网点编号
	 * @param Token 令牌
	 * @return 预付款金额
	 */
	public String sniceTranNodeAdvanceCost(String tranNodeNO, String token);

	/**
	 * 
	 * 运单货物跟踪
	 *
	 * @param waybillNo 运单编号
	 * @param tranNodeNO 网点编号
	 * @param token 令牌
	 * @return 运单货物信息
	 */
	public String sniceTranWaybill(String waybillNo, String tranNodeNO, String token);

	/**
	 * 
	 * 运单录入
	 *
	 * @param jSONStr 运单json数据
	 * @param token 令牌
	 * @return 保存结果
	 */
	public String sniceTranWaybillInsert(String jsonStr, String token);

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
	public String sniceEstimateCost(String BeginTranNodeNO, String EndTranNodeNO, String EndTranNodeDtlNO, String RecvType, String Weight,
			String Volume, String Token);

	/**
	 * 
	 * 操作记录登记
	 *
	 * @param jsonStr 操作记录JSON数据
	 * @param token 令牌（登陆时返回的token）
	 * @return 操作成功JSON数据
	 */
	public String sniceTranRecords(String jsonStr, String token);

	/**
	 * 问题件登记
	 *
	 * @param jSONStr :问题件JSON数据
	 * @param token ：令牌
	 * @return 操作成功JSON数据
	 */
	public String sniceRecordProblems(String jSONStr, String token);

	/**
	 * 签收件登记
	 *
	 * @param jSONStr :签收件JSON数据
	 * @param token ：令牌
	 * @return 操作成功JSON数据
	 */
	public String sniceRecordSegmentSign(String jSONStr, String token);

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
	 * @return 运单清单JSON数据
	 */
	public String sniceReportList(String reportType, String tranNodeNO, String userID, String param1, String param2, String token);
}
