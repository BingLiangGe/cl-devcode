/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.db;

import java.util.ArrayList;

import com.chenlai.cl_util_hub.entity.LocationEntity;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/**
 * 数据库相关操作:增删改查.
 * 
 * @author Eson Guo.
 */
public class Dao {
	
	/**
	 * 新增菜单信息.
	 */
	public synchronized final static Uri addLocationInfomation(Context context, LocationEntity location) {
		ContentValues values = new ContentValues();
		values.put(UtilHubTables.Location.LATITUDE, location.getLatitude());
		values.put(UtilHubTables.Location.LONGITUDE, location.getLongitude());
		values.put(UtilHubTables.Location.LOCATTIME, location.getTime());
		values.put(UtilHubTables.Location.LOCATTYPE, location.getType());
		values.put(UtilHubTables.Location.ADDRESS, location.getAddress());
		ContentResolver resolver = context.getContentResolver();
		return resolver.insert(UtilHubTables.Location.CONTENT_URI, values);
	}
	
	/**
	 * 更新菜单信息
	 */
	public synchronized final static boolean updateLocation(Context context, LocationEntity location, String where){
		ContentValues values = new ContentValues();
		values.put(UtilHubTables.Location.LATITUDE, location.getLatitude());
		values.put(UtilHubTables.Location.LONGITUDE, location.getLongitude());
		values.put(UtilHubTables.Location.LOCATTIME, location.getTime());
		values.put(UtilHubTables.Location.LOCATTYPE, location.getType());
		values.put(UtilHubTables.Location.ADDRESS, location.getAddress());
		int count = context.getContentResolver().update(UtilHubTables.Location.CONTENT_URI, values, where, null);
		if (count > 0) {
			return true;
		}
		return false;
	}

	/**
	 * 查询菜单列表.
	 *
	 * @param context
	 *            android.content.Context
	 * @param where
	 *            SQL语句中 WHERE字句.
	 * @return
	 */
	public synchronized final static ArrayList<LocationEntity> getLocationList(Context context, String where) {
		ArrayList<LocationEntity> locationBeanList = null;
		Cursor cursor = context.getContentResolver().query(
				UtilHubTables.Location.CONTENT_URI,
				UtilHubTables.Location.LOCATION_COLUMNS, where, null, null);
		if (null != cursor) {
			if (cursor.moveToFirst()) {
				locationBeanList = new ArrayList<LocationEntity>();
				String template = "经度: %f, 纬度: %f";
				try {
					do {
						LocationEntity locationBean = new LocationEntity();
						locationBean.setId(cursor.getInt(0));
						locationBean.setLatitude(cursor.getDouble(cursor.getColumnIndex(UtilHubTables.Location.LATITUDE)));
						locationBean.setLongitude(cursor.getDouble(cursor.getColumnIndex(UtilHubTables.Location.LONGITUDE)));
						locationBean.setAddress(cursor.getString(cursor.getColumnIndex(UtilHubTables.Location.ADDRESS)));
						locationBean.setTime(cursor.getString(cursor.getColumnIndex(UtilHubTables.Location.LOCATTIME)));
						locationBean.setType(cursor.getInt(cursor.getColumnIndex(UtilHubTables.Location.LOCATTYPE)));
						String latLngStr = String.format(template, locationBean.getLatitude(), locationBean.getLongitude());
						locationBean.setLatLngStr(latLngStr);
						locationBeanList.add(locationBean);
					} while (cursor.moveToNext());
				} catch (Exception e) {
					e.printStackTrace();
				} finally {
					cursor.close();
				}
			}
		}
		return locationBeanList;
	}

	/**
	 * 查询菜单列表.
	 *
	 * @param context
	 *            android.content.Context
	 * @param where
	 *            SQL语句中 WHERE字句.
	 * @return
	 */
	public synchronized final static int getLocationListCount(Context context, String where) {
		Cursor cursor = context.getContentResolver().query(
				UtilHubTables.Location.CONTENT_URI,
				UtilHubTables.Location.LOCATION_COLUMNS, where, null, null);
		if (null != cursor) {
			return cursor.getCount();
		}
		return 0;
	}

	/**
	 * 查询菜单列表.
	 *
	 * @param context
	 *            android.content.Context
	 * @param where
	 *            SQL语句中 WHERE字句.
	 * @return
	 */
	public synchronized final static ArrayList<LocationEntity> getLocationListDistinctType(Context context, String where) {
		ArrayList<LocationEntity> locationBeanList = null;
		Cursor cursor = context.getContentResolver().query(
				UtilHubTables.Location.CONTENT_URI,
				UtilHubTables.Location.LOCATION_DISTINCT_TYPE, where, null, null);
		if (null != cursor) {
			if (cursor.moveToFirst()) {
				locationBeanList = new ArrayList<LocationEntity>();
				String template = "经度: %f, 纬度: %f";
				try {
					do {
						LocationEntity locationBean = new LocationEntity();
						locationBean.setId(cursor.getInt(0));
						locationBean.setLatitude(cursor.getDouble(cursor.getColumnIndex(UtilHubTables.Location.LATITUDE)));
						locationBean.setLongitude(cursor.getDouble(cursor.getColumnIndex(UtilHubTables.Location.LONGITUDE)));
						locationBean.setAddress(cursor.getString(cursor.getColumnIndex(UtilHubTables.Location.ADDRESS)));
						locationBean.setTime(cursor.getString(cursor.getColumnIndex(UtilHubTables.Location.LOCATTIME)));
						locationBean.setType(cursor.getInt(cursor.getColumnIndex(UtilHubTables.Location.LOCATTYPE)));
						String latLngStr = String.format(template, locationBean.getLatitude(), locationBean.getLongitude());
						locationBean.setLatLngStr(latLngStr);
						locationBeanList.add(locationBean);
					} while (cursor.moveToNext());
				} catch (Exception e) {
					e.printStackTrace();
				} finally {
					cursor.close();
				}
			}
		}
		return locationBeanList;
	}
	
	/**
	 * 更新菜单表enable字段
	 * 
	 * @param context
	 * @param where
	 * @return
	 */
	public synchronized final static boolean updateLocationInfo(Context context, int enable, String where) {
		ContentResolver resolver = context.getContentResolver();
		ContentValues values = new ContentValues();
		values.put(UtilHubTables.Location.ENABLE, enable);
		int count = resolver.update(UtilHubTables.Location.CONTENT_URI, values, where,
				null);
		if (count > 0) {
			return true;
		}
		return false;
	}
	
}
