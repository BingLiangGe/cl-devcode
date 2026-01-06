package com.chenlai.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.multipart.MultipartRequest;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisSentinelPool;

import com.alibaba.fastjson.JSON;
import com.chenlai.entity.VendorApp;
import com.chenlai.service.IFileUpload;

@Controller
public class FileServiceController {
	private static Logger logger = LoggerFactory.getLogger(FileServiceController.class);

	@Autowired
	private IFileUpload fileUploadService;

	@Autowired
	private JedisSentinelPool jedisSentinelPool;

	/**
	 * 操作失败标识
	 */
	private static final String OPERATION_FAILURE = "0";

	/**
	 * 操作成功标识
	 */
	private static final String OPERATION_SUCCESS = "1";

	/**
	 * 删除文件成功状态
	 */
	private static final int DELETEFILE_SUCCESS_STATUS = 0;

	/**
	 * 删除文件失败状态
	 */
	private static final int DELETEFILE_FAILURE_STATUS = 1;

	/**
	 * 有新版本更新
	 */
	private static final String UPDATE_YES_STATUS = "1";

	/**
	 * 没有新版本更新
	 */
	private static final String UPDATE_NO_STATUS = "0";

	/**
	 * 
	 * 上传apk或war文件
	 *
	 * @param request
	 * @param response
	 */
	@RequestMapping(value = "/fileUpload.do", method = RequestMethod.POST)
	public void upFileByProduct(HttpServletRequest request, HttpServletResponse response) {
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		Map<String, String> resultMap = new HashMap<String, String>();
		String productCode = request.getParameter("productCode");
		if (logger.isInfoEnabled()) {
			logger.info("上传产品：" + productCode);
		}
		PrintWriter out = null;
		if (!StringUtils.isEmpty(productCode)) {
			String upfilepath = "";
			try {
				response.setContentType("text/html; charset=utf-8");
				out = response.getWriter();
				// 上传文件
				MultipartHttpServletRequest mRequest = (MultipartHttpServletRequest) request;
				Map<String, MultipartFile> fileMap = mRequest.getFileMap();
				Iterator<Map.Entry<String, MultipartFile>> it = fileMap.entrySet().iterator();
				while (it.hasNext()) {
					Map.Entry<String, MultipartFile> entry = it.next();
					MultipartFile mFile = entry.getValue();
					if (!mFile.isEmpty()) {
						String upfileName = mFile.getOriginalFilename();
						// 文件上传成功，修改或插入sys_vendorapp表
						upfilepath = fileUploadService.uploadFile("", productCode, upfileName, mFile.getBytes());
						String appVersion = fileUploadService.getVersionByProductCode(productCode);
						if (StringUtils.isEmpty(appVersion)) {
							// 没有上传过版本
							VendorApp vendorApp = new VendorApp();
							vendorApp.setAppCode(productCode);
							vendorApp.setAppName(upfileName);
							vendorApp.setAppLink(upfilepath);
							vendorApp.setAppVersion("1");
							vendorApp.setVendorName("辰来科技");
							vendorApp.setAppType("0");
							vendorApp.setAuthCode(UUID.randomUUID().toString());
							vendorApp.setAddress("");
							vendorApp.setCity("");
							vendorApp.setRemark("");
							vendorApp.setProvince("");
							vendorApp.setPhone("");
							vendorApp.setStatus(1);
							Calendar calendar = Calendar.getInstance();
							calendar.setTime(new Date());
							Date startDate = df.parse(df.format(calendar.getTime()));
							calendar.add(Calendar.YEAR, 1);
							vendorApp.setStartDate(startDate);
							Date endDate = df.parse(df.format(calendar.getTime()));
							vendorApp.setEndDate(endDate);
							fileUploadService.saveVersion(vendorApp);
						} else {
							// 上传过版本，版本号加1
							fileUploadService.upVersionByProductCode(productCode, upfilepath);
						}
						resultMap.put("status", OPERATION_SUCCESS);
						resultMap.put("message", "文件上传成功！");
					}
				}
			} catch (ParseException e) {
				resultMap.put("status", OPERATION_FAILURE);
				resultMap.put("message", e.toString());
				logger.error("日期格式化异常", e);
			} catch (IOException e) {
				resultMap.put("status", OPERATION_FAILURE);
				resultMap.put("message", e.toString());
				logger.error("文件上传IO异常", e);
			}
		}
		out.write(JSON.toJSONString(resultMap));
		out.flush();
		out.close();
	}

	/**
	 * 
	 * 获取下载连接
	 *
	 * @param request
	 * @param response
	 */
	@RequestMapping(value = "app/version")
	public void getUpdateVersion(HttpServletRequest request, HttpServletResponse response) {
		String productCode = request.getParameter("productCode");
		String version = request.getParameter("appVersion");
		Map<String, String> resultMap = new HashMap<String, String>();
		PrintWriter out = null;
		if (!StringUtils.isEmpty(productCode) && !StringUtils.isEmpty(version)) {
			try {
				response.setContentType("text/html; charset=utf-8");
				out = response.getWriter();
				Integer nowIntVersion = Integer.parseInt(version);
				// 从数据库中获取产品的版本信息
				Map<String, String> dbMap = fileUploadService.getLinkByProductCode(productCode);
				if (!dbMap.isEmpty()) {
					String strTemp = dbMap.get(productCode);
					String strArry[] = strTemp.split("&");
					if (strArry != null && strArry.length > 0) {
						String dbStrVersion = strArry[0];
						String link = strArry[1];
						Integer dbIntVersion = Integer.parseInt(dbStrVersion);
						// 如果数据库版本大于当前版本
						if (dbIntVersion > nowIntVersion) {
							resultMap.put("link", link);
							resultMap.put("status", UPDATE_YES_STATUS);
							resultMap.put("message", "发现新版本");
						} else {
							resultMap.put("status", UPDATE_NO_STATUS);
							resultMap.put("message", "当前版本是最新版本");
						}
					}
				} else {
					resultMap.put("status", UPDATE_NO_STATUS);
					resultMap.put("message", "服务器上没有产品[" + productCode + "]的更新文件,请先上传文件！");
				}
			} catch (Exception e) {
				resultMap.put("status", UPDATE_NO_STATUS);
				resultMap.put("message", "发生未知异常");
			}
		}
		out.write(JSON.toJSONString(resultMap));
		out.flush();
		out.close();
	}

	/**
	 * 上传文件服务
	 * 
	 * @param request
	 * @param productName 商家名称
	 * @param tenentId 租户id
	 * @param authtoken 令牌
	 * @return 文件路径
	 * @author gavinzhou
	 */
	// @RequestMapping(value = "/upFile/{productName}/{tenentId}/{authtoken}", method = RequestMethod.POST)
	@RequestMapping(value = "/imageUpload.do", method = {RequestMethod.POST,RequestMethod.OPTIONS})
	public void upFile(HttpServletRequest request, HttpServletResponse response) {

//		response.addHeader("Access-Control-Allow-Origin", "*");
		Cookie[] cookies = request.getCookies();
		String authtoken = null;
		
		for(int i=0;i<cookies.length;i++){
			Cookie cookie = cookies[i];
			if(cookie.getName().equals("authtoken")){
				authtoken = cookie.getValue();
				break;
			}
		}
		
		
		System.out.println("authtoken===" +authtoken);
		
		String[] results = getProdTenent(authtoken);

		String productName = results[1];
		String tenentId = results[0];

		if (logger.isInfoEnabled()) {
			logger.info("productName===" + productName + ";tenentId=======" + tenentId + ";authtoken=======" + authtoken);
		}
		String upfilepath = "";
		Map<String, String> resultMap = new HashMap<String, String>();
		Map<String, String> remoteFileMap = new HashMap<String, String>();
		PrintWriter out = null;
		try {
			response.setContentType("text/html; charset=utf-8");
			out = response.getWriter();
			if (!StringUtils.isEmpty(productName) && !StringUtils.isEmpty(tenentId) && !StringUtils.isEmpty(authtoken)) {
				// 创建一个通用的多部分解析器.
				CommonsMultipartResolver commonsMultipartResolver = new CommonsMultipartResolver(request.getSession().getServletContext());
				// 校验authtoken
				boolean checkResult = checkToken(authtoken);
				if (checkResult && commonsMultipartResolver.isMultipart(request)) {
					try {
						MultipartHttpServletRequest mRequest = commonsMultipartResolver.resolveMultipart(request);
						// MultipartHttpServletRequest mRequest = (MultipartHttpServletRequest) request;
						Map<String, MultipartFile> fileMap = mRequest.getFileMap();
						Iterator<Map.Entry<String, MultipartFile>> it = fileMap.entrySet().iterator();
						while (it.hasNext()) {
							Map.Entry<String, MultipartFile> entry = it.next();
							MultipartFile mFile = entry.getValue();
							if (!mFile.isEmpty()) {
								// 获取上传文件名
								String upfileName = mFile.getOriginalFilename();
								// 获取文件后缀名
								String upfileSuffix = upfileName.substring(upfileName.indexOf(".") + 1);
								if (upfileSuffix.equals("exe") || upfileSuffix.equals("bat")) {
									resultMap.put("status", OPERATION_FAILURE);
									resultMap.put("message", "不能上传exe或者bat文件！");
								} else {
									// 获取上传文件大小
									int filesize = getFileMB(mFile.getSize());
									// 根据产品名获取最大上传文件限制
									int fileMaxSize = fileUploadService.getUpFileMaxSize(productName);
									if (filesize > fileMaxSize) {
										resultMap.put("status", OPERATION_FAILURE);
										resultMap.put("message", "产品[" + productName + "]单个文件大小不能超过" + fileMaxSize + "MB");
									} else {
										upfilepath = fileUploadService.uploadFile(tenentId, productName, upfileName, mFile.getBytes());
										
										System.out.println("upfilepath==" +upfilepath);
										remoteFileMap.put(upfileName, upfilepath);
										resultMap.put("status", OPERATION_SUCCESS);
									}
								}

							}
						}
					} catch (IOException e) {
						resultMap.put("status", OPERATION_FAILURE);
						resultMap.put("message", e.toString());
						logger.error("IOException", e);
					} catch (DataAccessException e) {
						resultMap.put("status", OPERATION_FAILURE);
						resultMap.put("message", e.getMessage());
						logger.error("DataAccessException", e);
					}
				} else {
					resultMap.put("status", OPERATION_FAILURE);
					resultMap.put("message", "认证失败！");
				}
			}
		} catch (IOException e1) {
			resultMap.put("status", OPERATION_FAILURE);
			resultMap.put("message", "Servlet异常！");
			logger.error("IOException", e1);
		}

		if (!remoteFileMap.isEmpty()) {
			resultMap.put("files", JSON.toJSONString(remoteFileMap));
		}
		out.write(JSON.toJSONString(resultMap));
		out.flush();
		out.close();

	}

	/**
	 * 上传文件服务
	 * 
	 * @param request
	 * @param productName 商家名称
	 * @param tenentId 租户id
	 * @param authtoken 令牌
	 * @return 文件路径
	 * @author gavinzhou
	 */
	@RequestMapping(value = "/app/imageUpload.do", method = RequestMethod.POST)
	public void upFile1(HttpServletRequest request, HttpServletResponse response) {
		List<MultipartFile> files = ((MultipartRequest) request).getFiles("file");
		
		
		String authtoken = request.getParameter("authtoken");
		if(authtoken==null){
			Cookie[] cookies = request.getCookies();
			
			for(int i=0;i<cookies.length;i++){
				Cookie cookie = cookies[i];
				if(cookie.getName().equals("authtoken")){
					authtoken = cookie.getValue();
					break;
				}
			}
		}
		
		String[] results = getProdTenent(authtoken);

		String productName = results[1];
		String tenentId = results[0];

		if (logger.isInfoEnabled()) {
			logger.info("productName===" + productName + ";tenentId=======" + tenentId + ";authtoken=======" + authtoken);
			logger.info("files.size()===" +files.size());
		}
		String upfilepath = "";
		Map<String, String> resultMap = new HashMap<String, String>();
		Map<String, String> remoteFileMap = new HashMap<String, String>();
		PrintWriter out = null;
		try {
			response.setContentType("text/html; charset=utf-8");
			out = response.getWriter();
			if (!StringUtils.isEmpty(productName) && !StringUtils.isEmpty(tenentId) && !StringUtils.isEmpty(authtoken)) {
				// 校验authtoken
				boolean checkResult = checkToken(authtoken);
				if (checkResult) {
					for (MultipartFile file : files) {
						// 获取上传文件名
						String upfileName = file.getOriginalFilename();
						// 获取文件后缀名
						String upfileSuffix = upfileName.substring(upfileName.indexOf(".") + 1);
						if (upfileSuffix.equals("exe") || upfileSuffix.equals("bat")) {
							resultMap.put("status", OPERATION_FAILURE);
							resultMap.put("message", "不能上传exe或者bat文件！");
						} else {
							// 获取上传文件大小
//							int filesize = getFileMB(file.getSize());
							// 根据产品名获取最大上传文件限制
//							int fileMaxSize = fileUploadService.getUpFileMaxSize(productName);
////							if (filesize > fileMaxSize) {
//								resultMap.put("status", OPERATION_FAILURE);
//								resultMap.put("message", "产品[" + productName + "]单个文件大小不能超过" + fileMaxSize + "MB");
//							} else {
								upfilepath = fileUploadService.uploadFile(tenentId, productName, upfileName, file.getBytes());
								remoteFileMap.put(upfileName, upfilepath);
								resultMap.put("status", OPERATION_SUCCESS);
//							}
						}
					}
				} else {
					resultMap.put("status", OPERATION_FAILURE);
					resultMap.put("message", "认证失败！");
				}
				if (!remoteFileMap.isEmpty()) {
					resultMap.put("files", JSON.toJSONString(remoteFileMap));
				}
				out.write(JSON.toJSONString(resultMap));
			}
		} catch (IOException e) {
			resultMap.put("status", OPERATION_FAILURE);
			resultMap.put("message", "Servlet异常！");
			logger.error("IOException", e);
		} finally {
			out.flush();
			out.close();
		}
	}

	/**
	 * 查找文件
	 * 
	 * @param productName 品牌名称
	 * @param fileName 文件名
	 * @param tenentId 租户id
	 * @param authtoken 令牌
	 * @return
	 * @author gavinzhou
	 */
	@RequestMapping(value = "/queryFile.do", method = RequestMethod.GET)
	public void queryFilePath(HttpServletRequest request, HttpServletResponse response) {

		PrintWriter out = null;

		String authtoken = request.getParameter("authtoken");
		String[] results = getProdTenent(authtoken);

		String productName = results[0];
		String tenentId = results[1];

		String fileName = request.getParameter("fileName");
		if (logger.isInfoEnabled()) {
			logger.info("productName===" + productName + ";tenentId=======" + tenentId + ";authtoken=======" + authtoken + ";fileName=======" + fileName);
		}

		Map<String, String> resultMap = new HashMap<String, String>();

		try {
			out = response.getWriter();

			if (!StringUtils.isEmpty(productName) && !StringUtils.isEmpty(fileName) && !StringUtils.isEmpty(tenentId) && !StringUtils.isEmpty(authtoken)) {
				boolean checkResuit = checkToken(authtoken);
				if (checkResuit) {
					String filePath = fileUploadService.queryFilePath(productName, fileName, tenentId);
					if (null != filePath && !StringUtils.isEmpty(filePath)) {
						resultMap.put("status", OPERATION_SUCCESS);
						resultMap.put(fileName, filePath);
					} else {
						resultMap.put("status", OPERATION_FAILURE);
						resultMap.put("message", "查询数据库异常！");
					}
				} else {
					resultMap.put("status", OPERATION_FAILURE);
					resultMap.put("message", "认证失败！");
				}

			}
		} catch (IOException e) {
			resultMap.put("status", OPERATION_FAILURE);
			resultMap.put("message", "Servlet异常！");
		}

		out.write(JSON.toJSONString(resultMap));
		out.flush();
		out.close();
	}

	/**
	 * 删除服务器上的文件
	 * 
	 * @param productName 品牌名
	 * @param fileName 文件名
	 * @param tenentId 租户id
	 * @param authtoken 令牌
	 * @author gavinzhou
	 * @return
	 * @throws IOException
	 */
	@RequestMapping(value = "/delFile.do", method = RequestMethod.GET)
	public void deleteFile(HttpServletRequest request, HttpServletResponse response) {

		PrintWriter out = null;

		String authtoken = request.getParameter("authtoken");
		String[] results = getProdTenent(authtoken);

		String productName = results[0];
		String tenentId = results[1];

		String fileName = request.getParameter("fileName");
		if (logger.isInfoEnabled()) {
			logger.info("productName===" + productName + ";tenentId=======" + tenentId + ";authtoken=======" + authtoken + ";fileName=======" + fileName);
		}

		Map<String, String> resultMap = new HashMap<String, String>();

		try {
			out = response.getWriter();
			if (!StringUtils.isEmpty(productName) && !StringUtils.isEmpty(fileName) && !StringUtils.isEmpty(tenentId) && !StringUtils.isEmpty(authtoken)) {
				boolean checkResult = checkToken(authtoken);
				if (checkResult) {
					Integer tag = DELETEFILE_FAILURE_STATUS;
					try {
						tag = fileUploadService.deleteFile(productName, fileName, tenentId);
					} catch (Exception e) {
						resultMap.put("status", OPERATION_FAILURE);
						resultMap.put("message", e.getMessage());
					}
					if (tag == DELETEFILE_SUCCESS_STATUS) {// 文件删除成功
						resultMap.put("status", OPERATION_SUCCESS);
					}
				} else {
					resultMap.put("status", OPERATION_FAILURE);
					resultMap.put("message", "认证失败！");
				}
			}
		} catch (IOException e1) {
			resultMap.put("status", OPERATION_FAILURE);
			resultMap.put("message", "Servlet异常！");
		}

		out.write(JSON.toJSONString(resultMap));
		out.flush();
		out.close();

	}

	/**
	 * 获取文件大小,单位是MB
	 * 
	 * @param byteFile
	 * @return
	 */
	private int getFileMB(long byteFile) {
		if (byteFile == 0)
			return 0;
		long mb = 1024 * 1024;
		return (int) (byteFile / mb);
	}

	/**
	 * 获取文件大小,单位是KB
	 * 
	 * @param byteFile
	 * @return
	 */
	@SuppressWarnings("unused")
	private int getFileKB(long byteFile) {
		if (byteFile == 0)
			return 0;
		long kb = 1024;
		return (int) (byteFile / kb);
	}

	/**
	 * 校验authtoken，判断用户是否登录
	 * 
	 * @param productName 品牌名
	 * @param tenentId 租户id
	 * @param authtoken 令牌
	 * @return false:校验不通过，true：校验通过
	 */
	private boolean checkToken(String authtoken) {
		boolean result = false;
		// 查找redis是否有用户登录信息
//		if( stringRedisTemplate.getValueByKey("s:"+authtoken)!= null) {
		Jedis jedis = jedisSentinelPool.getResource();
		if(jedis.get("s:"+authtoken)!=null){
			result = true;
		}
		
		jedisSentinelPool.returnResourceObject(jedis);
		return result;
	}

	/**
	 * 
	 * 根据送过来的authtoken获取产品和租户信息 authtoken命名规则： 产品名:租户ID:M
	 *
	 * @param authtoken
	 * @return
	 */
	private String[] getProdTenent(String authtoken) {
		String[] results = authtoken.split(":");
		return results;
	}
}
