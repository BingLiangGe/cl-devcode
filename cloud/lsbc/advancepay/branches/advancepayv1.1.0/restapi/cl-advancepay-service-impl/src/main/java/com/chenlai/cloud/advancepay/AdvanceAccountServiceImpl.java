/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.advancepay;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chenlai.cloud.paas.branch.Branch;
import com.chenlai.cloud.paas.branch.IBranchService;
import com.chenlai.cloud.paas.common.entity.IDynamicEntity;
import com.chenlai.cloud.paas.common.exception.CLException;

/**
 * 预付款账户管理
 * 
 * @author Elvis.cai
 */
@Service("advanceAccountService")
public class AdvanceAccountServiceImpl implements IAdvanceAccountService {

	@Autowired
	private IAdvanceAccountDao advanceAccountDao;

	@Autowired
	private IAdvanceAccountFeeTypeDao feeTypeDao;

	@Autowired
	private IBranchService branchService;

	/**
	 * 主界面查询
	 */
	@Override
	public List<AdvanceAccount> findAdvanceAccount(AdvanceAccount advanceAccount) {
		List<AdvanceAccount> result = null;
		try {
			result = advanceAccountDao.findAdvanceAccount(advanceAccount);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	/**
	 * 新增数据
	 */
	@Override
	public boolean save(Integer tenantId, List<? extends IDynamicEntity> main) {
		boolean flag = false;
		try {
			for (int i = 0, len = main.size(); i < len; i++) {
				@SuppressWarnings("rawtypes")
				Map branchMap = main.get(i);
				if (main.get(i).get("accountType") == null) {
					throw new CLException("a001");
				}
				// 网点数据集
				@SuppressWarnings("unchecked")
				List<String> brancodeList = (List<String>) branchMap.get("branchCode");
				main.get(i).setValue("tenantId", tenantId);
				main.get(i).setValue("currentBalance", 0);
				main.get(i).setValue("accountState", 1);
				// 根据网点不同添加不同的数据
				for (int j = 0; j < brancodeList.size(); j++) {
					main.get(i).setValue("branchCode", brancodeList.get(j));
					advanceAccountDao.saveAdvanceAccount(main.get(i));
				}
			}
			flag = true;
		} catch (Exception e) {
			flag = false;
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * 修改数据
	 */
	@Override
	public boolean update(Integer tatentId, List<? extends IDynamicEntity> main) {
		boolean flag = false;
		try {
			advanceAccountDao.updateAdvanceAccount(main.get(0));
			flag = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * 修改启用停用状态
	 */
	@Override
	public boolean shutAccountState(AdvanceAccount advanceAccount) {
		boolean flag = false;
		try {
			advanceAccountDao.shutAccountState(advanceAccount);
			flag = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<Branch> getAdvanceAccountBranch(String branchCode, Integer tenantId, String accountType) {
		List<Branch> branches = null;
		try {
			branches = advanceAccountDao.getAdvanceAccountBranch(branchCode, tenantId, accountType);
			if (branches != null && branches.size() > 0) {
				Branch nameBranch = null;
				for (Branch branch : branches) {
					nameBranch = branchService.findByCode(tenantId, branch.getBranchCode());
					branch.setBranchName(nameBranch.getBranchName());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return branches;
	}

	@Override
	public void saveAccountFeeType(Integer tenantId, String branchCode, Integer accountType, List<AdvanceAccountFeeType> feeTypies) {

		try {
			AdvanceAccount condition = new AdvanceAccount();
			condition.setTenantId(tenantId);
			condition.setBranchCode(branchCode);
			condition.setAccountType(accountType);
			List<AdvanceAccount> accounts = this.findAdvanceAccount(condition);

			if (accounts == null || accounts.size() == 0) {
				throw new CLException("d001");// 网点没有开通此预付款账户
			}

			Integer accountId = accounts.get(0).getAccountId();
			List<AdvanceAccountFeeType> existList = null;

			for (AdvanceAccountFeeType feeType : feeTypies) {

				// 查询预付款费用是否已经存在
				existList = feeTypeDao.findFeeType(tenantId, accountId, feeType.getFeeCode());

				// 如果前台传来的isAdvance为1，则表示此费用为预付款设置的，需要添加，为0则表示删除此预付款费用设置
				if (feeType.getIsAdvance() == 1) {
					feeType.setTenantId(tenantId);
					feeType.setAccountId(accountId);
					if (existList == null || existList.size() == 0) {
						this.addFeeType(feeType);
					}
				} else if (feeType.getIsAdvance() == 0) {
					if (existList != null && existList.size() > 0) {
						this.delete(tenantId, accountId, feeType.getFeeCode());
					}
				}
			}
		} catch (CLException e) {
			throw new CLException(e.getCode());
		} catch (Exception e) {
			throw new CLException("d002");// 预付款费用设置失败
		}

	}

	@Override
	public void delete(Integer tenantId, Integer accountId, String feeCode) {
		feeTypeDao.delete(tenantId, accountId, feeCode);
	}

	@Override
	public void addFeeType(AdvanceAccountFeeType feeType) {
		feeTypeDao.addFeeType(feeType);
	}

	@Override
	public List<AdvanceAccountFeeType> findFeeType(Integer tenantId, Integer accountId, String feeCode) {
		return feeTypeDao.findFeeType(tenantId, accountId, feeCode);
	}

	@Override
	public List<AdvanceAccount> findAccountFeeType(AdvanceAccount advanceAccount) {
		List<AdvanceAccount> result = null;
		try {
			result = advanceAccountDao.findAccountFeeType(advanceAccount);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public List<AdvanceAccountFeeType> findFeeTypeByBranch(Integer tenantId, String branchCode) {
		return feeTypeDao.findFeeTypeByBranch(tenantId, branchCode);
	}
}
