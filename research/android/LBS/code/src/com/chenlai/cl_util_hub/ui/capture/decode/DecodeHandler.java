/*
 * Copyright (C) 2010 ZXing authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.chenlai.cl_util_hub.ui.capture.decode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import com.chenlai.cl_util_hub.R;
import com.chenlai.cl_util_hub.ui.capture.CaptureActivity;
import com.chenlai.cl_util_hub.ui.capture.camera.CameraManager;
import com.chenlai.cl_util_hub.ui.capture.luminancesource.BitmapLuminanceSource;
import com.chenlai.cl_util_hub.ui.capture.luminancesource.BitmapLuminanceSource2;
import com.chenlai.cl_util_hub.ui.capture.luminancesource.RGBLuminanceSource;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.util.Map;

public final class DecodeHandler extends Handler {

  private static final String TAG = DecodeHandler.class.getSimpleName();

  private final CaptureActivity activity;
  private final MultiFormatReader multiFormatReader;
  private boolean running = true;

  DecodeHandler(CaptureActivity activity, Map<DecodeHintType,Object> hints) {
    multiFormatReader = new MultiFormatReader();
    multiFormatReader.setHints(hints);
    this.activity = activity;
  }

  @Override
  public void handleMessage(Message message) {
    if (!running) {
      return;
    }
    switch (message.what) {
      case R.id.decode:
    	  boolean isLocal = message.getData().getBoolean("local", false);
        decode(message.obj, message.arg1, message.arg2, isLocal);
        break;
      case R.id.quit:
        running = false;
        Looper.myLooper().quit();
        break;
    }
  }

  /**
   * Decode the data within the viewfinder rectangle, and time how long it took. For efficiency,
   * reuse the same reader objects from one decode to the next.
   *
   * @param data   The YUV preview frame.
   * @param width  The width of the preview frame.
   * @param height The height of the preview frame.
   */
  private void decode(Object obj, int width, int height, boolean isLocal) {
    long start = System.currentTimeMillis();
    Result rawResult = null;
    byte[] rotatedData;
    if (isLocal) {
//    	rotatedData = data;
//    	my(BitmapFactory.decodeByteArray(data, 0, data.length));
    	my((Bitmap) obj);
    } else {
    	byte[] data = (byte[]) obj;
    	YUI(data, width, height);
    }

  }

  private static void bundleThumbnail(PlanarYUVLuminanceSource source, Bundle bundle) {
    int[] pixels = source.renderThumbnail();
    int width = source.getThumbnailWidth();
    int height = source.getThumbnailHeight();
    Bitmap bitmap = Bitmap.createBitmap(pixels, 0, width, width, height, Bitmap.Config.ARGB_8888);
    ByteArrayOutputStream out = new ByteArrayOutputStream();    
    bitmap.compress(Bitmap.CompressFormat.JPEG, 50, out);
    bundle.putByteArray(DecodeThread.BARCODE_BITMAP, out.toByteArray());//bitmapori
    bundle.putFloat(DecodeThread.BARCODE_SCALED_FACTOR, (float) width / source.getWidth());
  }

  private static void bundleThumbnailBitmap(BitmapLuminanceSource source, Bundle bundle) {
    int[] pixels = source.renderThumbnail();
    int width = source.getThumbnailWidth();
    int height = source.getThumbnailHeight();
    Bitmap bitmap = Bitmap.createBitmap(pixels, 0, width, width, height, Bitmap.Config.ARGB_8888);
    ByteArrayOutputStream out = new ByteArrayOutputStream();    
    bitmap.compress(Bitmap.CompressFormat.JPEG, 50, out);
    bundle.putByteArray(DecodeThread.BARCODE_BITMAP, out.toByteArray());
    bundle.putFloat(DecodeThread.BARCODE_SCALED_FACTOR, (float) width / source.getWidth());
  }

  private static void bundleThumbnailBitmap2(Bitmap bitmap, BitmapLuminanceSource2 source, Bundle bundle) {
//    int[] pixels = source.renderThumbnail();
//    int width = source.getThumbnailWidth();
//    int height = source.getThumbnailHeight();
    int width = source.getWidth();
    int height = source.getHeight();
//    Bitmap bitmap = Bitmap.createBitmap(pixels, 0, width, width, height, Bitmap.Config.ARGB_8888);
    ByteArrayOutputStream out = new ByteArrayOutputStream();    
    bitmap.compress(Bitmap.CompressFormat.JPEG, 50, out);
    bundle.putByteArray(DecodeThread.BARCODE_BITMAP, out.toByteArray());
    bundle.putFloat(DecodeThread.BARCODE_SCALED_FACTOR, (float) width / source.getWidth());
  }

  private static void bundleThumbnail(RGBLuminanceSource source, Bundle bundle) {
//    int[] pixels = source.renderThumbnail();
    int width = 450;//source.getThumbnailWidth();
    int height = 450;// source.getThumbnailHeight();
//    Bitmap bitmap = Bitmap.createBitmap(pixels, 0, width, width, height, Bitmap.Config.ARGB_8888);
	  Bitmap bitmap = source.getmBitmap();
    ByteArrayOutputStream out = new ByteArrayOutputStream();    
    bitmap.compress(Bitmap.CompressFormat.JPEG, 50, out);
    bundle.putByteArray(DecodeThread.BARCODE_BITMAP, out.toByteArray());
    bundle.putFloat(DecodeThread.BARCODE_SCALED_FACTOR, (float) width / source.getWidth());
  }
  
  private void my(Bitmap bitmap) {
	    long start = System.currentTimeMillis();
	    Result rawResult = null;

		//新建一个RGBLuminanceSource对象，将bitmap图片传给此对象
		RGBLuminanceSource rgbLuminanceSource = new RGBLuminanceSource(bitmap);

	    if (rgbLuminanceSource != null) {
		//将图片转换成二进制图片
		BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(rgbLuminanceSource));
	      try {
	        rawResult = multiFormatReader.decode(binaryBitmap);
	      } catch (ReaderException re) {
	        // continue
	    	  re.printStackTrace();
	      } finally {
	        multiFormatReader.reset();
	      }
	    }
	    Handler handler = activity.getHandler();
	    if (rawResult != null) {
	      // Don't log the barcode contents for security.
	      long end = System.currentTimeMillis();
	      Log.d(TAG, "Found barcode in " + (end - start) + " ms");
	      if (handler != null) {
	        Message message = Message.obtain(handler, R.id.decode_succeeded, rawResult);
	        Bundle bundle = new Bundle();
	        bundleThumbnail(rgbLuminanceSource, bundle);        
	        message.setData(bundle);
	        message.sendToTarget();
	      }
	    } else {
	      if (handler != null) {
	        Message message = Message.obtain(handler, R.id.decode_failed);
	        message.sendToTarget();
	      }
	    }
  }
  
  private void YUI(byte[] data, int width, int height) {
	    long start = System.currentTimeMillis();
	    Result rawResult = null;
	    byte[] rotatedData;
	    
		rotatedData = new byte[data.length];
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++)
				rotatedData[x * height + height - y - 1] = data[x + y * width];
		}
	    int tmp = width; // Here we are swapping, that's the difference to #11
	    width = height;
	    height = tmp;
	    
	    PlanarYUVLuminanceSource source = activity.getCameraManager().buildLuminanceSource(rotatedData, width, height);
	    
	    if (source != null) {
	      BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));
	      try {
	        rawResult = multiFormatReader.decodeWithState(bitmap);
	      } catch (ReaderException re) {
	        // continue
	      } finally {
	        multiFormatReader.reset();
	      }
	    }
	    BitmapLuminanceSource testSource = activity.getCameraManager().buildBitMapLuminanceSource(rotatedData, width, height);
	    Handler handler = activity.getHandler();
	    if (rawResult != null) {
	      // Don't log the barcode contents for security.
	      long end = System.currentTimeMillis();
	      Log.d(TAG, "Found barcode in " + (end - start) + " ms");
	      if (handler != null) {
	        Message message = Message.obtain(handler, R.id.decode_succeeded, rawResult);
	        Bundle bundle = new Bundle();
	        bundleThumbnail(source, bundle);        
	        message.setData(bundle);
	        message.sendToTarget();
	      }
	    } else {
	      if (handler != null) {
	        Message message = Message.obtain(handler, R.id.decode_failed);
	        message.sendToTarget();
	      }
	    }
  }

}
