/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.dict;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.user.User;
import com.chenlai.cloud.ems.util.ParamUtils;

/**
 * 字典管理接口实现
 * 
 * @auther infi.wang
 */
@Service("dictService")
public class DictSerivceImpl implements IDictService {

	@Autowired
	private IDictDao dictDao;

	public List<Dict> getDictsByWhere(Dict dict) {
		dict.setDictName(ParamUtils.replaceSQLParam(dict.getDictName()));
		return dictDao.getDictsByWhere(dict);
	}

	public List<DictItem> getDictsItemByWhere(DictItem dictitem) {
		return dictDao.getDictsItemByWhere(dictitem);
	}

	public List<User> getDictUpdateRecords(Integer tenantId, Date synTime) {
		return dictDao.getDictUpdateRecords(tenantId, synTime);
	}

	public List<User> getDictItemUpdateRecords(Integer tenantId, Date synTime) {
		return dictDao.getDictItemUpdateRecords(tenantId, synTime);
	}

}
