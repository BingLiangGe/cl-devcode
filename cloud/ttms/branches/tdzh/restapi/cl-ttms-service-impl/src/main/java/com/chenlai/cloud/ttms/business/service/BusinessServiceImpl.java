/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.business.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.ttms.business.dao.IBusinessDao;
import com.chenlai.cloud.ttms.business.entity.OperationRecords;
import com.chenlai.cloud.ttms.business.entity.OperationRecordsTDZH;
import com.chenlai.cloud.ttms.business.entity.Waybill;
import com.chenlai.cloud.ttms.business.entity.WaybillTDZH;
import com.chenlai.cloud.ttms.singleton.WebServiceSingleton;

/**
 * 业务操作逻辑层
 * 
 * @author infi.wang
 */
@Service("businessService")
public class BusinessServiceImpl implements IBusinessService {

	public static String ISO_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

	public final static String FORMAT_yyyyMMddHHmmss = "yyyyMMddHHmmss";

	@Autowired
	private IBusinessDao businessDao;

	@Override
	public String sniceTranNodeAdvanceCost(String tranNodeNO, String token) {
		return WebServiceSingleton.getInstance().sniceTranNodeAdvanceCost(tranNodeNO, token);
	}

	@Override
	public String sniceTranWaybill(String waybillNo, String tranNodeNO, String token) {
		return WebServiceSingleton.getInstance().sniceTranWaybill(waybillNo, tranNodeNO, token);
	}

	@Override
	public String sniceTranWaybillInsert(String jsonStr, String token) {
		// 1. 把 pda 传递的 jsonstr 转换为实体对象列表
		List<Waybill> waybills = JSONObject.parseArray(jsonStr, Waybill.class);
		if (waybills == null || waybills.size() == 0) {
			return null;
		}
		// 2. 遍历运单对象，将本地运单对象转换成天地纵横格式的运单对象
		List<WaybillTDZH> waybillTDZHs = new ArrayList<WaybillTDZH>();
		for (int i = 0, count = waybills.size(); i < count; i++) {
			Waybill waybill = waybills.get(i);
			// 3. 通过天地纵横实体类的构造函数来转换
			WaybillTDZH waybillTDZH = new WaybillTDZH(waybill);
			waybillTDZHs.add(waybillTDZH);
		}
		// 4. 构建天地纵横webservice接口用到的json格式
		String waybillJson = JSONObject.toJSONString(waybillTDZHs);
		StringBuilder tdzhJson = new StringBuilder();
		tdzhJson.append("{\"data\":");
		tdzhJson.append(waybillJson);
		tdzhJson.append("}");
		// 5. 调用天地纵横webservice保存运单数据到对方数据库
		String result = WebServiceSingleton.getInstance().sniceTranWaybillInsert(tdzhJson.toString(), token);
		// 6. 调用本地运单保存接口
		businessDao.addWaybills(waybills);
		return result;
	}

	@Override
	public String sniceTranRecords(String jsonStr, String token) {
		// 1. 把 pda 传递的 jsonstr 转换为实体对象列表
		List<OperationRecords> operationRecordss = JSONObject.parseArray(jsonStr, OperationRecords.class);
		if (operationRecordss == null || operationRecordss.size() == 0) {
			return null;
		}

		// 2. 遍历运单对象，将本地运单对象转换成天地纵横格式的运单对象
		List<OperationRecordsTDZH> operationRecordsTDZHs = new ArrayList<OperationRecordsTDZH>();
		for (int i = 0, count = operationRecordss.size(); i < count; i++) {
			OperationRecords operationRecords = operationRecordss.get(i);
			// 3. 通过天地纵横实体类的构造函数来转换
			OperationRecordsTDZH operationRecordsTDZH = new OperationRecordsTDZH(operationRecords);
			// 登记时间转换
			try {
				operationRecordsTDZH.setP7(strOldToNewStr(operationRecords.getSignTime(), FORMAT_yyyyMMddHHmmss, ISO_DATE_FORMAT));
			} catch (ParseException e) {
				System.out.println("登记时间转换出错了！");
				e.printStackTrace();
			}
			operationRecordsTDZHs.add(operationRecordsTDZH);
		}
		// 4. 构建天地纵横webservice接口用到的json格式
		String operationRecordsJson = JSONObject.toJSONString(operationRecordsTDZHs);
		StringBuilder tdzhJson = new StringBuilder();
		tdzhJson.append("{\"data\":");
		tdzhJson.append(operationRecordsJson);
		tdzhJson.append("}");

		// 3.调用天地纵横接口保存操作记录
		String result = WebServiceSingleton.getInstance().sniceTranRecords(tdzhJson.toString(), token);
		// 4.调用本地接口保存操作记录
		businessDao.addOperationRecords(operationRecordss);
		return result;
	}

	/**
	 * 
	 * 将字符串按照指定格式转换为String类型（主要给PDA扫描时间所用如：yyyyMMddHHmmss转成yyyy-MM-dd HH:mm:ss）
	 *
	 * @param dateStr 要转化的数据(时间数据)
	 * @param oldFormatStr 老格式
	 * @param newFormatStr 新格式
	 * @return
	 * @throws ParseException
	 * @throws CLException
	 */
	public static String strOldToNewStr(String dateStr, String oldFormatStr, String newFormatStr) throws ParseException {
		if (StringUtils.isBlank(dateStr)) {
			return null;
		}
		SimpleDateFormat oldFormat = new SimpleDateFormat(oldFormatStr);
		SimpleDateFormat newFormat = new SimpleDateFormat(newFormatStr);
		Date date = oldFormat.parse(dateStr);
		return newFormat.format(date);
	}

	@Override
	public String sniceEstimateCost(String BeginTranNodeNO, String EndTranNodeNO, String EndTranNodeDtlNO, String RecvType, String Weight,
			String Volume, String Token) {
		return WebServiceSingleton.getInstance().sniceEstimateCost(BeginTranNodeNO, EndTranNodeNO, EndTranNodeDtlNO, RecvType, Weight, Volume, Token);
	}

	@Override
	public String sniceRecordProblems(String jSONStr, String token) {
		return WebServiceSingleton.getInstance().sniceRecordProblems(jSONStr, token);
	}

	@Override
	public String sniceRecordSegmentSign(String jSONStr, String token) {
		return WebServiceSingleton.getInstance().sniceRecordSegmentSign(jSONStr, token);
	}

	@Override
	public String sniceReportList(String reportType, String tranNodeNO, String userID, String param1, String param2, String token) {
		return WebServiceSingleton.getInstance().sniceReportList(reportType, tranNodeNO, userID, param1, param2, token);
	}
}
