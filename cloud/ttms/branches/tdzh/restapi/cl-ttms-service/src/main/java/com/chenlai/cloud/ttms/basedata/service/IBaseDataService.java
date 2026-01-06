/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ttms.basedata.service;

/**
 * 基础数据维护接口层
 * 
 * @author infi.wang
 */
public interface IBaseDataService {
	/**
	 * 
	 * 登陆验证
	 *
	 * @param tranNodeNO 登陆网点
	 * @param userID 登陆用户
	 * @param userPassword 用户密码
	 * @param keys 密钥
	 * @return Token 数据
	 */
	public String loginVerify(String tranNodeNO, String userID, String userPassword, String keys);

	/**
	 * 
	 * 基础资料编号查询
	 *
	 * @param codeNO 查询编号
	 * @param token 令牌(登陆时返回的token)
	 * @return 基础资料编号JSON数据
	 */
	public String sniceBasicCode(String codeNO, String token);

	/**
	 * 
	 * 所属城市查询
	 *
	 * @param provinceNO 所属省份编号
	 * @param token 令牌（登陆时返回的token）
	 * @return 所属城市JSON数据
	 */
	public String sniceCityBaseInfo(String provinceNO, String token);

	/**
	 * 
	 * 网点资料查询
	 *
	 * @param lastUpdateDate 最后更新日期
	 * @param token 令牌（登陆时返回的token）
	 * @return 网点资料JSON数据
	 */
	public String sniceTranNodeInfo(String lastUpdateDate, String token);

	/**
	 * 所属省份查询
	 *
	 * @param Token :令牌
	 * @return 所属省份JSON数据
	 */
	public String sniceProvincesBaseInfo(String Token);

	/**
	 * 网点用户资料查询
	 *
	 * @param TranNodeNO :所属网点编号
	 * @param LastUpdateDate :最后更新日期
	 * @param Token :令牌
	 * @return 网点用户资料JSON数据
	 */
	public String sniceTranNodeUsers(String tranNodeNO, String lastUpdateDate, String token);

	/**
	 * 
	 * 网点资料查询
	 *
	 * 
	 * @param Provinces 所属省份
	 * @param City 所属市
	 * @param KeyWords 关键字
	 * @param Token 令牌
	 * @return 网点资料
	 */
	public String sniceTranNodeAreaInfo(String provinces, String city, String keyWords, String token);

	/**
	 * 
	 * 客户资料查询
	 *
	 * @param TranNodeNO 网点编号
	 * @param LastUpdateDate 最后更新日期
	 * @param Token 令牌
	 * @return 客户资料
	 */
	public String sniceTranNodeCustomers(String tranNodeNO, String lastUpdateDate, String token);
}
