/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.client.jingguang.txtFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.client.jingguang.ftp.IFtpService;
import com.chenlai.cloud.ems.transitbill.TransitBill;
import com.chenlai.cloud.ems.util.DateUtils;

/**
 * TXT文件的写入与读取处理（包括文件上传和移动）
 * 
 * @author lance.lin
 */
@Service("txtFileOperationService")
public class TxtFileOperationServiceImpl implements ITxtFileOperationService {
	@Autowired
	private ITransitBillBGService transitBillBGService;

	@Autowired
	private IFtpService ftpService;

	@Autowired
	private ITxtBasicsPublicBGService txtBasicsPublicBGService;

	@Value("#{properties['jingguang.tenantid']}")
	private int tenantId;

	@Value("#{properties['jingguang.write.srcdirpath']}")
	private String writePath;

	@Value("#{properties['ftp.savafile.localpath']}")
	private String readpath;

	@Value("#{properties['jingguang.write.paycenter']}")
	private String payCenter;// site表所属账务中心

	@Value("#{properties['jingguang.write.destdirpath']}")
	private String writeTargetFile;

	@Value("#{properties['jingguang.read.destdirpath']}")
	private String readTargetFile;

	@Value("#{properties['jingguang.user.sitecode']}")
	private String siteCode;// user表的所属网点编号

	private static Integer status = 1;// 已上传

	@Override
	public void upLoadTxt() {
		List<TransitBill> transitBills = transitBillBGService.findTransitBill(tenantId);

		String scanType = null;
		// 创建临时扫描集合
		List<TransitBill> transitBills01 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills02 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills03 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills04 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills05 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills06 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills07 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills08 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills09 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills10 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills11 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills12 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills13 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills14 = new ArrayList<TransitBill>();
		List<TransitBill> transitBills15 = new ArrayList<TransitBill>();
		// COLLECT("01", "收件扫描"), SENDOUT("02", "发件扫描"), TOPIECEST("03", "到件扫描"), SENDPIECES("04", "派件扫描"), INSTALL("05", "装袋扫描"),
		// BAG("06","拆袋扫描"),
		// THEPROBLEM("07", "问题件扫描"), LIUBIN("08", "货件留仓扫描"), ONEMOER("10", "一票多件扫描"), TOCONFIRM("11", "到件确认扫描"), SENDOUTCONFIRM("12", "发件确认扫描 "),
		// RETURNSENDOUT("13", "退件发件扫描"), RETURNTO("14", "退件到件扫描"), ORDERSENDOUT("15", "货单发件扫描"), GOODSTO("16", "货件到件扫描");
		for (TransitBill transitBill : transitBills) {
			scanType = transitBill.getScanType();
			if (scanType.equals(TransitBill.ScanType.COLLECT.getValue())) {
				transitBills01.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.SENDOUT.getValue())) {
				transitBills02.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.TOPIECEST.getValue())) {
				transitBills03.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.SENDPIECES.getValue())) {
				transitBills04.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.INSTALL.getValue())) {
				transitBills05.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.BAG.getValue())) {
				transitBills06.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.THEPROBLEM.getValue())) {
				transitBills07.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.LIUBIN.getValue())) {
				transitBills08.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.ONEMOER.getValue())) {
				transitBills09.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.TOCONFIRM.getValue())) {
				transitBills10.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.SENDOUTCONFIRM.getValue())) {
				transitBills11.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.RETURNSENDOUT.getValue())) {
				transitBills12.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.RETURNTO.getValue())) {
				transitBills13.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.ORDERSENDOUT.getValue())) {
				transitBills14.add(transitBill);
			}
			if (scanType.equals(TransitBill.ScanType.GOODSTO.getValue())) {
				transitBills15.add(transitBill);
			}
		}
		if (transitBills01 != null && transitBills01.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills01, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills02 != null && transitBills02.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills02, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills03 != null && transitBills03.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills03, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills04 != null && transitBills04.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills04, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills05 != null && transitBills05.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills05, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills06 != null && transitBills06.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills06, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills07 != null && transitBills07.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills07, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills08 != null && transitBills08.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills08, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills09 != null && transitBills09.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills09, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills10 != null && transitBills10.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills10, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills11 != null && transitBills11.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills11, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills12 != null && transitBills12.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills12, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills13 != null && transitBills13.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills13, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills14 != null && transitBills14.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills14, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if (transitBills15 != null && transitBills15.size() > 0) {
			try {
				WriteFile.creatTxtFile(transitBills15, writePath);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		int uploadFile = ftpService.upload();// 调用FTP接口上传文件
		if (uploadFile != 0) {
			for (TransitBill transitBill : transitBills) {
				transitBill.setStatus(status);// 修改状态为已上传
			}
			// 批量增加扫描历史记录
			transitBillBGService.transitBillHistory(transitBills);
			// 删除扫描信息
			transitBillBGService.deleteTransitBill(tenantId);
			// 移走文件
			try {
				BasicFileHelper.moveDir(writePath, writeTargetFile);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	@Override
	public void downLoadTxt() {
		ftpService.downFile();
		String version = BasicFileHelper.parserVersion(readpath);
		Date updateTime = DateUtils.strToDate(version);

		// 解析人员
		List<TxtBasicsPublicBG> resultLines = BasicFileHelper.parserRY(readpath, updateTime, tenantId);
		if (resultLines != null && resultLines.size() > 0) {
			txtBasicsPublicBGService.deleteUser(tenantId);// 根据租户删除所有的用户信息
			txtBasicsPublicBGService.insertUser(resultLines);
		}

		// 解析用户
		resultLines = BasicFileHelper.parserUser(readpath, updateTime, tenantId, siteCode);
		if (resultLines != null && resultLines.size() > 0) {
			txtBasicsPublicBGService.insertUser(resultLines);
		}

		// 解析网点
		resultLines = BasicFileHelper.parserZD(readpath, updateTime, tenantId, payCenter);
		if (resultLines != null && resultLines.size() > 0) {
			txtBasicsPublicBGService.deleteSite(tenantId);
			txtBasicsPublicBGService.insertSite(resultLines);
		}

		BasicFileHelper.moveBasicFile(readpath, readTargetFile, version);// 移动基础资料文件
	}
}
