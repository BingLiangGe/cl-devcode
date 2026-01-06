/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.dms.addkeyword.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.dms.addkeyword.dao.IAddKeywordDao;
import com.chenlai.cloud.dms.addkeyword.entity.AddKeyword;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;

/**
 * 地址关键字库
 * 
 * @author swing.luo
 */
@Service("addKeywordService")
public class AddKeywordServiceImpl implements IAddKeywordService {
	/**
	 * 批量删除限制数量
	 */
	private final static int DELETE_SIZE = 1000;

	@Autowired
	private IAddKeywordDao addKeywordDao;

	@Override
	public List<AddKeyword> getListByCity(Integer tenantId, String cityCode) {
		return addKeywordDao.getListByCity(tenantId, cityCode);
	}

	@Override
	public List<AddKeyword> getListByDistrict(Integer tenantId, String districtCode) {
		return addKeywordDao.getListByDistrict(tenantId, districtCode);
	}

	@Override
	public List<AddKeyword> queryList(AddKeyword queryParam) {
		return addKeywordDao.queryList(queryParam);
	}

	@Override
	public void saveBatch(List<AddKeyword> addKeywordList) {
		addKeywordDao.saveBatch(addKeywordList);
	}

	@Override
	public void saveList(List<AddKeyword> addKeywordList) {
		List<AddKeyword> insertRows = ChangedEntitySplitter.getInsertedEntity(addKeywordList);
		List<AddKeyword> updateRows = ChangedEntitySplitter.getUpdatedEntity(addKeywordList);
		List<AddKeyword> deleteRows = ChangedEntitySplitter.getDeletedEntity(addKeywordList);
		// 新增
		if (insertRows != null && !insertRows.isEmpty()) {
			saveBatch(insertRows);
		}
		// 修改
		if (updateRows != null && !updateRows.isEmpty()) {
			for (AddKeyword item : updateRows) {
				addKeywordDao.update(item);
			}
		}
		// 删除
		if (deleteRows != null && !deleteRows.isEmpty()) {
			List<Integer> keyIds = new ArrayList<Integer>();
			AddKeyword keyword = null;
			// 获取第一条的租户id
			int tenantId = deleteRows.get(0).getTenantId();
			int size = deleteRows.size(), last = size - 1;
			// 只删除一条记录
			if (size == 1) {
				keyIds.add(deleteRows.get(0).getKeyId());
				addKeywordDao.delete(tenantId, keyIds);
				return;
			}

			for (int i = 0; i < size; i++) {
				keyword = deleteRows.get(i);
				// 判断是否执行删除操作
				boolean isDelete = (i > 0 && i % DELETE_SIZE == 0) || i == last;
				if (isDelete) {
					addKeywordDao.delete(tenantId, keyIds);
					// 删除后清空数组
					keyIds.clear();
				} else {
					keyIds.add(keyword.getKeyId());
				}
			}
		}
	}
}
