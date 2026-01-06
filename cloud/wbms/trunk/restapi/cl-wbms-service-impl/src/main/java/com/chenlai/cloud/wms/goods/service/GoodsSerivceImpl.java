/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.ChangedEntitySplitter;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.wms.goods.dao.IGoodsDao;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.GoodsMain;
import com.chenlai.cloud.wms.goods.entity.GoodsType;

/**
 * 商品（货物）Service实现类
 * 
 * @author swing.luo
 */
@Service("goodsService")
public class GoodsSerivceImpl implements IGoodsService {

	@Autowired
	private IGoodsDao goodsDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public List<Goods> findList(Goods model) {
		List<Goods> goodList = goodsDao.findList(model);
		return goodList;
	}

	@Override
	public List<Goods> findByIds(Integer tenantId, List<Integer> ids) {
		return goodsDao.findByIds(tenantId, ids);
	}

	@Override
	public Goods findByCode(Integer tenantId, String goodCode) {
		return goodsDao.findByCode(tenantId, goodCode);
	}

	@Override
	public Goods findById(Integer tenantId, Integer id) {
		return goodsDao.findById(tenantId, id);
	}

	@Override
	public void save(Integer tanantId, String boCode, List<Goods> goodsList) {
		List<Goods> insertRows = ChangedEntitySplitter.getInsertedEntity(goodsList);
		List<Goods> updateRows = ChangedEntitySplitter.getUpdatedEntity(goodsList);
		List<Goods> deleteRows = ChangedEntitySplitter.getDeletedEntity(goodsList);
		// 新增权限
		if (insertRows != null && !insertRows.isEmpty()) {
			for (Goods goods : insertRows) {
				goodsDao.insert(goods);
			}
		}
		// 修改权限
		if (updateRows != null && !updateRows.isEmpty()) {
			for (Goods goods : updateRows) {
				goodsDao.update(goods);
			}
		}
		// 删除权限
		if (deleteRows != null && !deleteRows.isEmpty()) {
			for (Goods goods : deleteRows) {
				// 删除权限
				goodsDao.delete(goods.getTenantId(), goods.getGoodsId());
			}
		}
		dynamicEntityService.changeBOVersion(tanantId, boCode);
	}

	@Override
	public List<Goods> findByBarCode(Integer tenantId, String branchCode, String barCode, Integer customerId) {
		return goodsDao.findByBarCode(tenantId, branchCode, barCode, customerId);
	}

	@Override
	public List<DynamicEntity> findGoodsList(Map<String, Object> params) {
		List<DynamicEntity> entity = goodsDao.findGoodsList(params);
		return entity;
	}

	@Override
	public List<DynamicEntity> findGoodsDetailList(Map<String, Object> params) {
		List<DynamicEntity> entity = goodsDao.findGoodsDetailList(params);
		return entity;
	}

	@Override
	public List<DynamicEntity> findStockGoodsList(Map<String, Object> params) {
		List<DynamicEntity> entity = goodsDao.findStockGoodsList(params);
		return entity;
	}

	@Override
	public List<DynamicEntity> findStockGoodsDetailList(Map<String, Object> params) {
		List<DynamicEntity> entity = goodsDao.findStockGoodsDetailList(params);
		return entity;
	}

	@Override
	public GoodsType findGoodsTypeById(Integer tenantId, Integer goodstypeId) {
		GoodsType goodsType = null;
		if (null != tenantId && goodstypeId != null) {
			goodsType = goodsDao.findGoodsTypeById(tenantId, goodstypeId);
		}
		return goodsType;
	}

	@Override
	public List<DynamicEntity> findGoodsListByOrderId(Map<String, Object> params) {
		List<DynamicEntity> entity = goodsDao.findGoodsListByOrderId(params);
		for (Map<String, Object> map : entity) {
			params.put("barCode", map.get("barCode"));
			List<DynamicEntity> detailEntity = goodsDao.findGoodsDetailListByOrderId(params);
			map.put("goods", detailEntity);
		}
		return entity;
	}

	@Override
	public List<DynamicEntity> findStockGoodsListByOrderId(Map<String, Object> params) {
		List<DynamicEntity> entity = goodsDao.findStockGoodsListByOrderId(params);
		for (Map<String, Object> map : entity) {
			params.put("barCode", map.get("barCode"));
			List<DynamicEntity> detailEntity = goodsDao.findStockGoodsDetailListByOrderId(params);
			map.put("goods", detailEntity);
		}
		return entity;
	}

	@Override
	public List<Goods> findByCustomerId(Integer tenantId, String branchCode, Integer customerId) {
		List<Goods> resultList = new ArrayList<Goods>();
		if (customerId != null) {
			resultList = goodsDao.findByCustomerId(tenantId, branchCode, customerId);
		}
		return resultList;
	}

	@Override
	public int findByBarCodeCount(Integer tenantId, String branchCode, Integer customerId, String barCode) {
		return goodsDao.findByBarCodeCount(tenantId, branchCode, customerId, barCode);
	}

	@Override
	public int findByGoodsNameCount(Integer tenantId, String branchCode, Integer customerId, String goodsName) {
		return goodsDao.findByGoodsNameCount(tenantId, branchCode, customerId, goodsName);
	}

	@Override
	public boolean findByBarCodeAndGoodsId(GoodsMain goods) {
		int count = goodsDao.findByBarCodeAndGoodsId(goods);
		return count == 0 ? false : true;
	}

	@Override
	public boolean findByGoodsNameAndGoodsId(GoodsMain goods) {
		int count = goodsDao.findByGoodsNameAndGoodsId(goods);
		return count == 0 ? false : true;
	}

	@Override
	public boolean findByGoodsIdCount(Integer tenantId, Integer goodsId) {
		int count = goodsDao.findByGoodsIdCount(tenantId, goodsId);
		return count == 0 ? false : true;
	}
}
