/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.bizobject;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.DynamicExchangeEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.entity.SessionUser;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;
import com.chenlai.cloud.paas.common.util.MD5Util;
import com.chenlai.cloud.paas.common.util.RedisCacheUtils;
import com.chenlai.cloud.paas.user.IUserService;

/**
 * 动态实体对象的操作入口类
 * 
 * @auther Terry.Zhong
 */
@RestController
@RequestMapping("/dynamicentity")
public class DynamicEntityController {
	/**
	 * 日志读写器
	 */
	private static Logger logger = LoggerFactory.getLogger(DynamicEntityController.class);

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Autowired
	private IBranchService branchService;

	@Autowired
	private IUserService userService;

	/**
	 * 用户定义的业务对象代码
	 */
	private final static String PUB_USER = "pub_user";

	/**
	 * 外部用户定义的业务对象代码
	 */
	private final static String PUB_USER_CUSTOMER = "pub_user_customer";

	/**
	 * 网点的业务对象代码
	 */
	private final static String PUB_BRANCH = "pub_branch";

	/**
	 * 员工的业务对象代码
	 */
	private final static String PUB_STAFF = "pub_staff";

	/**
	 * 子单号起始配置
	 */
	private final static String PUB_CHILDBILLSTART = "pub_childbillstart";

	/**
	 * 手续费的业务对象代码
	 */
	private final static String PUB_SERVICEFEE = "pub_servicefee";

	@RequestMapping(value = "/save", method = RequestMethod.POST)
	public DynamicExchangeEntity save(HttpServletRequest request, @RequestBody DynamicExchangeEntity entity) {
		try {
			entity.setErrorCode("p1005");
			entity.setErrorMessage(MessageHelper.getMessage("p1005"));

			// 从会话中获取租户ID
			SessionUser sessionUser = RedisCacheUtils.getUser(request);
			Integer tenantId = sessionUser.getTenantId();

			// 前台传入的额外参数，必填参数
			String boCode = "";
			if (entity.getExtraInfo() != null) {
				boCode = entity.getExtraInfo().get("bocode").toString();
			}

			// 如果当前是用户业务对象的保存,则生成初始化密码
			List<? extends IDynamicEntity> list = entity.getMain();

			// 判断当前的基础资料数据是否可进行删除
			List<IDynamicEntity> deleteList = new ArrayList<IDynamicEntity>();
			for (IDynamicEntity dynamicEntity : list) {
				if (dynamicEntity.deleted()) {
					deleteList.add(dynamicEntity);
				}
			}
			if (deleteList.size() > 0) {
				boolean result = dynamicEntityService.check(tenantId, boCode, deleteList);
				if (result) {
					entity.setErrorCode("p1020");
					entity.setErrorMessage(MessageHelper.getMessage("p1020"));
					return entity;
				}
			}

			// 新增用户时需要初始化用户密码
			if (PUB_USER.equals(boCode) || PUB_USER_CUSTOMER.equals(boCode)) {
				for (IDynamicEntity dynamicEntity : list) {
					if (dynamicEntity.inserted()) {
						// 检测用户名是否重复
						String userCode = dynamicEntity.getValue("userCode");
						String userName = dynamicEntity.getValue("userName");
						boolean result = userService.exists(tenantId, -1, userCode, userName);
						if (result) {
							entity.setErrorCode("p1025");
							entity.setErrorMessage(MessageHelper.getMessage("p1025"));
							return entity;
						}

						// 取得前台输入的手机号码
						String telephone = dynamicEntity.getValue("tel");

						// 截取手机号码后六位
						if (telephone != null && telephone.length() > 5) {
							telephone = telephone.substring(telephone.length() - 6, telephone.length());
						}

						dynamicEntity.put("password", MD5Util.md5(telephone));
					} else if (dynamicEntity.updated()) {
						// 检测用户名是否重复
						Integer userId = Integer.parseInt(String.valueOf(dynamicEntity.getValue("userId")));
						String userCode = dynamicEntity.getValue("userCode");
						String userName = dynamicEntity.getValue("userName");
						boolean result = userService.exists(tenantId, userId, userCode, userName);
						if (result) {
							entity.setErrorCode("p1025");
							entity.setErrorMessage(MessageHelper.getMessage("p1025"));
							return entity;
						}
					}
				}
			} else if (PUB_CHILDBILLSTART.equals(boCode)) { // 子单号起始配置
				for (IDynamicEntity dynamicEntity : list) {
					// 检查是否有传“主单是否作为子单”值
					Boolean asChildBill = dynamicEntity.getValue("asChildBill");
					if (asChildBill == null) {
						// 默认为否
						dynamicEntity.setValue("asChildBill", false);
					}
				}
			} else if (PUB_STAFF.equals(boCode)) {// 员工离职时需更新对应的用户状态为未启用
				// 保存离职的员工列表
				List<IDynamicEntity> updateList = new ArrayList<IDynamicEntity>();
				IDynamicEntity updateEntity = null;

				// 保存每个离职员工的更新条件
				List<Map<String, Object>> paramsMaps = new ArrayList<Map<String, Object>>();
				Map<String, Object> paramsMap = null;

				// 遍历员工的数据集
				for (IDynamicEntity dynamicEntity : list) {
					if (dynamicEntity.updated()) {
						Integer state = Integer.parseInt(String.valueOf(dynamicEntity.getValue("state")));
						// 离职状态
						if (state == 0) {
							updateEntity = new DynamicEntity();
							updateEntity.setValue("isEnabled", 0);
							updateList.add(updateEntity);

							paramsMap = new HashMap<String, Object>();
							paramsMap.put("staffId", dynamicEntity.getValue("staffId"));
							paramsMaps.add(paramsMap);
						}
					}
				}

				// 更新对应用户的状态
				if (updateList.size() > 0) {
					dynamicEntityService.update(tenantId, PUB_USER, updateList, paramsMaps);
				}
			} else if (PUB_BRANCH.equals(boCode)) {
				// 网点信息维护时需要动态产生内部编码
				boolean result = branchService.saveBranch(tenantId, list);
				if (result) {
					entity.setErrorCode(null);
					entity.setErrorMessage(MessageHelper.getMessage("p1004"));
				}
				return entity;
			} else if (PUB_SERVICEFEE.equals(boCode)) {
				// 查询条件
				Map<String, Object> paramsMap = new HashMap<String, Object>();
				paramsMap.put("tenantId", tenantId);

				// 当前租户的手续费名称列表
				Map<String, String> listMap = new HashMap<String, String>();
				List<IDynamicEntity> arrays = dynamicEntityService.find(tenantId, boCode, paramsMap);

				// 遍历数据集
				for (IDynamicEntity dynamicEntity : list) {
					// 列表值是否重复的检测
					String branchCode = dynamicEntity.getValue("branchCode");
					String feeName = dynamicEntity.getValue("feeName");

					// 从map里面读取财务中心的数据
					String object = listMap.get(branchCode);
					if (object != null && object.contains(feeName)) {
						entity.setErrorCode("p1026");
						entity.setErrorMessage(MessageHelper.getMessage("p1026"));

						return entity;
					}

					// 保存到map对象中
					listMap.put(branchCode, object + "," + feeName);

					// 验证是否与数据库重复
					if (dynamicEntity.inserted()) {
						// 数据库值是否重复的检测
						for (IDynamicEntity tempEntity : arrays) {
							String _branchCode = tempEntity.getValue("branchCode");
							String _feeName = tempEntity.getValue("feeName");
							if (_branchCode.equals(branchCode) && _feeName.equals(feeName)) {
								entity.setErrorCode("p1026");
								entity.setErrorMessage(MessageHelper.getMessage("p1026"));

								return entity;
							}
						}
					} else if (dynamicEntity.updated()) {
						// 读取数据的记录ID
						Integer feeId = dynamicEntity.getValue("feeId");

						// 数据库值是否重复的检测
						for (IDynamicEntity tempEntity : arrays) {
							Integer _feeId = tempEntity.getValue("feeId");
							String _branchCode = tempEntity.getValue("branchCode");
							String _feeName = tempEntity.getValue("feeName");
							if (_feeId != feeId && _branchCode.equals(branchCode) && _feeName.equals(feeName)) {
								entity.setErrorCode("p1026");
								entity.setErrorMessage(MessageHelper.getMessage("p1026"));

								return entity;
							}
						}
					}
				}
			}

			// 其他的基础资料调用动态接口保存
			boolean result = dynamicEntityService.save(tenantId, boCode, list);
			if (result) {
				entity.setErrorCode(null);
				entity.setErrorMessage(MessageHelper.getMessage("p1004"));
			}
		} catch (SQLException e) {
			logger.error("保存动态实体类出错:", e);
			e.printStackTrace();

			entity.setErrorCode("p1006");
			entity.setErrorMessage(MessageHelper.getMessage("p1006"));
		} catch (CLException e) {
			logger.error("保存动态实体类出错:", e);
			e.printStackTrace();

			entity.setErrorCode(e.getCode());
			entity.setErrorMessage(e.getMessage());
		}

		return entity;
	}

	@RequestMapping(value = "/query", method = RequestMethod.POST)
	public DynamicExchangeEntity query(HttpServletRequest request, @RequestBody DynamicExchangeEntity entity) {
		try {
			// 从会话中获取租户ID
			SessionUser sessionUser = RedisCacheUtils.getUser(request);
			Integer tenantId = sessionUser.getTenantId();

			// 请求参数
			Map<String, Object> params = new HashMap<String, Object>();
			// 添加租户过滤条件
			params.put("tenantId", tenantId);

			// 业务对象编码
			String boCode = "";

			// 读取请求参数
			if (entity.getSimpleCriteria() != null) {
				// 取得业务对象编码
				boCode = (String) entity.getSimpleCriteria().get("bocode");

				// 取得是否输入所属网点的标识
				String branchCodeBackup = (String) entity.getSimpleCriteria().get("branchCodeBackup");
				if ("0".equals(branchCodeBackup)) {
					params.put("branchCode", sessionUser.getBranchCode());
				}

				// 把所有参数加入查询条件中
				params.putAll(entity.getSimpleCriteria());

				// 过滤掉查询条件为空的字段
				Set<String> keys = params.keySet();
				List<String> deleteList = new ArrayList<String>();
				for (String key : keys) {
					Object value = params.get(key);
					if (value == null) {
						deleteList.add(key);
					}
				}
				for (String deleteKey : deleteList) {
					params.remove(deleteKey);
				}
			}

			// 查询数据
			List<IDynamicEntity> entities = dynamicEntityService.find(tenantId, boCode, params, true);
			if ("pub_branch".equals(boCode)) {
				for (IDynamicEntity dynamicEntity : entities) {
					dynamicEntity.setValue("parentBranchOld", dynamicEntity.getValue("parentBranch"));
				}
			}
			entity.setMain(entities);
		} catch (SQLException e) {
			logger.error("查询动态实体类出错:", e);
			e.printStackTrace();
			entity.setMain(null);
		}

		return entity;
	}
}
