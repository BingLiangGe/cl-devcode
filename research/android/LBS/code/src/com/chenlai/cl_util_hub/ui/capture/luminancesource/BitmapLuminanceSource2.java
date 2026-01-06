/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.ui.capture.luminancesource;

import com.google.zxing.LuminanceSource;

/**
 *  TODO
 * 
 * @author cl_0027	
 */
public class BitmapLuminanceSource2 extends LuminanceSource {
	
	private byte bitmapPixels[]; 

	public BitmapLuminanceSource2(byte[] data, int width, int height) {
		super(width, height);
		bitmapPixels = data;
	}
	
	@Override
	public byte[] getMatrix() {
		// TODO Auto-generated method stub
		return bitmapPixels;
	}

	public byte[] getRow(int y, byte[] row) {
		System.arraycopy(bitmapPixels, y * getWidth(), row, 0, getWidth());  
		return row;
	}

}

