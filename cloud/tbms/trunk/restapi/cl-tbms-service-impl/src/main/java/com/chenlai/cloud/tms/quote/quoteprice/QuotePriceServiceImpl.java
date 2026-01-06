/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.quote.quoteprice;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 费用报价接口实现类
 * 
 * @author jerry.chen
 */

@Service("quotePriceService")
public class QuotePriceServiceImpl implements IQuotePriceService {

	@Autowired
	private IQuotePriceDao quotePriceDao;

	@Autowired
	private IQuotePriceDetailDao quotePriceDetailDao;

	@Autowired
	private IBranchService branchService;

	private static final int LEVEL_3 = 3;

	private static final int LEVEL_2 = 2;

	private static final int LEVEL_1 = 1;

	@Override
	public void saveOrUpdate(List<QuotePrice> insertRows, List<QuotePrice> updateRows) {

		// 执行新增操作
		if (insertRows != null && insertRows.size() > 0) {
			this.save(insertRows.get(0));
		}

		// 执行修改操作
		if (updateRows != null && updateRows.size() > 0) {
			this.update(updateRows.get(0));
		}
	}

	@Override
	public void save(QuotePrice quotePrice) {

		QuotePrice existQuotePrice = quotePriceDao.findQuotePriceByQuoteName(quotePrice.getTenantId(), quotePrice.getBranchCode(),
				quotePrice.getQuoteType(), quotePrice.getQuoteName());

		if (existQuotePrice == null) {
			quotePriceDao.save(quotePrice);
		} else {
			throw new CLException("t8000");// 报价名称已存在！
		}

		List<QuotePriceDetail> details = quotePrice.getDetails();
		if (details != null && details.size() != 0) {
			for (QuotePriceDetail detail : details) {
				detail.setQuoteId(quotePrice.getQuoteId());
				detail.setTenantId(quotePrice.getTenantId());
				quotePriceDetailDao.save(detail);
			}
		}
	}

	@Override
	public void update(QuotePrice quotePrice) {

		if (quotePrice.getQuoteId() <= 0) {
			throw new CLException("t8001");// 数据有误，无法完成更新操作!
		}

		quotePriceDao.update(quotePrice);

		List<QuotePriceDetail> details = quotePrice.getDetails();

		if (details != null && details.size() != 0) {
			for (QuotePriceDetail detail : details) {
				detail.setQuoteId(quotePrice.getQuoteId());
				detail.setTenantId(quotePrice.getTenantId());
				if (detail.getDetailId() == null || detail.getDetailId() <= 0) {
					quotePriceDetailDao.save(detail);
				} else {
					quotePriceDetailDao.update(detail);
				}
			}
		}
	}

	@Override
	public void delete(Integer tenantId, Integer quoteId) {
		quotePriceDetailDao.delete(tenantId, quoteId);
		quotePriceDao.delete(tenantId, quoteId);
	}

	@Override
	public List<QuotePrice> findQuotePriceByBranchCode(Integer tenantId, String branchCode, Integer quoteType) {
		return quotePriceDao.findQuotePriceByBranchCode(tenantId, branchCode, quoteType);
	}

	@Override
	public List<QuotePrice> findQuotePriceByEntity(QuotePrice quotePrice) {
		List<QuotePrice> quotePrices = quotePriceDao.findQuotePriceByEntity(quotePrice);
		return quotePrices;
	}

	@Override
	public List<QuotePriceDetail> findQuotePriceDetailByQuoteId(Integer tenantId, Integer quoteId) {
		return quotePriceDetailDao.findQuotePriceDetailByQuoteId(tenantId, quoteId);
	}

	@Override
	public void deleteQuoteDetail(Integer tenantId, Integer detailId) {
		quotePriceDetailDao.delete(tenantId, detailId);
	}

	@Override
	public List<Map<String, Object>> findCalFormula(Map<String, Object> simpleCriteria) {
		if (simpleCriteria == null) {
			return null;
		}
		List<Map<String, Object>> calFormulaList = quotePriceDao.findCalFormula(simpleCriteria);

		return calFormulaList;
	}

	@Override
	public List<QuotePrice> findQuotePriceQuery(QuotePrice quotePrice) {
		return quotePriceDao.findQuotePriceQuery(quotePrice);
	}

	@Override
	public List<QuotePrice> findById(Integer tenantId, Integer quoteId) {
		return quotePriceDao.findById(tenantId, quoteId);
	}

	@Override
	public List<String> findServiceFee(Map<String, Object> params, Integer tenantId, String branchCode) {
		String centerBranchCode = branchService.findSettlementCenterByCode(tenantId, branchCode);
		params.put("tenantId", tenantId);
		params.put("branchCode", centerBranchCode);
		return quotePriceDao.findServiceFee(params);
	}

	@Override
	public List<Map<String, Object>> findCalFormulaByWayBill(Map<String, Object> simpleCriteria) {
		if (simpleCriteria == null) {
			return null;
		}
		List<Map<String, Object>> calFormulaList = quotePriceDao.findCalFormulaByWayBill(simpleCriteria);

		return calFormulaList;
	}

	@Override
	public Map<String, Object> calcFee(QuotePrice quotePrice, Map<String, Object> otherParams) throws Exception {
		Map<String, Object> resultMap = new HashMap<String, Object>();

		// 查询出符合条件的所有公式
		List<Map<String, Object>> formulas = quotePriceDao.findCalFormulaByEntity(quotePrice);

		Integer calFeeMode = quotePrice.getCalFeeMode(); // 取计费方式

		Double weight = (Double) otherParams.get("weight"); // 取重量
		Double volume = (Double) otherParams.get("volume"); // 取体积
		Double counts = (Double) otherParams.get("counts"); // 取数量

		Integer isBackBill = quotePrice.getIsBackBill(); // 是否回付
		if (isBackBill == null) {
			isBackBill = 0;
		}
		Integer isPaymentCollect = quotePrice.getIsPaymentCollect(); // 是否到付（代收货款）
		if (isPaymentCollect == null) {
			isPaymentCollect = 0;
		}

		List<Map<String, Object>> matchCustomer = new ArrayList<Map<String, Object>>(); // 客户组匹配的公式
		List<Map<String, Object>> notMatchCustomer = new ArrayList<Map<String, Object>>(); // 客户组不匹配的公式

		String customerGroups = quotePrice.getCustomerGroup(); // 客户组
		String[] customerArr = null;
		if (StringUtils.isNotBlank(customerGroups)) {
			customerArr = customerGroups.split(",");
		}
		// 按照客户组是否匹配，将公式拆分为两个List
		for (int i = 0, len = formulas.size(); i < len; i++) {
			Map<String, Object> formula = formulas.get(i);
			String customergroupStr = (String) formula.get("customergroup");
			String[] customergroupArr = null;
			if (customergroupStr != null) {
				customergroupArr = customergroupStr.split(",");
			}
			if (this.intersect(customerArr, customergroupArr)) {
				matchCustomer.add(formula);
			} else {
				notMatchCustomer.add(formula);
			}
		}

		Map<String, Object> formula;
		List<Map<String, Object>> resultFormula = new ArrayList<Map<String, Object>>(); // 这个地方是用于保存最终可以用作计算的公式
		List<Map<String, Object>> formulaLevel1 = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> formulaLevel2 = new ArrayList<Map<String, Object>>();
		List<Map<String, Object>> formulaLevel3 = new ArrayList<Map<String, Object>>();

		// 如果有客户组，优先选择客户组匹配的公式
		for (int i = 0, len = matchCustomer.size(); i < len; i++) {
			formula = matchCustomer.get(i);
			Integer formulaIsBackBill = (Integer) formula.get("isBackBill");
			if (formulaIsBackBill == null) {
				formulaIsBackBill = 0;
			}
			Integer formulaIsPaymentCollect = (Integer) formula.get("isPaymentCollect");
			if (formulaIsPaymentCollect == null) {
				formulaIsPaymentCollect = 0;
			}
			// 是否回单和代收货款，如果选择了就优先选择(优先级从高到低 3->2->1)
			int level = getFormulaLevel(isBackBill, isPaymentCollect, formulaIsBackBill, formulaIsPaymentCollect);
			if (level == 1) {
				formulaLevel1.add(formula);
			} else if (level == 2) {
				formulaLevel2.add(formula);
			} else if (level == 3) {
				formulaLevel3.add(formula);
			}
		}
		resultFormula = optFormulaByLevel(formulaLevel3, formulaLevel2, formulaLevel1, calFeeMode, weight, volume, counts);

		if (resultFormula.size() == 0) { // 如果客户组优先的公式，没有合适的。就在没有客户组的公式中找
			formulaLevel1.clear();
			formulaLevel2.clear();
			formulaLevel3.clear();

			for (int i = 0, len = notMatchCustomer.size(); i < len; i++) {
				formula = notMatchCustomer.get(i);
				Integer formulaIsBackBill = (Integer) formula.get("isBackBill");
				if (formulaIsBackBill == null) {
					formulaIsBackBill = 0;
				}
				Integer formulaIsPaymentCollect = (Integer) formula.get("isPaymentCollect");
				if (formulaIsPaymentCollect == null) {
					formulaIsPaymentCollect = 0;
				}
				// 是否回单和代收货款，如果选择了就优先选择(优先级从高到低 3->2->1)
				int level = getFormulaLevel(isBackBill, isPaymentCollect, formulaIsBackBill, formulaIsPaymentCollect);
				if (level == 1) {
					formulaLevel1.add(formula);
				} else if (level == 2) {
					formulaLevel2.add(formula);
				} else if (level == 3) {
					formulaLevel3.add(formula);
				}
			}
			resultFormula = optFormulaByLevel(formulaLevel3, formulaLevel2, formulaLevel1, calFeeMode, weight, volume, counts);
		}

		int formulaCount = resultFormula.size();
		if (formulaCount > 1) {
			resultMap.put("errorMsg", "存在多条计算公式");
			resultMap.put("result", "0");
			return resultMap;
		} else if (formulaCount == 0) {
			resultMap.put("errorMsg", "找不到计算公式");
			resultMap.put("result", "0");
			return resultMap;
		} else if (formulaCount == 1) {
			formula = resultFormula.get(0);
			String calFormula = parseFormula((String) formula.get("calFormula"), weight, volume, counts);
			Double result = (Double) JSEval(calFormula);
			DecimalFormat df = new DecimalFormat("####.##");
			resultMap.put("result", df.format(result));
			return resultMap;
		}
		return resultMap;
	}

	/**
	 * java调用js eval函数对字符串进行计算
	 * 
	 * @param script 需要执行的代码片段
	 * @return 通过js eval函数计算出的结果
	 * @throws ScriptException
	 */
	private Object JSEval(String script) throws ScriptException {
		ScriptEngineManager manager = new ScriptEngineManager();
		ScriptEngine engine = manager.getEngineByName("javascript");
		return engine.eval(script);
	}

	/**
	 * 解析 参数范围表达式
	 *
	 * @param paramRange 参数表达式，如（1<w<100）
	 * @param paramNum 替换的参数
	 * @return 替换后的结果 (1<w<100 ==> 1<paramNum && paramNum<100)
	 */
	private String parseParamRange(String paramRange, String paramNum) {
		String result = "";
		paramRange = paramRange.replace("&lt;", "<").toLowerCase();
		paramRange = paramRange.replaceAll("[v|c]", "w");
		if (paramRange.contains("w")) {
			int index = paramRange.indexOf("w");
			if (index + 1 < paramRange.length() && "=".equals(paramRange.charAt(index + 1))) { // 判断是否为 <=
				index++;
			}
			result = paramRange.substring(0, index) + paramNum;
			if (index + 1 != paramRange.length()) { // 说明公式中有两个 "<"
				if ("=".equals(paramRange.charAt(index + 1))) { // 判断是否为 <=
					index++;
				}
				result = result + " && " + paramNum + paramRange.substring(index + 1);
			}
		}
		return result;
	}

	/**
	 * 求两个数组中的元素是否有交集
	 *
	 * @param arr1
	 * @param arr2
	 * @return
	 */
	private boolean intersect(String[] arr1, String[] arr2) {
		if ((arr1 == null || arr1.length == 0) || (arr2 == null || arr2.length == 0)) {
			return false;
		}
		Map<String, Boolean> map = new HashMap<String, Boolean>();
		List<String> list = new ArrayList<String>();
		for (String str : arr1) {
			if (!map.containsKey(str)) {
				map.put(str, Boolean.FALSE);
			}
		}
		for (String str : arr2) {
			if (map.containsKey(str)) {
				map.put(str, Boolean.TRUE);
			}
		}

		for (Entry<String, Boolean> e : map.entrySet()) {
			if (e.getValue().equals(Boolean.TRUE)) {
				list.add(e.getKey());
			}
		}
		return list.size() > 0 ? true : false;
	}

	/**
	 * 通过参数范围过滤公式
	 *
	 * @param formula 公式
	 * @param calFeeMode 计费类型
	 * @param weight 重量
	 * @param volume 体积
	 * @param counts 件数
	 * @return
	 * @throws Exception
	 */
	private Map<String, Object> filterByParamRange(Map<String, Object> formula, Integer calFeeMode, Double weight, Double volume, Double counts)
			throws Exception {
		Map<String, Object> resultMap = new HashMap<String, Object>();
		Double paramNum = null;
		String paramRange = (String) formula.get("paraRange"); // 获得参数范围的表达式，如：1<w<100
		if (calFeeMode == 1) {
			if (weight == null) {
				resultMap.put("errorMsg", "计费方式为重量时，重量不能为空");
				return resultMap;
			}
			paramNum = weight;
		} else if (calFeeMode == 2) {
			if (volume == null) {
				resultMap.put("errorMsg", "计费方式为体积时，体积不能为空");
				return resultMap;
			}
			paramNum = volume;
		} else if (calFeeMode == 3) {
			if (counts == null) {
				resultMap.put("errorMsg", "计费方式为件数时，件数不能为空");
				return resultMap;
			}
			paramNum = counts;
		}
		// 处理 paramRange
		paramRange = this.parseParamRange(paramRange, paramNum.toString());
		resultMap.put("success", this.JSEval(paramRange));
		return resultMap;
	}

	/**
	 * 在进行回付，代收的判断的时候，获得公式的优先级
	 *
	 * @param isBackBill 调用者传入的是否回付
	 * @param isPaymentCollect 调用者传入的是否代收
	 * @param formulaIsBackBill 公式中的的是否回付
	 * @param formulaIsPaymentCollect 公式中的的是否代收
	 * @return
	 */
	private int getFormulaLevel(int isBackBill, int isPaymentCollect, int formulaIsBackBill, int formulaIsPaymentCollect) {
		if (isBackBill == formulaIsBackBill && isPaymentCollect == formulaIsPaymentCollect) {
			return LEVEL_3;
		} else if (isBackBill == formulaIsBackBill || isPaymentCollect == formulaIsPaymentCollect) {
			return LEVEL_2;
		} else {
			return LEVEL_1;
		}
	}

	/**
	 * 通过优先级选择公式
	 *
	 * @param formulaLevel3 优先级为3的公式
	 * @param formulaLevel2 优先级为2的公式
	 * @param formulaLevel1 优先级为1的公式
	 * @param calFeeMode 计费类型
	 * @param weight 重量
	 * @param volume 体积
	 * @param counts 件数
	 * @return
	 * @throws Exception
	 */
	private List<Map<String, Object>> optFormulaByLevel(List<Map<String, Object>> formulaLevel3, List<Map<String, Object>> formulaLevel2,
			List<Map<String, Object>> formulaLevel1, Integer calFeeMode, Double weight, Double volume, Double counts) throws Exception {
		List<Map<String, Object>> resultFormula = new ArrayList<Map<String, Object>>();
		Map<String, Object> formula = new HashMap<String, Object>();
		for (int i = 0, len = formulaLevel3.size(); i < len; i++) {
			formula = formulaLevel3.get(i);
			Map<String, Object> paramRangeMap = filterByParamRange(formula, calFeeMode, weight, volume, counts);
			if (paramRangeMap.containsKey("success")) {
				if ((boolean) paramRangeMap.get("success")) {
					resultFormula.add(formula);
				}
			}
		}
		if (resultFormula.size() == 0) {
			for (int i = 0, len = formulaLevel2.size(); i < len; i++) {
				formula = formulaLevel2.get(i);
				Map<String, Object> paramRangeMap = filterByParamRange(formula, calFeeMode, weight, volume, counts);
				if (paramRangeMap.containsKey("success")) {
					if ((boolean) paramRangeMap.get("success")) {
						resultFormula.add(formula);
					}
				}
			}
		}
		if (resultFormula.size() == 0) {
			for (int i = 0, len = formulaLevel1.size(); i < len; i++) {
				formula = formulaLevel1.get(i);
				Map<String, Object> paramRangeMap = filterByParamRange(formula, calFeeMode, weight, volume, counts);
				if (paramRangeMap.containsKey("success")) {
					if ((boolean) paramRangeMap.get("success")) {
						resultFormula.add(formula);
					}
				}
			}
		}
		return resultFormula;
	}

	/**
	 * 解析计算公式
	 *
	 * @param formula 公式
	 * @param weight 重量
	 * @param volunm 体积
	 * @param counts 件数
	 * @return 替换后的公式
	 */
	public static String parseFormula(String formula, Double weight, Double volume, Double counts) {
		if (StringUtils.isNotEmpty(formula)) {
			return formula.toLowerCase().replaceAll("w", weight.toString()).replaceAll("v", volume.toString()).replaceAll("c", counts.toString());
		}
		return "";
	}
}
