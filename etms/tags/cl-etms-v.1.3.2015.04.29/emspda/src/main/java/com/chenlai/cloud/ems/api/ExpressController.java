/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.api;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.alibaba.fastjson.JSON;
import com.chenlai.cloud.ems.annotation.DisableAuth;
import com.chenlai.cloud.ems.collectbill.CollectBill;
import com.chenlai.cloud.ems.exception.ChenLaiException;
import com.chenlai.cloud.ems.express.ExpressModel;
import com.chenlai.cloud.ems.express.IExpressService;
import com.chenlai.cloud.ems.signbill.SignBill;
import com.chenlai.cloud.ems.tenant.ITenantService;
import com.chenlai.cloud.ems.tenant.Tenant;
import com.chenlai.cloud.ems.transitbill.TransitBill;
import com.chenlai.cloud.ems.util.FormVaild;
import com.chenlai.cloud.ems.util.PropertiesUtils;
import com.chenlai.cloud.ems.util.ResultMapUtils;
import com.chenlai.cloud.ems.util.message.MessageConstant;


/**
 * 快件跟踪类
 * 
 * @author jerry.chen
 */
@RestController
public class ExpressController {

	
	private Logger log = LoggerFactory.getLogger(this.getClass()); 
	
	private final static int BATCH_SIZE = PropertiesUtils.getIntegerValue("batch.size");
	
	@Autowired
	private ITenantService tenantService;


	@Autowired
	private IExpressService expressService;
	
	/**
	 * 依据运单号查询快件跟踪信息 
	 * 
	 * @param billCode
	 * 			运单号
	 * @return 快件跟踪信息
	 */
	@DisableAuth
	@RequestMapping(value="/logistics/track", method = RequestMethod.POST)
	public Map<String,Object> expressTrack(String tenantId,String billCode) {
		
		if(log.isInfoEnabled()){
			log.info("快件跟踪参数单号：billCode = " + billCode);
		}
		
		//验证参数是否为空
		FormVaild.validNull(tenantId, MessageConstant.CODE_100003);
		FormVaild.validNull(billCode, MessageConstant.CODE_100003);
		
		//查询租户信息，里面包含请求接口地址
		Tenant tenant = tenantService.getById(Integer.valueOf(tenantId));
		if(tenant == null){
			//租户信息不存在
			if(log.isInfoEnabled()){
				log.info("租户信息不存在:"+tenantId);
			}
			throw new ChenLaiException(MessageConstant.CODE_1000010);
		}
		
		//请求Web Service接口
    	String result = requestWebService(tenant.getExpressTraceUrl()+billCode);
        
    	if(StringUtils.isBlank(result)){
    		if(log.isInfoEnabled()){
    			log.info("快件跟踪接口请求失败");
    		}
    		//请求接口失败
    		throw new ChenLaiException(MessageConstant.CODE_1000012);
    	}
    	
        //解析XML字符串，转换为对象
    	List<ExpressModel> list = parseXML(result);
        if(list.size()==0){
        	if(log.isInfoEnabled()){
    			log.info("快件跟踪未找到单号记录");
    		}
        	//未找到单号记录
        	throw new ChenLaiException(MessageConstant.CODE_100008);
        }
		
		Map<String, Object> jsonMap = ResultMapUtils.getSuccessMap();
		jsonMap.put(billCode, list);
		return jsonMap;
	}
	
	
	/**
	 * 
	 * HttpClient POST数据请求
	 *
	 * @param postURL
	 * 			请求URL
	 * @param params
	 * 			参数列表
	 * @return java.lang.String 请求结果
	 */
	private String requestWebService(String webServiceUrl){
		String result = null;
		try {
			HttpClient client = new HttpClient();
			//超时时间
			client.getHttpConnectionManager().getParams().setConnectionTimeout(10000);
	        GetMethod post = new GetMethod(webServiceUrl);
	        post.setRequestHeader("Content-Type","application/x-www-form-urlencoded;charset=utf-8"); 
	        client.executeMethod(post);
	        if(post.getStatusCode()==200){
	        	result = post.getResponseBodyAsString();
	        }
	        post.releaseConnection();
		} catch (Exception e) {
			log.error("POST请求发生异常",e);
		}
		return result;	
	}
	
	/**
	 * 
	 * 将XML字符串转换为XML内存对象，
	 * 然后解析封装成实体对象
	 *
	 * @param xmlString
	 * 			XML字符串
	 * 
	 * @return List<ExpressModel>
	 */
	private List<ExpressModel> parseXML(String xmlString) {
		List<ExpressModel> list = new ArrayList<ExpressModel>();
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		try {
			DocumentBuilder db = factory.newDocumentBuilder();
			//此处必须要指定encoding=UTF8,UTF-8也不行
			String xmlHead = "<?xml version=\"1.0\" encoding=\"UTF8\" ?>";
			xmlString = xmlHead + xmlString;
			//xmlString必须要转码
			ByteArrayInputStream is = new ByteArrayInputStream(xmlString.getBytes("UTF-8"));
			Document document = db.parse(is);
			NodeList nodeList = document.getElementsByTagName("Step");
			if(nodeList.getLength()>0){
				ExpressModel model = null;
				for(int i=0; i<nodeList.getLength(); i++) {
					model = new ExpressModel();
					Element node = (Element)nodeList.item(i); 
					model.setStatus(node.getElementsByTagName("Status").item(0).getFirstChild().getNodeValue());
					model.setAcceptTime(node.getElementsByTagName("AcceptTime").item(0).getFirstChild().getNodeValue());
					model.setAcceptAddress(node.getElementsByTagName("AcceptAddress").item(0).getFirstChild().getNodeValue());
					model.setRemark(node.getElementsByTagName("Remark").item(0).getFirstChild().getNodeValue());
					list.add(model);
				}
			}
		} catch (ParserConfigurationException e) {
			log.error("Parse XML异常",e);
		} catch (Exception e) {
			log.error("Parse XML异常",e);
		}
		return list;
	}

	/**
	 * 
	 * 揽收件、扫描件、签收件保存
	 *
	 * @param paramData
	 *            快件信息
	 * @param type
	 *            快件类型
	 * @param request
	 * @return 保存结果
	 */
	@RequestMapping(value = "/logistics/dataCommit")
	public Map<String, Object> dataCommit(String collectData,String transitData,String signData) {
		if(log.isInfoEnabled()){
			log.info("数据上传接口：[transitData:"+transitData+"][signData:"+signData+"][collectData:"+collectData+"]");
		}
		if(StringUtils.isBlank(transitData) || StringUtils.isBlank(signData) || StringUtils.isBlank(collectData)){
			throw new ChenLaiException(MessageConstant.CODE_20001);
		}
		try{
			List<CollectBill> collectBills =  null;
			List<TransitBill> transitBills = null;
			List<SignBill> signBills =  null;
			//揽收件解析
			if(StringUtils.isNotBlank(collectData)){
				 collectBills =  parseJson(collectData, CollectBill.class);
			}
			//扫描件解析
			if(StringUtils.isNotBlank(transitData)){
				transitBills = parseJson(transitData, TransitBill.class);
			}
			//签收件解析
			if(StringUtils.isNotBlank(signData)){
				signBills = parseJson(signData, SignBill.class);
			}
			expressService.saves(BATCH_SIZE,collectBills, transitBills, signBills);
		}catch(ChenLaiException e){
			throw e;
		}catch(Exception e){
			log.error("数据保存失败：",e);
			throw new ChenLaiException(e,MessageConstant.CODE_20002);
		}
		return ResultMapUtils.getSuccessMap();
	}

	
	
	
	/**
	 * 
	 * 获取json数据
	 *
	 * @param paramData
	 * @param clazz
	 * @return
	 */
	private static <T> List<T> parseJson(String paramData , Class<T> clazz){
		try {
			return JSON.parseArray(paramData,clazz);
		}catch (Exception e) {
			throw new ChenLaiException(MessageConstant.CODE_9998);
		}
	}
}

