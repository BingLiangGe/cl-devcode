/*
\ * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.biz;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.customer.Customer;
import com.chenlai.cloud.ems.customer.ICustomerDao;
import com.chenlai.cloud.ems.destination.Destination;
import com.chenlai.cloud.ems.destination.IDestinationDao;
import com.chenlai.cloud.ems.dict.Dict;
import com.chenlai.cloud.ems.dict.DictItem;
import com.chenlai.cloud.ems.dict.IDictDao;
import com.chenlai.cloud.ems.site.ISiteDao;
import com.chenlai.cloud.ems.site.Site;
import com.chenlai.cloud.ems.tenant.ITenantDao;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.user.IUserDao;
import com.chenlai.cloud.ems.user.User;
import com.chenlai.cloud.ems.util.CommonContains;

/**
 * 增量业务实现类
 * 
 * @auther piano.pi
 */
@Service
public class BizCacheVersionServiceImpl implements IBizCacheVersionService {

	@Autowired
	private IBizCacheRecordVersionDao bizCacheRecordVersionDao;

	@Autowired
	private IBizObjectMetaDao bizObjectMetaDao;

	@Autowired
	private IBizFieldMetaDao bizFieldMetaDao;

	@Autowired
	private IBizObjectService bizObjectService;

	@Autowired
	private IBizCacheVersionDao bizCacheVersionDao;

	@Autowired
	private SqlSessionFactory sqlSessionFactory;

	@Autowired
	private ISiteDao siteDao;

	@Autowired
	private ITenantDao tenantDao;

	@Autowired
	private IDestinationDao destinationDao;

	@Autowired
	private IDictDao dictDao;

	@Autowired
	private IUserDao userDao;

	@Autowired
	private ICustomerDao customerDao;

	private BizDao bizDao;

	public List<BizRecord> findBizCacheRecordVersion(Integer tenantId, Integer version, String tableName) throws SQLException {
		List<BizRecord> recordList = new ArrayList<BizRecord>();
		if (CommonContains.DB_TABLE_USER.equals(tableName)) {
			List<User> userList = userDao.getUserByTenantId(tenantId);
			for (User user : userList) {
				BizRecord bizRecord = new BizRecord();
				Map<String, Object> userMap = new HashMap<String, Object>();
				userMap.put("userid", user.getUserId());
				userMap.put("tenantid", user.getTenantId());
				userMap.put("usercode", user.getUserCode());
				userMap.put("username", user.getUserName());
				userMap.put("sitecode", user.getSiteCode());
				userMap.put("phoneno", user.getPhoneNo());
				userMap.put("email", user.getEmail());
				userMap.put("password", user.getPassword());
				userMap.put("sitename", user.getSiteName());
				userMap.put("tenantname", user.getTenantName());
				userMap.put("pushaccount", user.getPushAccount());
				userMap.put("updatetime", user.getUpdateTime());
				userMap.put("status", user.getStatus());
				userMap.put("rolename", user.getRoleName());
				userMap.put("updated", user.getUpdated());
				bizRecord.setLocalMap(userMap);
				bizRecord.setDelete(false);
				bizRecord.setVersion(1);
				recordList.add(bizRecord);
			}
		} else if (CommonContains.DB_TABLE_SITE.equals(tableName)) {
			List<Site> siteList = siteDao.getSiteAllByTenantId(tenantId);
			for (Site site : siteList) {
				BizRecord bizRecord = new BizRecord();
				Map<String, Object> siteMap = new HashMap<String, Object>();
				siteMap.put("siteid", site.getSiteId());
				siteMap.put("tenantid", site.getTenantId());
				siteMap.put("sitecode", site.getSiteCode());
				siteMap.put("sitename", site.getSiteName());
				siteMap.put("province", site.getProvince());
				siteMap.put("city", site.getCity());
				siteMap.put("deliveryresion", site.getDeliveryResion());
				siteMap.put("principal", site.getPrincipal());
				siteMap.put("phoneno", site.getPhoneNo());
				siteMap.put("address", site.getAddress());
				siteMap.put("remark", site.getRemark());
				siteMap.put("status", site.getStatus());
				siteMap.put("parentsitename", site.getParentSiteName());
				siteMap.put("tenantname", site.getTenantName());
				siteMap.put("updatetime", site.getUpdateTime());
				siteMap.put("parentsitecode", site.getParentsiteCode());
				bizRecord.setLocalMap(siteMap);
				bizRecord.setDelete(false);
				bizRecord.setVersion(1);
				recordList.add(bizRecord);
			}
		} else if (CommonContains.DB_TABLE_DESTINATION.equals(tableName)) {
			List<Destination> destlist = destinationDao.findAllDestinationsByDestinationNameAndTenantId(null, tenantId);
			for (Destination dest : destlist) {
				BizRecord bizRecord = new BizRecord();
				Map<String, Object> destMap = new HashMap<String, Object>();
				destMap.put("destinationid", dest.getDestinationId());
				destMap.put("destinationcode", dest.getDestinationCode());
				destMap.put("destinationname", dest.getDestinationName());
				destMap.put("tenantid", dest.getTenantId());
				destMap.put("siteid", dest.getSiteId());
				destMap.put("province", dest.getProvince());
				destMap.put("city", dest.getCity());
				destMap.put("sitename", dest.getSiteName());
				destMap.put("tenantname", dest.getTenantName());
				bizRecord.setLocalMap(destMap);
				bizRecord.setDelete(false);
				bizRecord.setVersion(1);
				recordList.add(bizRecord);
			}
		} else if (CommonContains.DB_TABLE_DICT.equals(tableName)) {
			Dict dictQuery = new Dict();
			dictQuery.setTenantId(tenantId);
			List<Dict> dictList = dictDao.getDictsByTenantId(dictQuery);
			for (Dict dict : dictList) {
				BizRecord bizRecord = new BizRecord();
				Map<String, Object> dictMap = new HashMap<String, Object>();
				dictMap.put("dictid", dict.getDictId());
				dictMap.put("tenantid", dict.getTenantId());
				dictMap.put("dictcode", dict.getDictCode());
				dictMap.put("dictname", dict.getDictName());
				dictMap.put("remark", dict.getRemark());
				dictMap.put("tenantname", dict.getTenantName());
				dictMap.put("itemcode", dict.getItemCode());
				dictMap.put("itemvalue", dict.getItemValue());
				dictMap.put("updatetime", dict.getUpdateTime());
				bizRecord.setLocalMap(dictMap);
				bizRecord.setDelete(false);
				bizRecord.setVersion(1);
				recordList.add(bizRecord);
			}
			// 字典
		} else if (CommonContains.DB_TABLE_DICITEM.equals(tableName)) {
			DictItem dictitemQuery = new DictItem();
			dictitemQuery.setTenantId(tenantId);
			List<DictItem> dictItemList = dictDao.getDictsItemByTenantId(dictitemQuery);
			for (DictItem dictItem : dictItemList) {
				BizRecord bizRecord = new BizRecord();
				Map<String, Object> dictItemMap = new HashMap<String, Object>();
				dictItemMap.put("dicitemid", dictItem.getDicitemId());
				dictItemMap.put("tenantid", dictItem.getTenantId());
				dictItemMap.put("dictcode", dictItem.getDictCode());
				dictItemMap.put("dictname", dictItem.getDictName());
				dictItemMap.put("itemcode", dictItem.getItemCode());
				dictItemMap.put("itemvalue", dictItem.getItemValue());
				dictItemMap.put("remark", dictItem.getRemark());
				dictItemMap.put("updatetime", dictItem.getUpdateTime());
				dictItemMap.put("tenantname", dictItem.getTenantName());
				bizRecord.setLocalMap(dictItemMap);
				bizRecord.setDelete(false);
				bizRecord.setVersion(1);
				recordList.add(bizRecord);
			}
		} else {
			List<Customer> customerList = customerDao.getCustomersByTenantId(tenantId);
			for (Customer customer : customerList) {
				BizRecord bizRecord = new BizRecord();
				Map<String, Object> customerMap = new HashMap<String, Object>();
				customerMap.put("customerid", customer.getCustomerId());
				customerMap.put("customercode", customer.getCustomerCode());
				customerMap.put("customername", customer.getCustomerName());
				customerMap.put("tenantid", customer.getTenantId());
				customerMap.put("tenantname", customer.getTenantName());
				customerMap.put("siteid", customer.getSiteId());
				customerMap.put("sitename", customer.getSiteName());
				customerMap.put("updatetime", customer.getUpdateTime());
				customerMap.put("status", customer.getStatus());
				bizRecord.setLocalMap(customerMap);
				bizRecord.setDelete(false);
				bizRecord.setVersion(1);
				recordList.add(bizRecord);
			}
		}
		return recordList;
	}

	// public List<BizRecord> findBizCacheRecordVersion(Integer tenantId, Integer version, String tableName) throws SQLException {
	// BizObjectMeta bizObjectMeta = bizObjectMetaDao.findBizObjectMetaByTenantIdAndBoId(tenantId, null, tableName);
	// List<BizRecord> bizRecords = new ArrayList<BizRecord>();
	// // 先判断表名是否和业务相同
	// if (bizObjectMeta == null || !tableName.equals(bizObjectMeta.getDbtable())) {
	// // 不同直接返回空
	// return null;
	// } else {
	// // 查询是否有增量
	// BizCacheVersion bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, bizObjectMeta.getBoId());
	// if (bizCacheVersion == null) {
	// // 无增量直接返回空
	// return null;
	// } else {
	// if (bizCacheVersion.getVersion().intValue() == version.intValue()) {
	// // 无增量直接返回空
	// return null;
	// } else {
	// // 有增量查询增量主键对象
	// BizFieldMeta bizFieldMeta = bizFieldMetaDao.findUniqueBizFieldMetaListByBoIdAndKeyField(bizObjectMeta.getBoId(),
	// bizObjectMeta.getKeyField());
	// // 查询增量
	// // List<BizCacheRecordVersion> bizCacheRecordVersions = bizCacheRecordVersionDao.findBizCacheRecordVersionList(tenantId,
	// // bizObjectMeta.getBoId());
	// List<BizCacheRecordVersion> bizCacheRecordVersions = bizCacheRecordVersionDao.findBizCacheRecordVersionList(tenantId,
	// bizObjectMeta.getBoId(), bizFieldMeta.getFieldName());
	// for (BizCacheRecordVersion bizCacheRecordVersion : bizCacheRecordVersions) {
	// if (bizCacheRecordVersion.getVersion().intValue() > version.intValue()) {
	// // 如果增量版本大于终端版本,就更新,否则无动作
	// StringBuffer sql = new StringBuffer();
	// sql.append("SELECT * FROM ");
	// sql.append(tableName);
	// sql.append(" WHERE ");
	// sql.append(bizObjectMeta.getKeyField() + "= ?");
	// List<Object> queryList = new ArrayList<Object>();
	// queryList.add(bizCacheRecordVersion.getKeyValue());
	// bizDao = new BizDao(sqlSessionFactory);
	// List<Map<String, Object>> list = bizDao.findBySQL(sql.toString(), queryList);
	// if (list != null && list.size() > 0) {
	// for (Map<String, Object> map : list) {
	// BizRecord bizRecord = new BizRecord();
	// bizRecord.setVersion(bizCacheVersion.getVersion());
	// bizRecord.setLocalMap(map);
	// bizRecord.setDelete(false);
	// bizRecords.add(bizRecord);
	// }
	// } else {
	// BizRecord bizRecord = new BizRecord();
	// Map<String, Object> map = new HashMap<String, Object>();
	// map.put(bizObjectMeta.getKeyField(), bizCacheRecordVersion.getKeyValue());
	// bizRecord.setLocalMap(map);
	// bizRecord.setVersion(bizCacheVersion.getVersion());
	// bizRecord.setDelete(true);
	// bizRecords.add(bizRecord);
	// }
	// }
	// }
	// }
	// }
	// }
	// return bizRecords;
	// }

	public BizContent findBizSiteContentByTenantId(Integer tenantId, String tableName) {
		BizContent bizContent = new BizContent();
		String content = null;
		Integer version = null;
		BizCacheVersion bizCacheVersion = null;
		if (CommonContains.DB_TABLE_TENANT.equals(tableName)) {
			// 租户
			content = this.createTenantContent(tenantId);
			bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, CommonContains.DB_TABLE_TENANT_BO_ID);
		} else if (CommonContains.DB_TABLE_DESTINATION.equals(tableName)) {
			// 目的地
			content = this.createDestinationContent(tenantId);
			bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, CommonContains.DB_TABLE_DESTINATION_BO_ID);
		} else if (CommonContains.DB_TABLE_SITE.equals(tableName)) {
			// 网点
			content = this.createSiteContent(tenantId);
			bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, CommonContains.DB_TABLE_SITE_BO_ID);
		} else if (CommonContains.DB_TABLE_DICT.equals(tableName)) {
			// 字典
			content = this.createDictContent(tenantId);
			bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, CommonContains.DB_TABLE_DICT_BO_ID);
		} else if (CommonContains.DB_TABLE_DICITEM.equals(tableName)) {
			// 字典
			content = this.createDicitemContent(tenantId);
			bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, CommonContains.DB_TABLE_DICITEM_BO_ID);
		} else if (CommonContains.DB_TABLE_CUSTOMER.equals(tableName)) {
			// 用户
			content = this.createCustomerContent(tenantId);
			bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, CommonContains.DB_TABLE_USER_BO_ID);
		} else if (CommonContains.DB_TABLE_USER.equals(tableName)) {
			// 客户
			content = this.createUserContent(tenantId);
			bizCacheVersion = bizCacheVersionDao.findUniqueBizCacheVersion(tenantId, null, CommonContains.DB_TABLE_CUSTOMER_BO_ID);
		}
		// 判断当前服务器端是否有版本
		if (bizCacheVersion != null) {
			// 有:返回当前版本号
			version = bizCacheVersion.getVersion();
		} else {
			// 无:返回初始版本号:0
			version = CommonContains.INIT_VESION;
		}
		bizContent.setContent(content);
		bizContent.setVersion(version);
		return bizContent;
	}

	private String createCustomerContent(Integer tenantId) {
		List<Customer> customerList = customerDao.getCustomersByTenantId(tenantId);
		StringBuffer line = new StringBuffer();
		for (Customer customer : customerList) {
			line.append(customer.getCustomerId() + "\t");
			line.append(customer.getTenantId() + "\t");
			line.append(customer.getCustomerCode() + "\t");
			line.append(customer.getCustomerName() + "\t");
			line.append(customer.getStatus() + "\t");
			line.append(customer.getSiteId() + "\t");
			line.append(customer.getUpdateTime() + "\t");
			line.append("\n");
		}
		return line.toString();
	}

	private String createUserContent(Integer tenantId) {
		List<User> userList = userDao.getUserByTenantId(tenantId);
		StringBuffer line = new StringBuffer();
		for (User user : userList) {
			line.append(user.getUserId() + "\t");
			line.append(user.getTenantId() + "\t");
			line.append(user.getUserCode() + "\t");
			line.append(user.getUserName() + "\t");
			line.append(user.getSiteCode() + "\t");
			line.append(user.getPhoneNo() + "\t");
			line.append(user.getEmail() + "\t");
			line.append(user.getPassword() + "\t");
			line.append(user.getStatus() + "\t");
			line.append(user.getUpdateTime() + "\t");
			line.append("\n");
		}
		return line.toString();
	}

	private String createDicitemContent(Integer tenantId) {
		DictItem dictitemQuery = new DictItem();
		dictitemQuery.setTenantId(tenantId);
		List<DictItem> list = dictDao.getDictsItemByTenantId(dictitemQuery);
		StringBuffer line = new StringBuffer();
		for (DictItem dictItem : list) {
			line.append(dictItem.getDicitemId() + "\t");
			line.append(dictItem.getTenantId() + "\t");
			line.append(dictItem.getDictCode() + "\t");
			line.append(dictItem.getItemCode() + "\t");
			line.append(dictItem.getItemValue() + "\t");
			line.append((dictItem.getRemark() == null ? null : dictItem.getRemark().replaceAll("\\n", "<br>")) + "\t");
			line.append(dictItem.getUpdateTime() + "\t");
			line.append("\n");
		}
		return line.toString();
	}

	private String createDictContent(Integer tenantId) {
		Dict dictQuery = new Dict();
		dictQuery.setTenantId(tenantId);
		List<Dict> list = dictDao.getDictsByTenantId(dictQuery);
		StringBuffer line = new StringBuffer();
		for (Dict dict : list) {
			line.append(dict.getDictId() + "\t");
			line.append(dict.getTenantId() + "\t");
			line.append(dict.getDictCode() + "\t");
			line.append(dict.getDictName() + "\t");
			line.append((dict.getRemark() == null ? null : dict.getRemark().replaceAll("\\n", "<br>")) + "\t");
			line.append(dict.getUpdateTime() + "\t");
			line.append("\n");
		}
		return line.toString();
	}

	private String createDestinationContent(Integer tenantId) {
		List<Destination> list = destinationDao.findAllDestinationsByDestinationNameAndTenantId(null, tenantId);
		StringBuffer line = new StringBuffer();
		for (Destination destination : list) {
			line.append(destination.getDestinationId() + "\t");
			line.append(destination.getTenantId() + "\t");
			line.append(destination.getDestinationCode() + "\t");
			line.append(destination.getDestinationName() + "\t");
			line.append(destination.getSiteId() + "\t");
			line.append(destination.getProvince() + "\t");
			line.append(destination.getCity() + "\t");
			line.append("\n");
		}
		return line.toString();
	}

	private String createTenantContent(Integer tenantId) {
		List<Tenant> list = tenantDao.getAll();
		StringBuffer line = new StringBuffer();
		for (Tenant tenant : list) {
			line.append(tenant.getTenantId() + "\t");
			line.append(tenant.getTenantName() + "\t");
			line.append(tenant.getAddress() + "\t");
			line.append(tenant.getStartDate() + "\t");
			line.append(tenant.getEndDate() + "\t");
			line.append(tenant.getStatus() + "\t");
			line.append(tenant.getAppVersion() + "\t");
			line.append(tenant.getAppLink() + "\t");
			line.append(tenant.getExpressTraceUrl() + "\t");
			line.append(tenant.getUserName() + "\t");
			line.append(tenant.getPassword() + "\t");
			line.append(tenant.getUpdateTime() + "\t");
			line.append(tenant.getManageDevice() + "\t");
			line.append("\n");
		}
		return line.toString();
	}

	private String createSiteContent(Integer tenantId) {
		List<Site> list = siteDao.getSiteAllByTenantId(tenantId);
		StringBuffer line = new StringBuffer();
		for (Site site : list) {
			line.append(site.getSiteId() + "\t");
			line.append(site.getTenantId() + "\t");
			line.append(site.getSiteCode() + "\t");
			line.append(site.getSiteName() + "\t");
			line.append(site.getProvince() + "\t");
			line.append(site.getCity() + "\t");
			line.append((site.getDeliveryResion() == null ? null : site.getDeliveryResion().replaceAll("\\n", "<br>")) + "\t");
			line.append(site.getPrincipal() + "\t");
			line.append(site.getPhoneNo() + "\t");
			line.append(site.getAddress() + "\t");
			line.append(site.getStatus() + "\t");
			line.append((site.getRemark() == null ? null : site.getRemark().replaceAll("\\n", "<br>")) + "\t");
			line.append(site.getUpdateTime() + "\t");
			line.append(site.getParentsiteCode() + "\t");
			line.append("\n");
		}
		return line.toString();
	}

}
