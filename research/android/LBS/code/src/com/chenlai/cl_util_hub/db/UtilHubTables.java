/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cl_util_hub.db;

import android.net.Uri;
import android.provider.BaseColumns;

/**
 * 数据库表对象.
 * 
 * @author Eson Guo 
 */
public class UtilHubTables {
	
	/**
	 * 主菜单表.
	 */
	public static final class Location implements BaseColumns {
		
		public static final Uri CONTENT_URI = Uri.parse("content://" + UtilHubProvider.AUTHORITY + "/location");
		
		public static final String LATITUDE = "LATITUDE";         //菜单项名称
		public static final String LONGITUDE = "LONGITUDE";         //菜单ICON名称
		public static final String ADDRESS = "ADDRESS";     //菜单项所对应的Activity类名.
		public static final String LOCATTYPE = "LOCATTYPE"; //父级菜单ID,-1时表示文件夹
		public static final String LOCATTIME = "LOCATTIME";         //菜单项顺序.
		public static final String ENABLE = "ENABLE";     //标志位控制菜单项是否可用,1:可用,0不可用.
		
		public static final String[] LOCATION_COLUMNS = {
			_ID,  // primary key
			LATITUDE,
			LONGITUDE,
			ADDRESS,
			LOCATTYPE,
			LOCATTIME,
			ENABLE
		};
		
		public static final String[] LOCATION_COUNT = {
			_ID,
			"COUNT(*) as LOCATIONCOUNT"
		};
		
		public static final String[] LOCATION_DISTINCT_TYPE = {
//			_ID,  // primary key
//			LATITUDE,
//			LONGITUDE,
//			ADDRESS,
			"DISTINCT " + LOCATTYPE,
//			LOCATTIME,
//			ENABLE
		};
	}
	
}
