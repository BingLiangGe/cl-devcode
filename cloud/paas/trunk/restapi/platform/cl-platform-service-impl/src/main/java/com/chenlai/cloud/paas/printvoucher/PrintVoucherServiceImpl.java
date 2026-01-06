/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.printvoucher;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.entity.BizFieldMeta;
import com.chenlai.cloud.paas.bizobject.entity.BizObjectMeta;
import com.chenlai.cloud.paas.bizobject.service.IBizFieldMetaService;
import com.chenlai.cloud.paas.bizobject.service.IBizObjectMetaService;
import com.chenlai.cloud.paas.common.exception.CLException;

//@@check 注释不规范或缺失（类或者方法） - Tony
/**
 * 打印模板
 *
 * @author vincent.deng
 */
@Service("printService")
public class PrintVoucherServiceImpl implements IPrintVoucherService {

	@Autowired
	private IPrintVoucherDao printVoucherDao;

	@Autowired
	private IBizObjectMetaService bizObjectMetaService;

	@Autowired
	private IBizFieldMetaService bizFieldMetaService;

	@Override
	public Map<String, Object> saveTemplet(Templet templet) {
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		List<Templet> templetList = printVoucherDao.findTemplet(templet.getTemplateName(), templet.getTenantId(), templet.getOrderType());

		// 保存bocode与产品代码映射关系的对象
		Map<String, String> map = new HashMap<String, String>();
		String productCode = null;

		if (templetList.size() == 0) {
			// 设置默认模板
			updateDefault(templet);

			// 保存模板
			printVoucherDao.insertTemplet(templet);

			// 取得模板的明细
			List<TempletFields> templetFieldsList = templet.getTempletFieldsList();

			// 取得租户ID及模板ID
			Integer tenantId = templet.getTenantId();
			Integer templateId = templet.getTemplateId();
			for (TempletFields templetFields : templetFieldsList) {
				templetFields.setTenantId(tenantId);
				templetFields.setTemplateId(templateId);
				templetFields.setVisible(1);

				// 取得产品代码
				productCode = map.get(templetFields.getBoCode());
				if (productCode == null) {
					BizObjectMeta bizObjectMeta = bizObjectMetaService.find(tenantId, templetFields.getBoCode());
					if (bizObjectMeta != null) {
						productCode = bizObjectMeta.getProductCode();
						map.put(templetFields.getBoCode(), productCode);
					}
				}
				templetFields.setProductCode(productCode);
			}

			// 保存模板信息
			printVoucherDao.insertTempletFields(templetFieldsList);
		} else {
			Templet t = templetList.get(0);
			if (t.getTemplateId().intValue() == templet.getTemplateId().intValue()) {
				templet.setTemplateId(t.getTemplateId());
				List<TempletFields> templetFieldsList = templet.getTempletFieldsList();

				// 取得租户ID及模板ID
				Integer tenantId = templet.getTenantId();
				Integer templateId = templet.getTemplateId();
				for (TempletFields templetFields : templetFieldsList) {
					templetFields.setTenantId(tenantId);
					templetFields.setTemplateId(templateId);
					templetFields.setVisible(1);

					// 取得产品代码
					productCode = map.get(templetFields.getBoCode());
					if (productCode == null) {
						BizObjectMeta bizObjectMeta = bizObjectMetaService.find(tenantId, templetFields.getBoCode());
						if (bizObjectMeta != null) {
							productCode = bizObjectMeta.getProductCode();
							map.put(templetFields.getBoCode(), productCode);
						}
					}
					templetFields.setProductCode(productCode);
				}

				// 设置默认模板
				updateDefault(templet);

				// 更新模板
				printVoucherDao.updateTemplet(templet);

				// 删除原先的旧模板
				printVoucherDao.deleteTempletFields(templateId, tenantId);

				// 保存模板信息
				printVoucherDao.insertTempletFields(templetFieldsList);
			} else {
				throw new CLException("9999", "该网点已存在一个相同的模板名");
			}
		}

		return extraInfo;
	}

	/**
	 * 设置默认模板
	 *
	 * @param templet 模板实体
	 */
	private void updateDefault(Templet templet) {
		if (templet.getIsdefault() == 1) {
			List<Templet> tplList = printVoucherDao.findTemplet(null, templet.getTenantId(), templet.getOrderType());
			for (Templet t : tplList) {
				if (t.getIsdefault() == 1) {
					t.setIsdefault(0);
					printVoucherDao.updateTemplet(t);
				}
			}
		}
	}

	@Override
	public List<Templet> findTemplet(String templateName, Integer tenantId, Integer orderType, Integer isDefault, Integer templateId) {
		// 查询定义的打印模板
		List<Templet> templetList = printVoucherDao.findTemplet(templateName, tenantId, orderType);
		if (templetList == null || templetList.isEmpty()) {
			return templetList;
		}

		// 填充fieldName属性的值
		String boCode = null;
		String fieldCode = null;

		// 模板坐标列表
		List<TempletFields> templetFields = null;

		// 以业务对象编码为key，暂存业务属性列表数据
		Map<String, List<BizFieldMeta>> map = new HashMap<String, List<BizFieldMeta>>();
		List<BizFieldMeta> bizFieldMetas = null;

		for (Templet templet : templetList) {
			// 模板坐标列表
			templetFields = templet.getTempletFieldsList();
			if (templetFields == null || templetFields.isEmpty()) {
				continue;
			}

			// 遍历模板坐标
			for (TempletFields templetField : templetFields) {
				// 读取业务对象编码及业务属性编码
				boCode = templetField.getBoCode();
				fieldCode = templetField.getFieldCode();

				// 从map中取出数据
				bizFieldMetas = map.get(boCode);
				if (bizFieldMetas == null || bizFieldMetas.isEmpty()) {
					bizFieldMetas = bizFieldMetaService.find(tenantId, boCode, 0);
					map.put(boCode, bizFieldMetas);
				}

				// 给fieldName属性赋值
				if (bizFieldMetas != null && !bizFieldMetas.isEmpty()) {
					for (BizFieldMeta meta : bizFieldMetas) {
						if (fieldCode.equals(meta.getFieldCode())) {
							templetField.setFieldName(meta.getFieldName());
							break;
						}
					}
				}
			}
		}

		List<Templet> temp = new ArrayList<Templet>();
		if (templateId != null) {
			for (Templet t : templetList) {
				if (t.getTemplateId().intValue() == templateId.intValue()) {
					temp.add(t);
				}
			}
			if (temp.size() > 0) {
				return temp;
			}
		}

		if (isDefault != null && isDefault == 1) {
			for (Templet t : templetList) {
				if (t.getIsdefault() == 1) {
					temp.add(t);
				}
			}
			if (temp.size() > 0) {
				return temp;
			}
		}

		return templetList;
	}

	@Override
	public Map<String, Object> deleteTemplet(Templet templet) {
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		printVoucherDao.deleteTemplet(templet.getTemplateId(), templet.getTenantId());
		printVoucherDao.deleteTempletFields(templet.getTemplateId(), templet.getTenantId());

		return extraInfo;
	}
}
