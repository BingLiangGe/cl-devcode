package com.chenlai.cloud.tms.test;

import javax.sql.DataSource;

import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.AbstractTransactionalJUnit4SpringContextTests;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

/**
 * TMS产品单元测试的基础类
 * 
 * @author Terry.Zhong
 */
@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = { "classpath*:applicationContextForTMSTest.xml", "classpath*:applicationContextForPAASTest.xml" })
public class BaseTMSContextTests extends AbstractTransactionalJUnit4SpringContextTests {
	@Autowired
	@Qualifier("jdbcTemplate-paas")
	private JdbcTemplate jdbcTemplate;

	@Override
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(jdbcTemplate.getDataSource());
	}
}