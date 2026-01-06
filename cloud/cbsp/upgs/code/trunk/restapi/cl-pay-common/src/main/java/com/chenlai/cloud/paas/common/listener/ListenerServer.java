/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.listener;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 系统监听服务，用于启动监听
 * 
 * @author Swing.Luo
 */
public class ListenerServer {

	protected Logger logger = LoggerFactory.getLogger(this.getClass());

	private List<AbstractListener> listeners;

	/**
	 * 
	 * 启动监听服务
	 *
	 */
	public void start() {
		if (listeners == null) {
			logger.debug("Empty Listener..");
			return;
		}
		for (AbstractListener abstractListener : listeners) {
			abstractListener.start();
		}
		logger.debug("Start Listener success 【{}】", listeners.size());
	}

	/**
	 * 
	 * 设置监听服务
	 *
	 * @param listeners
	 */
	public void setListeners(List<AbstractListener> listeners) {
		this.listeners = listeners;
	}

}
