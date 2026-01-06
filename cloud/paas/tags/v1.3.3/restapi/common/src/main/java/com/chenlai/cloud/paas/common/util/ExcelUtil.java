/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.common.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFDateUtil;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * Excel操作工具类 (采用poi第三方jar)
 * 
 * @author wolf.lang
 */
public class ExcelUtil {

	private static final int DEFAULT_START_ROW = 1;// 默认起始行为 第二行(头部是第一行,头部行的下标为0)

	/**
	 * 导入Excel的方法
	 * 
	 * @param filePath 要导入的excel的路径
	 * @return 保存了excel信息的 List<Map<String,Object>> 一行就是List的一条记录，每个单元格的数据就是Map中的键值对
	 * @throws Exception
	 */

	public static List<Map<String, Object>> importExcel(String filePath) throws Exception {
		List<Map<String, Object>> excelData = null;
		Workbook workBook = WorkbookFactory.create(new File(filePath));
		try {
			excelData = getExcelData(workBook);
		} finally {
			workBook.close();
		}
		return excelData;
	}

	/**
	 * 导入Excel的方法
	 * 
	 * @param in 要导入的excel的文件流
	 * @return 保存了excel信息的 List<Map<String,Object>> 一行就是List的一条记录，每个单元格的数据就是Map中的键值对
	 * @throws Exception
	 */
	public static List<Map<String, Object>> importExcel(InputStream in) throws Exception {
		List<Map<String, Object>> excelData = null;
		Workbook workBook = WorkbookFactory.create(in);
		try {
			excelData = getExcelData(workBook);
		} finally {
			workBook.close();
		}
		return excelData;
	}

	/**
	 * 获得Excel头的方法
	 * 
	 * @param filePath Excel文件所在路径
	 * @return 包含头部信息的List<String>
	 * @throws Exception
	 */
	public static List<String> getHeader(String filePath) throws Exception {
		List<String> headerData = null;
		Workbook workBook = WorkbookFactory.create(new FileInputStream(filePath));
		try {
			headerData = getExcelHeadData(workBook);
		} finally {
			workBook.close();
		}
		return headerData;
	}

	/**
	 * 获得Excel头的方法
	 * 
	 * @param in Excel文件的流
	 * @return 包含头部信息的List<String>
	 * @throws Exception
	 */
	public static List<String> getHeader(InputStream in) throws Exception {
		List<String> headerData = null;
		Workbook workBook = WorkbookFactory.create(in);
		try {
			headerData = getExcelHeadData(workBook);
		} finally {
			workBook.close();
		}
		return headerData;
	}

	/**
	 * 解决excel类型问题，获得数值
	 * 
	 * @param cell 单元格对象
	 * @return 单元格中的对应格式的数据
	 */
	private static String getValue(Cell cell) {
		String value = "";
		if (null == cell) {
			return value;
		}
		switch (cell.getCellType()) {
		// 数值型
		case Cell.CELL_TYPE_NUMERIC:
			if (HSSFDateUtil.isCellDateFormatted(cell)) {
				// 如果是date类型则 ，获取该cell的date值
				Date date = HSSFDateUtil.getJavaDate(cell.getNumericCellValue());
				value = DateUtil.formatISODate(date);
			} else {// 纯数字
				BigDecimal big = new BigDecimal(cell.getNumericCellValue());
				value = big.toString();
				// 解决1234.0 去掉后面的.0
				if (null != value && !"".equals(value.trim())) {
					String[] item = value.split("[.]");
					if (1 < item.length && "0".equals(item[1])) {
						value = item[0];
					}
				}
			}
			break;
		// 字符串类型
		case Cell.CELL_TYPE_STRING:
			value = cell.getStringCellValue().toString();
			break;
		// 公式类型
		case Cell.CELL_TYPE_FORMULA:
			// 读公式计算值
			value = String.valueOf(cell.getNumericCellValue());
			if (value.equals("NaN")) {// 如果获取的数据值为非法值,则转换为获取字符串
				value = cell.getStringCellValue().toString();
			}
			break;
		// 布尔类型
		case Cell.CELL_TYPE_BOOLEAN:
			value = " " + cell.getBooleanCellValue();
			break;
		// 空值
		case Cell.CELL_TYPE_BLANK:
			value = "";
			break;
		// 故障
		case Cell.CELL_TYPE_ERROR:
			value = "";
			break;
		default:
			value = cell.getStringCellValue().toString();
		}
		if ("null".endsWith(value.trim())) {
			value = "";
		}
		return value;
	}

	/**
	 * 从workBook中获得 Excel头信息
	 *
	 * @param workBook
	 * @return
	 */
	private static List<String> getExcelHeadData(Workbook workBook) {
		List<String> headerData = new ArrayList<String>();
		Sheet sheet = workBook.getSheetAt(0); // 获取第一个工作薄 下标从0开始
		if (sheet == null) {
			return headerData;
		}
		Row row = sheet.getRow(0); // 第0行就是 header行
		for (int i = 0;; i++) { // 循环header行
			Cell cell = row.getCell(i);
			if (cell == null) {
				break;
			}
			headerData.add(getValue(cell));
		}
		return headerData;
	}

	/**
	 * 从workBook中获得 Excel信息
	 *
	 * @param workBook
	 * @return
	 */
	private static List<Map<String, Object>> getExcelData(Workbook workBook) {
		List<Map<String, Object>> excelData = new ArrayList<Map<String, Object>>();
		Sheet sheet = workBook.getSheetAt(0); // 获取第一个工作薄

		List<String> head = getExcelHeadData(workBook);
		int headerSize = head.size();
		// 循环工作薄，将数据进行封装
		for (int i = DEFAULT_START_ROW, lastRowNum = sheet.getLastRowNum(); i <= lastRowNum; i++) {
			Row row = sheet.getRow(i);
			if (row == null) {
				break;
			}
			boolean flag = false; // 判断这行的cell 是否有数据
			Map<String, Object> rowData = new HashMap<String, Object>();
			for (int j = 0; j < headerSize; j++) {
				Cell cell = row.getCell(j);
				String cellValue = getValue(cell);
				if (StringUtils.isNotEmpty(cellValue)) { // 为空就添加空字符串
					flag = true;
				}
				rowData.put(head.get(j), cellValue);
			}
			if (flag) { // 如果这行的cell都没有数据，就不导入这行
				excelData.add(rowData);
			}
		}
		return excelData;
	}
}
