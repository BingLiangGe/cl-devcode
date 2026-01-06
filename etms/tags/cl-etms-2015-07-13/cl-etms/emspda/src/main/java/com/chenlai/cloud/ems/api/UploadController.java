///*
// * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
// 
//
//package com.chenlai.cloud.ems.api;
//
//import java.io.File;
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.io.OutputStream;
//import java.util.Iterator;
//import java.util.List;
//import java.util.Map;
//
//import org.apache.commons.io.IOUtils;
//import org.apache.commons.lang.StringUtils;
//import org.slf4j.Logger;import org.slf4j.LoggerFactory;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;
//import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.multipart.MultipartFile;
//import org.springframework.web.multipart.MultipartHttpServletRequest;
//
//import com.chenlai.cloud.ems.exception.ChenLaiException;
//import com.chenlai.cloud.ems.util.PropertiesUtils;
//import com.chenlai.cloud.ems.util.RegexExpression;
//import com.chenlai.cloud.ems.util.RegexUtils;
//import com.chenlai.cloud.ems.util.ResultMapUtils;
//import com.chenlai.cloud.ems.util.message.MessageConstant;
//import com.chenlai.cloud.ems.util.message.MessageManager;
//import com.chenlai.cloud.ems.util.message.MessageUtils;
//
//*//**
// *  揽件，签收，扫描，图片上传 action
// * 
// * @auther swing.luo	
// *//*
//@RestController
//@RequestMapping("/express")
//public class UploadController{
//	
//	*//**
//	 * log
//	 *//*
//	private final static Logger log = Logger.getLogger(MessageManager.class);
//	
//	*//**
//	 * 文件上传根目录
//	 *//*
//	private final static String UPLOAD_DIR = PropertiesUtils.getStringValue("upload.dir");
//	
//	
//	*//**
//	 * 
//	 *//*
//	private final static int KB = 1024;
//	
//	*//**
//	 * 文件大小上传最大值，单位：kb
//	 *//*
//	private final static int UPLOAD_PIC_MAXSIZE = PropertiesUtils.getIntegerValue("upload.pic.maxsize",50);
//	
//	*//**
//	 * 图片上传
//	 *
//	 * @param request
//	 * @return
//	 *//*
//	@RequestMapping("/imageUpload")
//	@ResponseBody
//	public Map<String, Object> imageUpload(MultipartHttpServletRequest request){
//		//获取上传文件迭代
//		Iterator<String> it = request.getFileNames();
//		//参数名称
//		String paramName = null;
//		List<MultipartFile> files = null;
//		while(it.hasNext()){
//			paramName = it.next();
//			files = request.getFiles(paramName);
//			handlerUplaodFiles(files);
//		}
//		return ResultMapUtils.getSuccessMap();
//	}
//	
//	*//**
//	 * 
//	 * 检查是否合法
//	 *
//	 * @param upfile
//	 * @return
//	 *//*
//	public void verifyPic(MultipartFile  upfile){
//		//判断图片大小 ，不能大于于指定kb
//		if(upfile.getSize() > (UPLOAD_PIC_MAXSIZE * KB)){
//			log.error(upfile.getOriginalFilename() +MessageUtils.getMessage(MessageConstant.CODE_11002,UPLOAD_PIC_MAXSIZE+"KB"));
//			//文件大小上传最大值，单位：kb
//			throw new ChenLaiException(MessageConstant.CODE_11002,UPLOAD_PIC_MAXSIZE+"KB");
//		}
//		//匹配文件格式 
//		if(!RegexUtils.regex(RegexExpression.picname, upfile.getOriginalFilename())){
//			log.error(upfile.getOriginalFilename() +MessageUtils.getMessage(MessageConstant.CODE_11001));
//			//文件名称不符合规范
//			throw new ChenLaiException(MessageConstant.CODE_11001);
//		}
//	}
//	
//	*//**
//	 * 
//	 * 图片上传处理
//	 *
//	 * @param files
//	 *//*
//	private void handlerUplaodFiles(List<MultipartFile> files){
//		for(MultipartFile  upfile : files ){
//			try {
//				//文件验证
//				verifyPic(upfile);
//				//上传文件
//				uplaodFile(upfile);
//			}catch (ChenLaiException e) {
//				//验证失败
//				log.error("["+upfile.getOriginalFilename()+"]文件上传失败[code:"+ e.getCode()+",message:"+e.getMessage()+"]");
//				throw e;
//			} catch (IOException e) {
//				log.error("["+upfile.getOriginalFilename()+"]文件上传失败",e);
//				//文件上传失败
//				throw new ChenLaiException(MessageConstant.CODE_11000);
//			} 	
//		}
//	}
//	
//	*//**
//	 * 
//	 * 上传文件
//	 *
//	 * @param file
//	 * @throws IOException
//	 *//*
//	private void uplaodFile(MultipartFile file) throws IOException{
//		OutputStream out = null;
//		try{
//			//文件上传路径
//			String filePath =  getUploadPath(file.getOriginalFilename());
//			//判断文件目录是否存在，不存在则创建。
//			File upFile = new File(filePath);
//			if(!upFile.getParentFile().exists()){
//				synchronized (this){
//					if(!upFile.getParentFile().exists()){
//						upFile.getParentFile().mkdirs();
//					}
//				}
//			}
//			out = new FileOutputStream(upFile);
//			IOUtils.write(file.getBytes(), out);
//			//上传成功，记录日志
//			if(log.isInfoEnabled()){
//				log.info("["+file.getOriginalFilename()+"]文件上传成功.");
//			}
//		}finally{
//			if(out != null){
//				out.flush();
//				out.close();
//			}
//		}
//	}
//
//	*//**
//	 * 
//	 * 返回文件上传路径
//	 *
//	 * @param fileName
//	 * @return
//	 * @throws IOException
//	 *//*
//	private static String getUploadPath(String fileName) throws IOException{
//		//处理文件目录结尾是否存在"/"，不存在则加上"/"
//		String rootDir = StringUtils.replace(UPLOAD_DIR,"\\","/");
//		if(!rootDir.endsWith("/")){
//			rootDir += "/";
//		}
//		return new StringBuffer(rootDir).append(StringUtils.replace(fileName, "-", "/")).toString();
//	}
//
//}
//
//*/