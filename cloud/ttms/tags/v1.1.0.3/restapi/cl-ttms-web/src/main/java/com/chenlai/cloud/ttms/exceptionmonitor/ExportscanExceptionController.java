package com.chenlai.cloud.ttms.exceptionmonitor;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.staff.entity.Staff;
import com.chenlai.cloud.paas.staff.service.IStaffService;
import com.chenlai.cloud.tms.pdascan.IPdaScanService;
import com.chenlai.cloud.tms.pdascan.TtPdaBillScan;
import com.chenlai.cloud.tms.pdascan.TtPdaSignScan;
import com.chenlai.cloud.ttms.express.entity.ExportScanModel;
import com.chenlai.cloud.ttms.express.entity.SignBill;
import com.chenlai.cloud.ttms.express.entity.TransitBill;
import com.chenlai.cloud.ttms.express.service.ISignBillService;
import com.chenlai.cloud.ttms.express.service.ITransitBillService;
import com.chenlai.cloud.ttms.utils.ResultMapUtils;

/**
 * 异常数据监控控制器类
 * 
 * @author gavinZhou
 *
 */
@RestController
public class ExportscanExceptionController {
	private Logger log = LoggerFactory.getLogger(ExportscanExceptionController.class);

	@Autowired
	private ISignBillService signBillService;

	@Autowired
	private IStaffService staffService;

	@Autowired
	private ITransitBillService transitBillService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IPdaScanService pdaScanService;

	/**
	 * 上传出错状态
	 */
	private static final int EXCEPTION_STATUS = 2;

	/**
	 * 未上传
	 */
	private static final int NOT_UPLOAD_STATUS = 0;

	/**
	 * 已上传
	 */
	private static final int SUCCESS_UPLOAD_STATUS = 1;

	/**
	 * 签收类型
	 */
	private static final String SIGN_BILL_TYPE = "sign";

	/**
	 * 扫描类型
	 */
	private static final String TRANSIT_BILL_TYPE = "transit";

	private static SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	@Value("#{properties['upload.max.size']}")
	private String uploadMaxSize;

	/**
	 * 上传扫描签收记录
	 * 
	 * @param entity
	 * @param request
	 * @author gavinzhou
	 * @return
	 */
	@RequestMapping(value = "/exportscan/export", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportScanModel> exportScan(@RequestBody StaticExchangeEntity<ExportScanModel> entity, HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("上传签收扫描记录");
		}
		StaticExchangeEntity<ExportScanModel> resp = new StaticExchangeEntity<ExportScanModel>();
		List<ExportScanModel> models = entity.getMain();
		Map<String, Integer> signBillMaps = new HashMap<String, Integer>();
		Map<String, Integer> transitBillMaps = new HashMap<String, Integer>();
		try {
			Integer tenantId = getTenantIdForRedis(request);
			// 过滤重复数据
			for (ExportScanModel model : models) {
				String sbStr = model.getTenantId() + ":" + model.getOrderNo() + ":" + model.getBranchCode();
				if (SIGN_BILL_TYPE.equals(model.getBusinessType())) {
					if (!signBillMaps.containsKey(sbStr)) {
						signBillMaps.put(sbStr, model.getId());
					}
				} else if (TRANSIT_BILL_TYPE.equals(model.getBusinessType())) {
					if (!transitBillMaps.containsKey(sbStr)) {
						transitBillMaps.put(sbStr, model.getId());
					}
				}
			}
			// 存放签收表的唯一id
			List<Integer> signBillIds = new ArrayList<Integer>();
			if (!signBillMaps.isEmpty()) {
				for (Entry<String, Integer> entry : signBillMaps.entrySet()) {
					signBillIds.add(entry.getValue());
				}
			}
			// 存放扫描表的唯一id
			List<Integer> transitBillIds = new ArrayList<Integer>();
			if (!transitBillMaps.isEmpty()) {
				for (Entry<String, Integer> entry : transitBillMaps.entrySet()) {
					transitBillIds.add(entry.getValue());
				}
			}
			// 根据唯一id去签收表和扫描表中查询数据
			List<TtPdaSignScan> signBills = signBillService.findByIds(tenantId, signBillIds);
			List<TtPdaBillScan> transitBills = transitBillService.findByIds(tenantId, transitBillIds);
			// 上传数据最大条数限制
			int upMaxSize = Integer.parseInt(uploadMaxSize);
			boolean upMark = true;
			if (!signBills.isEmpty() && signBills.size() > upMaxSize) {
				int sigCount = getCount(signBills, upMaxSize);
				List<TtPdaSignScan> subSignList = null;
				for (int i = 0; i < sigCount; i++) {
					if (i == sigCount - 1) {
						subSignList = signBills.subList(i * upMaxSize, signBills.size());
					} else {
						subSignList = signBills.subList(i * upMaxSize, (i * upMaxSize) + upMaxSize);
					}
					// 调用接口上传数据
					upMark = pdaScanService.savePdaSignScan(subSignList);
					if (!upMark) {
						resp.setErrorCode("SyncError");
						resp.setErrorMessage("同步失败,请联系管理员！");
						return resp;
					} else {
						// 上传成功，修改状态为已上传
						List<Integer> subSigIds = new ArrayList<Integer>();
						for (int j = 0; j < subSignList.size(); j++) {
							subSigIds.add(subSignList.get(j).getSignBillId());
						}
						signBillService.updateSignBillStatusByIds(tenantId, SUCCESS_UPLOAD_STATUS, subSigIds);
					}
				}
			} else if (signBills != null && signBills.size() > 0) {
				// 调用接口上传数据
				upMark = pdaScanService.savePdaSignScan(signBills);
				if (!upMark) {
					resp.setErrorCode("SyncError");
					resp.setErrorMessage("同步失败,请联系管理员！");
					return resp;
				} else {
					// 上传成功，修改状态为已上传
					signBillService.updateSignBillStatusByIds(tenantId, SUCCESS_UPLOAD_STATUS, signBillIds);
				}
			}
			if (!transitBills.isEmpty() && transitBills.size() > upMaxSize) {
				int transitCount = getCount(transitBills, upMaxSize);
				List<TtPdaBillScan> subTransitBills = null;
				for (int i = 0; i < transitCount; i++) {
					if (i == transitCount - 1) {
						subTransitBills = transitBills.subList(i * upMaxSize, transitBills.size());
					} else {
						subTransitBills = transitBills.subList(i * upMaxSize, (i * upMaxSize) + upMaxSize);
					}
					// 调用接口上传数据
					upMark = pdaScanService.savePdaBillScan(subTransitBills);
					if (!upMark) {
						resp.setErrorCode("SyncError");
						resp.setErrorMessage("同步失败,请联系管理员！");
						return resp;
					} else {
						// 上传成功，修改状态为已上传
						List<Integer> subTransitIds = new ArrayList<Integer>();
						for (int j = 0; j < subTransitBills.size(); j++) {
							subTransitIds.add(Integer.parseInt(subTransitBills.get(j).getTransitBillId()));
						}
						transitBillService.updateTransitBillStatusByIds(tenantId, SUCCESS_UPLOAD_STATUS, subTransitIds);
					}
				}
			} else if (transitBills != null && transitBills.size() > 0) {
				// 调用接口上传数据
				upMark = pdaScanService.savePdaBillScan(transitBills);
				if (!upMark) {
					resp.setErrorCode("SyncError");
					resp.setErrorMessage("同步失败,请联系管理员！");
					return resp;
				} else {
					// 上传成功，修改状态为已上传
					transitBillService.updateTransitBillStatusByIds(tenantId, SUCCESS_UPLOAD_STATUS, transitBillIds);
				}
			}
		} catch (Exception e) {
			log.error("同步数据出现异常", e);
			resp.setErrorCode("SyncError");
			resp.setErrorMessage("同步失败,请联系管理员！");
		}
		return resp;
	}

	/**
	 * 计算集合拆分个数
	 * 
	 * @param list
	 * @param uploadMaxSize
	 * @return
	 */
	private <T> int getCount(List<T> list, int uploadMaxSize) {
		int count = 0;
		if (null != list && !list.isEmpty()) {
			if (list.size() % uploadMaxSize != 0) {
				count = (list.size() / uploadMaxSize) + 1;
			} else {
				count = list.size() / uploadMaxSize;
			}
		}
		return count;
	}

	/**
	 * 统计未上传和异常的数据总数
	 */
	@RequestMapping(value = "/exportscan/statistical", method = RequestMethod.POST)
	public Map<String, Object> signbillStatistical(HttpServletRequest request) {

		if (log.isInfoEnabled()) {
			log.info("统计异常数据");
		}

		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		Integer tenantId = getTenantIdForRedis(request);
		// 未上传的数据总数 status=0
		int sumSignUnupload = signBillService.getSignBillByStatus(tenantId, NOT_UPLOAD_STATUS).size();
		int sumTransitUnupload = transitBillService.getTransitBillByStatus(tenantId, NOT_UPLOAD_STATUS).size();
		// 异常数据总数
		int sumSignError = signBillService.getSignBillByStatus(tenantId, EXCEPTION_STATUS).size();
		int sumTransitError = transitBillService.getTransitBillByStatus(tenantId, EXCEPTION_STATUS).size();
		// 重复记录
		int sumSignRepeat = signBillService.getRepeatSignBill(tenantId, SUCCESS_UPLOAD_STATUS).size();
		int sumTranRepeat = transitBillService.getRepeatTransitBill(tenantId, SUCCESS_UPLOAD_STATUS).size();
		jsonMap.put("st0", sumSignUnupload + sumTransitUnupload);// 统计status=0+2的未导出的数据
		jsonMap.put("st1", sumSignError + sumTransitError);// 统计status=2的异常数据
		jsonMap.put("st2", sumSignRepeat + sumTranRepeat);// 重复数据，重复数据需要单独查询
		return jsonMap;
	}

	/**
	 * 显示未上传
	 *
	 * @return StaticExchangeEntity<SignBill>
	 */
	@RequestMapping(value = "/exportscan/query", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportScanModel> showExportScan(HttpServletRequest request) {
		StaticExchangeEntity<ExportScanModel> resp = new StaticExchangeEntity<ExportScanModel>();
		if (log.isInfoEnabled()) {
			log.info("查询未上传和异常记录");
		}
		Integer tenantId = getTenantIdForRedis(request);
		// 查询状态不为0的异常数据
		List<SignBill> signBills = signBillService.getSignBillByStatus(tenantId, NOT_UPLOAD_STATUS);
		List<TransitBill> transitBills = transitBillService.getTransitBillByStatus(tenantId, NOT_UPLOAD_STATUS);
		resp.setMain(getModelList(signBills, transitBills, tenantId));
		return resp;
	}

	/**
	 * 显示重复记录
	 *
	 * @return List<ExportScanModel>
	 */
	@RequestMapping(value = "/exportscan/repeat", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportScanModel> getSignBillRepeatScan(HttpServletRequest request) {
		if (log.isInfoEnabled()) {
			log.info("查询重复签收记录");
		}
		StaticExchangeEntity<ExportScanModel> resp = new StaticExchangeEntity<ExportScanModel>();
		Integer tenantId = getTenantIdForRedis(request);
		// 签收记录
		List<SignBill> signBillList = signBillService.getRepeatSignBill(tenantId, SUCCESS_UPLOAD_STATUS);
		List<TransitBill> transitBills = transitBillService.getRepeatTransitBill(tenantId, SUCCESS_UPLOAD_STATUS);
		resp.setMain(getModelList(signBillList, transitBills, tenantId));
		return resp;
	}

	/**
	 * 显示异常记录
	 *
	 * @param status :0：未上传;1：已上传;2：上传出错;
	 *
	 * @return StaticExchangeEntity<ExportScanModel>
	 */
	@RequestMapping(value = "/exportscan/queryException", method = RequestMethod.POST)
	public StaticExchangeEntity<ExportScanModel> showExportScanException(HttpServletRequest request) {
		StaticExchangeEntity<ExportScanModel> resp = new StaticExchangeEntity<ExportScanModel>();
		if (log.isInfoEnabled()) {
			log.info("查询异常签收数据");
		}
		Integer tenantId = getTenantIdForRedis(request);
		List<SignBill> signBills = signBillService.getSignBillByStatus(tenantId, EXCEPTION_STATUS);
		List<TransitBill> transitBills = transitBillService.getTransitBillByStatus(tenantId, EXCEPTION_STATUS);
		resp.setMain(getModelList(signBills, transitBills, tenantId));
		return resp;
	}

	/**
	 *
	 * 补全记录数据
	 *
	 * @param signBillList 扫描记录
	 * @return List<ExportScanModel>
	 */
	private List<ExportScanModel> getModelList(List<SignBill> signBillList, List<TransitBill> transitBills, int tenantId) {
		List<ExportScanModel> exportScanModels = new ArrayList<ExportScanModel>();
		if (signBillList != null && signBillList.size() > 0) {
			for (int i = 0, j = signBillList.size(); i < j; i++) {
				SignBill signBill = signBillList.get(i);
				ExportScanModel exportScanModel = new ExportScanModel();
				Staff staff = staffService.findByCode(tenantId, signBill.getStaffCode());
				Branch branch = branchService.findByCode(tenantId, signBill.getBranchCode());
				if (staff != null && branch != null) {
					exportScanModel.setUserName(staff.getStaffName());
					exportScanModel.setSiteName(branch.getBranchName());
				}
				exportScanModel.setTenantId(signBill.getTenantId());
				exportScanModel.setOrderNo(signBill.getOrderNo());
				exportScanModel.setId(signBill.getSignBillId());
				exportScanModel.setDateTime(dateFormat.format(signBill.getUploadTime()));
				exportScanModel.setScanType("00");
				exportScanModel.setSnNumber(signBill.getDeviceNo());
				exportScanModel.setStatus(signBill.getStatus());
				exportScanModel.setBusinessType(SIGN_BILL_TYPE);
				exportScanModel.setComments(signBill.getComments());
				exportScanModel.setBranchCode(signBill.getBranchCode());
				exportScanModels.add(exportScanModel);
			}
		}
		if (transitBills != null && transitBills.size() > 0) {
			for (int i = 0, j = transitBills.size(); i < j; i++) {
				TransitBill transitBill = transitBills.get(i);
				ExportScanModel exportScanModel = new ExportScanModel();
				Staff staff = staffService.findByCode(tenantId, transitBill.getStaffCode());
				Branch branch = branchService.findByCode(tenantId, transitBill.getBranchCode());
				if (staff != null && branch != null) {
					exportScanModel.setUserName(staff.getStaffName());
					exportScanModel.setSiteName(branch.getBranchName());
				}
				exportScanModel.setBranchCode(transitBill.getStaffCode());
				exportScanModel.setTenantId(transitBill.getTenantId());
				exportScanModel.setOrderNo(transitBill.getOrderNo());
				exportScanModel.setId(Integer.parseInt(transitBill.getTransitBillId()));
				exportScanModel.setDateTime(dateFormat.format(transitBill.getUploadTime()));
				exportScanModel.setScanType(transitBill.getScanType());
				exportScanModel.setSnNumber(transitBill.getDeviceNo());
				exportScanModel.setStatus(transitBill.getStatus());
				exportScanModel.setComments(transitBill.getComments());
				exportScanModel.setBusinessType(TRANSIT_BILL_TYPE);
				exportScanModels.add(exportScanModel);
			}
		}
		return exportScanModels;
	}

	/**
	 * 从redis中获取租户id
	 * 
	 * @param request
	 * @return
	 */
	private Integer getTenantIdForRedis(HttpServletRequest request) {
		Integer tenantId = 0;
		SessionUser user = RedisCacheUtils.getUser(request);
		if (null != user) {
			tenantId = user.getTenantId();
		}
		return tenantId;
	}
}
