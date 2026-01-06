package com.chenlai.cl_util_hub.map;

import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.baidu.location.BDLocation;
import com.baidu.location.BDLocationListener;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.baidu.location.LocationClientOption.LocationMode;
import com.baidu.mapapi.search.core.SearchResult;
import com.baidu.mapapi.search.geocode.GeoCodeOption;
import com.baidu.mapapi.search.geocode.GeoCodeResult;
import com.baidu.mapapi.search.geocode.GeoCoder;
import com.baidu.mapapi.search.geocode.OnGetGeoCoderResultListener;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeResult;
import com.chenlai.app.common.util.ToastUtil;
import com.chenlai.cl_util_hub.R;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class GeoCodeActity extends Activity implements OnClickListener, OnGetGeoCoderResultListener, OnGeocodeSearchListener
							, BDLocationListener {
	
	private EditText mEtGeocode;
	
	private EditText mEtGeocodeCity;
	
	private EditText mEtRegeocodeLat;
	
	private EditText mEtRegeocodeLng;
	
	private Button mBtnGeocode;
	
	private Button mBtnRegeocode;
	
	private TextView mTvLocationGeocodeAmap;
	
	private TextView mTvLocationRegeocodeAmap;
	
	private TextView mTvLocationGeocodeBaidu;
	
	private TextView mTvLocationRegeocodeBaidu;
    
    private String mSearch;
    
    private String mCity;
    
    /** 高德解析地理编码 */
    private GeocodeSearch mGeocodeSearchAmap;
    
	GeoCoder mGeoCoderBaidu = null;
    
    /** 百度定位 */
    private LocationClient mLocationClient;

    /** 百度定位工作方式  LocationMode.Hight_Accuracy -- 高精度模式 ; Device_Sensors -- 仅设备(Gps)模式 ; Battery_Saving -- 低功耗模式  */
    private LocationMode mLocationMode;
    
    /** 百度经纬度绘制标准  gcj02 -- 国家测绘局标准 ;  bd09ll -- 百度经纬度标准 ; bd09 -- 百度墨卡托标准 */
    private String mCoor;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_geo_code);
		initView();
		initBaiduLocation();
		initBaiduGeocode();
		initAmapGeocode();
	}
	
	private void initView() {
		mEtGeocode = (EditText) this.findViewById(R.id.et_geocode);
		mEtGeocodeCity = (EditText) this.findViewById(R.id.et_geocode_city);
		mEtRegeocodeLat = (EditText) this.findViewById(R.id.et_regeocode_lat);
		mEtRegeocodeLng = (EditText) this.findViewById(R.id.et_regeocode_lng);
		mBtnGeocode = (Button) this.findViewById(R.id.btn_geocode);
		mBtnRegeocode = (Button) this.findViewById(R.id.btn_regeocode);
		mBtnGeocode.setOnClickListener(this);
		mBtnRegeocode.setOnClickListener(this);
		mTvLocationGeocodeAmap = (TextView) this.findViewById(R.id.tv_location_geocode_amap);
		mTvLocationRegeocodeAmap = (TextView) this.findViewById(R.id.tv_location_regeocode_amap);
		mTvLocationGeocodeBaidu = (TextView) this.findViewById(R.id.tv_location_geocode_baidu);
		mTvLocationRegeocodeBaidu = (TextView) this.findViewById(R.id.tv_location_regeocode_baidu);
	}

	@Override
	public void onClick(View v) {
		switch (v.getId()) {
		case R.id.btn_geocode:
			mSearch = mEtGeocode.getText().toString();
			mCity = mEtGeocodeCity.getText().toString();
			if (TextUtils.isEmpty(mSearch) || TextUtils.isEmpty(mCity)) {
				ToastUtil.showToast(getApplicationContext(), "请输入编码信息");
				return;
			}
            // 地理解析
			mGeoCoderBaidu.geocode(new GeoCodeOption().city(mCity).address(mSearch));
            // 地理解析
            GeocodeQuery geocodeQuery = new GeocodeQuery(mSearch, mCity);
            mGeocodeSearchAmap.getFromLocationNameAsyn(geocodeQuery);
            mBtnRegeocode.setClickable(false);
			break;
		case R.id.btn_regeocode:
			String latStr = mEtRegeocodeLat.getText().toString();
			String lngStr = mEtRegeocodeLng.getText().toString();
			if (TextUtils.isEmpty(lngStr) || TextUtils.isEmpty(lngStr)) {
				ToastUtil.showToast(getApplicationContext(), "请输入经纬度");
				return;
			}
			if (TextUtils.isDigitsOnly(lngStr) || TextUtils.isDigitsOnly(lngStr)) {
				ToastUtil.showToast(getApplicationContext(), "格式不正确");
				return;
			}
			double geoLat = Double.parseDouble(latStr);
			double geoLng = Double.parseDouble(lngStr);
            // 逆地理解析
//            LatLonPoint latLonPoint = new LatLonPoint(geoLat, geoLng);
            LatLonPoint latLonPoint = new LatLonPoint(22.541008, 113.933687);
            // 第一个参数表示一个Latlng，第二参数表示范围多少米，第三个参数表示是火系坐标系还是GPS原生坐标系
            RegeocodeQuery query = new RegeocodeQuery(latLonPoint, 200,
    				GeocodeSearch.AMAP);
            mGeocodeSearchAmap.getFromLocationAsyn(query);
//  		// 逆地理解析
	  		com.baidu.mapapi.model.LatLng latLng = new com.baidu.mapapi.model.LatLng(geoLat, geoLng);
	  		mGeoCoderBaidu.reverseGeoCode(new ReverseGeoCodeOption().location(latLng));
			mBtnGeocode.setClickable(false);
			break;
		default:
			break;
		}
	}
	
	private void initBaiduGeocode() {
		// 初始化baidu地理解析模块，注册事件监听
		mGeoCoderBaidu = GeoCoder.newInstance();
		mGeoCoderBaidu.setOnGetGeoCodeResultListener(this);
	}
	
	private void initAmapGeocode() {
        // 解析地理编码
        mGeocodeSearchAmap = new GeocodeSearch(this);
        mGeocodeSearchAmap.setOnGeocodeSearchListener(this);
	}
	
	private void initBaiduLocation() {
		int span = 0;
        //baidu
        mLocationClient = new LocationClient(getApplicationContext());
        mLocationClient.registerLocationListener(this);
        // 设定高精度模式
        mLocationMode = LocationMode.Hight_Accuracy;
        // 设定百度经纬度绘制标准
        mCoor = "bd09ll";
        // 百度地图定位的配置
        LocationClientOption option = new LocationClientOption();
        option.setLocationMode(mLocationMode);   //可选，默认高精度，设置定位模式，高精度，低功耗，仅设备
        option.setCoorType(mCoor);				 //可选，默认gcj02，设置返回的定位结果坐标系，
        option.setScanSpan(span);                //可选，默认0，即仅定位一次，设置发起定位请求的间隔需要大于等于1000ms才是有效的
        option.setIsNeedAddress(true);           //可选，设置是否需要地址信息，默认不需要
        option.setOpenGps(true);                 //可选，默认false,设置是否使用gps
        option.setLocationNotify(true);          //可选，默认false，设置是否当gps有效时按照1S1次频率输出GPS结果
        option.setIgnoreKillProcess(true);       //可选，默认true，定位SDK内部是一个SERVICE，并放到了独立进程，设置是否在stop的时候杀死这个进程，默认不杀死
        option.setEnableSimulateGps(false);      //可选，默认false，设置是否需要过滤gps仿真结果，默认需要
        option.setIsNeedLocationDescribe(true);  //可选，默认false，设置是否需要位置语义化结果，可以在BDLocation.getLocationDescribe里得到，结果类似于“在北京天安门附近”
        option.setIsNeedLocationPoiList(true);	 //可选，默认false，设置是否需要POI结果，可以在BDLocation.getPoiList里得到
        mLocationClient.setLocOption(option);
        mLocationClient.start();                 //定位SDK start之后会默认发起一次定位请求，开发者无须判断isstart并主动调用request
	}

	@Override
	public void onReceiveLocation(BDLocation bDLocation) {
		if (bDLocation != null) {		
			mCity = bDLocation.getCity();
			mEtGeocodeCity.setText(mCity);
			mEtRegeocodeLat.setText(bDLocation.getLatitude() + "");
			mEtRegeocodeLng.setText(bDLocation.getLongitude() + "");
		}
	}

	/**
	 * baidu地理编码查询结果回调函数
	 * @param result - 地理编码查询结果
	 */
	@Override
	public void onGetGeoCodeResult(GeoCodeResult result) {
		mBtnRegeocode.setClickable(true);
		if (result == null || result.error != SearchResult.ERRORNO.NO_ERROR) {
			ToastUtil.showToast(GeoCodeActity.this, R.string.no_result_baidu);
			return;
		}
		String strInfo = String.format("地理编码: 纬度：%f 经度：%f",
				result.getLocation().latitude, result.getLocation().longitude);
		strInfo += "\n" + result.getAddress();
		mTvLocationGeocodeBaidu.setText(strInfo);
	}

	/**
	 * baidu反地理编码查询结果回调函数
	 * @param result - 反地理编码查询结果
	 */
	@Override
	public void onGetReverseGeoCodeResult(ReverseGeoCodeResult result) {
		mBtnGeocode.setClickable(true);
		if (result == null || result.error != SearchResult.ERRORNO.NO_ERROR) {
			ToastUtil.showToast(GeoCodeActity.this, R.string.no_result_baidu);
			return;
		}
		String strInfo = String.format("反地理编码: %s",  result.getAddress());
		mTvLocationRegeocodeBaidu.setText(strInfo);
	}
		

	/**
	 * 根据给定的地理名称和查询城市，返回地理编码的结果列表。地理编码返回结果集默认最大返回数目为10。
	 * @param geocodeResult - 地理编码返回的结果。
	 * @param rCode - 返回结果成功或者失败的响应码。0为成功，其他为失败（详细信息参见网站开发指南-错误码对照表）。
	 */
	@Override
	public void onGeocodeSearched(GeocodeResult geocodeResult, int rCode) {
		mBtnRegeocode.setClickable(true);
		if (rCode == 0) {
			if (geocodeResult != null && geocodeResult.getGeocodeAddressList() != null
					&& geocodeResult.getGeocodeAddressList().size() > 0) {
				GeocodeAddress address = geocodeResult.getGeocodeAddressList().get(0);
				String addressName = "\n地理解析结果: 经纬度值:" + address.getLatLonPoint() + "\n位置描述:"
						+ address.getFormatAddress();
				mTvLocationGeocodeAmap.setText(addressName);
			} else {
				String addressName = "\n地理解析结果: 无具体结果";
				mTvLocationGeocodeAmap.setText(addressName);
				ToastUtil.showToast(GeoCodeActity.this, R.string.no_result_amap);
			}
		} else if (rCode == 27) {
			ToastUtil.showToast(GeoCodeActity.this, R.string.error_network_amap);
		} else if (rCode == 32) {
			ToastUtil.showToast(GeoCodeActity.this, R.string.error_key_amap);
		} else {
			ToastUtil.showToast(GeoCodeActity.this,
					getString(R.string.error_other_amap) + rCode);
		}
	}

	/**
	 * 根据给定的经纬度和最大结果数返回逆地理编码的结果列表。
	 * @param regeocodeResult 逆地理编码返回的结果。
	 * @param rCode 返回结果成功或者失败的响应码。0为成功，其他为失败（详细信息参见网站开发指南-错误码对照表）。
	 */
	@Override
	public void onRegeocodeSearched(RegeocodeResult regeocodeResult, int rCode) {
		mBtnGeocode.setClickable(true);
		if (rCode == 0) {
			// 响应成功
			if (regeocodeResult != null && regeocodeResult.getRegeocodeAddress() != null
					&& regeocodeResult.getRegeocodeAddress().getFormatAddress() != null) {
				String addressName = "\n逆地理解析结果: " + regeocodeResult.getRegeocodeAddress().getFormatAddress()
						+ "附近";
				mTvLocationRegeocodeAmap.setText(addressName);
			} else {
				// 无具体结果
				String addressName = "\n逆地理解析结果: 无具体结果";
				mTvLocationRegeocodeAmap.setText(addressName);
				ToastUtil.showToast(GeoCodeActity.this, R.string.no_result_amap);
			}
		} else if (rCode == 27) {
			// 错误类型: 未知主机
			ToastUtil.showToast(GeoCodeActity.this, R.string.error_network_amap);
		} else if (rCode == 32) {
			//错误类型: key 鉴权失败
			ToastUtil.showToast(GeoCodeActity.this, R.string.error_key_amap);
		} else {
			// 其他错误
			ToastUtil.showToast(GeoCodeActity.this,
					getString(R.string.error_other_amap) + rCode);
		}
	}
}
