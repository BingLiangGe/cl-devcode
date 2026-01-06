/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.common.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import au.com.bytecode.opencsv.CSVReader;

/**
 * CSV文件操作工具类 (采用 opencsv第三方jar)
 * 
 * @author wolf.lang
 */
public class CSVUtil {
	/**
	 * 
	 * 导入CSV文件类
	 * 
	 * @param filePath 文件路径
	 * @param encoding 文件编码格式
	 * @return
	 * @throws IOException
	 */
	public static List<Map<String, Object>> importCSVFile(String filePath, String encoding) throws IOException {
		CSVReader csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), encoding));
		List<Map<String, Object>> result = null;
		try {
			result = getCSVData(csvReader);
		} finally {
			csvReader.close();
		}
		return result;
	}

	/**
	 * 
	 * @param in 文件流
	 * @param encoding 文件编码格式
	 * @return
	 * @throws IOException
	 */
	public static List<Map<String, Object>> importCSVFile(InputStream in, String encoding) throws IOException {
		CSVReader csvReader = new CSVReader(new InputStreamReader(in, encoding));
		List<Map<String, Object>> result = null;
		try {
			result = getCSVData(csvReader);
		} finally {
			csvReader.close();
		}
		return result;
	}

	/**
	 * CSV文件获得文件头
	 *
	 * @param filePath 文件路径
	 * @param encoding 文件编码格式
	 * @return
	 * @throws Exception
	 */
	public static List<String> getCSVHead(String filePath, String encoding) throws Exception {
		CSVReader csvReader = new CSVReader(new InputStreamReader(new FileInputStream(filePath), encoding));// 解决中文乱码

		List<String> csvHeadData = null;
		try {
			csvHeadData = getCSVHeadData(csvReader);
		} finally {
			csvReader.close();
		}

		return csvHeadData;
	}

	/**
	 * CSV文件获得文件头
	 *
	 * @param in 文件流
	 * @param encoding 文件编码格式
	 * @return
	 * @throws Exception
	 */
	public static List<String> getCSVHead(InputStream in, String encoding) throws Exception {
		CSVReader csvReader = new CSVReader(new InputStreamReader(in, encoding));

		List<String> csvHeadData = null;
		try {
			csvHeadData = getCSVHeadData(csvReader);
		} finally {
			csvReader.close();
		}

		return csvHeadData;
	}

	/**
	 * 从文件流中得到数据
	 * 
	 * @param csvReader csv的流
	 * @return
	 * @throws IOException
	 */
	private static List<Map<String, Object>> getCSVData(CSVReader csvReader) throws IOException {
		List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();

		List<String[]> allData = csvReader.readAll();
		String[] head = allData.get(0); // 获得文件头

		for (int i = 1, size = allData.size(); i < size; i++) { // 将数据放入map中
			HashMap<String, Object> rowData = new HashMap<String, Object>();
			String[] rowDataArr = allData.get(i);
			for (int j = 0, len = rowDataArr.length; j < len; j++) {
				rowData.put(head[j], rowDataArr[j]);
			}
			result.add(rowData);
		}
		return result;
	}

	/**
	 * 从文件流中得到头数据
	 *
	 * @param csvReader csv的流
	 * @return
	 * @throws IOException
	 */
	private static List<String> getCSVHeadData(CSVReader csvReader) throws IOException {
		List<String[]> allData = csvReader.readAll();
		String[] head = null;
		head = allData.get(0); // 获得文件头
		return Arrays.asList(head);
	}
}
