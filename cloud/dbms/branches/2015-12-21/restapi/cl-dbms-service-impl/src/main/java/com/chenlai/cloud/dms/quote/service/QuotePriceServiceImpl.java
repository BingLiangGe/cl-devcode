/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.quote.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.quote.dao.IQuotePriceDao;
import com.chenlai.cloud.dms.quote.dao.IQuotePriceDetailDao;
import com.chenlai.cloud.dms.quote.entity.QuotePrice;
import com.chenlai.cloud.dms.quote.entity.QuotePriceDetail;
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

	static ScriptEngine jse = new ScriptEngineManager().getEngineByName("JavaScript");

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
			throw new CLException("d8000");// 报价名称已存在！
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
			throw new CLException("d8001");// 数据有误，无法完成更新操作!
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
	public double findCalFormulaByQuotePrice(QuotePrice quotePrice) {
		boolean showAlert = quotePrice.isShowAlert();
		if (showAlert && quotePrice == null) {
			throw new CLException("p0006");// 传入的参数为空，请重新传入！
		}
		List<Map<String, Object>> calFormulaList = quotePriceDao.findCalFormulaByQuotePrice(quotePrice);// 查询公式
		String paraRange = null;
		String opt = null;
		List<Integer> indexs = null;
		Integer leftIndex;
		Integer rightIndex;
		Integer getValueMode = null;
		double leftBorderNum = 0d;
		double rightBorderNum = 0d;
		double paramNum = 0d;
		boolean calFormula = false;
		List<String> calFormulas = new ArrayList<String>();
		Integer calFeeMode = quotePrice.getCalFeeMode();// 1-重量；2-体积；3-件数

		if (calFeeMode == 1) {
			double weight = quotePrice.getWeight();
			if (showAlert && weight < 0 || showAlert && weight == 0) {
				throw new CLException("p0003");// 重量不能为空
			}
			paramNum = weight;
		} else if (calFeeMode == 2) {
			double volume = quotePrice.getVolume();
			if (showAlert && volume < 0 || showAlert && volume == 0) {
				throw new CLException("p0004");// 体积不能为空
			}
			paramNum = volume;
		} else if (calFeeMode == 3) {
			double counts = quotePrice.getCounts();
			if (showAlert && counts < 0 || showAlert && counts == 0) {
				throw new CLException("p0005");// 件数不能为空
			}
			paramNum = counts;
		} else if (showAlert) {
			throw new CLException("p0007");// 请输入计算类型
		}
		for (Map<String, Object> map : calFormulaList) {
			indexs = new ArrayList<Integer>();
			paraRange = (String) map.get("paraRange");
			getValueMode = (Integer) map.get("getValueMode");// 取重方式
			paraRange = paraRange.replace("&lt;", "<");// 替换字符串
			for (int i = 0; i < paraRange.length(); i++) {// 遍历参数范围的字符串
				opt = String.valueOf(paraRange.charAt(i));
				if (opt.equals("<")) {
					if (String.valueOf(paraRange.charAt(i + 1)).equals("=")) {// 判断是单独的<号还是<=号
						i++;
					}
					indexs.add(i);// 将下标记录到集合中
				}
			}
			// 获得左右边界截取位置的下标
			leftIndex = indexs.get(0);
			rightIndex = indexs.get(1);
			// 截取得到左右边界的值
			leftBorderNum = Double.parseDouble(paraRange.substring(0, leftIndex));
			rightBorderNum = Double.parseDouble(paraRange.substring(rightIndex + 1));
			if (String.valueOf(paraRange.charAt(leftIndex)).equals("=")) { // 说明是<= 否则为<
				if (leftBorderNum > paramNum) {
					continue;
				}
			} else {
				if (leftBorderNum >= paramNum) {
					continue;
				}
			}
			if (String.valueOf(paraRange.charAt(rightIndex)).equals("=")) { // 说明是<= 否则为<
				if (paramNum > rightBorderNum) {
					continue;
				}
			} else {
				if (paramNum >= rightBorderNum) {
					continue;
				}
			}
			calFormula = true;
			if (calFormula) {
				calFormulas.add((String) map.get("calFormula"));
			}
		}
		BigDecimal result = new BigDecimal(calculationBycalFormula(calFormulas, paramNum, getValueMode, showAlert));
		return result.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();// 计算结果(保留二位小数)
	}

	/**
	 * 
	 * 根据计算公式做计算
	 *
	 * @param getValueMode 取重方式
	 * @param calFormulas 计算公式集合
	 * @param paramNum 参数号码如：w-重量;v-体积;c-件数
	 * @param getValueMode取重方式 ：1- 实重；2- 进位；3- 取整；4- 四舍五入；5- 0.5进位
	 */
	public double calculationBycalFormula(List<String> calFormulas, double paramNum, Integer getValueMode, boolean showAlert) {
		double weight = 0d;
		if (calFormulas == null || calFormulas.size() == 0) {
			if (!showAlert) {
				return 0;
			} else {
				throw new CLException("p0001");// 没有公式
			}
		} else if (calFormulas.size() > 1) {
			if (!showAlert) {
				return 0;
			} else {
				throw new CLException("p0002");// 存在多条记录
			}
		}
		String calFormula = calFormulas.get(0).toLowerCase();// 转成小写字母
		if (calFormula.indexOf("w") != -1) {// 存在重量，计算其值
			// '1':'实重','2':'进位','3':'取整','4':'四舍五入','5':'0.5进位'
			if (getValueMode == null) {
				return 0;
			}
			if (getValueMode == 1) {
				weight = paramNum;
			} else if (getValueMode == 2) {
				weight = Math.ceil(paramNum);
			} else if (getValueMode == 3) {
				weight = Math.floor(paramNum);
			} else if (getValueMode == 4) {
				weight = Math.round(weight);
			} else if (getValueMode == 5) {
				long temp = Math.round(paramNum);
				weight = temp >= paramNum ? temp : temp + 0.5;
			}
			calFormula = calFormula.replace("w", Double.toString(weight));
		}

		if (calFormula.indexOf("v") != -1) {// 存在体积，计算其值
			calFormula = calFormula.replace("v", Double.toString(paramNum));
		}
		if (calFormula.indexOf("c") != -1 && calFormula.substring(calFormula.indexOf("c") + 1, calFormula.indexOf("c") + 2).equals("e")
				&& calFormula.substring(calFormula.indexOf("c") + 1, calFormula.indexOf("c") + 2).equals("n")) {// 存在件数，计算其值
			calFormula = calFormula.replace("c", Double.toString(paramNum));
		}
		if (calFormula.indexOf("ceil") != -1) {
			calFormula = calFormula.replace("ceil", "Math.ceil");
		}

		if (calFormula.indexOf("trunc") != -1) {
			calFormula = calFormula.replace("trunc", "Math.trunc");
		}

		if (calFormula.indexOf("round") != -1) {
			calFormula = calFormula.replace("round", "Math.round");
		}

		if (calFormula.indexOf("mod") != -1) {
			String subStart = calFormula.substring(calFormula.indexOf("(") + 1, calFormula.indexOf(","));
			String subEnd = calFormula.substring(calFormula.indexOf(",") + 1, calFormula.indexOf(")"));
			StringBuffer str = new StringBuffer();
			str.append("(").append(subStart).append("%");
			str.append(subEnd).append(") < 0 ? (");
			str.append(subStart).append("%");
			str.append(subEnd).append(") * (-1) :(");
			str.append(subStart).append("%");
			str.append(subEnd);
			str.append(")");
			// calFormula = "(" + aString + "%" + abtring + ") <0 ? (" + aString + "%" + abtring + ") * (-1) :(" + aString + "%" + abtring + ")";
			calFormula = str.toString();
		}

		try {
			return (double) jse.eval(calFormula);// 返回计算结果
		} catch (ScriptException e) {
			e.printStackTrace();
		}
		return 0;
	}
}