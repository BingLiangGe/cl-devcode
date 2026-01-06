/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.queue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 
 * 队列基础类，其它队列需要继承此类
 * 
 * @author Swing.Luo
 */
public abstract class AbstractQueue<T> {
	/**
	 * 队列大小
	 */
	private int capacity = 10000;

	protected Logger logger = LoggerFactory.getLogger(this.getClass());

	/**
	 * 对象池
	 */
	private BlockingQueue<T> queue;

	public AbstractQueue() {
		queue = new LinkedBlockingDeque<T>(capacity);
	}

	public AbstractQueue(int capacity) {
		this.capacity = capacity;
		queue = new LinkedBlockingDeque<T>(capacity);
	}

	/**
	 * 
	 * 移除并返回队列头部的元素 <br>
	 * 如果队列为空，则阻塞
	 *
	 * @return
	 */
	public T take() {
		T item = null;
		try {
			item = queue.take();
		} catch (InterruptedException e) {
			logger.error("Queue take error: ", e);
		}
		return item;
	}

	/**
	 * 
	 * 添加一个元素 <br>
	 * 如果队列满，则阻塞
	 *
	 * @param item
	 */
	public void put(T item) {
		try {
			queue.put(item);
		} catch (InterruptedException e) {
			logger.error(" Queue put error: ", e);
		}
	}

	/**
	 * 
	 * 返回对象池的数量
	 *
	 * @return
	 */
	public int size() {
		return queue.size();
	}
}
