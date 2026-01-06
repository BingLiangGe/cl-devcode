package com.chenlai.cloud.tms.data;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.RedisTemplate;

import com.alibaba.fastjson.JSONObject;
import com.chenlai.cloud.paas.bizobject.service.IDynamicEntityService;
import com.chenlai.cloud.paas.data.RedisCacheInitializerThread;

public class TMSRedisMessageListener implements MessageListener {
	/**
	 * redis对象
	 */
	private RedisTemplate<String, Object> redisTemplate;

	@Autowired
	private IDynamicEntityService dynamicEntityService;

	/**
	 * 设置缓存操作对象
	 * 
	 * @param redisTemplate 缓存操作对象
	 */
	public void setRedisTemplate(RedisTemplate<String, Object> redisTemplate) {
		this.redisTemplate = redisTemplate;
	}

	@Override
	public void onMessage(Message message, byte[] pattern) {
		// 消息内容
		byte[] body = message.getBody();
		String itemValue = (String) redisTemplate.getValueSerializer().deserialize(body);

		// 消息对象
		JSONObject jsonObject = JSONObject.parseObject(itemValue);
		String productCode = jsonObject.getString("productCode");
		Integer tenantId = jsonObject.getInteger("tenantId");
		String boCode = jsonObject.getString("boCode");

		// 启动线程进行数据查询及缓存
		Thread thread = new Thread(new RedisCacheInitializerThread(productCode, tenantId, boCode, dynamicEntityService));
		thread.start();
	}

}