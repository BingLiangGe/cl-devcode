/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.stockin.stockin;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.OrderGoods;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.stockin.stockup.entity.StockUpSave;
import com.chenlai.cloud.wms.stockin.stockup.entity.Stockup;
import com.chenlai.cloud.wms.stockin.stockup.entity.StockupDetail;
import com.chenlai.cloud.wms.stockin.stockup.service.IStockupService;

/**
 * 上架清单控制器
 *
 * @author gavinzhou
 */
@RestController
@RequestMapping("stockup")
public class StockUpController {
	private Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private IStockupService stockUpService;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IGoodsService goodsService;

	/**
	 *
	 * 将生成的入库单数据保存到in_stockupdetail表中
	 *
	 * @param entity
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity saveInStockupDetail(@RequestBody StaticExchangeEntity<StockUpSave> entity) {
		DynamicExchangeEntity dynamicEntity = new DynamicExchangeEntity();
		StockUpSave stockupSave = entity.getMain().get(0);
		List<OrderGoods> goodsList = stockupSave.getGoods();
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Integer staffId = userSession.getStaffId();

		Stockup stockup = new Stockup();
		// @@check 重复执行代码：sessionUser.getTenantId(), 需提取到变量 - Tony
		stockup.setTenantId(tenantId);
		stockup.setBranchCode(branchCode);
		stockup.setStockupCode(stockupSave.getStockupCode());
		stockup.setStockupDate(stockupSave.getOrderDate());
		stockup.setOperatorId(staffId);
		stockup.setOperateTime(new Date());
		stockUpService.saveInStockup(stockup);
		List<StockupDetail> stockUpDetails = new ArrayList<StockupDetail>();
		if (goodsList != null) {
			Integer goodsCount = goodsList.size();
			for (Integer i = 0; i < goodsCount; i++) {
				StockupDetail stockUpDetail = new StockupDetail();
				// @@check 重复执行代码：stockup.getStockupId(), stockupSave.getOrderId(),goodsList.get(i) 需提取到变量 - Tony
				stockUpDetail.setStockupId(stockup.getStockupId());
				stockUpDetail.setTenantId(tenantId);
				stockUpDetail.setOrderId(stockupSave.getOrderId());
				stockUpDetail.setGoodsId(goodsList.get(i).getGoodsId());
				stockUpDetail.setWarehouseCode(goodsList.get(i).getWarehouseCode());
				stockUpDetail.setSeqno(goodsList.get(i).getSeqNo());
				stockUpDetail.setQuantity(goodsList.get(i).getQuantity());
				stockUpDetail.setStockDetailId(goodsList.get(i).getStockDetailId());
				stockUpDetails.add(stockUpDetail);
			}
		}
		if (stockUpDetails != null && stockUpDetails.size() > 0) {
			stockUpService.saveInStockupDetailList(stockUpDetails);
		}
		dynamicEntity.setErrorMessage("保存成功");
		return dynamicEntity;
	}

	/**
	 *
	 * 查询上架清单列表
	 *
	 * @param request
	 * @param branchCode 所属仓库
	 * @param stockUpCode 上架清单编号
	 * @param stockUpDate 下单时间
	 * @return
	 */
	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public StaticExchangeEntity<Stockup> queryStockUp(String branchCode, String stockUpCode, String stockUpDate) {
		// 保存返回的结果
		StaticExchangeEntity<Stockup> res = new StaticExchangeEntity<Stockup>();
		Integer tenantid = null;
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<Stockup> resultList = stockUpService.findStockupList(tenantid, branchCode, stockUpCode, stockUpDate);

		for (Stockup stockup : resultList) {
			Integer totalQuantity = stockUpService.findTotalQuantityByStockUpId(tenantid, stockup.getStockupId());
			stockup.setTotalQuantity(totalQuantity == null ? 0 : totalQuantity);
			try {
				IDynamicEntity dynamicEntity = dynamicEntityService.findById(tenantId, "pub_customer", stockup.getOperatorId());
				stockup.setCustomerCode((String) dynamicEntity.getValue("customerCode"));
				stockup.setCustomerName((String) dynamicEntity.getValue("customerShortName"));
			} catch (SQLException e) {
				log.error("查询客户出错:", e);
				res.setErrorCode("p1006");
				res.setErrorMessage(MessageHelper.getMessage("p1006"));
			}
		}

		res.setMain(resultList);
		return res;
	}

	/**
	 *
	 * 查询上架明细
	 *
	 * @param request
	 * @param stockupid
	 * @return
	 */
	@RequestMapping(value = "/query/detail", method = RequestMethod.POST)
	public StaticExchangeEntity<StockupDetail> queryDetail(String stockupid) {
		// 保存返回的结果
		StaticExchangeEntity<StockupDetail> res = new StaticExchangeEntity<StockupDetail>();
		Integer tenantid = null;
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		List<StockupDetail> details = new ArrayList<StockupDetail>();
		if (!StringUtils.isEmpty(stockupid)) {
			Integer intStockupid = Integer.parseInt(stockupid);
			details = stockUpService.findListByStockUpId(tenantid, intStockupid);
			for (StockupDetail stockupDetail : details) {
				Goods good = goodsService.findById(tenantid, stockupDetail.getGoodsId());
				stockupDetail.setGoodsCode(good.getGoodsCode());
			}

		}
		res.setMain(details);
		return res;
	}
}
