package com.chenlai.cloud.ems.client.jingguang.txtFile;

/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.chenlai.cloud.ems.transitbill.TransitBill;

/**
 * txt文件的读写
 * 
 * @author lance.lin
 */
public class WriteFile {

	/**
	 * 
	 * 创建文本文件
	 *
	 * @param pdaNo 巴枪编号2位
	 * @param scanType 扫描类型2位
	 * @throws Exception
	 * @throws IOException
	 */
	public static String creatTxtFile(List<TransitBill> transitBills, String pathfile) throws Exception {
		String scanType = null;
		String pdaNo = null;
		SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");// 设置日期格式
		String date = df.format(new Date());// new Date()为获取当前系统时间
		String path = "";
		for (TransitBill transitBill : transitBills) {

			// 1. 拿到编号
			pdaNo = transitBill.getDeviceNo();
			scanType = transitBill.getScanType();
			// 2. 判断path路径下面有没有这个编号+时间的文件夹
			// 获取文件名
			if (scanType != null) {
				path = pathfile;
				if (scanType.equals(TransitBill.ScanType.COLLECT.getValue())) {
					path = path + pdaNo + "SJ" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.SENDOUT.getValue())) {
					path = path + pdaNo + "FJ" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.TOPIECEST.getValue())) {
					path = path + pdaNo + "DJ" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.SENDPIECES.getValue())) {
					path = path + pdaNo + "PJ" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.INSTALL.getValue())) {
					path = path + pdaNo + "ZD" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.BAG.getValue())) {
					path = path + pdaNo + "CD" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.THEPROBLEM.getValue())) {
					path = path + pdaNo + "YN" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.LIUBIN.getValue())) {
					path = path + pdaNo + "LC" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.ONEMOER.getValue())) {
					path = path + pdaNo + "YD" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.TOCONFIRM.getValue())) {
					path = path + pdaNo + "DQ" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.SENDOUTCONFIRM.getValue())) {
					path = path + pdaNo + "FQ" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.RETURNSENDOUT.getValue())) {
					path = path + pdaNo + "TF" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.RETURNTO.getValue())) {
					path = path + pdaNo + "TD" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.ORDERSENDOUT.getValue())) {
					path = path + pdaNo + "HF" + date + ".txt"; // 生成文件名
				} else if (scanType.equals(TransitBill.ScanType.GOODSTO.getValue())) {
					path = path + pdaNo + "HD" + date + ".txt"; // 生成文件名
				}
			}

			List<TransitBill> nowBills = new ArrayList<TransitBill>();
			nowBills.add(transitBill);
			// 判断文件是否存在
			File filename = new File(path);
			if (!filename.exists()) {
				try {
					filename.createNewFile();
					writeTxtFile(nowBills, filename);// 写入文件
				} catch (IOException e) {
					throw new Exception(e.getMessage());
				}
			} else {
				writeTxtFile(nowBills, filename);// 写入文件
			}

		}
		return "success";
	}

	/**
	 * 写文件 .
	 * 
	 */
	public static String writeTxtFile(List<TransitBill> transitBills, File filename) throws IOException {

		BufferedWriter bufferedWriter = null;
		String filein = "";
		String scanType = null;
		String operationDate = null;
		String goodsType = null;
		String emsType = null;
		String billCode = null;
		String siteOperator = null;
		String scanDate = null;
		String classType = null;
		Double weight = null;
		String agencyFund = null;
		String orderReceipt = null;
		String comments = null;
		String destinationCode = null;
		String transitMode = null;
		String preOrNextStation = null;
		String Weight = null;

		// 拼接内容
		for (TransitBill transitBill : transitBills) {
			StringBuffer str = new StringBuffer();
			// 扫描类型（2位）＋编号（14位）＋日期（14位）＋物品类别（1位）＋快件类型（1位）＋扫描单号（16位）+扫描人员编号（9位）
			// ＋操作日期（8位）＋班次（1位）＋重量（7位）＋代收款（8位）＋货单标识（1位）+备注（8位）+目的地（16位）＋运输方式（1位）
			scanType = transitBill.getScanType();
			operationDate = transitBill.getOperationDate();
			if (operationDate != null && !operationDate.isEmpty()) {
				operationDate = operationDate.replace("-", "");// 去除时间"-"符号
			}
			goodsType = transitBill.getGoodsType();
			emsType = transitBill.getEmsType();
			billCode = transitBill.getBillCode();
			siteOperator = transitBill.getSiteOperator();
			scanDate = transitBill.getScanDate();
			classType = transitBill.getClassType();
			weight = transitBill.getWeight();
			Weight = Double.toString(weight);
			agencyFund = transitBill.getAgencyFund();
			orderReceipt = transitBill.getOrderReceipt();
			comments = transitBill.getComments();
			destinationCode = transitBill.getDestinationCode();
			transitMode = transitBill.getTransitMode();
			preOrNextStation = transitBill.getPreOrNextStation();
			// COLLECT("01", "收件扫描"), SENDOUT("02", "发件扫描"), TOPIECEST("03", "到件扫描"), SENDPIECES("04", "派件扫描"), INSTALL("05", "装袋扫描"),
			// BAG("06","拆袋扫描"),
			// THEPROBLEM("07", "问题件扫描"), LIUBIN("08", "货件留仓扫描"), ONEMOER("10", "一票多件扫描"), TOCONFIRM("11", "到件确认扫描"), SENDOUTCONFIRM("12", "发件确认扫描 "),
			// RETURNSENDOUT("13", "退件发件扫描"), RETURNTO("14", "退件到件扫描"), ORDERSENDOUT("15", "货单发件扫描"), GOODSTO("16", "货件到件扫描");
			if (scanType == null) {
				str.append("  ");
			} else {
				str.append(scanType);
			}
			if (scanType.equals(TransitBill.ScanType.SENDOUT.getValue()) || scanType.equals(TransitBill.ScanType.TOPIECEST.getValue())
					|| scanType.equals(TransitBill.ScanType.TOCONFIRM.getValue()) || scanType.equals(TransitBill.ScanType.SENDOUTCONFIRM.getValue())
					|| scanType.equals(TransitBill.ScanType.RETURNSENDOUT.getValue()) || scanType.equals(TransitBill.ScanType.RETURNTO.getValue())
					|| scanType.equals(TransitBill.ScanType.ORDERSENDOUT.getValue()) || scanType.equals(TransitBill.ScanType.GOODSTO.getValue())
					|| scanType.equals(TransitBill.ScanType.INSTALL.getValue()) || scanType.equals(TransitBill.ScanType.COLLECT.getValue())
					|| scanType.equals(TransitBill.ScanType.SENDPIECES.getValue()) || scanType.equals(TransitBill.ScanType.BAG.getValue())) {
				if (preOrNextStation == null) {
					str.append("\t\t\t\t");
				} else {
					String space = "";
					for (int i = 0; i < (14 - preOrNextStation.length()); i++) {
						space += " ";
					}
					str.append(preOrNextStation + space);
				}
			} else if (scanType.equals(TransitBill.ScanType.THEPROBLEM.getValue())) {
				str.append("YN            ");
			} else if (scanType.equals(TransitBill.ScanType.LIUBIN.getValue())) {
				str.append("LC            ");
			} else if (scanType.equals(TransitBill.ScanType.ONEMOER.getValue())) {// 扫描主单号
				if (billCode == null) {
					str.append("\t\t\t\t");
				} else {
					String space = "";
					for (int i = 0; i < (14 - billCode.length()); i++) {
						space += " ";
					}
					str.append(billCode + space);
				}
			}

			// 日期（14位）
			if (scanDate == null) {
				str.append("\t\t\t\t");
			} else {
				String space = "";
				for (int i = 0; i < (14 - scanDate.length()); i++) {
					space += " ";
				}
				str.append(scanDate + space);
			}
			// 物品类别（1位）
			if (goodsType == null) {
				str.append(" ");
			} else {
				str.append(goodsType);
			}
			// 快件类型（1位）
			if (emsType == null) {
				str.append(" ");
			} else {
				str.append(emsType);
			}
			// 扫描单号（16位）
			if (billCode == null) {
				str.append("\t\t\t\t  ");
			} else {
				String space = "";
				for (int i = 0; i < (16 - billCode.length()); i++) {
					space += " ";
				}
				str.append(billCode + space);
			}
			// 扫描人员编号（9位）
			if (siteOperator == null) {
				str.append("         ");
			} else {
				String space = "";
				for (int i = 0; i < (9 - siteOperator.length()); i++) {
					space += " ";
				}
				str.append(siteOperator + space);
			}
			// 操作日期（8位）
			if (operationDate == null) {
				str.append("        ");
			} else {
				String space = "";
				for (int i = 0; i < (8 - operationDate.length()); i++) {
					space += " ";
				}
				str.append(operationDate + space);
			}
			// 班次（1位）
			if (classType == null) {
				str.append(" ");
			} else {
				str.append(classType);
			}
			// 重量（7位）
			if (Weight == null) {
				str.append("       ");
			} else {
				String space = "";
				for (int i = 0; i < (7 - Weight.length()); i++) {
					space += " ";
				}
				str.append(Weight + space);
			}
			// 代收款（8位）
			if (agencyFund == null) {
				str.append("        ");
			} else {
				String space = "";
				for (int i = 0; i < (8 - agencyFund.length()); i++) {
					space += " ";
				}
				str.append(agencyFund + space);
			}
			// 货单标识（1位）
			if (orderReceipt == null) {
				str.append(" ");
			} else {
				str.append(orderReceipt);
			}
			// 备注（8位）
			if (comments == null) {
				str.append("        ");
			} else {
				String space = "";
				for (int i = 0; i < (8 - comments.length()); i++) {
					space += " ";
				}
				str.append(comments + space);
			}
			// 目的地（16位）
			if (destinationCode == null) {
				str.append("\t\t\t\t  ");
			} else {
				String space = "";
				for (int i = 0; i < (8 - destinationCode.length()); i++) {
					space += " ";
				}
				str.append(destinationCode + space);
			}
			// 运输方式（1位）
			if (transitMode == null) {
				str.append(" ");
			} else {
				str.append(transitMode);
			}

			try {
				FileWriter writer = new FileWriter(filename, true);
				bufferedWriter = new BufferedWriter(writer);
				bufferedWriter.write(str.toString());
				bufferedWriter.newLine();
			} catch (IOException e1) {
				// TODO 自动生成 catch 块
				e1.printStackTrace();
			} finally {
				if (bufferedWriter != null) {
					try {
						bufferedWriter.close();
					} catch (IOException e2) {
						// TODO 自动生成 catch 块
						e2.printStackTrace();
					}
				}
			}
		}
		return filein;
	}
}
