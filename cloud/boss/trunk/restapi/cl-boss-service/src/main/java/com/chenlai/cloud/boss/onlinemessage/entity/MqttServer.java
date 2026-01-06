/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.boss.onlinemessage.entity;

import java.io.Serializable;

import com.chenlai.cloud.paas.common.entity.AbstractStaticEntity;

/**
 * 
 * 消息服务配置实体类
 * 
 * @author abin.ge
 */
public class MqttServer extends AbstractStaticEntity implements Serializable {

	private static final long serialVersionUID = 1497871983572123845L;

	private String domainName;

	private Integer tcpPort;

	private Integer httpPort;

	/**
	 * 获取消息服务器地址
	 *
	 * @return domainName 消息服务器地址
	 */
	public String getDomainName() {
		return domainName;
	}

	/**
	 * 设置消息服务器地址
	 * 
	 * @param domainName 消息服务器地址
	 */
	public void setDomainName(String domainName) {
		this.domainName = domainName;
	}

	/**
	 * 获取Mqtt连接的端口号
	 *
	 * @return tcpPort Mqtt连接的端口号
	 */
	public Integer getTcpPort() {
		return tcpPort;
	}

	/**
	 * 设置Mqtt连接的端口号
	 * 
	 * @param tcpPort Mqtt连接的端口号
	 */
	public void setTcpPort(Integer tcpPort) {
		this.tcpPort = tcpPort;
	}

	/**
	 * 获取Http连接的端口号
	 *
	 * @return httpPort Http连接的端口号
	 */
	public Integer getHttpPort() {
		return httpPort;
	}

	/**
	 * 设置Http连接的端口号
	 * 
	 * @param httpPort Http连接的端口号
	 */
	public void setHttpPort(Integer httpPort) {
		this.httpPort = httpPort;
	}

	@Override
	public String toString() {
		return "MqttServer [domainName=" + domainName + ", tcpPort=" + tcpPort + ", httpPort=" + httpPort + "]";
	}
}
