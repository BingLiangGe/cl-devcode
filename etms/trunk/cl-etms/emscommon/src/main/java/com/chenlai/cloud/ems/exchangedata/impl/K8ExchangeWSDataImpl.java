/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.ems.exchangedata.impl;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.methods.RequestEntity;
import org.apache.commons.httpclient.methods.StringRequestEntity;
import org.slf4j.Logger;import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.chenlai.cloud.ems.biz.BizRecord;
import com.chenlai.cloud.ems.biz.IBizObjectService;
import com.chenlai.cloud.ems.customer.Customer;
import com.chenlai.cloud.ems.dict.Dict;
import com.chenlai.cloud.ems.dict.DictItem;
import com.chenlai.cloud.ems.exchangedata.ExchangeWSData;
import com.chenlai.cloud.ems.site.ISiteDao;
import com.chenlai.cloud.ems.site.Site;
import com.chenlai.cloud.ems.user.User;
import com.chenlai.cloud.ems.util.CommonContains;

/**
 * 从K8读取数据
 * 
 * @auther piano.pi
 */
@Service("k8ExchangeWSDataService")
public class K8ExchangeWSDataImpl extends ExchangeWSData {

	private Logger log = LoggerFactory.getLogger(this.getClass()); 

	@Autowired
	private ISiteDao siteDao;

	@Autowired
	private IBizObjectService bizObjectService;

	@Override
	public List<Site> getSiteData(String tenantId) {
		String requestXml = this.createXML("UpdataStation", "02000.901", "ZTD", "PDA编号", "2012-01-01 00:00:00", "W818C");
		String responseXml = this.requestWs("http://124.172.221.88:8087/K8Interface/webService.do", requestXml);
		Map<String, String> xmlMap = this.parseXML(responseXml);
		List<String> list = this.requestWs("http://124.172.221.88:8087" + xmlMap.get("url"));
		List<BizRecord> insertRecords = new ArrayList<BizRecord>();
		List<BizRecord> updateRecords = new ArrayList<BizRecord>();
		Integer intTenantId = Integer.parseInt(tenantId);
		for (String line : list) {
			String[] arr = line.split("\\t+");
			Site site = new Site();
			site.setSiteCode(arr[0]);
			site.setSiteName(arr[1]);
			site.setTenantId(intTenantId);
			BizRecord bizRecord = new BizRecord();
			Map<String, Object> map = new HashMap<String, Object>();
			map.put("siteCode", site.getSiteCode());
			map.put("siteName", site.getSiteName());
			map.put("tenantId", site.getTenantId());
			Site siteDB = siteDao.getNameByCode(site.getSiteCode(), site.getTenantId());
			if (siteDB == null) {
				insertRecords.add(bizRecord);
			} else {
				map.put("siteId", siteDB.getSiteId());
				updateRecords.add(bizRecord);
			}
			bizRecord.setLocalMap(map);
		}
		try {
			bizObjectService.insertBizObject(intTenantId, CommonContains.DB_TABLE_SITE_BO_ID, insertRecords);
			bizObjectService.updateBizObject(intTenantId, CommonContains.DB_TABLE_SITE_BO_ID, updateRecords);
		} catch (SQLException e) {
			log.error("增量更新异常", e);
		}
		return null;
	}

	@Override
	public List<User> getUserData(String tenantId) {
		return null;
	}

	@Override
	public List<Customer> getCustomerData(String tenantId) {
		return null;
	}

	@Override
	public List<Dict> getDictData(String tenantId) {
		return null;
	}

	@Override
	public List<DictItem> getDictItemData(String tenantId) {
		return null;
	}

	private String createXML(String opS, String userS, String statS, String devS, String verS, String pdaS) {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document doc = builder.newDocument();
			// 如果创建的文档树模型不为空
			if (null != doc) {
				// 创建students元素
				Element req = doc.createElement("req");
				req.setAttribute("op", opS);
				Element h = doc.createElement("h");
				Element data = doc.createElement("data");
				Element o = doc.createElement("o");
				Element user = doc.createElement("user");
				user.appendChild(doc.createTextNode(userS));
				Element stat = doc.createElement("stat");
				stat.appendChild(doc.createTextNode(statS));
				Element dev = doc.createElement("dev");
				dev.appendChild(doc.createTextNode(devS));
				Element ver = doc.createElement("ver");
				ver.appendChild(doc.createTextNode(verS));
				Element pda = doc.createElement("pda");
				pda.appendChild(doc.createTextNode(pdaS));
				req.appendChild(h);
				req.appendChild(data);
				data.appendChild(o);
				h.appendChild(user);
				h.appendChild(stat);
				h.appendChild(dev);
				o.appendChild(ver);
				o.appendChild(pda);
				doc.appendChild(req);
				DOMSource source = new DOMSource(doc);
				StringWriter writerStr = new StringWriter();
				Result resultStr = new StreamResult(writerStr);

				// 此抽象类的实例能够将源树转换为结果树。
				Transformer transformer = TransformerFactory.newInstance().newTransformer();
				// 设置编码
				transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
				// 是否缩进
				transformer.setOutputProperty(OutputKeys.INDENT, "yes");
				// 将 XML Source 转换为 Result
				transformer.transform(source, resultStr);
				return writerStr.getBuffer().toString();
			}
		} catch (Exception e) {
			log.error("创建XML异常", e);
		}
		return null;
	}

	private Map<String, String> parseXML(String xmlString) {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		Map<String, String> map = new HashMap<String, String>();
		try {
			DocumentBuilder db = factory.newDocumentBuilder();
			// 此处必须要指定encoding=UTF8,UTF-8也不行
			String xmlHead = "<?xml version=\"1.0\" encoding=\"UTF8\" ?>";
			xmlString = xmlHead + xmlString;
			// xmlString必须要转码
			ByteArrayInputStream is = new ByteArrayInputStream(xmlString.getBytes("UTF-8"));
			Document document = db.parse(is);
			NodeList nodeList = document.getElementsByTagName("Response");
			if (nodeList.getLength() > 0) {
				for (int i = 0; i < nodeList.getLength(); i++) {
					Element node = (Element) nodeList.item(i);
					NodeList lists = node.getChildNodes();
					for (int j = 0; j < lists.getLength(); j++) {
						Element n = (Element) lists.item(j);
						map.put(n.getTagName(), n.getTextContent());
					}

				}
			}
		} catch (Exception e) {
			log.error("解析XML异常", e);
		}
		return map;
	}

	protected List<String> requestWs(String url) {
		GZIPInputStream result = null;
		List<String> list = new ArrayList<String>();
		try {
			HttpClient client = new HttpClient();
			// 超时时间
			client.getHttpConnectionManager().getParams().setConnectionTimeout(10000);
			PostMethod post = new PostMethod(url);
			post.setRequestHeader("Content-Type", "application/x-www-form-urlencoded;charset=utf-8");
			client.executeMethod(post);
			if (post.getStatusCode() == 200) {
				result = new GZIPInputStream(post.getResponseBodyAsStream());
				BufferedReader br = new BufferedReader(new InputStreamReader(result, "GBK"));
				String line = null;
				StringBuffer sb = new StringBuffer();
				while ((line = br.readLine()) != null) {
					sb.append(line);
					list.add(line);
				}
				result.close();
				br.close();
			}
			post.releaseConnection();
		} catch (Exception e) {
			log.error("访问WS:" + url + "异常", e);
		}
		return list;
	}

	@Override
	public String requestWs(String url, String requestStr) {
		String result = null;
		try {
			HttpClient client = new HttpClient();
			// 超时时间
			client.getHttpConnectionManager().getParams().setConnectionTimeout(10000);
			PostMethod post = new PostMethod(url);
			post.setRequestHeader("Content-Type", "application/x-www-form-urlencoded;charset=utf-8");
			RequestEntity entity = new StringRequestEntity(requestStr, "text/xml", "utf-8");
			post.setRequestEntity(entity);
			client.executeMethod(post);
			if (post.getStatusCode() == 200) {
				result = post.getResponseBodyAsString();
			}
			post.releaseConnection();
		} catch (Exception e) {
			log.error("POST请求发生异常", e);
		}
		return result;
	}

}
