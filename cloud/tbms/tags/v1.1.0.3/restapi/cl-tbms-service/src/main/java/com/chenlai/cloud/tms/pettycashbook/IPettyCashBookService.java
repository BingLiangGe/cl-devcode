/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.tms.pettycashbook;

import java.util.List;

/**
 * 备用金登记表Service接口
 *
 * @author Lance.Lin
 */
public interface IPettyCashBookService {

	/**
	 * 登记备用金
	 *
	 * @param pettyCashBook
	 */
	public void save(PettyCashBook pettyCashBook);

	/**
	 * 登记备用金
	 *
	 * @param pettyCashBook
	 */
	public void savePettyCashBook(PettyCashBook pettyCashBook);

	/**
	 * 查找备用金
	 *
	 * @param pettyCashBook
	 * @return List<PettyCashBook>
	 */
	public List<PettyCashBook> find(PettyCashBook pettyCashBook);

	/**
	 * 统计直营网点余额
	 *
	 * @param pettyCashBook
	 * @return java.lang.Integer
	 */
	public Integer findBalance(PettyCashBook pettyCashBook);

	/**
	 * 查询统计结果
	 *
	 * @param pettyCashBook
	 * @return List<PettyCashBook>
	 */
	public List<PettyCashBook> findStatistics(PettyCashBook pettyCashBook);
}
