package com.chenlai.cloud.tms.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;

import com.chenlai.cloud.tms.vehiclesupplier.IVehiclesupplierService;
import com.chenlai.cloud.tms.vehiclesupplier.Vehiclesupplier;

/**
 * 车辆供应商业务逻辑单元测试类
 * 
 * @author Terry.Zhong
 */
public class VehicleSupplierTest extends BaseTMSContextTests {
	@Resource
	private IVehiclesupplierService vehiclesupplierService;

	@Test
	public void testGetVehicleSupplieList() {
		List<Vehiclesupplier> list = vehiclesupplierService.getVehiclesupplieList("86", 1002);
		assertNotNull(list);
		assertEquals(1, list.size());
	}
}