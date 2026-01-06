/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cloud.paas.common.util;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.imageio.ImageIO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.chenlai.cloud.paas.common.exception.CLException;
import com.chenlai.cloud.paas.common.message.MessageHelper;

/**
 * 图片工具类
 *
 * @author swing.luo
 */
public class ImageUtil {

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	private InputStream source;

	private OutputStream dest;

	BufferedImage bufferImage;

	public ImageUtil() {

	}

	/**
	 *
	 * 设置图片源文件流
	 *
	 * @param source
	 * @return 当前对象
	 * @throws IOException
	 */
	public ImageUtil of(File srcFile) throws IOException {
		try {
			InputStream source = new FileInputStream(srcFile);
			return of(source);
		} catch (java.io.FileNotFoundException e) {
			logger.error("设置图片源文件流异常", e);
			throw new CLException(e, "pt0003", MessageHelper.getMessage("pt0003"));
		}

	}

	/**
	 *
	 * 设置图片源文件流
	 *
	 * @param source
	 * @return 当前对象
	 * @throws IOException
	 */
	public ImageUtil of(InputStream source) throws IOException {
		this.source = source;
		bufferImage = ImageIO.read(source);
		return this;
	}

	/**
	 *
	 * 设置输出源文件流
	 *
	 * @param output
	 * @return
	 */
	public ImageUtil to(File targetFile) throws Exception {
		OutputStream os = new FileOutputStream(targetFile);
		return to(os);
	}

	/**
	 *
	 * 设置输出源文件流
	 *
	 * @param output
	 * @return
	 */
	public ImageUtil to(OutputStream dest) {
		this.dest = dest;
		return this;
	}

	public ImageUtil get(int x, int y, int width, int height) throws IOException {
		if (source == null) {
			throw new CLException("pt0001");
		}
		if (dest == null) {
			throw new CLException("pt0002");
		}
		int imageWidth = getImageWidth();
		int imageHeight = getImageHeight();
		if ((x + width) > imageWidth) {
			throw new CLException("pt0005");
		}
		if ((y + height) > imageHeight) {
			throw new CLException("pt0006");
		}
		// 构建图片对象
		BufferedImage drawImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		// 绘制缩小后的图
		drawImage.getGraphics().drawImage(bufferImage, -x, -y, null);
		bufferImage = drawImage;
		return this;
	}

	/**
	 *
	 * 货物图片宽度
	 *
	 * @return
	 */
	public int getImageWidth() {
		if (bufferImage == null) {
			throw new CLException("pt0001");
		}
		return bufferImage.getWidth();
	}

	/**
	 *
	 * 货物图片宽度
	 *
	 * @return
	 */
	public int getImageHeight() {
		if (bufferImage == null) {
			throw new CLException("pt0001");
		}
		return bufferImage.getHeight();
	}

	/**
	 *
	 * 图片压缩
	 *
	 * @param width 宽度
	 * @param height 高度
	 * @return
	 * @throws IOException
	 */
	public ImageUtil zoom(int width, int height) throws IOException {
		BufferedImage zoomImage = new BufferedImage(width, height, bufferImage.getType());
		Image image = bufferImage.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		Graphics gc = zoomImage.getGraphics();
		gc.setColor(Color.WHITE);
		gc.drawImage(image, 0, 0, null);
		bufferImage = zoomImage;
		return this;
	}

	/**
	 *
	 * 创建动作
	 *
	 * @return
	 * @throws IOException
	 */
	public ImageUtil create() throws IOException {
		ImageIO.write(bufferImage, "JPEG", dest);
		return this;
	}

	/**
	 *
	 * 销毁
	 *
	 * @throws IOException
	 *
	 */
	public void destroy() {
		try {
			if (bufferImage != null) {
				bufferImage = null;
			}
			if (source != null) {
				source.close();
				source = null;
			}
			if (dest != null) {
				dest.close();
				dest = null;
			}
		} catch (IOException e) {
			logger.error("IO异常", e);
		}
	}

}
