/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.wms.goods;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.StaticExchangeEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.session.UserSession;
import com.chenlai.cloud.paas.common.session.UserSessionContext;
import com.chenlai.cloud.paas.common.util.ImageUtil;
//import com.chenlai.cloud.paas.filemanager.fileupload.IFileUpload;
import com.chenlai.cloud.paas.sequencerule.service.ISequenceRuleService;
import com.chenlai.cloud.wms.common.WMSConstant;
import com.chenlai.cloud.wms.goods.entity.Goods;
import com.chenlai.cloud.wms.goods.entity.GoodsMain;
import com.chenlai.cloud.wms.goods.entity.GoodsSub;
import com.chenlai.cloud.wms.goods.service.IGoodsService;
import com.chenlai.cloud.wms.util.GoodsUtil;

/**
 * 商品(货物)Controller
 *
 * @author swing.luo
 */
@RestController
@RequestMapping("/goods")
public class GoodsController {
	private static Logger logger = Logger.getLogger(GoodsController.class);

	@Autowired
	private IGoodsService goodsService;

	@Autowired
	private ISequenceRuleService sequenceRuleService;

	/*
	 * @Autowired private IFileUpload fileUpload;
	 */

	/**
	 * 货物的bocode
	 */
	private final static String GOODS_BOCODE = "w_pub_goods";

	/**
	 *
	 * 查询货物列表
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/findlist", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsMain> findList(@RequestBody StaticExchangeEntity<GoodsMain> entities) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> criteria = entities.getSimpleCriteria();
		Goods model = null;
		String barCode = null;
		String goodsName = null;
		Integer customerId = null;
		Integer packageTypeId = null;
		String supplierName = null;
		String brand = null;
		boolean isQuery = false;
		try {
			if (criteria != null) {
				barCode = (String) entities.getSimpleCriteria().get("barCode");
				if (StringUtils.isNotBlank(barCode)) {
					isQuery = true;
				}
				goodsName = (String) entities.getSimpleCriteria().get("goodsName");
				if (StringUtils.isNotBlank(goodsName)) {
					isQuery = true;
				}

				Object customerIdParam = entities.getSimpleCriteria().get("customerId");
				if (customerIdParam != null) {
					customerId = NumberUtils.toInt(customerIdParam.toString());
					isQuery = true;
				}
				Object packageTypeIdParam = entities.getSimpleCriteria().get("packageTypeId");
				if (packageTypeIdParam != null) {
					packageTypeId = NumberUtils.toInt(packageTypeIdParam.toString());
					isQuery = true;
				}
				supplierName = (String) entities.getSimpleCriteria().get("supplierName");
				if (StringUtils.isNotBlank(supplierName)) {
					isQuery = true;
				}
				brand = (String) entities.getSimpleCriteria().get("brand");
				if (StringUtils.isNotBlank((String) criteria.get("brand"))) {
					isQuery = true;
				}
			}
			// 判断至少输入一个查询条件
			if (!isQuery) {
				throw new CLException("wg1002");
			}
			// 设置查询条件
			model = new Goods();
			model.setTenantId(tenantId);
			model.setBarCode(barCode);
			model.setGoodsName(goodsName);
			model.setCustomerId(customerId);
			model.setPackageTypeId(packageTypeId);
			model.setSupplierName(supplierName);
			model.setBrand(brand);
			List<Goods> goodsList = goodsService.findList(model);
			entities.setMain(GoodsUtil.builder(goodsList));
			return entities;
		} catch (Exception e) {
			throw e;
		} finally {
			tenantId = null;
			criteria = null;
			model = null;
			barCode = null;
			goodsName = null;
			customerId = null;
			packageTypeId = null;
			supplierName = null;
		}
	}

	/**
	 *
	 * 查询货物列表
	 *
	 * @param entities
	 * @return
	 */
	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public StaticExchangeEntity<GoodsMain> save(@RequestBody StaticExchangeEntity<GoodsMain> entities) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		List<GoodsMain> goodsMainList = null;
		List<Goods> goodsList = null;
		Map<String, GoodsSub> goodsSubMap = null;
		List<String> childrenGoodsIds = null;
		try {
			// 设置货号
			goodsMainList = entities.getMain();
			goodsSubMap = new HashMap<String, GoodsSub>();
			childrenGoodsIds = new ArrayList<String>();
			for (GoodsMain main : goodsMainList) {
				main.setTenantId(tenantId);
				main.setBranchCode(branchCode);
				if (main.getChildren() == null || main.getChildren().isEmpty()) {
					throw new CLException("wg1001", new String[] { main.getBarCode() });
				}
				for (GoodsSub goodsSub : main.getChildren()) {
					if (main.updated() && goodsSub.getGoodsId() != null) {
						childrenGoodsIds.add(goodsSub.getGoodsId().toString());

						// wg1108=对不起!您所修改的货物信息被使用不能更改!
						boolean findByGoodsIdCount = goodsService.findByGoodsIdCount(tenantId, goodsSub.getGoodsId());
						if (findByGoodsIdCount) {
							throw new CLException("wg1108", MessageHelper.getMessage("wg1108"));
						}
					}
					if (StringUtils.isBlank(goodsSub.getGoodsCode())) {
						goodsSub.setGoodsCode(generateGoodsCode(tenantId));
					}
					goodsSubMap.put(goodsSub.getGoodsCode(), goodsSub);
				}

				// 新增时判断货号唯一
				if (main.inserted()) {
					Integer customerId = main.getCustomerId();
					// wg1104=货号不能重复!
					int barCodeCount = goodsService.findByBarCodeCount(tenantId, branchCode, customerId, main.getBarCode());
					if (barCodeCount > 0) {
						throw new CLException("wg1104", MessageHelper.getMessage("wg1104"));
					}
					// wg1105=货物名称不能重复!
					int goodsNameCount = goodsService.findByGoodsNameCount(tenantId, branchCode, customerId, main.getGoodsName());
					if (goodsNameCount > 0) {
						throw new CLException("wg1105", MessageHelper.getMessage("wg1105"));
					}
				}

				// 修改时判断货号唯一
				if (main.updated()) {
					main.setGoodsIds(childrenGoodsIds);
					// wg1104=货号不能重复!
					boolean findByBarCodeAndGoodsId = goodsService.findByBarCodeAndGoodsId(main);
					if (findByBarCodeAndGoodsId) {
						throw new CLException("wg1106", MessageHelper.getMessage("wg1106"));
					}
					// wg1104=货物名称不能重复!
					boolean findByGoodsNameAndGoodsId = goodsService.findByGoodsNameAndGoodsId(main);
					if (findByGoodsNameAndGoodsId) {
						throw new CLException("wg1107", MessageHelper.getMessage("wg1107"));
					}
				}
			}

			// 将goodssub记录转换成goods信息
			goodsList = GoodsUtil.parser(goodsMainList);
			// 保存货物信息
			goodsService.save(tenantId, GOODS_BOCODE, goodsList);
			// 将id继续反写回goodsSub，提供给页面使用。
			for (Goods goods : goodsList) {
				GoodsSub sub = goodsSubMap.get(goods.getGoodsCode());
				if (sub != null && sub.getGoodsId() == null) {
					sub.setGoodsId(goods.getGoodsId());
				}
			}
			entities.setMain(goodsMainList);
			return entities;
		} catch (Exception e) {
			throw e;
		} finally {
			tenantId = null;
			branchCode = null;
			goodsMainList = null;
			goodsList = null;
			goodsSubMap = null;
			childrenGoodsIds = null;
		}
	}

	/**
	 *
	 * 货物图片上传
	 *
	 * @param file 图片文件流
	 * @param startX 裁剪x坐标
	 * @param startY 裁剪y坐标
	 * @param width 裁剪宽度
	 * @param height 裁剪高度
	 * @param request
	 * @return 处理结果
	 */
	@RequestMapping(value = "/upload", method = RequestMethod.POST)
	public Map<String, Object> uploadPic(@RequestParam("file") MultipartFile file, Integer startX, Integer startY, Integer width, Integer height) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		Map<String, Object> resultMap = null;
		InputStream source = null;
		ByteArrayOutputStream byteOut = null;
		ImageUtil imageUtil = null;
		String url = null;
		try {
			resultMap = new HashMap<String, Object>();
			source = file.getInputStream();
			byteOut = new ByteArrayOutputStream();
			if (logger.isDebugEnabled()) {
				logger.debug("开始上传货物图片: fileName = " + file.getOriginalFilename() + " - size = " + file.getSize());
			}
			// 设置图片来源及输出
			imageUtil = new ImageUtil();
			imageUtil.of(source).to(byteOut);
			// 判断图片宽度不能低于最低宽度
			if (imageUtil.getImageWidth() < WMSConstant.GOODS_IMAGE_MIN_WIDTH) {
				throw new CLException("wg1102", new Object[] { WMSConstant.GOODS_IMAGE_MIN_HEIGHT });
			}
			// 判断图片宽度不能低于最低高度
			if (imageUtil.getImageHeight() < WMSConstant.GOODS_IMAGE_MIN_HEIGHT) {
				throw new CLException("wg1103", new Object[] { WMSConstant.GOODS_IMAGE_MIN_HEIGHT });
			}
			// 判断是否设置裁图坐标，未设置不对图片进行裁剪，
			if (startX != null && startY != null && width != null && height != null) {
				imageUtil.get(startX, startY, width, height);
			}
			// 对图片进行压缩
			imageUtil.zoom(WMSConstant.GOODS_IMAGE_ZOOM_WIDTH, WMSConstant.GOODS_IMAGE_ZOOM_HEIGHT).create().destroy();
			// url = fileUpload.uploadFile(String.valueOf(tenantId), WMSConstant.WMS_PRODUCT_CODE, file.getOriginalFilename(), byteOut.toByteArray());
			if (logger.isDebugEnabled()) {
				logger.debug("上传货物图片成功: url = " + url);
			}
			resultMap.put("url", url);
			return resultMap;
		} catch (CLException e) {
			throw e;
		} catch (Exception e) {
			logger.error("上传货物图片失败", e);
			throw new CLException(e, "wg1101", MessageHelper.getMessage("wg1101"));
		} finally {
			try {
				tenantId = null;
				resultMap = null;
				imageUtil = null;
				if (byteOut != null) {
					byteOut.close();
					byteOut = null;
				}
				if (source != null) {
					source.close();
					source = null;
				}
			} catch (IOException e) {
				logger.info(e);
			}
		}

	}

	/**
	 *
	 * 查询货物列表 入库订单模块
	 *
	 * @param condition 查询条件对象
	 * @param request
	 * @return 结果
	 */
	@RequestMapping(value = "/findgoodslist", method = RequestMethod.POST)
	public DynamicExchangeEntity findGoodsList(@RequestBody DynamicExchangeEntity condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();
		if (simpleCriteria != null) {
			Integer customerId = (Integer) simpleCriteria.get("customerId");
			params.put("tenantId", tenantId);
			params.put("customerId", customerId);
			params.put("branchCode", branchCode);
		}
		condition.setMain(goodsService.findGoodsList(params));
		return condition;
	}

	/**
	 *
	 * 查询货物列表 入库订单模块
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findgoodsdetaillist", method = RequestMethod.POST)
	public DynamicExchangeEntity findGoodsDetailList(@RequestBody DynamicExchangeEntity condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();
		if (simpleCriteria != null) {
			Integer customerId = (Integer) simpleCriteria.get("customerId");
			String barCode = (String) simpleCriteria.get("barCode");
			params.put("tenantId", tenantId);
			params.put("customerId", customerId);
			params.put("branchCode", branchCode);
			params.put("barCode", barCode);
		}
		condition.setMain(goodsService.findGoodsDetailList(params));
		return condition;
	}

	/**
	 * 查询货物列表 出库订单模块（牵涉到库存数量）
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findstockgoodslist", method = RequestMethod.POST)
	public DynamicExchangeEntity findStockGoodsList(@RequestBody DynamicExchangeEntity condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();
		if (simpleCriteria != null) {
			Integer customerId = (Integer) simpleCriteria.get("customerId");
			params.put("tenantId", tenantId);
			params.put("customerId", customerId);
			params.put("branchCode", branchCode);
		}
		condition.setMain(goodsService.findStockGoodsList(params));
		return condition;
	}

	/**
	 *
	 * 查询货物列表 出库订单模块（牵涉到库存数量）
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findstockgoodsdetaillist", method = RequestMethod.POST)
	public DynamicExchangeEntity findStockGoodsDetailList(@RequestBody DynamicExchangeEntity condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();
		if (simpleCriteria != null) {
			Integer customerId = (Integer) simpleCriteria.get("customerId");
			String barCode = (String) simpleCriteria.get("barCode");
			params.put("tenantId", tenantId);
			params.put("customerId", customerId);
			params.put("branchCode", branchCode);
			params.put("barCode", barCode);
		}
		condition.setMain(goodsService.findStockGoodsDetailList(params));
		return condition;
	}

	/**
	 *
	 * 查询货物列表 入库订单修改模块
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findgoodslist/byorder/query", method = RequestMethod.POST)
	public DynamicExchangeEntity findGoodsListByOrderId(@RequestBody DynamicExchangeEntity condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();
		if (simpleCriteria != null) {
			Integer customerId = (Integer) simpleCriteria.get("customerId");
			Integer orderId = (Integer) simpleCriteria.get("orderId");
			String barCode = (String) simpleCriteria.get("barCode");
			params.put("tenantId", tenantId);
			params.put("customerId", customerId);
			params.put("branchCode", branchCode);
			params.put("barCode", barCode);
			params.put("orderId", orderId);
		}
		condition.setMain(goodsService.findGoodsListByOrderId(params));
		return condition;
	}

	/**
	 *
	 * 查询货物列表 出库订单修改模块
	 *
	 * @param condition
	 * @param request
	 * @return
	 */
	@RequestMapping(value = "/findstockgoodslist/byorder/query", method = RequestMethod.POST)
	public DynamicExchangeEntity findStockGoodsListByOrderId(@RequestBody DynamicExchangeEntity condition) {
		UserSession userSession = UserSessionContext.getSessionContext();
		Integer tenantId = userSession.getTenantId();
		String branchCode = userSession.getBranchCode();
		Map<String, Object> simpleCriteria = condition.getSimpleCriteria();
		Map<String, Object> params = new HashMap<String, Object>();
		if (simpleCriteria != null) {
			Integer customerId = (Integer) simpleCriteria.get("customerId");
			Integer orderId = (Integer) simpleCriteria.get("orderId");
			String barCode = (String) simpleCriteria.get("barCode");
			params.put("tenantId", tenantId);
			params.put("customerId", customerId);
			params.put("branchCode", branchCode);
			params.put("barCode", barCode);
			params.put("orderId", orderId);
		}
		condition.setMain(goodsService.findStockGoodsListByOrderId(params));
		return condition;
	}

	/**
	 * 生成货物编码
	 *
	 * @param tenantId
	 * @return
	 */
	private String generateGoodsCode(Integer tenantId) {
		DynamicEntity entity = new DynamicEntity();
		entity.setValue("systemDate", new Date());
		String boCode = "w_pub_goods", fieldCode = "goodscode";
		return sequenceRuleService.generateSeqRuleNumber(tenantId, boCode, fieldCode, entity);
	}
}
