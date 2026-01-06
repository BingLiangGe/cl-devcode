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

	/**
	 * 保存打印模板信息
	 *
	 * @param templet,temlist
	 * @param
	 * @return boolean
	 */
	@Override
	public Map<String, Object> saveTemplet(Templet templet) {

		Map<String, Object> extraInfo = new HashMap<String, Object>();
		List<Templet> templetList = printVoucherDao.findTemplet(templet.getTemplateName(), templet.getTenantId(), templet.getOrderType());

		if (templetList.size() == 0) {
			updateDefault(templet);
			printVoucherDao.insertTemplet(templet);
			List<TempletFields> templetFieldsList = templet.getTempletFieldsList();
			// @@check 重复执行代码：templet.get...，需提取到变量 - Tony
			for (TempletFields templetFields : templetFieldsList) {
				templetFields.setTenantId(templet.getTenantId());
				templetFields.setTemplateId(templet.getTemplateId());
				templetFields.setVisible(1);
			}
			printVoucherDao.insertTempletFields(templetFieldsList);
		} else {
			Templet t = templetList.get(0);
			if (t.getTemplateId().intValue() == templet.getTemplateId().intValue()) {
				templet.setTemplateId(t.getTemplateId());
				List<TempletFields> templetFieldsList = templet.getTempletFieldsList();
				// @@check 重复执行代码：templet.get...，需提取到变量 - Tony
				for (TempletFields templetFields : templetFieldsList) {
					templetFields.setTenantId(templet.getTenantId());
					templetFields.setTemplateId(templet.getTemplateId());
					templetFields.setVisible(1);
				}
				updateDefault(templet);
				printVoucherDao.updateTemplet(templet);
				printVoucherDao.deleteTempletFields(templet.getTemplateId(), templet.getTenantId());
				printVoucherDao.insertTempletFields(templetFieldsList);
			} else {
				throw new CLException("9999", "该网点已存在一个相同的模板名");
			}
		}

		return extraInfo;
	}

	/**
	 * TODO.设置默认模板
	 *
	 * @param templet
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

	/**
	 * 查找保存的模板信息 根据模板名称
	 *
	 * @param templateName,tenantId
	 * @param
	 * @return List<Templet>
	 */
	@Override
	public List<Templet> findTemplet(String templateName, Integer tenantId, Integer orderType, Integer isDefault, Integer templateId) {

		List<Templet> templetList = printVoucherDao.findTemplet(templateName, tenantId, orderType);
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

	/**
	 * 删除模板
	 *
	 * @param templateName,tenantId，branchCode
	 * @param
	 * @return boolean
	 */
	@Override
	public Map<String, Object> deleteTemplet(Templet templet) {
		Map<String, Object> extraInfo = new HashMap<String, Object>();
		printVoucherDao.deleteTemplet(templet.getTemplateId(), templet.getTenantId());
		printVoucherDao.deleteTempletFields(templet.getTemplateId(), templet.getTenantId());
		return extraInfo;
	}
}
