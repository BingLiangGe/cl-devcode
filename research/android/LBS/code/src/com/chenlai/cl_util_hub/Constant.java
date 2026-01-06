/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub;

/**
 *  TODO
 * 
 * @author Hunter Xie	
 */
public class Constant {

	public final static String KEY_MAP_TYPE = "MAP_TYPE";
	
	public enum BaidDuLocType {
		TYPE61("GPS定位结果", 61),
		TYPE62("扫描整合定位依据失败。此时定位结果无效。", 62),
		TYPE63("网络异常，没有成功向服务器发起请求。此时定位结果无效。", 63),
		TYPE65("定位缓存的结果。", 65),
		TYPE66("离线定位结果。通过requestOfflineLocaiton调用时对应的返回结果", 66),
		TYPE67("离线定位失败。通过requestOfflineLocaiton调用时对应的返回结果", 67),
		TYPE68("网络连接失败时，查找本地离线定位时对应的返回结果", 68),
		TYPE161("网络定位结果", 161),
		TYPE162("服务端定位失败", 162),
		TYPE163("服务端定位失败", 163),
		TYPE164("服务端定位失败", 164),
		TYPE165("服务端定位失败", 165),
		TYPE166("服务端定位失败", 166),
		TYPE167("服务端定位失败", 167),;
		
		private String mValue;
		
		private int mLocType;
		
		BaidDuLocType(String value, int locType) {
			this.mValue = value;
			this.mLocType = locType;
		}

		public String getValue() {
			return mValue;
		}

		public int getLocType() {
			return mLocType;
		}
	}
}

