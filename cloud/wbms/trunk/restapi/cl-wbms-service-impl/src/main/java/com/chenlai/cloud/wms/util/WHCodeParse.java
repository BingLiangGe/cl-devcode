/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.util;

import org.apache.commons.lang.StringUtils;

/**
 * 解析库位号（wareHouseCode）
 * 
 * @author swing.luo
 */
public class WHCodeParse {

	/**
	 * 仓库 索引
	 */
	private final int CHANGKU_INDEX = 1;

	/**
	 * 区域的索引
	 */
	private final int QUYU_INDEX = 2;

	/**
	 * 库区的索引
	 */
	private final int KUQU_INDEX = 3;

	/**
	 * 巷道的索引
	 */
	private final int XIANGDAO_INDEX = 5;

	/**
	 * 排的索引
	 */
	private final int ROW_INDEX = 7;

	/**
	 * 列的索引
	 */
	private final int COLUMN_INDEX = 9;

	public String wareHouseCode;

	/**
	 * 
	 * 解析库位号
	 *
	 * @param wareHouseCode 库位号
	 * @return
	 */
	public static WHCodeParse parse(String wareHouseCode) {
		return new WHCodeParse(wareHouseCode);
	}

	/**
	 * 
	 * 解析库位编号
	 *
	 * @param wareHouseCode 库位编号 如 I1203040506
	 */
	private WHCodeParse(String wareHouseCode) {
		this.wareHouseCode = wareHouseCode;
	}

	/**
	 *
	 * 获取仓库编号 如 :库位号I1203040506
	 * 
	 * @return 返回 I
	 */
	public String getChangKu() {
		if (wareHouseCode.length() < CHANGKU_INDEX) {
			return null;
		}
		return StringUtils.left(wareHouseCode, CHANGKU_INDEX);
	}

	/**
	 *
	 * 获取区域编号 如 :库位号I1203040506
	 *
	 * @return 返回 I1
	 */
	public String getQuYu() {
		if (wareHouseCode.length() < QUYU_INDEX) {
			return null;
		}
		return StringUtils.left(wareHouseCode, QUYU_INDEX);
	}

	/**
	 *
	 * 获取库区编号 如 :库位号I1203040506
	 *
	 * @return 返回 I12
	 */
	public String getKuQu() {
		if (wareHouseCode.length() < KUQU_INDEX) {
			return null;
		}
		return StringUtils.left(wareHouseCode, KUQU_INDEX);
	}

	/**
	 *
	 * 获取巷道编号 如 :库位号I1203040506
	 *
	 * @return 返回 I1203
	 */
	public String getXiangDao() {
		if (wareHouseCode.length() < XIANGDAO_INDEX) {
			return null;
		}
		return StringUtils.left(wareHouseCode, XIANGDAO_INDEX);
	}

	/**
	 *
	 * 获取排编号 如 :库位号I1203040506
	 *
	 * @return 返回 I120304
	 */
	public String getRow() {
		if (wareHouseCode.length() < ROW_INDEX) {
			return null;
		}
		return StringUtils.left(wareHouseCode, ROW_INDEX);
	}

	/**
	 *
	 * 获取列编号 如 :库位号I1203040506
	 *
	 * @return 返回 I12030405
	 */
	public String getColumn() {
		if (wareHouseCode.length() < COLUMN_INDEX) {
			return null;
		}
		return StringUtils.left(wareHouseCode, COLUMN_INDEX);
	}

	public static void main(String[] args) {
		String wareHouseCode = "I1203040506";
		WHCodeParse parse = WHCodeParse.parse(wareHouseCode);
		System.out.println(parse.getChangKu());
		System.out.println(parse.getQuYu());
		System.out.println(parse.getKuQu());
		System.out.println(parse.getXiangDao());
		System.out.println(parse.getRow());
		System.out.println(parse.getColumn());
	}
}
