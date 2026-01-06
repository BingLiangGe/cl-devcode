/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.datasource;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.chenlai.cloud.paas.common.service.CLProduct;
import com.chenlai.cloud.paas.common.service.CLServiceContext;
import com.chenlai.cloud.paas.common.service.CLServiceHolder;

/**
 * 数据源的拦截器
 * 
 * @author Terry.Zhong
 */
@Component
@Aspect
@Order(value = 1)
public class DataSourceAspect {

	@Before("execution(* com.chenlai.cloud..*Service.*(..))")
	public void before(JoinPoint point) {
		try {
			Object target = point.getTarget();

			// 取得类的父接口类
			Class<?>[] classz = target.getClass().getInterfaces();
			if (classz.length > 0) {
				if (classz[0].isAnnotationPresent(CLProduct.class)) {
					// 取得当前产品的代码
					CLProduct data = classz[0].getAnnotation(CLProduct.class);

					// 保存当前产品的代码
					CLServiceContext context = new CLServiceContext();
					context.setProductCode(data.name());
					CLServiceHolder.setServiceContext(context);
				} else {
					// 取得类的父接口类
					classz = classz[0].getInterfaces();
					if (classz.length > 0 && classz[0].isAnnotationPresent(CLProduct.class)) {
						// 取得当前产品的代码
						CLProduct data = classz[0].getAnnotation(CLProduct.class);

						// 保存当前产品的代码
						CLServiceContext context = new CLServiceContext();
						context.setProductCode(data.name());
						CLServiceHolder.setServiceContext(context);
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}