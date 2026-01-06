/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.upload.utils;

import org.springframework.util.StringUtils;

/**
 * 编码规则工厂类，以后扩展为工厂类
 * 
 * @author infi.wang
 */
public class SequenceRuleFactory {
	/**
	 * bar枪格式前缀
	 */
	private final static String BAR_FORMAT_TEXT = "BarCom:YP;BarId:";

	/**
	 * 
	 * 获取固定开头，固定长度，例外给定连接字符串的编码规则
	 *
	 * @param startStr 开头字符串
	 * @param connectorStr 中间连接字符串
	 * @param seqLength 编码长度
	 * @return 编码
	 */
	public static String getSequenceForFixedStartAndLength(String startStr, String connectorStr, Integer seqLength) {
		// 1. 如果传递的参数不正确就返回“”
		if (StringUtils.isEmpty(startStr) || StringUtils.isEmpty(connectorStr) || seqLength == null || seqLength <= 0) {
			return "";
		}
		Integer startStrLength = startStr.length();
		Integer connectorStrLength = connectorStr.length();
		// 编码规则长度减去开头字符串长度
		Integer inLength = seqLength - startStrLength;
		Integer inZLength = seqLength - startStrLength - connectorStrLength;
		StringBuffer sequenceBuffer = new StringBuffer();
		// 2. 如果startStr长度大于编码长度就截取它，并返回
		if (startStrLength >= seqLength) {
			sequenceBuffer.append(startStr.substring(0, seqLength));
			// 3. 如果startStr和connectorStr的长度和大于seqLength，并且startStr的长度小于seqLength，就把connectorStr截取，并组合startStr一起返回
		} else if (startStrLength + connectorStrLength >= seqLength) {
			sequenceBuffer.append(startStr);
			sequenceBuffer.append(connectorStr.subSequence(0, inLength));
			// 4. 否则就给connectorStr前面加0，返回长度为seqLength的编码
		} else {
			sequenceBuffer.append(startStr);
			sequenceBuffer.append(String.format("%0" + inZLength + "d", 0));
			sequenceBuffer.append(connectorStr);
		}
		return sequenceBuffer.toString();
	}

	/**
	 * 
	 * 生成信丰需要的设备格式
	 *
	 * @param deviceNo
	 * @return 格式为： BarCom:YP;BarId:2202061
	 */
	public static String getFormatBarText(String deviceNo) {
		// 1. 如果传递的参数不正确就返回“”
		if (StringUtils.isEmpty(deviceNo)) {
			return null;
		}
		return BAR_FORMAT_TEXT + deviceNo;
	}

}
