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
import java.util.Properties;
import java.util.UUID;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.multipart.MultipartRequest;

import com.alibaba.fastjson.JSON;
import com.chenlai.entity.VendorApp;
import com.chenlai.service.IFileUploadService;

@Controller
public class FileServiceController {
	private static Logger logger = LoggerFactory.getLogger(FileServiceController.class);

	@Autowired
	private IFileUploadService fileUploadService;

	/**
	 * 操作失败标识
	 */
	private static final Integer OPERATION_FAILURE = 0;

	/**
	 * 操作成功标识
	 */
	private static final Integer OPERATION_SUCCESS = 1;

	/**
	 * 有新版本更新
	 */
	private static final String UPDATE_YES_STATUS = "1";

	/**
	 * 没有新版本更新
	 */
	private static final String UPDATE_NO_STATUS = "0";

	@Resource(name = "myProperties")
	private Properties myProperties;

	/**
	 * 
	 * 上传apk或war文件
	 *
	 * @param request
	 * @param response
	 */
	@RequestMapping(value = "/fileUpload", method = RequestMethod.POST)
	public void upFileByProduct(HttpServletRequest request, HttpServletResponse response) {
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		Map<String, Object> resultMap = new HashMap<String, Object>();
		String productCode = (String) request.getAttribute("productCode");
		Integer tenantId = (Integer) request.getAttribute("tenantId");
		if (logger.isInfoEnabled()) {
			logger.info("上传产品：" + productCode);
		}
		PrintWriter out = null;
		try {
			if (!StringUtils.isEmpty(productCode)) {
				String upfilepath = "";
				response.setContentType("application/json; charset=utf-8");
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
						upfilepath = fileUploadService.uploadFile(tenantId, productCode, upfileName, mFile.getBytes());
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
					}
				}

			}
		} catch (ParseException e) {
			resultMap.put("errorCode", OPERATION_FAILURE);
			resultMap.put("errorMessage", e.toString());
			logger.error("日期格式化异常", e);
		} catch (IOException e) {
			resultMap.put("errorCode", OPERATION_FAILURE);
			resultMap.put("errorMessage", e.toString());
			logger.error("文件上传IO异常", e);
		} finally {
			out.flush();
			out.write(JSON.toJSONString(resultMap));
			out.close();
		}
	}

	/**
	 * 
	 * 获取下载连接
	 *
	 * @param request
	 * @param response
	 */
	@RequestMapping(value = "app/link")
	public void getUpdateVersion(HttpServletRequest request, HttpServletResponse response) {
		String productCode = (String) request.getAttribute("productCode");
		String version = request.getParameter("appVersion");
		Map<String, String> resultMap = new HashMap<String, String>();
		PrintWriter out = null;
		try {
			if (!StringUtils.isEmpty(productCode) && !StringUtils.isEmpty(version)) {
				response.setContentType("application/json; charset=utf-8");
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
						} else {
							resultMap.put("errorCode", UPDATE_NO_STATUS);
							resultMap.put("errorMessage", "当前版本是最新版本");
						}
					}
				} else {
					resultMap.put("errorCode", UPDATE_NO_STATUS);
					resultMap.put("errorMessage", "服务器上没有产品[" + productCode + "]的更新文件,请先上传文件！");
				}

			}
		} catch (Exception e) {
			resultMap.put("errorCode", UPDATE_NO_STATUS);
			resultMap.put("errorMessage", "发生未知异常");
		} finally {
			out.flush();
			out.write(JSON.toJSONString(resultMap));
			out.close();
		}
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
	@RequestMapping(value = "/imageUpload", method = { RequestMethod.POST, RequestMethod.OPTIONS })
	public void imgUpFile(HttpServletRequest request, HttpServletResponse response, String name) {
		List<MultipartFile> files = ((MultipartRequest) request).getFiles("file");
		String productCode = (String) request.getAttribute("productCode");
		Integer tenantId = (Integer) request.getAttribute("tenantId");
		if (logger.isInfoEnabled()) {
			logger.info("上传文件数：" + files.size() + ",租户：" + tenantId + ",产品" + productCode);
		}
		String upfilepath = "";
		Map<String, Object> resultMap = new HashMap<String, Object>();
		Map<String, String> remoteFileMap = new HashMap<String, String>();
		PrintWriter out = null;
		try {
			response.setContentType("application/json; charset=utf-8");
			out = response.getWriter();
			for (MultipartFile file : files) {
				// 获取上传文件名
				String upfileName = name;
				if (StringUtils.isEmpty(upfileName)) {
					upfileName = file.getOriginalFilename();
				}
				// 获取上传文件大小
				// int filesize = getFileMB(file.getSize());
				// 根据产品名获取最大上传文件限制
				// int fileMaxSize = fileUploadService.getUpFileMaxSize(productName);
				// if (filesize > fileMaxSize) {
				// resultMap.put("status", OPERATION_FAILURE);
				// resultMap.put("message", "产品[" + productName + "]单个文件大小不能超过" + fileMaxSize + "MB");
				// }
				upfilepath = fileUploadService.uploadFile(tenantId, productCode, upfileName, file.getBytes());
				remoteFileMap.put(upfileName, upfilepath);
				resultMap.put("status", OPERATION_SUCCESS);
			}
			if (!remoteFileMap.isEmpty()) {
				resultMap.put("files", JSON.toJSONString(remoteFileMap));
			}
		} catch (IOException e) {
			resultMap.put("errorCode", OPERATION_FAILURE);
			resultMap.put("errorMessage", "Servlet异常！");
			logger.error("IOException", e);
		} catch (Exception e) {
			resultMap.put("errorCode", OPERATION_FAILURE);
			resultMap.put("errorMessage", "未知异常！");
			logger.error("Exception", e);
		} finally {
			out.flush();
			out.write(JSON.toJSONString(resultMap));
			out.close();
		}
	}

	/**
	 * 加载图片
	 * 
	 * @param fileName uuid文件名
	 * @param request
	 * @param response
	 * @return
	 * @author gavinzhou
	 */
	@RequestMapping(value = "load/file", method = RequestMethod.GET)
	public ResponseEntity<byte[]> loadFile(HttpServletRequest request, HttpServletResponse response) {
		String fileName = request.getParameter("fileName");
		String productCode = (String) request.getAttribute("productCode");
		Integer tenantId = (Integer) request.getAttribute("tenantId");
		if (logger.isInfoEnabled()) {
			logger.info("加载图片：" + fileName + ",租户：" + tenantId + ",产品" + productCode);
		}
		ResponseEntity<byte[]> result = null;
		try {
			byte[] fileBytes = fileUploadService.getFileByteForFastDFS(productCode, fileName);
			HttpHeaders headers = new HttpHeaders();
			headers.set("Content-Disposition", "attachment;filename=" + new String(fileName.getBytes("gb2312"), "ISO8859-1"));
			headers.set("Content-Type", "application/octet-stream");
			result = new ResponseEntity<byte[]>(fileBytes, headers, HttpStatus.OK);
		} catch (IOException e) {
			result = new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
			logger.error("IO异常", e);
		} catch (Exception e) {
			result = new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
			logger.error("未知异常", e);
		}
		return result;
	}

	/**
	 * 从一个byte[]数组中截取一部分
	 * 
	 * @param src
	 * @param begin
	 * @param count
	 * @return
	 */
	public static byte[] subBytes(byte[] src, int begin, int count) {
		byte[] bs = new byte[count];
		for (int i = begin; i < begin + count; i++)
			bs[i - begin] = src[i];
		return bs;
	}

	/**
	 * 将要读取文件头信息的文件的byte数组转换成string类型表示
	 * 
	 * @param src 要读取文件头信息的文件的byte数组
	 * @return 文件头信息
	 */
	@SuppressWarnings("unused")
	private static String bytesToHexString(byte[] src) {
		StringBuilder builder = new StringBuilder();
		if (src == null || src.length <= 0) {
			return null;
		}
		String hv;
		for (int i = 0; i < src.length; i++) {
			// 以十六进制（基数 16）无符号整数形式返回一个整数参数的字符串表示形式，并转换为大写
			hv = Integer.toHexString(src[i] & 0xFF).toUpperCase();
			if (hv.length() < 2) {
				builder.append(0);
			}
			builder.append(hv);
		}
		System.out.println(builder.toString());
		return builder.toString();
	}

	/**
	 * 
	 * 删除文件
	 * 
	 * @author gavinzhou
	 * @version 1.0.0
	 * @date:2015年10月29日-上午11:55:58
	 * @param request
	 * @param response
	 * @return void
	 * @exception
	 */
	@RequestMapping(value = "/delete/file")
	public void delFileByUrl(HttpServletRequest request, HttpServletResponse response) {
		String fileName = request.getParameter("fileName");
		Map<String, Object> resultMap = new HashMap<String, Object>();
		PrintWriter out = null;
		try {
			response.setContentType("application/json; charset=utf-8");
			out = response.getWriter();
			if (logger.isInfoEnabled()) {
				logger.info("删除文件：" + fileName);
			}
			if (StringUtils.isEmpty(fileName)) {
				resultMap.put("errorCode", OPERATION_FAILURE);
				resultMap.put("errorMessage", "参数绑定异常或参数为空！");
			} else {
				String productCode = (String) request.getAttribute("productCode");
				fileUploadService.delFileByUrl(productCode, fileName);
				resultMap.put("status", OPERATION_SUCCESS);
			}
		} catch (IOException e) {
			logger.error("删除文件异常", e);
			resultMap.put("errorCode", OPERATION_FAILURE);
			resultMap.put("errorMessage", "IO异常");
		} catch (Exception e) {
			logger.error("删除文件异常", e);
			resultMap.put("errorCode", OPERATION_FAILURE);
			resultMap.put("errorMessage", "不可预知异常");
		} finally {
			out.flush();
			out.write(JSON.toJSONString(resultMap));
			out.close();
		}
	}

	/**
	 * 获取文件大小,单位是MB
	 * 
	 * @param byteFile
	 * @return
	 */
	@SuppressWarnings("unused")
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
}
