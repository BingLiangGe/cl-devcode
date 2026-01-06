/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.messagesource;

import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

/**
 * 自动扫描各个Jar包中的消息资源
 *
 * @author Tony.Tong
 */
public class AutoScanReloadableResourceBundleMessageSource extends ReloadableResourceBundleMessageSource implements InitializingBean {

	private ResourcePatternResolver resourcePatternResolver = new PathMatchingResourcePatternResolver();

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	private String pattern;

	private String basePath;

	private String defaultLocale = Locale.CHINA.getLanguage() + "_" + Locale.CHINA.getCountry();

	/**
	 * 获取消息的路径
	 *
	 * @return basePath 消息的路径
	 */
	public final String getBasePath() {
		return basePath;
	}

	/**
	 * 获取消息的缺省语言
	 *
	 * @return defaultLocale 消息的缺省语言
	 */
	public final String getDefaultLocale() {
		return defaultLocale;
	}

	/**
	 * 设置消息的缺省语言
	 *
	 * @param defaultLocale 消息的缺省语言
	 */
	public final void setDefaultLocale(String defaultLocale) {
		this.defaultLocale = defaultLocale;
	}

	/**
	 * 设置消息的路径
	 *
	 * @param basePath 消息的路径
	 */
	public final void setBasePath(String basePath) {
		if (!basePath.endsWith("/")) {
			this.basePath = basePath + "/";
		} else {
			this.basePath = basePath;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.springframework.beans.factory.InitializingBean#afterPropertiesSet()
	 */
	@Override
	public void afterPropertiesSet() throws Exception {
		if (this.basePath == null) {
			throw new RuntimeException("Property: basePath required! Example: message/");
		}
		String suffix = "_" + this.defaultLocale + ".properties";
		String pattern = ResourcePatternResolver.CLASSPATH_ALL_URL_PREFIX + this.basePath + "*" + suffix;

		Resource[] resources = this.resourcePatternResolver.getResources(pattern);
		boolean traceEnabled = log.isTraceEnabled();
		String propFileName;
		String[] basenames = new String[resources.length];
		int k = 0;
		for (Resource resource : resources) {
			if (traceEnabled) {
				log.trace("Scanning message file: " + resource);
			}
			propFileName = resource.getFilename();
			String baseName = this.getBaseName(propFileName, suffix);
			basenames[k++] = baseName;
		}

		this.setBasenames(basenames);
	}

	private String getBaseName(String fileName, String suffix) {
		StringBuilder result = new StringBuilder("classpath:");
		result.append(this.basePath);
		int k = fileName.indexOf(suffix);
		String baseName = fileName.substring(0, k);
		result.append(baseName);
		return result.toString();
	}
}
