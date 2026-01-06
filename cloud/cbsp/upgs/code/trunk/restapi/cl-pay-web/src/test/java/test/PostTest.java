/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package test;

import com.chenlai.cloud.paas.common.util.HttpClientUtils;

/**
 * TODO
 * 
 * @author Administrator
 */
public class PostTest {

	public static void main(String[] args) {
		String _url = "https://mapi.alipay.com/gateway.do?service=notify_verify&partner=2088021820313039&notify_id=8c4b0187e1d5f7aadb75c80f6fd9b31ijo";
		String s = HttpClientUtils.get(_url);
		System.out.println(s);
	}
}
