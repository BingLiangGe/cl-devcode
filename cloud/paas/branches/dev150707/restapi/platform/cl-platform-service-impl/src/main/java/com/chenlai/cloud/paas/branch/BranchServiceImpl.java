/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */
package com.chenlai.cloud.paas.branch;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.common.entity.DynamicEntity;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 网点服务实现类
 *
 * @author Terry.Zhong
 */
@Service("branchService")
public class BranchServiceImpl implements IBranchService {

	/**
	 * 内部编码的字符
	 */
	public final static char[] array = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K',
			'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z' };

	@Autowired
	private IBranchDao branchDao;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	@Override
	public boolean saveBranch(Integer tenantId, String branchsetting, List<? extends IDynamicEntity> list) throws CLException, SQLException {
		// 当前的上级网点编码与它底下子网点对象列表
		Map<String, List<Branch>> subBranchMap = new HashMap<String, List<Branch>>();

		// 当前上级网点的实体对象
		Map<String, Branch> parentBranchMap = new HashMap<String, Branch>();

		// 循环遍历
		for (IDynamicEntity dynamicEntity : list) {
			if (dynamicEntity.inserted()) {
				this.insertBranch(tenantId, subBranchMap, parentBranchMap, dynamicEntity);
			} else if (dynamicEntity.updated()) {
				this.updateBranch(tenantId, subBranchMap, parentBranchMap, dynamicEntity);
			} else if (dynamicEntity.deleted()) {
				this.deleteBranch(tenantId, branchsetting, dynamicEntity);
			}
		}

		// 更新业务对象的版本号
		dynamicEntityService.changeBOVersion(tenantId, "pub_branch");
		dynamicEntityService.changeBOVersion(tenantId, "view_settlementcenter");
		dynamicEntityService.changeBOVersion(tenantId, branchsetting);

		return true;
	}

	/**
	 * 更新网点
	 * 
	 * @param tenantId 租户ID
	 * @param subBranchMap 当前网点的上级网点编码与它子网点列表
	 * @param parentBranchMap 当前网点的上级网点集合
	 * @param dynamicEntity 网点实体类
	 */
	private void updateBranch(Integer tenantId, Map<String, List<Branch>> subBranchMap, Map<String, Branch> parentBranchMap,
			IDynamicEntity dynamicEntity) {
		// 网点实体类
		Branch branch = null;

		// 取得网点相关参数
		String branchCode = dynamicEntity.getValue("branchCode");
		String parentCode = dynamicEntity.getValue("parentBranch");
		String parentBranchOld = dynamicEntity.getValue("parentBranchOld");
		if (parentBranchOld == null) {
			parentBranchOld = parentCode;
		}

		// 当前网点的类型
		Integer branchType = Integer.parseInt(String.valueOf(dynamicEntity.getValue("branchType")));

		// 上级网点没有改变，直接更新网点对象
		if (parentCode.equals(parentBranchOld)) {
			// 生成入库的实体对象
			branch = this.createBranchEntity(tenantId, dynamicEntity);

			// 调用DAO接口保存入库
			branchDao.updateBranch(branch);
		} else {
			// 上级网点编码有更改
			// 取得当前上级网点的信息
			Branch currParentBranch = parentBranchMap.get(parentCode);
			if (currParentBranch == null) {
				currParentBranch = branchDao.findBranchByBranchCode(tenantId, parentCode);
				parentBranchMap.put(parentCode, currParentBranch);
			}

			// 取得先前上级网点的信息
			Branch oldParentBranch = parentBranchMap.get(parentBranchOld);
			if (oldParentBranch == null) {
				oldParentBranch = branchDao.findBranchByBranchCode(tenantId, parentBranchOld);
				parentBranchMap.put(parentBranchOld, oldParentBranch);
			}

			// 不允许网点做降级处理,同行网点[9]当作一级网点[3]处理
			int currParentBranchType = currParentBranch.getBranchType();
			if (currParentBranchType == 9) {
				currParentBranchType = 3;
			}
			int oldParentBranchType = oldParentBranch.getBranchType();
			if (oldParentBranchType == 9) {
				oldParentBranchType = 3;
			}
			if (currParentBranchType > oldParentBranchType) {
				throw new CLException("p1021", MessageHelper.getMessage("p1021"));
			}

			// 当前网点的网点类型不允许大于当前父网点的网点类型
			if (branchType == 9) {
				branchType = 3;
			}
			if (currParentBranchType > branchType) {
				throw new CLException("p1021", MessageHelper.getMessage("p1021"));
			}

			// 取得当前上级网点的子网点列表
			List<Branch> branchs = subBranchMap.get(parentCode);
			if (branchs == null) {
				// 取得当前上级网点编码的所有子网点列表
				branchs = branchDao.findSubBranchByParentCode(tenantId, parentCode);
				subBranchMap.put(parentCode, branchs);
			}

			// 取得当前网点的信息
			Branch currBranch = branchDao.findBranchByBranchCode(tenantId, branchCode);

			// 生成内部编码
			String innerCode = createInnerCode(currParentBranch.getInnerCode(), subBranchMap.get(parentCode));
			if (innerCode == null) {
				throw new CLException("p1024", MessageHelper.getMessage("p1024"));
			}
			dynamicEntity.put("innerCode", innerCode);

			// 取得原先网点的所有子网点列表
			List<Branch> oldBranchs = branchDao.findBranchAndSubBranch(branchCode, tenantId);
			if (oldBranchs != null && oldBranchs.size() > 0) {
				for (Branch info : oldBranchs) {
					// 先前的网点数据已经保存，不需要继续处理
					if (info.getBranchCode().equals(branchCode)) {
						continue;
					}

					// 修改原先网点的子网点数据
					if (info.getParentBranch().equals(branchCode)) {
						info.setInnerCode(info.getInnerCode().replace(currBranch.getInnerCode(), innerCode));
						if (currParentBranch.getBranchType() < oldParentBranch.getBranchType()) {
							info.setBranchType(info.getBranchType() - 1);
						}

						// 调用DAO接口更新内部网点
						branchDao.updateInnerCode(info);
					}
				}
			}

			// 生成入库的实体对象
			branch = createBranchEntity(tenantId, dynamicEntity);
			branch.setParentBranch(currParentBranch.getBranchCode());
			subBranchMap.get(parentCode).add(branch);

			// 调用DAO接口保存入库
			branchDao.updateBranch(branch);
		}
	}

	/**
	 * 新增网点
	 *
	 * @param tenantId 租户ID
	 * @param subBranchMap 当前网点的上级网点编码与它子网点列表
	 * @param parentBranchMap 当前网点的上级网点集合
	 * @param dynamicEntity 网点实体
	 */
	private void insertBranch(Integer tenantId, Map<String, List<Branch>> subBranchMap, Map<String, Branch> parentBranchMap,
			IDynamicEntity dynamicEntity) throws CLException {
		// 取得当前的网点编号
		String branchCode = dynamicEntity.getValue("branchCode");

		// 当前网点的类型
		Integer branchType = Integer.parseInt(String.valueOf(dynamicEntity.getValue("branchType")));

		// 判断网点编号是否已经存在
		if (branchDao.findBranchCount(tenantId, branchCode) > 0) {
			throw new CLException("p1022", MessageHelper.getMessage("p1022", new String[] { branchCode }));
		}

		// 取得当前上级网点编码
		String parentCode = dynamicEntity.getValue("parentBranch");

		// 取得当前上级网点的信息
		Branch parentBranch = parentBranchMap.get(parentCode);
		if (parentBranch == null) {
			parentBranch = branchDao.findBranchByBranchCode(tenantId, parentCode);
			parentBranchMap.put(parentCode, parentBranch);
		}

		// 不允许网点做降级处理,同行网点[9]当作一级网点[3]处理
		if (branchType == 9) {
			branchType = 3;
		}
		Integer parentBranchType = parentBranch.getBranchType();
		if (parentBranchType == 9) {
			parentBranchType = 3;
		}
		if (parentBranchType > branchType) {
			throw new CLException("p1021", MessageHelper.getMessage("p1021"));
		}

		// 取得当前上级网点的子网点列表
		List<Branch> branchs = subBranchMap.get(parentCode);
		if (branchs == null) {
			// 取得当前上级网点编码的所有子网点列表
			branchs = branchDao.findSubBranchByParentCode(tenantId, parentCode);
			subBranchMap.put(parentCode, branchs);
		}

		// 生成内部编码
		String innerCode = createInnerCode(parentBranch.getInnerCode(), subBranchMap.get(parentCode));
		if (innerCode == null) {
			throw new CLException("p1024", MessageHelper.getMessage("p1024"));
		}
		dynamicEntity.put("innerCode", innerCode);

		// 生成入库的实体对象
		Branch branch = this.createBranchEntity(tenantId, dynamicEntity);
		subBranchMap.get(parentCode).add(branch);

		// 调用DAO接口保存入库
		branchDao.insertBranch(branch);
	}

	/**
	 * 删除网点
	 *
	 * @param tenantId 租户ID
	 * @param branchsetting 网点参数设置的业务对象编码
	 * @param dynamicEntity 网点实体
	 * @throws SQLException
	 */
	private void deleteBranch(Integer tenantId, String branchsetting, IDynamicEntity dynamicEntity) throws SQLException {
		// 检查网点编号是否被其他网点所使用
		String branchCode = dynamicEntity.getValue("branchCode");
		int count = branchDao.findSubBranchCount(tenantId, branchCode);
		if (count > 0) {
			throw new CLException("p1020", MessageHelper.getMessage("p1020"));
		}

		// 删除网点
		branchDao.deleteBranch(tenantId, branchCode);

		// 删除网点配置信息
		List<IDynamicEntity> deleteEntities = new ArrayList<IDynamicEntity>();
		IDynamicEntity deleteEntity = new DynamicEntity();
		deleteEntity.put("tenantId", tenantId);
		deleteEntity.put("branchCode", branchCode);
		deleteEntities.add(deleteEntity);

		dynamicEntityService.delete(tenantId, branchsetting, deleteEntities);
	}

	/**
	 * 将动态实体对象中的数据提取出来，放入静态实体对象中
	 *
	 * @param tenantId 租户ID
	 * @param entity 网点的动态实体对象
	 * @return
	 */
	private Branch createBranchEntity(Integer tenantId, IDynamicEntity entity) {
		// 生成入库的实体对象
		Branch branch = new Branch();
		branch.setTenantId(tenantId);
		branch.setBranchCode((String) entity.getValue("branchCode"));
		branch.setParentBranch((String) entity.getValue("parentBranch"));
		branch.setBranchName((String) entity.getValue("branchName"));
		branch.setInnerCode((String) entity.getValue("innerCode"));

		Object object = entity.getValue("branchType");
		if (object != null) {
			branch.setBranchType((Integer.parseInt(String.valueOf(object))));
		}
		object = entity.getValue("isSettlementCenter");
		if (object != null) {
			branch.setIsSettlementCenter((Integer.parseInt(String.valueOf(object))));
		}
		branch.setSettlementCenter((String) entity.getValue("settlementCenter"));
		branch.setLargeArea((String) entity.getValue("largeArea"));
		branch.setProvince((String) entity.getValue("province"));

		branch.setArea((String) entity.getValue("area"));
		branch.setCity((String) entity.getValue("city"));
		branch.setDistrict((String) entity.getValue("district"));
		object = entity.getValue("manageMode");
		if (object != null) {
			branch.setManageMode((Integer.parseInt(String.valueOf(object))));
		}

		object = entity.getValue("currencyId");
		if (object != null) {
			branch.setCurrencyId((Integer.parseInt(String.valueOf(object))));
		}
		branch.setAddress((String) entity.getValue("address"));
		branch.setChief((String) entity.getValue("chief"));
		branch.setChiefTel((String) entity.getValue("chiefTel"));
		branch.setServiceTel((String) entity.getValue("serviceTel"));

		branch.setTransferPwd((String) entity.getValue("transferPwd"));
		branch.setRemark((String) entity.getValue("remark"));
		object = entity.getValue("isEnabled");
		if (object != null) {
			branch.setIsEnabled((Integer.parseInt(String.valueOf(object))));
		}

		return branch;
	}

	/**
	 * 产生当前的内部网点编码
	 *
	 * @param parentInnerCode 父网点内部编码
	 * @param list 父网点下的所有子网点列表
	 * @return
	 */
	private String createInnerCode(String parentInnerCode, List<Branch> list) {
		if (list == null || list.size() == 0) {
			return parentInnerCode + "01";
		}

		// 产生初始化的内部编码
		String tempCode = null;
		String innerCode = null;
		boolean exists = false;

		// 查找合适的内部码
		int length = array.length;
		OK: for (int i = 0; i < length; i++) {
			for (int j = 0; j < length; j++) {
				if (i == 0 && j == 0) {
					continue;
				}

				// 重置标识位并产生新的内部编码
				exists = false;
				tempCode = parentInnerCode + String.valueOf(array[i]) + String.valueOf(array[j]);

				// 判断新的内部编码是否已经被使用
				for (Branch branch : list) {
					if (tempCode.equals(branch.getInnerCode())) {
						exists = true;
						break;
					}
				}

				// 如果产生的内部编码未使用过，则跳出循环即可
				if (!exists) {
					innerCode = tempCode;
					break OK;
				}
			}
		}

		return innerCode;
	}

	@Override
	public void insertBranch(Branch branch) {
		branchDao.insertBranch(branch);
	}

	@Override
	public List<Branch> findBranchByEntity(Branch branch) {
		return branchDao.findBranchByEntity(branch);
	}

	@Override
	public List<Branch> findBranchAndSubBranch(String branchCode, Integer tenantId) {
		return branchDao.findBranchAndSubBranch(branchCode, tenantId);
	}

	@Override
	public Branch findByCode(Integer tenantId, String branchCode) {
		return branchDao.findByCode(tenantId, branchCode);
	}

	@Override
	public String findSettlementCenterByCode(Integer tenantId, String branchCode) {
		return branchDao.findSettlementCenterByCode(tenantId, branchCode);
	}

	@Override
	public List<String> findBranchAndSubBranchCodeByInnerCode(Integer tenantId, String innerCode) {
		return branchDao.findBranchAndSubBranchCodeByInnerCode(tenantId, innerCode);
	}

	@Override
	public List<Branch> findCenterAndSubCenter(Integer tenantId, String parentCenter) {
		return branchDao.findCenterAndSubCenter(tenantId, parentCenter);
	}

	@Override
	public List<Branch> findBranchByCodeAndTenant(List<String> branchCodeList, Integer tenantId) {
		return branchDao.findBranchByCodeAndTenant(branchCodeList, tenantId);
	}
}
