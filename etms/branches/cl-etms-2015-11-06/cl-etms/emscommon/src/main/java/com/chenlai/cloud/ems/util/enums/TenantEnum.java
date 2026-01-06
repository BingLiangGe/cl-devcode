/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.util.enums;

/**
 *  租户相关的枚举值
 * 
 * @auther swing.luo	
 */
public class TenantEnum {

	/**
	 * 
	 * 设备设备管理状态
	 * 
	 * @auther swing.luo
	 */
	public enum ManageDevice {
		DISABLE(0),//禁用
		ENABLE(1);//启用
		
		private int value;
		
		ManageDevice(int value){
			this.value = value;
		}
		
		public int getValue() {
			return value;
		}
		
		public boolean equals(Integer val){
			if(val == null){
				return false;
			}
			if(val.equals(this.value)){
				return true;
			}
			return false;
		}
	}
	
	/**
	 * 
	 * 租户状态
	 * 
	 * @auther swing.luo
	 */
	public enum Status {
		DISABLE(0),//禁用
		ENABLE(1);//启用
		
		private int value;
		
		Status(int value){
			this.value = value;
		}
		
		public int getValue() {
			return value;
		}
		
		public boolean equals(Integer val){
			if(val == null){
				return false;
			}
			if(val.equals(this.value)){
				return true;
			}
			return false;
		}
	}
	
	
	/**
	 * 
	 * 租户Logo类型
	 * 
	 * @auther swing.luo
	 */
	public enum LogoType {
		
		HOME(1),//首页
		BANNER(2);//工具栏横幅
		
		private int value;
		
		LogoType(int value){
			this.value = value;
		}
		
		public int getValue() {
			return value;
		}
		
		public boolean equals(Integer val){
			if(val == null){
				return false;
			}
			if(val.equals(this.value)){
				return true;
			}
			return false;
		}
	}
}

