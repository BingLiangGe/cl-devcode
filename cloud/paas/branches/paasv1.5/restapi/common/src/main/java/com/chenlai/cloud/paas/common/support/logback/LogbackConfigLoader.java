/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.support.logback;

import java.lang.reflect.Method;
import java.net.URL;

import org.slf4j.impl.StaticLoggerBinder;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;
import org.springframework.util.ResourceUtils;
import org.springframework.util.SystemPropertyUtils;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.selector.ContextSelector;
import ch.qos.logback.classic.util.ContextInitializer;
import ch.qos.logback.classic.util.ContextSelectorStaticBinder;

/**
 * 装载指定的logback配置文件
 *
 * @author Tony.Tong
 */
public class LogbackConfigLoader implements InitializingBean, DisposableBean {

	private String location;

	/**
	 * 设置logback配置文件路径
	 *
	 * @param location logback配置文件路径
	 */
	public final void setLocation(String location) {
		this.location = location;
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		try {
			String resolvedLocation = SystemPropertyUtils.resolvePlaceholders(location);
			URL url = ResourceUtils.getURL(resolvedLocation);
			LoggerContext loggerContext = (LoggerContext) StaticLoggerBinder.getSingleton().getLoggerFactory();

			// in the current version logback automatically configures at startup the context, so we have to reset it
			loggerContext.reset();

			// reinitialize the logger context. calling this method allows configuration through groovy or xml
			new ContextInitializer(loggerContext).configureByResource(url);
		} catch (Exception e) {
			e.printStackTrace();
		}
		// If SLF4J's java.util.logging bridge is available in the classpath, install it. This will direct any messages
		// from the Java Logging framework into SLF4J. When logging is terminated, the bridge will need to be uninstalled
		try {
			Class<?> julBridge = ClassUtils.forName("org.slf4j.bridge.SLF4JBridgeHandler", ClassUtils.getDefaultClassLoader());

			Method removeHandlers = ReflectionUtils.findMethod(julBridge, "removeHandlersForRootLogger");
			if (removeHandlers != null) {
				ReflectionUtils.invokeMethod(removeHandlers, null);
			}

			Method install = ReflectionUtils.findMethod(julBridge, "install");
			if (install != null) {
				ReflectionUtils.invokeMethod(install, null);
			}
		} catch (ClassNotFoundException ignored) {
			// Indicates the java.util.logging bridge is not in the classpath. This is not an indication of a problem.
		}
	}

	@Override
	public void destroy() throws Exception {
		// Uninstall the SLF4J java.util.logging bridge *before* shutting down the Logback framework.
		try {
			Class<?> julBridge = ClassUtils.forName("org.slf4j.bridge.SLF4JBridgeHandler", ClassUtils.getDefaultClassLoader());
			Method uninstall = ReflectionUtils.findMethod(julBridge, "uninstall");
			if (uninstall != null) {
				ReflectionUtils.invokeMethod(uninstall, null);
			}
		} catch (ClassNotFoundException ignored) {
			// No need to shutdown the java.util.logging bridge. If it's not on the classpath, it wasn't started either.
		}

		ContextSelector selector = ContextSelectorStaticBinder.getSingleton().getContextSelector();
		LoggerContext loggerContext = selector.getLoggerContext();
		String loggerContextName = loggerContext.getName();
		LoggerContext context = selector.detachLoggerContext(loggerContextName);
		context.reset();

	}

}
