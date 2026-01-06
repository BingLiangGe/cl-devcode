package com.chenlai.cloud.ems.exportscan;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.ems.collectbill.CollectBill;
import com.chenlai.cloud.ems.collectbill.ICollectBillService;
import com.chenlai.cloud.ems.entity.StaticExchangeEntity;
import com.chenlai.cloud.ems.signbill.ISignBillService;
import com.chenlai.cloud.ems.signbill.SignBill;
import com.chenlai.cloud.ems.transitbill.ITransitBillService;
import com.chenlai.cloud.ems.transitbill.TransitBill;
import com.chenlai.cloud.ems.util.CacheUtils;
import com.chenlai.cloud.ems.util.ResultMapUtils;

/**
 * 扫描记录类
 * 
 * @author jerry.chen
 */
@RestController
public class ExportScanController {

	@Autowired
	private ISignBillService signBillService;

	@Autowired
	private ICollectBillService collectBillService;

	@Autowired
	private ITransitBillService transitBillService;

	private static final String SIGN_BILL = "sign";

	private static final String COLLECT_BILL = "collect";

	private static final String TRANSIT_BILL = "transit";

	private static final String EXPORT_SUCCESS = "导出成功";

	private static final String EXPORT_FILE_EXCEPTION = "写入文件异常";

	private static final String EXPORT_UPDATE_EXCEPTION = "更新导出状态异常";

	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Value("#{properties['export.path']}")
	private String exportPath;

	/**
	 * 导出扫描记录
	 * 
	 * (扫描记录一条条写入文本文件，当其中有 一条写入发生IO异常时，也能正常写入, 写入后将更新数据库中的导出状态)
	 *
	 * @param entity 交互对象，JSLET自动封装
	 *
	 * @return StaticExchangeEntity<ExportScanModel>
	 */
	@RequestMapping(value = "/exportscan/export", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportScanModel> exportScan(@RequestBody StaticExchangeEntity<ExportScanModel> entity, HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("导出扫描记录");
		}

		StaticExchangeEntity<ExportScanModel> resp = new StaticExchangeEntity<ExportScanModel>();
		List<ExportScanModel> models = entity.getMain();
		FileWriter wr = null;
		int tenantId = CacheUtils.getTenantId(request);
		StringBuffer errMsg = new StringBuffer();
		try {
			wr = new FileWriter(exportPath + System.currentTimeMillis() + ".txt");
			StringBuffer txtField = new StringBuffer();
			for (ExportScanModel model : models) {

				txtField.append(model.getBill()).append(";").append(model.getType()).append(";").append(model.getSnNumber()).append(";")
						.append(model.getUserName()).append(";").append(model.getSiteName()).append(";").append(model.getDateTime()).append(";")
						.append("\r\n");

				try {
					if (log.isInfoEnabled()) {
						log.info("写入TXT文件");
					}
					// 写入文件
					wr.write(txtField.toString());
					// 强制写入
					wr.flush();
					// 更新导出状态
					if (log.isInfoEnabled()) {
						log.info("更新扫描记录导出状态");
					}
					updateExportStatus(tenantId, model.getScanType(), model.getBill(), model.getStatus(), EXPORT_SUCCESS);
					// 清空字符
					txtField.delete(0, txtField.length() - 1);
				} catch (IOException e) {
					log.error("写入TXT文件异常" + txtField, e);
					errMsg.append(model.getBill()).append(",");
					updateExportStatus(tenantId, model.getScanType(), model.getBill(), 2, EXPORT_FILE_EXCEPTION);
				} catch (Exception e) {
					log.error("更新导出状态异常" + txtField, e);
					errMsg.append(model.getBill()).append(",");
					updateExportStatus(tenantId, model.getScanType(), model.getBill(), 2, EXPORT_UPDATE_EXCEPTION);
				}
			}
			try {
				if (log.isInfoEnabled()) {
					log.info("关闭文件写入流");
				}
				wr.close();
			} catch (IOException e) {
				log.error("关闭文件流异常" + e.getMessage(), e);
			}
		} catch (IOException e1) {
			// 创建导入文件失败
			log.error("创建导入文件失败");
			errMsg.append("同步失败");
			updateExportStatusList(tenantId, models);
		}

		if (errMsg.length() > 0) {
			resp.setErrorCode("SyncError");
			String err = errMsg.toString();
			if (errMsg.toString().contains(",")) {
				err = "单号为" + errMsg.substring(0, errMsg.length() - 1) + "同步失败";
			}
			resp.setErrorMessage(err);
		}
		return resp;
	}

	/**
	 * 2015-03-30 业务更改为：在第一次查询exportscan.html页面时，要查询未上传和异常的所有记录 status=0，2 显示未上传和异常记录
	 * 
	 * @return StaticExchangeEntity<ExportScanModel>
	 */
	@RequestMapping(value = "/exportscan/query", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportScanModel> showExportScan(@RequestBody StaticExchangeEntity<ExportScanModel> entity, HttpServletRequest request) {

		StaticExchangeEntity<ExportScanModel> resp = new StaticExchangeEntity<ExportScanModel>();
		int status = (Integer) entity.getSimpleCriteria().get("status");

		if (log.isInfoEnabled()) {
			log.info("查询扫描记录 status = " + status);
		}

		int tenantId = CacheUtils.getTenantId(request);
		resp.setMain(getExportScanByStatusForUnuploadAndError(tenantId, 0));// 查询query时，status=0的数据 和 查询query时，status=2的数据
		// resp.setMain(getExportScanByStatusForException(tenantId, 2));//
		// resp.setMain(getExportScanByStatus(tenantId, 2));
		return resp;
	}

	/**
	 * 显示异常记录 当exportscan.html中切换到“异常”页面时， 传status=2的数据
	 * 
	 * @param status :0：未上传;1：已上传;2：上传出错;
	 * 
	 * @return StaticExchangeEntity<ExportScanModel>
	 */
	@RequestMapping(value = "/exportscan/queryException", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportScanModel> showExportScanException(@RequestBody StaticExchangeEntity<ExportScanModel> entity,
			HttpServletRequest request) {

		StaticExchangeEntity<ExportScanModel> resp = new StaticExchangeEntity<ExportScanModel>();
		int status = (Integer) entity.getSimpleCriteria().get("status");

		if (log.isInfoEnabled()) {
			log.info("查询扫描记录 status = " + status);
		}

		int tenantId = CacheUtils.getTenantId(request);
		resp.setMain(getExportScanByStatusForException(tenantId, 2));
		// resp.setMain(getExportScanByStatus(tenantId, 2));
		return resp;
	}

	/**
	 * 统计未上传和异常的数据总数
	 */
	@RequestMapping(value = "/exportscan/statistical", method = RequestMethod.POST)
	public Map<String, Object> statistical(HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("统计扫描记录");
		}

		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		int tenantId = CacheUtils.getTenantId(request);

		// 未上传的数据总数 status=0
		int sumUnupload = getExportScanByStatus(tenantId, 0).size();
		// 异常数据总数
		int sumError = getExportScanByStatusForStatic(tenantId, 2).size();

		jsonMap.put("st0", sumUnupload + sumError);// 统计status=0+2的未导出的数据
		jsonMap.put("st1", sumError);// 统计status=2的异常数据
		jsonMap.put("st2", getRepeatScan(request).getMain().size());// 重复数据，重复数据需要单独查询
		return jsonMap;
	}

	/**
	 * 显示重复扫描 , 根据以下字段 尽可能的确定重复记录
	 * 
	 * @return List<ExportScanModel>
	 */
	@RequestMapping(value = "/exportscan/repeat", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportScanModel> getRepeatScan(HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("查询重复扫描记录");
		}

		StaticExchangeEntity<ExportScanModel> resp = new StaticExchangeEntity<ExportScanModel>();
		int tenantId = CacheUtils.getTenantId(request);

		List<SignBill> signBillList = signBillService.getRepeatSignBill(tenantId);
		List<CollectBill> collectBillList = collectBillService.getRepeatCollectBill(tenantId);
		List<TransitBill> transitBillList = transitBillService.getRepeatTransitBill(tenantId);

		resp.setMain(getModelList(signBillList, collectBillList, transitBillList, tenantId));
		return resp;
	}

	/**
	 * 统计操作时 显示未上传记录(揽件、签收、扫描) status=0
	 * 
	 * @return List<ExportScanModel>
	 */
	private List<ExportScanModel> getExportScanByStatus(int tenantId, int status) {
		// 封装签收扫描记录
		// status=0
		List<SignBill> signBillList = signBillService.getSignBillByStatus(tenantId, status);
		// 封装揽件扫描记录
		// status=0
		List<CollectBill> collectBillList = collectBillService.getCollectBillByStatus(tenantId, status);
		// 封装扫描记录
		// status=0
		List<TransitBill> transitBillList = transitBillService.getTransitBillByStatus(tenantId, status);

		// 封装成一个List
		return getModelList(signBillList, collectBillList, transitBillList, tenantId);
	}

	/**
	 * 显示未上传和异常的记录(揽件、签收、扫描) status=0,2
	 * 
	 * @return List<ExportScanModel>
	 */
	private List<ExportScanModel> getExportScanByStatusForUnuploadAndError(int tenantId, int status) {
		// 封装签收扫描记录
		// status=0
		List<SignBill> signBillList = signBillService.getSignBillByStatus(tenantId, status);

		// status=2
		List<SignBill> signBillList2 = signBillService.getSignBillByStatusForException(tenantId, 2);

		// 封装揽件扫描记录
		// status=0
		List<CollectBill> collectBillList = collectBillService.getCollectBillByStatus(tenantId, status);

		// status=2
		List<CollectBill> collectBillList2 = collectBillService.getCollectBillByStatusForException(tenantId, 2);

		// 封装扫描记录
		// status=0
		List<TransitBill> transitBillList = transitBillService.getTransitBillByStatus(tenantId, status);

		// status=2
		List<TransitBill> transitBillList2 = transitBillService.getTransitBillByStatusForException(tenantId, 2);

		return getModelListForScan(signBillList, collectBillList, transitBillList, signBillList2, collectBillList2, transitBillList2, tenantId);
	}

	/**
	 * 显示异常记录(揽件、签收、扫描) 传status=2的数据
	 * 
	 * @return List<ExportScanModel>
	 */
	private List<ExportScanModel> getExportScanByStatusForException(int tenantId, int status) {
		// 封装签收扫描记录
		List<SignBill> signBillList = signBillService.getSignBillByStatusForException(tenantId, status);
		// 封装揽件扫描记录
		List<CollectBill> collectBillList = collectBillService.getCollectBillByStatusForException(tenantId, status);
		// 封装扫描记录
		List<TransitBill> transitBillList = transitBillService.getTransitBillByStatusForException(tenantId, status);
		return getModelList(signBillList, collectBillList, transitBillList, tenantId);
	}

	/**
	 * 统计异常记录(揽件、签收、扫描) error表中的status=2
	 *
	 * @param status 0：未上传； 1：已上传 2：上传出错；
	 * 
	 * @return List<ExportScanModel>
	 */
	private List<ExportScanModel> getExportScanByStatusForStatic(int tenantId, int status) {
		// 封装签收扫描记录
		// status=2
		List<SignBill> signBillList = signBillService.getSignBillByStatusForStatic(tenantId, status);
		// 封装揽件扫描记录
		// status=2
		List<CollectBill> collectBillList = collectBillService.getCollectBillByStatusForStatic(tenantId, status);
		// 封装扫描记录
		// status=2
		List<TransitBill> transitBillList = transitBillService.getTransitBillByStatusForStatic(tenantId, status);
		return getModelList(signBillList, collectBillList, transitBillList, tenantId);
	}

	/**
	 * 
	 * 批量更新导出状态
	 *
	 * @param models - 扫描记录集合
	 */
	private void updateExportStatusList(int tenantId, List<ExportScanModel> models) {
		for (ExportScanModel model : models) {
			updateExportStatus(tenantId, model.getScanType(), model.getBill(), 2, EXPORT_FILE_EXCEPTION);
		}
	}

	/**
	 * 同步数据的操作
	 * 
	 * @param tenantId
	 * @param type
	 * @param billcode
	 * @param status
	 * @param info
	 */
	private void updateExportStatus(int tenantId, String type, String billcode, int status, String info) {
		if (SIGN_BILL.equals(type)) {
			try {
				// 处理未上传状态为0的记录
				if (status == 0) {
					// 根据tenantId,status=0,billcode查询signbill表中的数据
					List<SignBill> unUnploadedSignBills = signBillService.getSignBillByBillCodeAndStatusAndTenantId(tenantId, status, billcode);
					// 事务控制
					signBillService.insertAndDeleteSignBill(unUnploadedSignBills);

				} else {
					List<SignBill> signBillErrorByStatus = signBillService.getSignBillErrorByBillCodeAndStatusAndTenantId(tenantId, status, billcode);
					// 事务控制
					signBillService.deleteAndInsertSignBill(signBillErrorByStatus);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		} else if (COLLECT_BILL.equals(type)) {
			try {

				// 处理未上传状态为0的记录
				if (status == 0) {
					// 根据tenantId,status=0,billcode查询collectbill表中的数据
					List<CollectBill> unUnploadedCollectBill = collectBillService.getCollectBillByBillCodeAndStatusAndTenantId(tenantId, status,
							billcode);
					// 事务控制
					collectBillService.insertAndDeleteCollectBill(unUnploadedCollectBill);
				} else {
					List<CollectBill> collectBillErrorByStatus = collectBillService.getCollectBillErrorByBillCodeAndStatusAndTenantId(tenantId,
							status, billcode);
					// 事务控制
					collectBillService.deleteAndInsertCollectBill(collectBillErrorByStatus);

				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else if (TRANSIT_BILL.equals(type)) {

			try {
				if (status == 0) {
					// 根据tenantId,status=0,billcode查询collectbill表中的数据
					List<TransitBill> unUnploadedTransitBill = transitBillService.getTransitBillByBillCodeAndStatusAndTenantId(tenantId, status,
							billcode);
					// 事务控制
					transitBillService.insertAndDeleteTransitBill(unUnploadedTransitBill);

				} else {
					List<TransitBill> transitBillErrorByStatus = transitBillService.getTransitBillErrorByBillCodeAndStatusAndTenantId(tenantId,
							status, billcode);
					// 事务控制
					transitBillService.deleteAndInsertTransitBill(transitBillErrorByStatus);

				}

			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

	/**
	 * 
	 * 将所有从数据库中查出的记录封装在一个modelList中
	 * 
	 * @param signBillList 签收扫描记录
	 * @param collectBillList 揽件扫描记录
	 * @param transitBillList 扫描记录
	 * @return List<ExportScanModel>
	 */
	private List<ExportScanModel> getModelList(List<SignBill> signBillList, List<CollectBill> collectBillList, List<TransitBill> transitBillList,
			int tenantId) {
		List<ExportScanModel> modelList = new ArrayList<ExportScanModel>();
		ExportScanModel model = null;
		if (signBillList != null && signBillList.size() > 0) {
			for (SignBill signBill : signBillList) {
				modelList.add(getSignBillModel(signBill, model, tenantId));
			}
		}
		if (collectBillList != null && collectBillList.size() > 0) {
			for (CollectBill cb : collectBillList) {
				modelList.add(getCollectBillModel(cb, model, tenantId));
			}
		}
		if (transitBillList != null && transitBillList.size() > 0) {
			for (TransitBill tb : transitBillList) {
				modelList.add(getTransitBillModel(tb, model, tenantId));
			}
		}
		return modelList;
	}

	/**
	 * 
	 * 将所有从数据库中查出的记录封装在一个modelList中
	 * 
	 * @param signBillList 签收扫描记录
	 * @param collectBillList 揽件扫描记录
	 * @param transitBillList 扫描记录
	 * @return List<ExportScanModel>
	 */
	private List<ExportScanModel> getModelListForScan(List<SignBill> signBillList, List<CollectBill> collectBillList,
			List<TransitBill> transitBillList, List<SignBill> signBillListForScan, List<CollectBill> collectBillListForScan,
			List<TransitBill> transitBillListForScan, int tenantId) {
		List<ExportScanModel> modelList = new ArrayList<ExportScanModel>();
		ExportScanModel model = null;

		// signBillList中包括所有0的数据，可能有重复数据
		// 查出重复的数据
		List<SignBill> duplicateDateListForSignBill = getDuplicateDateForSignBill(tenantId);

		signBillList.removeAll(duplicateDateListForSignBill);
		signBillList.addAll(duplicateDateListForSignBill);

		if (signBillList != null && signBillList.size() > 0) {
			for (SignBill signBill : signBillList) {
				modelList.add(getSignBillModel(signBill, model, tenantId));
			}
		}

		if (signBillListForScan != null && signBillListForScan.size() > 0) {
			for (SignBill signBill : signBillListForScan) {
				modelList.add(getSignBillModel(signBill, model, tenantId));
			}
		}

		// collectBillList中包括所有0的数据，可能有重复数据
		// 查出重复的数据
		List<CollectBill> duplicateDateListForCollectionBill = getDuplicateDateForCollectionBill(tenantId);

		collectBillList.removeAll(duplicateDateListForCollectionBill);
		collectBillList.addAll(duplicateDateListForCollectionBill);

		if (collectBillList != null && collectBillList.size() > 0) {
			for (CollectBill cb : collectBillList) {
				modelList.add(getCollectBillModel(cb, model, tenantId));
			}
		}

		if (collectBillListForScan != null && collectBillListForScan.size() > 0) {
			for (CollectBill cb : collectBillListForScan) {
				modelList.add(getCollectBillModel(cb, model, tenantId));
			}
		}

		// transitBillList中包括所有0的数据，可能有重复数据
		// 查出重复的数据
		List<TransitBill> duplicateDateListForTransitBill = getDuplicateDateForTransitBill(tenantId);

		transitBillList.removeAll(duplicateDateListForTransitBill);
		transitBillList.addAll(duplicateDateListForTransitBill);

		if (transitBillList != null && transitBillList.size() > 0) {
			for (TransitBill tb : transitBillList) {
				modelList.add(getTransitBillModel(tb, model, tenantId));
			}
		}

		if (transitBillListForScan != null && transitBillListForScan.size() > 0) {
			for (TransitBill tb : transitBillListForScan) {
				modelList.add(getTransitBillModel(tb, model, tenantId));
			}
		}

		return modelList;
	}

	/**
	 * 查出重复的数据
	 */
	public List<SignBill> getDuplicateDateForSignBill(int tenantId) {
		return signBillService.getRepeatSignBill(tenantId);
	}

	public List<CollectBill> getDuplicateDateForCollectionBill(int tenantId) {
		return collectBillService.getRepeatCollectBill(tenantId);
	}

	public List<TransitBill> getDuplicateDateForTransitBill(int tenantId) {
		return transitBillService.getRepeatTransitBill(tenantId);
	}

	/**
	 * 
	 * 查询签收扫描记录，并封装在自定义model中
	 *
	 * @param signBill 签收扫描实体
	 * @param model 需要封装的对象
	 * @return ExportScanModel
	 */
	private ExportScanModel getSignBillModel(SignBill signBill, ExportScanModel model, int tenantId) {
		model = new ExportScanModel();
		// model = new ExportScanModel();
		model.setBill(signBill.getBillCode());
		model.setType("签收扫描");
		model.setScanType(SIGN_BILL);
		model.setSnNumber(signBill.getDeviceNo());
		model.setDateTime(signBill.getCreateDate());
		model.setComments(signBill.getComments());
		model.setUserName(signBill.getUserName());
		model.setSiteName(signBill.getSiteName());
		model.setStatus(signBill.getStatus());
		return model;
	}

	/**
	 * 
	 * 查询揽件扫描记录，并封装在自定义model中
	 *
	 * @param collectBill 揽件扫描实体
	 * @param model 需要封装的对象
	 * @return ExportScanModel
	 */
	private ExportScanModel getCollectBillModel(CollectBill collectBill, ExportScanModel model, int tenantId) {
		model = new ExportScanModel();
		model.setBill(collectBill.getBillCode());
		model.setType("揽件扫描");
		model.setScanType(COLLECT_BILL);
		model.setSnNumber(collectBill.getDeviceNo());
		model.setDateTime(collectBill.getCollectDate());
		model.setComments(collectBill.getComments());
		model.setUserName(collectBill.getUserName());
		model.setSiteName(collectBill.getSiteName());
		model.setStatus(collectBill.getStatus());
		return model;
	}

	/**
	 * 
	 * 查询扫描记录，并封装在自定义model中
	 *
	 * @param transitBill 扫描实体
	 * @param model 需要封装的对象
	 * @return ExportScanModel
	 */
	private ExportScanModel getTransitBillModel(TransitBill transitBill, ExportScanModel model, int tenantId) {
		model = new ExportScanModel();
		model.setBill(transitBill.getBillCode());
		model.setType("扫描");
		model.setScanType(TRANSIT_BILL);
		model.setSnNumber(transitBill.getDeviceNo());
		model.setDateTime(transitBill.getScanDate());
		model.setComments(transitBill.getComments());
		model.setUserName(transitBill.getUserName());
		model.setSiteName(transitBill.getSiteName());
		model.setStatus(transitBill.getStatus());
		return model;
	}

	public static void main(String[] args) {
		List<SignBill> list = new ArrayList<SignBill>();
		List<SignBill> listD = new ArrayList<SignBill>();

		SignBill s = new SignBill();
		s.setTenantId(1);
		s.setBillCode("123456789");
		s.setSignName("拍照签收");
		s.setSiteCode("S1000");
		s.setStaffCode("10099");
		s.setCreateDate("20150212103428");
		s.setDeviceNo("868329001000649");
		s.setPhotoGraph("1");
		s.setStatus(0);
		s.setComments("s导出未成功");

		SignBill s1 = new SignBill();
		s1.setTenantId(1);
		s1.setBillCode("123456789");
		s1.setSignName("拍照签收");
		s1.setSiteCode("S1000");
		s1.setStaffCode("10099");
		s1.setCreateDate("20150212103428");
		s1.setDeviceNo("868329001000649");
		s1.setPhotoGraph("1");
		s1.setStatus(0);
		s1.setComments("s导出未成功");

		SignBill s2 = new SignBill();
		s2.setTenantId(1);
		s2.setBillCode("123456789");
		s2.setSignName("拍照签收");
		s2.setSiteCode("S1000");
		s2.setStaffCode("10099");
		s2.setCreateDate("20150212103428");
		s2.setDeviceNo("868329001000649");
		s2.setPhotoGraph("1");
		s2.setStatus(0);
		s2.setComments("s导出未成功");

		list.add(s);
		list.add(s1);
		list.add(s2);

		SignBill ss = new SignBill();
		ss.setTenantId(1);
		ss.setBillCode("123456789");
		ss.setSignName("拍照签收");
		ss.setSiteCode("S1000");
		ss.setStaffCode("10099");
		ss.setCreateDate("20150212103428");
		ss.setDeviceNo("868329001000649");
		ss.setPhotoGraph("1");
		ss.setStatus(0);
		ss.setComments("s导出未成功");

		listD.add(ss);

		list.removeAll(listD);

		System.out.println(list.size());
	}

}
