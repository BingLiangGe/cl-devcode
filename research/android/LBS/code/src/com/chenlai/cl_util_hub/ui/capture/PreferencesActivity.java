/*
 * Copyright (C) 2008 ZXing authors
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

package com.chenlai.cl_util_hub.ui.capture;

import android.app.Activity;
import android.os.Bundle;

/**
 * 扫码的主要系统设置
 *
 * @author Daniel Switkin
 * @author Sean Owen
 * @author Hunter Xie
 */
public final class PreferencesActivity extends Activity {

	/**  */
	/** 1D工业 */
	public static final String KEY_DECODE_1D_PRODUCT = "preferences_decode_1D_product";
	
	/** 1D产品 */
	public static final String KEY_DECODE_1D_INDUSTRIAL = "preferences_decode_1D_industrial";
	
	/** 二维码 */
	public static final String KEY_DECODE_QR = "preferences_decode_QR";
	
	/** DM码 */
	public static final String KEY_DECODE_DATA_MATRIX = "preferences_decode_Data_Matrix";
	
	/** 阿兹台克 */
	public static final String KEY_DECODE_AZTEC = "preferences_decode_Aztec";
	
	/** PDF417 (β) */
	public static final String KEY_DECODE_PDF417 = "preferences_decode_PDF417";
	

	/** 自定义搜索 */
	public static final String KEY_CUSTOM_PRODUCT_SEARCH = "preferences_custom_product_search";
	

	/** 发出bebe声 */
	public static final String KEY_PLAY_BEEP = "preferences_play_beep";
	
	/** 震动 */
	public static final String KEY_VIBRATE = "preferences_vibrate";
	
	/** 黏贴到剪切板 */
	public static final String KEY_COPY_TO_CLIPBOARD = "preferences_copy_to_clipboard";
	
	/** 灯 */
	public static final String KEY_FRONT_LIGHT_MODE = "preferences_front_light_mode";
	
	/** 批量扫描 */
	public static final String KEY_BULK_MODE = "preferences_bulk_mode";
	
	/** 在历史记录中保存重复记录 */
	public static final String KEY_REMEMBER_DUPLICATES = "preferences_remember_duplicates";
	
	/** 历史记录 */
	public static final String KEY_ENABLE_HISTORY = "preferences_history";
	
	/** 检索关于条码内容的更多信息 */
	public static final String KEY_SUPPLEMENTAL = "preferences_supplemental";
	
	/** 自动对焦 */
	public static final String KEY_AUTO_FOCUS = "preferences_auto_focus";
	
	/** 反向扫描 */
	public static final String KEY_INVERT_SCAN = "preferences_invert_scan";
	
	/** 搜索国家 */
	public static final String KEY_SEARCH_COUNTRY = "preferences_search_country";
	
	/** 自动翻转 */
	public static final String KEY_DISABLE_AUTO_ORIENTATION = "preferences_orientation";

	/** disable持续对焦 */
	public static final String KEY_DISABLE_CONTINUOUS_FOCUS = "preferences_disable_continuous_focus";
	
	/** disable曝光 */
	public static final String KEY_DISABLE_EXPOSURE = "preferences_disable_exposure";
	
	/** disable计量 */
	public static final String KEY_DISABLE_METERING = "preferences_disable_metering";
	
	/**  */
	public static final String KEY_DISABLE_BARCODE_SCENE_MODE = "preferences_disable_barcode_scene_mode";
	
	/** 自动打开web搜索 */
	public static final String KEY_AUTO_OPEN_WEB = "preferences_auto_open_web";

	@Override
	protected void onCreate(Bundle icicle) {
		super.onCreate(icicle);
		getFragmentManager().beginTransaction()
				.replace(android.R.id.content, new PreferencesFragment())
				.commit();
	}

	// Apparently this will be necessary when targeting API 19+:
	/*
	 * @Override protected boolean isValidFragment(String fragmentName) { return
	 * true; }
	 */

}
