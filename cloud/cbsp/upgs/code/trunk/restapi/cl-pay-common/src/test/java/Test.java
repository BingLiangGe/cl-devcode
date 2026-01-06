import org.apache.commons.lang.StringUtils;

import com.chenlai.cloud.paas.common.util.ParamValid;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

/**
 * TODO
 * 
 * @author swing.luo
 */
public class Test {
	public static void main(String[] args) {

		
	
		
		String s = StringUtils.join(new String[] { "2", "3" }, ",");
		System.out.println(s);
		// String regexRule = "^(([1-9]\\d{0,9})|0)(\\.\\d{1,2})?$";
		// String value = "100000000.00";
		//
		// value = "https://www.baidu.com/22323?44436=22&agdag=dd";
		// regexRule =
		// "((http|ftp|https)://)(([a-zA-Z0-9\\._-]+\\.[a-zA-Z]{2,6})|([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}))(:[0-9]{1,4})*(/[a-zA-Z0-9]*)?";
		//
		// boolean result = RegexUtils.regex(regexRule, value);
		// System.out.println(result);
		// ParamValid.validRegex(value, regexRule, "PY500");
	}

	public void cc() {

		// Field[] fields = PayParam.class.getDeclaredFields();
		// System.out.println(fields.length);
		// for (int i = 0; i < fields.length; i++) {
		// Field field = fields[i];
		// // StringBuffer sb = new StringBuffer();
		// String fieldName = field.getName();
		// fieldName = StringUtils.left(fieldName, 1).toUpperCase() + "" + StringUtils.right(fieldName, fieldName.length() - 1);
		// System.out.println("payOrder.set" + fieldName + "(param.get" + fieldName + "());");
		// }
	}
}
