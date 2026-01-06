package com.chenlai.cloud.tms.test;

import static org.junit.Assert.assertEquals;

import java.util.Date;

import javax.annotation.Resource;

import org.junit.Test;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import com.chenlai.cloud.tms.cashinoutconfirm.CashInoutConfirm;
import com.chenlai.cloud.tms.cashinoutconfirm.ICashInoutConfirmService;

/**
 * 网点现金收支确认业务逻辑单元测试类
 * 
 * @author Terry.Zhong
 */
public class CashInOutConfirmTest extends BaseTMSContextTests {
	@Resource
	private ICashInoutConfirmService cashInoutConfirmService;

	@Test
	public void testExists() {
		try {
			boolean result = cashInoutConfirmService.exists(1002, 4, "00000039");
			assertEquals(true, result);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Test
	@Transactional
	@Rollback(true)
	public void testInsert() {
		try {
			CashInoutConfirm info = new CashInoutConfirm();
			info.setTenantId(1002);
			info.setBranchCode("0755");
			info.setConfirmType(9);
			info.setBillNo("99999999");
			info.setCostItem("test item");

			info.setAmount(99.99D);
			info.setRemark("junit test");
			info.setCreator(1);
			info.setCreateTime(new Date());
			info.setStaffId(1);

			cashInoutConfirmService.insert(info);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}