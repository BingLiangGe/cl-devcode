/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package test;

import java.lang.reflect.Field;
import java.util.Date;

import org.apache.commons.lang.StringUtils;

import com.chenlai.cloud.paas.common.util.DateUtils;
import com.chenlai.cloud.paas.common.util.RegexUtils;
import com.chenlai.cloud.pay.api.entity.PayInfo;
import com.chenlai.cloud.pay.api.param.RefundParam;

/**
 * TODO
 * 
 * @author Administrator
 */
public class TestTask {

	// static ITaskManager taskManager = NotifyTaskManager.getInstance();
	/*
	 * public static void main(String[] args) { NotifyTask task = new NotifyTask("张三"); taskManager.executeTask(task); task = new NotifyTask("李四");
	 * taskManager.executeTask(task); task = new NotifyTask("王五"); taskManager.executeTask(task); }
	 */

	public static void main(String[] args) {

		String regexRule = "^([a-zA-Z0-9\u4e00-\u9fa5])+$";
		String value = "0ABC哈哈a中";
		System.out.println(RegexUtils.regex(regexRule, value));
		int hour = 25;
		// 超时时间，减去24小时
		Date timeout = DateUtils.subHour(DateUtils.getNow(), hour);
		System.out.println(DateUtils.dateToStr(timeout));

		// testToMap(RefundParam.class);
		testValid(RefundParam.class);

		testSet(PayInfo.class, "payOrder", "payInfo");
		// Integer tenantId = StringUtils.isNotBlank(param.getTenantId()) ? Integer.valueOf(param.getTenantId()) : null;
		// testValid(PayParam.class);
	}

	public static void testToMap(Class clazz) {
		Field[] fields = clazz.getDeclaredFields();
		System.out.println(fields.length);
		for (int i = 0; i < fields.length; i++) {
			Field field = fields[i];
			// StringBuffer sb = new StringBuffer();
			String fieldName = field.getName();
			// fieldName = StringUtils.left(fieldName, 1).toUpperCase() + "" + StringUtils.right(fieldName, fieldName.length() - 1);
			System.out.println("result.put(\"" + fieldName + "\"," + fieldName + ");");
		}
	}

	public static void testValid(Class clazz) {
		Field[] fields = clazz.getDeclaredFields();
		System.out.println(fields.length);
		for (int i = 0; i < fields.length; i++) {
			Field field = fields[i];
			// StringBuffer sb = new StringBuffer();
			String fieldName = field.getName();
			fieldName = StringUtils.left(fieldName, 1).toUpperCase() + "" + StringUtils.right(fieldName, fieldName.length() - 1);

			// ParamValid.validNotEquals(value, errorCode);
			System.out
					.println("ParamValid.validNotEquals(refundOrder.get" + fieldName + "(),param.get" + fieldName + "(),\"TRADE_INFO_NOT_MATCH\");");
		}
	}

	public static void testSet(Class clazz, String from, String to) {
		Field[] fields = clazz.getDeclaredFields();
		System.out.println(fields.length);
		for (int i = 0; i < fields.length; i++) {
			Field field = fields[i];
			// StringBuffer sb = new StringBuffer();
			String fieldName = field.getName();
			fieldName = StringUtils.left(fieldName, 1).toUpperCase() + "" + StringUtils.right(fieldName, fieldName.length() - 1);
			System.out.println(to + ".set" + fieldName + "(" + from + ".get" + fieldName + "());");
		}
	}
}
