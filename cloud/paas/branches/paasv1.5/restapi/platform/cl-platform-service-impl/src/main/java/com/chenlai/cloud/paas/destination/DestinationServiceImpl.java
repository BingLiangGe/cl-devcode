/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.destination;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.dubbo.common.utils.CollectionUtils;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;

/**
 * 目的地服务实现类
 * 
 * @author Summer.Wu
 */
@Service("destinationService")
public class DestinationServiceImpl implements IDestinationService {
	@Autowired
	private IDestinationDao destinationDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<String> findBranchCodeByDestinantionCodes(List<String> destinantionCodes, Integer tenantId) {
		return destinationDao.findDestinationByDestinantionCodes(destinantionCodes, tenantId);
	}

	@Override
	public List<Destination> findDestinationByTenantId(Integer tenantId) {
		return destinationDao.findDestinationByTenantId(tenantId);
	}

	@Override
	public void save(Integer tenantId, StaticExchangeEntity<Destination> entities) {
		List<Destination> destinations = entities.getMain();
		if (destinations != null && destinations.size() != 0) {
			List<Destination> updateRows = ChangedEntitySplitter.getUpdatedEntity(destinations);
			List<Destination> deleteRows = ChangedEntitySplitter.getDeletedEntity(destinations);
			List<Destination> insertRows = ChangedEntitySplitter.getInsertedEntity(destinations);
			if (insertRows != null && insertRows.size() > 0) {
				for (int i = 0; i < insertRows.size(); i++) {
					Destination destination = insertRows.get(i);
					destination.setTenantId(tenantId);

					List<String> validateDestinationCode = destinationDao.validateDestinationCode(destination);

					List<String> validateDestinationName = destinationDao.validateDestinationName(destination);

					if (validateDestinationCode.size() > 0 || validateDestinationName.size() > 0) {
						Map<String, Object> extraInfo = new HashMap<String, Object>();
						if (validateDestinationCode.size() > 0) {
							extraInfo.put("code", "目的地编号：" + validateDestinationCode.get(0) + " 已存在，请重新输入！");
						}
						if (validateDestinationName.size() > 0) {
							extraInfo.put("name", "目的地名称：" + validateDestinationName.get(0) + " 已存在，请重新输入！");
						}
						entities.setErrorCode("d0001");
						entities.setExtraInfo(extraInfo);
						return;
					}
					destinationDao.insert(destination);
				}
			}
			if (updateRows != null && updateRows.size() > 0) {
				for (int i = 0; i < updateRows.size(); i++) {
					Destination destination = updateRows.get(i);
					destination.setTenantId(tenantId);

					List<String> validateDestinationName = destinationDao.validateDestinationName(destination);

					if (validateDestinationName.size() > 0) {
						Map<String, Object> extraInfo = new HashMap<String, Object>();
						if (validateDestinationName.size() > 0) {
							extraInfo.put("name", "目的地名称：" + validateDestinationName.get(0) + " 已存在，请重新输入！");
						}
						entities.setErrorCode("d0001");
						entities.setExtraInfo(extraInfo);
						return;
					}

					destinationDao.update(destination);
				}
			}
			if (deleteRows != null && deleteRows.size() > 0) {
				for (int i = 0; i < deleteRows.size(); i++) {
					destinationDao.deleteByDestinationCode(deleteRows.get(i).getDestinationCode(), tenantId);
				}
			}

			// 更新业务对象的版本号
			dynamicEntityService.changeBOVersion(tenantId, "pub_destination");
		}
	}

	@Override
	public List<Destination> findDestinationByEntity(Destination destination) {
		List<Destination> result = destinationDao.findDestinationByEntity(destination);
		if (CollectionUtils.isEmpty(result)) {
			return null;
		}
		Set<String> citys = new HashSet<String>();
		Set<String> provinces = new HashSet<String>();
		for (Destination tempDestination : result) {
			citys.add(tempDestination.getCity());
			provinces.add(tempDestination.getProvince());
		}
		List<Map<String, Object>> citysList = destinationDao.findCitysByCodes(citys, destination.getTenantId());
		List<Map<String, Object>> provincesList = destinationDao.findProvincesByCodes(provinces, destination.getTenantId());
		Destination cityDestination;
		for (Map<String, Object> map : citysList) {
			cityDestination = new Destination();
			String areaCode = map.get("areaCode").toString();
			String areaName = map.get("areaName").toString();
			if (map.get("parentAreaCode") != null) {
				String parentAreaCode = map.get("parentAreaCode").toString();
				cityDestination.setProvince(parentAreaCode);
				cityDestination.setParentArea("province_" + parentAreaCode);
			}
			cityDestination.setAreaCode("city_" + areaCode);
			cityDestination.setCity(areaCode);
			cityDestination.setDestinationName(areaName);
			result.add(cityDestination);
		}
		Destination provinceDestination;
		for (Map<String, Object> map : provincesList) {
			provinceDestination = new Destination();
			String areaCode = map.get("areaCode").toString();
			String areaName = map.get("areaName").toString();
			if (map.get("parentAreaCode") != null) {
				String parentAreaCode = map.get("parentAreaCode").toString();
				provinceDestination.setParentArea(parentAreaCode);
			}
			provinceDestination.setAreaCode("province_" + areaCode);
			provinceDestination.setProvince(areaCode);
			provinceDestination.setDestinationName(areaName);
			result.add(provinceDestination);
		}
		return result;
	}

}
