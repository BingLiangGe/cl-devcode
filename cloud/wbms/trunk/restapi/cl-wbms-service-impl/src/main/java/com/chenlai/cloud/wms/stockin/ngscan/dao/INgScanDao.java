package com.chenlai.cloud.wms.stockin.ngscan.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.chenlai.cloud.wms.IWbmsMarker;
import com.chenlai.cloud.wms.stockin.ngscan.entity.NgScan;
import com.chenlai.cloud.wms.stockin.prestockin.entity.Scan;

public interface INgScanDao extends IWbmsMarker {
	/**
	 *
	 * 保存数据
	 *
	 * @param ngScans
	 */
	void saveNgsacn(List<NgScan> ngScans);

	/**
	 * 查询不合格扫描
	 *
	 * @param scan 对象参数的传入
	 * @return
	 */
	public List<Scan> findNgScan(Scan scan);

	/**
	 * 根据租户ID与条码、所属仓库删除不合格扫描
	 *
	 * @param tenantId 租户ID
	 * @param goodsNo 条码
	 * @param branchCode 所属仓库
	 */
	public void delete(@Param("tenantId") Integer tenantId, @Param("goodsNo") String goodsNo, @Param("branchCode") String branchCode);
}