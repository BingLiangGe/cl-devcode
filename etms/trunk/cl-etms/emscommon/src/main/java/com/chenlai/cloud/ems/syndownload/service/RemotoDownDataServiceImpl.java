/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.syndownload.service;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.sql.rowset.serial.SerialBlob;
import javax.sql.rowset.serial.SerialException;

import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.ems.area.Area;
import com.chenlai.cloud.ems.area.IAreaDao;
import com.chenlai.cloud.ems.basicdata.ConstantEMS;
import com.chenlai.cloud.ems.collectbill.ICollectBillDao;
import com.chenlai.cloud.ems.customer.Customer;
import com.chenlai.cloud.ems.customer.ICustomerDao;
import com.chenlai.cloud.ems.destination.Destination;
import com.chenlai.cloud.ems.destination.IDestinationDao;
import com.chenlai.cloud.ems.dict.Dict;
import com.chenlai.cloud.ems.dict.DictItem;
import com.chenlai.cloud.ems.dict.IDictDao;
import com.chenlai.cloud.ems.dstarea.IOrcaleDstAreaDao;
import com.chenlai.cloud.ems.dstarea.OrcaleDstArea;
import com.chenlai.cloud.ems.signbill.ISignBillDao;
import com.chenlai.cloud.ems.site.ISiteDao;
import com.chenlai.cloud.ems.site.Site;
import com.chenlai.cloud.ems.syndownload.dao.RemoteOracleDao;
import com.chenlai.cloud.ems.syndownload.entity.IncrementalVO;
import com.chenlai.cloud.ems.tenant.ITenantDao;
import com.chenlai.cloud.ems.transitbill.ITransitBillDao;
import com.chenlai.cloud.ems.user.IUserDao;
import com.chenlai.cloud.ems.user.User;

/**
 * 获取远程orcale数据库中的服务实现
 * 
 * @author gavinzhou
 */
@Service("remotoDownDataService")
public class RemotoDownDataServiceImpl implements IRemotoDownDataService {

	private static Logger log = Logger.getLogger(RemotoDownDataServiceImpl.class);

	private static SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

	private static SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd");

	@Autowired
	private RemoteOracleDao remoteOracleDao;

	@Autowired
	private IOrcaleDstAreaDao dstAreaDao;

	@Autowired
	private ICustomerDao customerDao;

	@Autowired
	private IDestinationDao destinationDao;

	@Autowired
	private IDictDao dictDao;

	@Autowired
	private ISiteDao siteDao;

	@Autowired
	private IUserDao userDao;

	@Autowired
	private IAreaDao areaDao;

	@Autowired
	private ITenantDao tenantDao;

	@Autowired
	private ICollectBillDao collectBillDao;

	@Autowired
	private ISignBillDao signBillDao;

	@Autowired
	private ITransitBillDao transitBillDao;

	@Value("#{properties['istimetask']}")
	private String isStartTimedTask;// 是否启用定时任务

	public List<User> findFullEmployeeInfo() {
		List<Map<String, Object>> employeeInfos = new ArrayList<Map<String, Object>>();
		List<User> users = new ArrayList<User>();
		try {
			employeeInfos = remoteOracleDao.findFullEmployeeInfo();
			users = packUser(employeeInfos);
		} catch (Exception e) {
			log.error("获取全量用户信息异常", e);
		}
		return users;
	}

	/**
	 * 
	 * v_employeeInfo数据转换成本地User对象
	 *
	 * @param employeeInfos
	 * @return
	 */
	private List<User> packUser(List<Map<String, Object>> employeeInfos) {
		List<User> users = new ArrayList<User>();
		for (int i = 0, j = employeeInfos.size(); i < j; i++) {
			Map<String, Object> temp = employeeInfos.get(i);
			User user = new User();
			user.setUserId(i);
			user.setTenantId(1);
			user.setUserCode((String) temp.get("EMPID"));
			user.setUserName((String) temp.get("EMPNAME"));
			user.setSiteCode((String) temp.get("SITEID"));
			user.setPassword((String) temp.get("BARPWD"));
			user.setStatus(Integer.parseInt(temp.get("STATUS").toString()));
			String modifyTime = temp.get("MODIFYTIME") != null ? temp.get("MODIFYTIME").toString() : "";
			if (!StringUtils.isEmpty(modifyTime)) {
				user.setUpdateTime(modifyTime);
			}
			String isBarUser = temp.get("ISBARUSER") == null ? "" : temp.get("ISBARUSER").toString();
			if (!StringUtils.isEmpty(isBarUser)) {
				user.setIsBarUser(Integer.parseInt(isBarUser));
			}
			user.setSynTime(new Date());
			user.setDeleteFlag(0);
			users.add(user);
		}
		return users;
	}

	public List<Site> findFullSiteInfo() {
		List<Map<String, Object>> siteInfos = new ArrayList<Map<String, Object>>();
		List<Site> sites = new ArrayList<Site>();
		try {
			siteInfos = remoteOracleDao.findFullSiteInfo();
			sites = packSite(siteInfos);
		} catch (Exception e) {
			log.error("获取全量站点信息异常", e);
		}
		return sites;
	}

	/**
	 * 
	 * v_SiteInfo数据转换成本地site对象
	 *
	 * @param siteInfos
	 * @return
	 * @throws ParseException
	 */
	private List<Site> packSite(List<Map<String, Object>> siteInfos) throws ParseException {
		List<Site> sites = new ArrayList<Site>();
		for (int i = 0, j = siteInfos.size(); i < j; i++) {
			Map<String, Object> temp = siteInfos.get(i);
			Site site = new Site();
			site.setSiteId(i);
			site.setTenantId(1);
			site.setSiteCode((String) temp.get("SITEID"));
			site.setSiteName((String) temp.get("SITENAME"));
			site.setProvince((String) temp.get("PROVINCE"));
			site.setStatus(temp.get("STATUS").toString());
			site.setPayCenter((String) temp.get("PAYCENTER"));
			String modifyTime = temp.get("MODIFYTIME") != null ? temp.get("MODIFYTIME").toString() : "";
			if (!StringUtils.isEmpty(modifyTime)) {
				site.setUpdateTime(df.parse(modifyTime));
			}
			site.setSynTime(new Date());
			site.setDeleteFlag(0);
			sites.add(site);
		}
		return sites;
	}

	public List<Dict> findFullDictInfo() {
		List<Map<String, Object>> dictInfos = new ArrayList<Map<String, Object>>();
		List<Dict> dicts = new ArrayList<Dict>();
		try {
			dictInfos = remoteOracleDao.findFullDictInfo();
			dicts = packDict(dictInfos);
		} catch (DataAccessException e) {
			log.error("获取全量字典信息异常", e);
		}
		return dicts;
	}

	/**
	 * 
	 * TS_DICT表数据转本地对象
	 *
	 * @param dictMaps
	 * @return
	 */
	private List<Dict> packDict(List<Map<String, Object>> dictMaps) {
		List<Dict> dicts = new ArrayList<Dict>();
		for (int i = 0, j = dictMaps.size(); i < j; i++) {
			Map<String, Object> temp = dictMaps.get(i);
			Dict dict = new Dict();
			dict.setTenantId(1);
			dict.setDictCode((String) temp.get("TYPEID"));
			dict.setDictName((String) temp.get("DICTNAME"));
			dict.setSynTime(new Date());
			dict.setDeleteFlag(0);
			dicts.add(dict);
		}
		return dicts;
	}

	public List<DictItem> packDictItem() {
		List<Map<String, Object>> dictMaps = remoteOracleDao.findFullDictInfo();
		List<DictItem> dictItems = new ArrayList<DictItem>();
		for (int i = 0, j = dictMaps.size(); i < j; i++) {
			Map<String, Object> temp = dictMaps.get(i);
			DictItem dictItem = new DictItem();
			dictItem.setDicitemId(i);
			dictItem.setTenantId(1);
			dictItem.setDictCode((String) temp.get("TYPEID"));
			dictItem.setDictName((String) temp.get("DICTNAME"));
			dictItem.setItemCode((String) temp.get("DICTID"));
			dictItem.setItemValue((String) temp.get("DICTNAME"));
			dictItem.setSynTime(new Date());
			dictItem.setDeleteFlag(0);
			dictItem.setMainType((String) temp.get("MAINTYPE"));
			dictItems.add(dictItem);
		}
		return dictItems;
	}

	public List<Destination> findFullAreaInfo() {
		List<Map<String, Object>> areaInfos = new ArrayList<Map<String, Object>>();
		List<Destination> destinations = new ArrayList<Destination>();
		try {
			areaInfos = remoteOracleDao.findFullAreaInfo();
			destinations = packDestination(areaInfos);
		} catch (Exception e) {
			log.error("获取全量目的地/抬头信息异常", e);
		}
		return destinations;
	}

	/**
	 * 
	 * TbAreaInfo表数据转本地对象
	 *
	 * @param areaInfos
	 * @return
	 * @throws ParseException
	 */
	public List<Destination> packDestination(List<Map<String, Object>> areaInfos) throws ParseException {
		List<Destination> destinations = new ArrayList<Destination>();
		for (int i = 0, j = areaInfos.size(); i < j; i++) {
			Map<String, Object> temp = areaInfos.get(i);
			Destination destination = new Destination();
			destination.setTenantId(1);
			destination.setDestinationCode((String) temp.get("AREAID"));
			destination.setDestinationName((String) temp.get("AREANAME"));
			destination.setSiteCode((String) temp.get("OFSITE"));
			BigDecimal arriveMoney = (BigDecimal) temp.get("ARRIVEMONEY");
			destination.setArriveMoney(arriveMoney.doubleValue());
			BigDecimal goodsMax = (BigDecimal) temp.get("GOODSMAX");
			destination.setGoodsMax(goodsMax.doubleValue());
			destination.setSignbills(Integer.parseInt(temp.get("SIGNBILLS").toString()));
			String modifyTime = temp.get("MODIFYTIME") != null ? temp.get("MODIFYTIME").toString() : "";
			if (!StringUtils.isEmpty(modifyTime)) {
				destination.setModifyTime(df.parse(modifyTime));
			}
			destination.setProvince((String) temp.get("PROVNAME"));
			destination.setCity((String) temp.get("CITYNAME"));
			destination.setSynTime(new Date());
			destination.setDeleteFlag(0);
			destinations.add(destination);
		}
		return destinations;
	}

	public List<OrcaleDstArea> findFullDstareaInfo() {
		List<Map<String, Object>> dstareaInfos = new ArrayList<Map<String, Object>>();
		List<OrcaleDstArea> dstareas = new ArrayList<OrcaleDstArea>();
		try {
			dstareaInfos = remoteOracleDao.findFullDstareaInfo();
			dstareas = packDstareaInfo(dstareaInfos);
		} catch (Exception e) {
			log.error("获取全量区域信息异常", e);
		}
		return dstareas;
	}

	public List<IncrementalVO> getIncrementalData(String siteId, String callName, Date upDate) {
		List<IncrementalVO> incrementalVOs = new ArrayList<IncrementalVO>();
		try {
			incrementalVOs = remoteOracleDao.callByName(siteId, upDate, callName);
		} catch (Exception e) {
			log.error("获取增量客户信息异常", e);
		}
		return incrementalVOs;
	}

	/**
	 * 
	 * v_DSTAREA表数据转本地对象
	 *
	 * @param dstareaInfos
	 * @return
	 * @throws SQLException
	 * @throws UnsupportedEncodingException
	 * @throws SerialException
	 * @throws ParseException
	 */
	public List<OrcaleDstArea> packDstareaInfo(List<Map<String, Object>> dstareaInfos) throws SerialException, UnsupportedEncodingException,
			SQLException, ParseException {
		List<OrcaleDstArea> dstareas = new ArrayList<OrcaleDstArea>();
		for (int i = 0, j = dstareaInfos.size(); i < j; i++) {
			Map<String, Object> temp = dstareaInfos.get(i);
			OrcaleDstArea dstarea = new OrcaleDstArea();
			dstarea.setId(Integer.parseInt(temp.get("FLDIDD").toString()));
			dstarea.setOfSites((String) temp.get("FLDOFSITES"));
			dstarea.setOfAreas((String) temp.get("FLDOFAREAS"));
			String outRegions = temp.get("FLDOUTREGIONS") == null ? "" : temp.get("FLDOUTREGIONS").toString();
			if (!StringUtils.isEmpty(outRegions)) {
				dstarea.setOutRegions(new SerialBlob(outRegions.getBytes("UTF-8")));
			}
			String regions = temp.get("FLDREGIONS") == null ? "" : temp.get("FLDREGIONS").toString();
			if (!StringUtils.isEmpty(regions)) {
				dstarea.setRegions(new SerialBlob(regions.getBytes("UTF-8")));
			}
			String tel = temp.get("FLDTELS") == null ? "" : temp.get("FLDTELS").toString();
			if (!StringUtils.isEmpty(tel)) {
				dstarea.setTel(new SerialBlob(tel.getBytes("UTF-8")));
			}
			dstarea.setFaxs((String) temp.get("FLDFAXS"));
			dstarea.setMobiles((String) temp.get("FLDMOBILES"));
			String fldadddayregions = temp.get("FLDADDDAYREGIONS") == null ? "" : temp.get("FLDADDDAYREGIONS").toString();
			if (!StringUtils.isEmpty(fldadddayregions)) {
				dstarea.setFldAddDayRegions(new SerialBlob(fldadddayregions.getBytes("UTF-8")));
			}
			dstarea.setOwners((String) temp.get("FLDOWNERS"));
			String updateTime = temp.get("FLDPUBDATET") == null ? "" : temp.get("FLDPUBDATET").toString();
			if (!StringUtils.isEmpty(updateTime)) {
				dstarea.setUpdate(df.parse(updateTime));
			}
			BigDecimal hide = (BigDecimal) temp.get("FLDHIDED");
			dstarea.setHided(hide.intValue());
			dstarea.setAddresss((String) temp.get("FLDADDRESSS"));
			dstarea.setRunTypes((String) temp.get("FLDRUNTYPES"));
			BigDecimal daofu = (BigDecimal) temp.get("FLDDAOFUFLAGD");
			dstarea.setDaoFuFlag(daofu.intValue());
			BigDecimal daishou = (BigDecimal) temp.get("FLDDAISHOUFLAGD");
			dstarea.setDaiShouFlag(daishou.intValue());
			BigDecimal jiri = (BigDecimal) temp.get("FLDJIRIFLAGD");
			BigDecimal daiqian = (BigDecimal) temp.get("FLDDAIQIANFLAGD");
			dstarea.setJiRiFlag(jiri.intValue());
			dstarea.setDaiQianFlag(daiqian.intValue());
			dstarea.setOfSite((String) temp.get("OFSITE"));
			dstarea.setOfArea((String) temp.get("OFAREA"));
			dstarea.setOfRegion((String) temp.get("OFREGION"));
			dstarea.setOfCity((String) temp.get("OFCITY"));
			BigDecimal daishouMax = (BigDecimal) temp.get("DAISHOUMAX");
			dstarea.setDaiShouMax(daishouMax.toString());
			dstarea.setRunStatus((String) temp.get("RUNSTATUS"));
			dstarea.setSynTime(new Date());
			dstarea.setDeleteFlag(0);
			dstareas.add(dstarea);
		}
		return dstareas;
	}

	public List<Customer> findFullCustomerInfo() {
		List<Map<String, Object>> customerMaps = new ArrayList<Map<String, Object>>();
		List<Customer> customers = new ArrayList<Customer>();
		try {
			customerMaps = remoteOracleDao.findFullCustomerInfo();
			customers = packCustomerInfo(customerMaps);
		} catch (DataAccessException e) {
			log.error("获取全量客户信息异常", e);
		}
		return customers;
	}

	public List<Customer> packCustomerInfo(List<Map<String, Object>> customerMaps) {
		List<Customer> customers = new ArrayList<Customer>();
		for (int i = 0, j = customerMaps.size(); i < j; i++) {
			Map<String, Object> temp = customerMaps.get(i);
			Customer customer = new Customer();
			customer.setTenantId(1);
			customer.setCustomerCode((String) temp.get("CUSTID"));
			customer.setCustomerName((String) temp.get("CUSTNAME"));
			customer.setAllName((String) temp.get("ALLNAME"));
			customer.setSiteCode((String) temp.get("SITEID"));
			customer.setSynTime(new Date());
			customer.setDeleteFlag(0);
			customers.add(customer);
		}
		return customers;
	}

	public List<Destination> findAreaInfoByIds(String[] ids) {
		List<Destination> destinations = new ArrayList<Destination>();
		if (ids.length > 0) {
			List<Map<String, Object>> list = remoteOracleDao.findAreaInfoByIds(ids);
			try {
				destinations = packDestination(list);
			} catch (ParseException e) {
				log.error("根据ids获取目的地信息异常", e);
			}
		}
		return destinations;
	}

	public List<Customer> findCustomerInfoByIds(String[] ids) {
		List<Customer> customers = new ArrayList<Customer>();
		if (ids.length > 0) {
			try {
				List<Map<String, Object>> list = remoteOracleDao.findCustomerInfoByIds(ids);
				customers = packCustomerInfo(list);
			} catch (DataAccessException e) {
				log.error("根据ids获取客户信息异常", e);
			}
		}
		return customers;
	}

	public List<OrcaleDstArea> findDstareaInfoByIds(String[] ids) {
		List<OrcaleDstArea> dstareas = new ArrayList<OrcaleDstArea>();
		if (ids.length > 0) {
			try {
				List<Map<String, Object>> list = remoteOracleDao.findDstareaInfoByIds(ids);
				dstareas = packDstareaInfo(list);
			} catch (Exception e) {
				log.error("根据ids获取区域信息异常", e);
			}
		}
		return dstareas;
	}

	/**
	 * 
	 * 从区域表中拆分省市信息
	 *
	 * @param dstAreas
	 * @return
	 */
	public void packOrUpdateAreaInfo(List<OrcaleDstArea> dstAreas) {
		if (dstAreas != null && dstAreas.size() > 0) {
			// 省市映射map
			Map<String, Set<String>> mapping = new HashMap<String, Set<String>>();
			for (int i = 0; i < dstAreas.size(); i++) {
				OrcaleDstArea dstArea = dstAreas.get(i);
				String mapkey = dstArea.getOfRegion();
				if (mapping.containsKey(mapkey)) {
					mapping.get(mapkey).add(dstArea.getOfCity());
				} else {
					Set<String> cityList = new HashSet<String>();
					cityList.add(dstArea.getOfCity());
					mapping.put(mapkey, cityList);
				}
			}
			for (Map.Entry<String, Set<String>> entry : mapping.entrySet()) {
				// 获取数据库当前最大areacode
				Integer areaId = areaDao.findMaxAreaId();
				Area area = areaDao.findByAreaId(areaId);
				int i = area == null ? 1 : Integer.parseInt(area.getAreaCode());
				List<Area> areas = new ArrayList<Area>();
				Area provinceArea = new Area();
				i++;
				provinceArea.setAreaCode(i + "");
				provinceArea.setAreaName(entry.getKey());
				provinceArea.setParentCode("0");
				areas.add(provinceArea);
				Set<String> cityList = entry.getValue();
				packCityByProvince(provinceArea, cityList, areas);
				areaDao.addAreas(areas);
			}
		}
	}

	/**
	 * 
	 * 封装城市信息，并与相应省份关联起来
	 *
	 * @param provinceArea
	 * @param citySet
	 * @param areas
	 */
	private void packCityByProvince(Area provinceArea, Set<String> citySet, List<Area> areas) {
		if (citySet.size() > 0 && areas != null) {
			String provinceCode = provinceArea.getAreaCode();
			int intAreaCode = Integer.parseInt(provinceCode);
			int i = 1;
			for (String value : citySet) {
				Area cityArea = new Area();
				cityArea.setAreaCode((intAreaCode + i) + "");
				i++;
				cityArea.setAreaName(value);
				cityArea.setParentCode(provinceCode);
				areas.add(cityArea);
			}
		}
	}

	/**
	 * 
	 * 校验站点表是否需要同步
	 * 
	 * @return true：需要 false：不需要
	 * @throws ParseException
	 */
	private boolean checkSiteIsNeedSyn() throws ParseException {
		String modifyLastTime = remoteOracleDao.getSiteLastUpTime();
		Integer orcSiteCount = remoteOracleDao.getSiteAllCount();
		String synLastTime = siteDao.findSiteLastSynTime();
		Integer loclSiteCount = siteDao.getSiteAllCount();
		if (loclSiteCount != null && loclSiteCount < 1) {
			return true;
		} else if (df.parse(modifyLastTime).after(df.parse(synLastTime))) {
			return true;
		} else if (orcSiteCount > loclSiteCount || orcSiteCount < loclSiteCount) {
			return true;
		}
		return false;
	}

	/**
	 * 
	 * 校验用户表是否需要同步
	 *
	 * @return true：需要 false：不需要
	 * @throws ParseException
	 */
	private boolean checkEmployIsNeedSyn() throws ParseException {
		String modifyLastTiem = remoteOracleDao.getEmployLastUpTiem();
		Integer orcUserCount = remoteOracleDao.getEmployLastAllCount();
		String loclSynTime = userDao.findUserLastSynTime();
		Integer loclUserCount = userDao.getUserAllCount();
		if (loclUserCount != null && loclUserCount < 1) {
			return true;
		} else if (df.parse(modifyLastTiem).after(df.parse(loclSynTime))) {
			return true;
		} else if (orcUserCount > loclUserCount || orcUserCount < loclUserCount) {
			return true;
		}
		return false;
	}

	/**
	 * 
	 * 定时同步数据
	 *
	 */
	public void synDataTask() {
		if (isStartTimedTask.equals("true")) {
			try {
				long startTime = System.currentTimeMillis();
				log.info("开始同步数据!" + df.format(new Date()));
				// 同步TS_DICT(类别信息,数据字典)数据
				// List<Dict> dicts = findFullDictInfo();// 获取远程oracle数据字典信息
				// if (dicts != null && dicts.size() > 0) {
				// log.info("开始同步TS_DICT表数据，同步条数" + dicts.size());
				// dictDao.deleteDictAllData();// 删除所有本地数据
				// dictDao.addDicts(dicts);
				// }
				List<DictItem> dictItems = packDictItem();
				if (dictItems != null && dictItems.size() > 0) {
					log.info("开始同步DictItem表数据，同步条数" + dictItems.size());
					dictDao.deleteDictItemData();
					dictDao.addDictItems(dictItems);
				}
				if (checkSiteIsNeedSyn()) {
					// 同步v_SiteInfo(站点信息表)
					List<Site> sites = findFullSiteInfo();
					if (sites != null && sites.size() > 0) {
						log.info("开始同步v_SiteInfo表数据，同步条数" + sites.size());
						siteDao.deleteSiteAllData();
						siteDao.addSites(sites);
					}
				}
				if (checkEmployIsNeedSyn()) {
					// 同步v_employeeinfo(巴枪登录用户表信息)
					List<User> users = findFullEmployeeInfo();
					if (users != null && users.size() > 0) {
						log.info("开始同步v_employeeinfo表数据，同步条数" + users.size());
						userDao.deleteUserAllData();
						userDao.addUsers(users);
					}

				}
				// 同步 v_customerinfo (客户表)
				Integer count = customerDao.queryByCustomercode();
				List<String> siteCodes = siteDao.getAllSiteCodes();
				if (count > 0) {
					// 增量更新
					String syntime = customerDao.getCustLastSynTime();
					List<String> saveOrUpdateCodes = new ArrayList<String>();
					List<String> deleteCodes = new ArrayList<String>();
					for (String siteCode : siteCodes) {
						List<IncrementalVO> incrementalVOs = remoteOracleDao.callByName(siteCode, df1.parse(syntime),
								ConstantEMS.CUST_STORED_PROCEDURE_NAME);
						for (int j = 0; j < incrementalVOs.size(); j++) {
							IncrementalVO incrementalVO = incrementalVOs.get(j);
							if (incrementalVO.getiFlag().equals(0) || incrementalVO.getiFlag().equals(1)) {
								saveOrUpdateCodes.add(incrementalVO.getId().toString());
							} else if (incrementalVO.getiFlag().equals(2)) {
								deleteCodes.add(incrementalVO.getId().toString());
							}
						}
					}
					log.info("开始增量同步 v_customerinfo表数据，删除" + deleteCodes.size() + "条，修改或新增" + saveOrUpdateCodes.size() + "条");
					if (deleteCodes.size() > 0) {
						customerDao.deleteCustomerByCodes(deleteCodes);
					}
					List<Customer> customers = findCustomerInfoByIds(saveOrUpdateCodes.toArray(new String[saveOrUpdateCodes.size()]));
					if (customers.size() > 0) {
						customerDao.saveOrUpdateCustomer(customers);
					}
				} else {
					// 全量更新
					List<Customer> customers = findFullCustomerInfo();
					log.info("开始全量同步 v_customerinfo表数据，同步条数" + customers.size());
					if (customers.size() > 0) {
						customerDao.saveOrUpdateCustomer(customers);
					}
				}
				// 同步TbAreaInfo - 目的地/抬头信息表(一个网点，有多个目的地)
				Integer destCount = destinationDao.queryByDestinationcode();
				Map<String, Object> map = new HashMap<String, Object>();
				if (destCount > 0) {
					// 增量更新
					String syntime = destinationDao.getDestLastSynTime();
					List<String> saveOrUpdateCodes = new ArrayList<String>();
					List<String> deleteCodes = new ArrayList<String>();
					for (String siteCode : siteCodes) {
						List<IncrementalVO> incrementalVOs = remoteOracleDao.callByName(siteCode, df1.parse(syntime),
								ConstantEMS.DEST_STORED_PROCEDURE_NAME);
						for (int j = 0; j < incrementalVOs.size(); j++) {
							IncrementalVO incrementalVO = incrementalVOs.get(j);
							if (incrementalVO.getiFlag().equals(0) || incrementalVO.getiFlag().equals(1)) {
								saveOrUpdateCodes.add(incrementalVO.getId().toString());
							} else if (incrementalVO.getiFlag().equals(2)) {
								deleteCodes.add(incrementalVO.getId().toString());
							}
						}
					}
					log.info("开始增量同步 TbAreaInfo表数据，删除" + deleteCodes.size() + "条，修改或新增" + saveOrUpdateCodes.size() + "条");
					if (deleteCodes.size() > 0) {
						destinationDao.deleteDestinationByCodes(deleteCodes);
					}
					List<Destination> destinations = findAreaInfoByIds(saveOrUpdateCodes.toArray(new String[saveOrUpdateCodes.size()]));
					if (destinations.size() > 0) {
						map.put("destinations", destinations);
						destinationDao.saveOrUpdateDestinations(map);
					}
				} else {
					// 全量更新
					List<Destination> destinations = findFullAreaInfo();
					log.info("开始全量同步 TbAreaInfo表数据，同步条数" + destinations.size());
					if (destinations.size() > 0) {
						map.put("destinations", destinations);
						destinationDao.saveOrUpdateDestinations(map);
					}
				}
				// 同步v_DSTAREA(区域表查询)表
				Integer dstCount = dstAreaDao.queryByDstAreaId();
				if (dstCount > 0) {
					// 增量更新
					String syntime = dstAreaDao.queryDstSynTime();
					List<String> saveOrUpdateCodes = new ArrayList<String>();
					List<Integer> deleteCodes = new ArrayList<Integer>();
					List<String> addCodes = new ArrayList<String>();
					for (String siteCode : siteCodes) {
						List<IncrementalVO> incrementalVOs = remoteOracleDao.callByName(siteCode, df1.parse(syntime),
								ConstantEMS.AREA_STORED_PROCEDURE_NAME);
						for (int j = 0; j < incrementalVOs.size(); j++) {
							IncrementalVO incrementalVO = incrementalVOs.get(j);
							if (incrementalVO.getiFlag().equals(0) || incrementalVO.getiFlag().equals(1)) {
								saveOrUpdateCodes.add(incrementalVO.getId().toString());
							} else if (incrementalVO.getiFlag().equals(2)) {
								deleteCodes.add(incrementalVO.getId());
							} else if (incrementalVO.getiFlag().equals(0)) {
								addCodes.add(incrementalVO.getId().toString());
							}
						}
					}
					log.info("开始增量同步v_DSTAREA表数据，删除" + deleteCodes.size() + "条，修改或新增" + saveOrUpdateCodes.size() + "条");
					if (deleteCodes.size() > 0) {
						dstAreaDao.deleteByDstAreaIds(deleteCodes);
					}
					List<OrcaleDstArea> dstAreas = findDstareaInfoByIds(saveOrUpdateCodes.toArray(new String[saveOrUpdateCodes.size()]));
					if (dstAreas.size() > 0) {
						dstAreaDao.saveOrUpdateDstAreas(dstAreas);
					}
					// 增量更新地区信息
					List<OrcaleDstArea> addAreas = findDstareaInfoByIds(addCodes.toArray(new String[addCodes.size()]));
					if (!addAreas.isEmpty()) {
						tenantDao.updateProviceVersion(1);
						packOrUpdateAreaInfo(addAreas);
					}
				} else {
					// 全量更新
					List<OrcaleDstArea> dstAreas = findFullDstareaInfo();
					log.info("开始全量同步 v_DSTAREA表数据，同步条数" + dstAreas.size());
					if (dstAreas.size() > 0) {
						packOrUpdateAreaInfo(dstAreas);
						tenantDao.updateProviceVersion(1);
						dstAreaDao.saveOrUpdateDstAreas(dstAreas);
					}
				}
				long endTime = System.currentTimeMillis();
				log.info("同步耗时：" + (endTime - startTime) / 1000 + "s");
				log.info("同步数据结束：" + df.format(new Date()));
			} catch (DataAccessException e) {
				log.error("同步数据出现异常", e);
			} catch (ParseException e) {
				log.error("同步数据出现日期转换异常", e);
			}
		} else {
			log.info("本机定时任务处于关闭状态");
		}
	}

	/**
	 * 
	 * 定时删除历史表中的数据
	 *
	 */
	public void delAllHistoryTask() {
		if (isStartTimedTask.equals("true")) {
			log.info("开始执行删除历史记录任务：" + df.format(new Date()));
			collectBillDao.delCollectBillHistory();
			signBillDao.delSignBillHistory();
			transitBillDao.delTransitBillHistory();
		} else {
			log.info("本机定时任务处于关闭状态");
		}
	}
}
