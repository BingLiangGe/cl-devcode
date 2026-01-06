/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cl_util_hub.db;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.content.res.AssetManager;
import android.database.Cursor;
import android.net.Uri;

import com.chenlai.app.CommonApplication;
import com.chenlai.app.common.database.AbstractContentProvider;
import com.chenlai.app.common.entity.MainMenu;
import com.chenlai.app.common.logic.MainMenuBll;
import com.chenlai.app.common.util.LogUtil;

/**
 *  ContentProvider 类,维护创建和删除表的SQL语句,以及实现数据库增删改查操作.
 * 
 *  @author Eson Guo.
 */
public class UtilHubProvider extends AbstractContentProvider {
	
	public static final String AUTHORITY = CommonApplication.AUTHORITY;
	public static final String PROJECT_NAME = CommonApplication.PROJECT_NAME;

	/**
	 * 数据库名.
	 */
	public static final String DATABASE_NAME = "utilhub.db";
	
	/**
	 * 数据库版本.
	 */
	private static final int DATABASE_VERSION = 1;
	
	/**
	 * UriMatcher
	 */
	private static final UriMatcher URI_MATCHER;
	/**
	 * 数据库表名-定位表.
	 */
	private static final String TABLE_LOCATION = "T_LOCATION";
	
	@Override
	protected void setupSQLs() {
		this.setmDatabaseName(DATABASE_NAME);
		this.setmDatabaseVersion(DATABASE_VERSION);

		// 执行建表语句
		AssetManager assetManager = getContext().getResources().getAssets();
		
		try {
			InputStream input = assetManager.open("createtable.sql");
			BufferedReader bufferReader = new BufferedReader(new InputStreamReader(input));
			String line = "";
			bufferReader = new BufferedReader(new InputStreamReader(input));
			while((line = bufferReader.readLine()) != null) {
				addCreateTableSQLs(new StringBuffer(line));
			}
			input.close();
			bufferReader.close();
			
			// 删除表.
			input = assetManager.open("droptable.sql");
			bufferReader = new BufferedReader(new InputStreamReader(input));
			while((line = bufferReader.readLine()) != null) {
				addDropTableSQLs(new StringBuffer(line));
			}
			input.close();
			bufferReader.close();	
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	

	@Override
	public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
		switch (URI_MATCHER.match(uri)) {
		case URI_CODE_LOCATION:
			return query(uri, TABLE_LOCATION, mLocationMap, projection, selection, selectionArgs, sortOrder);
		default:
			LogUtil.e("Error ContentUri for QUERY:" + uri);
		}
		return null;
	}

	@Override
	public Uri insert(Uri uri, ContentValues values) {
		switch (URI_MATCHER.match(uri)) {
		case URI_CODE_LOCATION:
			return insert(uri, TABLE_LOCATION, null, values);
		default:
			LogUtil.e("Error ContentUri for INSERT:" + uri);
		}
		return null;
	}

	@Override
	public int delete(Uri uri, String selection, String[] selectionArgs) {
		switch (URI_MATCHER.match(uri)) {
		case URI_CODE_LOCATION:
			return delete(uri, TABLE_LOCATION, selection, selectionArgs);
		default:
			LogUtil.e("Error ContentUri for DELETE:" + uri);
		}
		return 0;
	}

	@Override
	public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
		switch (URI_MATCHER.match(uri)) {
		case URI_CODE_LOCATION:
			return update(uri, TABLE_LOCATION, values, selection, selectionArgs);
		default:
			LogUtil.e("Error ContentUri for UPDATE:" + uri);
		}
		return 0;
	}
	
	private static final int URI_CODE_LOCATION = 1;          //定位表
	
	private static HashMap<String, String> mLocationMap;
	
	static {
		URI_MATCHER = new UriMatcher(UriMatcher.NO_MATCH);
		// addURI 方法参数：
		// 1.匹配的权限-- 具有该权限的ContentResolver才能调用该 ContentProvider.
		// 2.匹配的路径-- *匹配任何字符串，#匹配任何数字串.
		// 3.匹配成功时的返回码.
		URI_MATCHER.addURI(AUTHORITY, "location", URI_CODE_LOCATION);              //对应于主菜单表
		
		// add Projection Map.
		mLocationMap = new HashMap<String, String>();
		mLocationMap.put(UtilHubTables.Location._ID, UtilHubTables.Location._ID);
		mLocationMap.put(UtilHubTables.Location.LATITUDE, UtilHubTables.Location.LATITUDE);
		mLocationMap.put(UtilHubTables.Location.LONGITUDE, UtilHubTables.Location.LONGITUDE);
		mLocationMap.put(UtilHubTables.Location.LOCATTIME, UtilHubTables.Location.LOCATTIME);
		mLocationMap.put(UtilHubTables.Location.LOCATTYPE, UtilHubTables.Location.LOCATTYPE);
		mLocationMap.put(UtilHubTables.Location.ADDRESS, UtilHubTables.Location.ADDRESS);
		mLocationMap.put(UtilHubTables.Location.ENABLE, UtilHubTables.Location.ENABLE);
	}
}
