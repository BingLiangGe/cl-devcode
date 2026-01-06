package com.chenlai.cl_util_hub.map;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.LocationManagerProxy;
import com.amap.api.location.LocationProviderProxy;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener;
import com.amap.api.services.geocoder.RegeocodeQuery;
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
import com.chenlai.app.common.util.LogUtil;
import com.chenlai.app.common.util.ToastUtil;
import com.chenlai.cl_util_hub.Constant;
import com.chenlai.cl_util_hub.R;
import com.chenlai.cl_util_hub.WakeUpCpuService;
import com.chenlai.cl_util_hub.db.Dao;
import com.chenlai.cl_util_hub.entity.LocationEntity;

import android.app.Activity;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * 
 *  定位
 * 
 * @author Hunter Xie
 */
public class LocationActivty extends Activity implements AMapLocationListener, BDLocationListener, 
					OnClickListener {
	
	private LinearLayout mLlAMap;
	
	private EditText mEtLocationSpan;
	
	private Button mBtnStart;
	
	private TextView mTvLatLngAmap;
	
	private TextView mTvLocationAmap;
	
	private TextView mTvTimeAmap;
	
	private Button mBtnToday;
	
	private long mTimeAmap;
	
	private String mCityAmap;
    
    /** 高德定位 */
    private LocationManagerProxy mLocationManagerProxy;
	
	private LinearLayout mLlBaidu;
	
	private TextView mTvLatLngBaidu;
	
	private TextView mTvLocationBaidu;
	
	private TextView mTvTimeBaidu;
	
	private long mTimeBaidu;
    
    /** 百度定位 */
    private LocationClient mLocationClient;

    /** 百度定位工作方式  LocationMode.Hight_Accuracy -- 高精度模式 ; Device_Sensors -- 仅设备(Gps)模式 ; Battery_Saving -- 低功耗模式  */
    private LocationMode mLocationMode;
    
    /** 百度经纬度绘制标准  gcj02 -- 国家测绘局标准 ;  bd09ll -- 百度经纬度标准 ; bd09 -- 百度墨卡托标准 */
    private String mCoor;
	
	private String mCityBaidu;
    
    private String mLocationSpan;
    
    private MapUtil mMapUtil;
    
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_location);
		initView();
	}

	@Override
	protected void onPause() {
		super.onPause();

//		if (mLocationManagerProxy != null) {
//			//移除定位请求
//			mLocationManagerProxy.removeUpdates(this);
//			// 销毁定位
//			mLocationManagerProxy.destroy();
//		}
//		
//		if (mLocationClient != null) {
//			mLocationClient.stop();
//		}
	}
	
	private void initView() {
		mEtLocationSpan = (EditText) this.findViewById(R.id.et_location_span);
		mBtnStart = (Button) this.findViewById(R.id.btn_location_start);
		mBtnStart.setOnClickListener(this);

		mLlAMap = (LinearLayout) this.findViewById(R.id.linear_amap);
		mTvLatLngAmap = (TextView) this.findViewById(R.id.tv_latlng_amap);
		mTvLocationAmap = (TextView) this.findViewById(R.id.tv_location_amap);
		mTvTimeAmap = (TextView) this.findViewById(R.id.tv_time_amap);
		mLlAMap.setOnClickListener(this);

		mLlBaidu = (LinearLayout) this.findViewById(R.id.linear_baidu);
        mTvLatLngBaidu = (TextView) this.findViewById(R.id.tv_latlng_baidu);
        mTvLocationBaidu = (TextView) this.findViewById(R.id.tv_location_baidu);
        mTvTimeBaidu = (TextView) this.findViewById(R.id.tv_time_baidu);
        mLlBaidu.setOnClickListener(this);
        mBtnToday = (Button) this.findViewById(R.id.btn_location_today);
        mBtnToday.setOnClickListener(this);
        
        ToastUtil toast = ToastUtil.makeText(this, R.string.tips_location, 3000);
        toast.show();
	}

	@Override
	public void onClick(View v) {
		Intent intent = null;
		switch (v.getId()) {
		case R.id.btn_location_start:
			if (mBtnStart.getText().equals(getResources().getString(R.string.btn_start))) {
				mBtnStart.setText(R.string.btn_stop);
				mLocationSpan = mEtLocationSpan.getText().toString();
//				initAmapLocation();
				initAmapLocationFromUtil();;
//				initBaiduLocation();
				initBaiduLocationFromUtil();;
			} else {
				mBtnStart.setText(R.string.btn_start);
//				clearAmapLocation();
//				clearBaiduLocation();
				mMapUtil.stopBaiduLocation();
				mMapUtil.stopAMapLocation();;
			}
			break;
		case R.id.linear_amap:
			intent = new Intent(this, LocationListActivity.class);
			intent.putExtra(Constant.KEY_MAP_TYPE, LocationEntity.AMAP);
			startActivity(intent);
			break;
		case R.id.linear_baidu:
			intent = new Intent(this, LocationListActivity.class);
			intent.putExtra(Constant.KEY_MAP_TYPE, LocationEntity.BAIDUMAP);
			startActivity(intent);
			break;
		case R.id.btn_location_today:
			intent = new Intent(this, LocationTodayListActivity.class);
			intent.putExtra(Constant.KEY_MAP_TYPE, LocationEntity.BAIDUMAP);
			startActivity(intent);
			break;
		default:
			break;
		}
	}

	@Override
	public void onLocationChanged(Location location) {
		
	}

	@Override
	public void onStatusChanged(String provider, int status, Bundle extras) {
		
	}

	@Override
	public void onProviderEnabled(String provider) {
		
	}

	@Override
	public void onProviderDisabled(String provider) {
		
	}

	@Override
	public void onLocationChanged(AMapLocation aMapLocation) {
		LogUtil.e("amap onLocationChanged");
		if (TextUtils.isEmpty(mLocationSpan) || mLocationSpan.equals("0")) {
			mBtnStart.setText(R.string.btn_start);
			mLocationManagerProxy.removeUpdates(this);
		}
        if(aMapLocation != null && aMapLocation.getAMapException().getErrorCode() == 0){
        	long timeAmapTemp = System.currentTimeMillis();
        	long dst = timeAmapTemp - mTimeAmap;
        	float second = dst / 1000f;
        	String timeStr = second >= 60 ? second / 60 + "分" : second + "秒";
        	mTvTimeAmap.setText(timeStr + "");
            //获取位置信息
            double geoLat = aMapLocation.getLatitude();
            double geoLng = aMapLocation.getLongitude();
            mCityAmap = aMapLocation.getCity();
            // 精度
            String accuracyStr = "";
            if (aMapLocation.hasAccuracy()) {
            	accuracyStr = aMapLocation.getAccuracy() + "";
            }
            mTvLatLngAmap.setText("经纬度地址: " + geoLat + "," + geoLng + " 精度半径为: " + accuracyStr + "米");
            Bundle locationData = aMapLocation.getExtras();
            String locationDesc = "";
            if (locationData != null) {
            	locationDesc = locationData.getString("desc");
            	mTvLocationAmap.setText(locationDesc);
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        	LocationEntity entity = new LocationEntity();
        	entity.setAddress(locationDesc);
        	entity.setLatitude(geoLat);
        	entity.setLongitude(geoLng);
        	entity.setTime(sdf.format(new Date()));
        	entity.setType(LocationEntity.AMAP);
        	Dao.addLocationInfomation(this, entity);
        } else {
        	String content = "aMapLocation : " + aMapLocation + "\nErrorCode : " + aMapLocation.getAMapException().getErrorCode();
        	ToastUtil toast = ToastUtil.makeText(getApplicationContext(), content, 3000);
        	toast.show();
        }
        mTimeAmap = System.currentTimeMillis();
		
	}

	@Override
	public void onReceiveLocation(BDLocation bDLocation) {
		LogUtil.e("baidu onReceiveLocation");
		if (TextUtils.isEmpty(mLocationSpan) || mLocationSpan.equals("0")) {
			mBtnStart.setText(R.string.btn_start);
			mLocationClient.stop();
		}
    	long timeBaiduTemp = System.currentTimeMillis();
    	long dst = timeBaiduTemp - mTimeBaidu;
    	float second = dst / 1000f;
    	String timeStr = second >= 60 ? second / 60 + "分" : second + "秒";
		if (bDLocation != null) {
            // 精度
			String radiusStr = "";
			if (bDLocation.hasRadius()) {
				radiusStr = bDLocation.getRadius() + "";
			}
			double lat = bDLocation.getLatitude();
			double lng = bDLocation.getLongitude();
			int locType = bDLocation.getLocType();
			mCityBaidu = bDLocation.getCity();
			String locTypeStr;
			switch (locType) {
			case 61:
				locTypeStr = Constant.BaidDuLocType.TYPE61.getValue();
				break;
			case 161:
				locTypeStr = Constant.BaidDuLocType.TYPE161.getValue();
				break;
			default:
				locTypeStr = "";
				break;
			}
			String address = bDLocation.hasAddr() ? bDLocation.getAddrStr() : "";
			String time = bDLocation.getTime();
            mTvLatLngBaidu.setText("经纬度地址: " + lat + "," + lng + " 精度半径为: " + radiusStr + "米" + " ,定位结果为: " + locTypeStr);
        	mTvLocationBaidu.setText(address);
        	mTvTimeBaidu.setText(timeStr + "--" +time);
        	
        	LocationEntity entity = new LocationEntity();
        	entity.setAddress(address);
        	entity.setLatitude(lat);
        	entity.setLongitude(lng);
        	entity.setTime(time);
        	entity.setType(LocationEntity.BAIDUMAP);
        	Dao.addLocationInfomation(this, entity);
        	
		}
		mTimeBaidu = System.currentTimeMillis();
	}
	
	private void initAmapLocation() {
		long span;
		if (TextUtils.isEmpty(mLocationSpan) || mLocationSpan.equals("0")) {
			span = -1;
		} else {
			if (!TextUtils.isDigitsOnly(mLocationSpan)) {
				ToastUtil.showToast(LocationActivty.this, R.string.invalid_num);
				mBtnStart.setText(R.string.btn_start);
				return;
			}
			span = Integer.parseInt(mLocationSpan) * 1000;
			if (span <= 1000) {
				ToastUtil.showToast(LocationActivty.this, R.string.greater_than_1000);
				mBtnStart.setText(R.string.btn_start);
				return;
			}
		}
		if (WakeUpCpuService.mLocationManagerProxy == null) {
			mLocationManagerProxy = LocationManagerProxy.getInstance(this);
			WakeUpCpuService.mLocationManagerProxy = mLocationManagerProxy;
		} else {
			mLocationManagerProxy = WakeUpCpuService.mLocationManagerProxy;
			clearAmapLocation();
			mLocationManagerProxy = LocationManagerProxy.getInstance(this);
			WakeUpCpuService.mLocationManagerProxy = mLocationManagerProxy;
		}
		mTimeAmap = System.currentTimeMillis();
        //此方法为每隔固定时间会发起一次定位请求，为了减少电量消耗或网络流量消耗，
        //注意设置合适的定位时间的间隔，并且在合适时间调用removeUpdates()方法来取消定位请求
        //在定位结束后，在合适的生命周期调用destroy()方法     
        //其中如果间隔时间为-1，则定位只定一次
		//LocationManagerProxy.GPS_PROVIDER，代表使用手机GPS定位；
		//LocationManagerProxy.NETWORK_PROVIDER，代表使用手机网络定位；
		//LocationProviderProxy.AMapNetwork，代表高德网络定位服务，混合定位。
		// 60*1000 若provider 为网络定位, 则按照所设置的时间进行触发;  -1，定位只定位一次
		// 15f 若 provider 为 GPS 定位, 按照设定的距离和时间触发
        mLocationManagerProxy.requestLocationData(
                LocationProviderProxy.AMapNetwork, span, 500f, LocationActivty.this);
	}
	
	private void initAmapLocationFromUtil() {
		long span;
		if (TextUtils.isEmpty(mLocationSpan) || mLocationSpan.equals("0")) {
			span = -1;
		} else {
			if (!TextUtils.isDigitsOnly(mLocationSpan)) {
				ToastUtil.showToast(LocationActivty.this, R.string.invalid_num);
				mBtnStart.setText(R.string.btn_start);
				return;
			}
			span = Integer.parseInt(mLocationSpan) * 1000;
			if (span <= 1000) {
				ToastUtil.showToast(LocationActivty.this, R.string.greater_than_1000);
				mBtnStart.setText(R.string.btn_start);
				return;
			}
		}
		mTimeAmap = System.currentTimeMillis();
		mMapUtil = MapUtil.getAMapLocationInstance(getApplicationContext(), this);
		mMapUtil.startAMapLocation(span, 500f);
	}
	
	private void initBaiduLocationFromUtil() {
		int span;
		if (TextUtils.isEmpty(mLocationSpan) || mLocationSpan.equals("0")) {
			span = -1;
		} else {
			if (!TextUtils.isDigitsOnly(mLocationSpan)) {
				ToastUtil.showToast(LocationActivty.this, R.string.invalid_num);
				mBtnStart.setText(R.string.btn_start);
				return;
			}
			span = Integer.parseInt(mLocationSpan) * 1000;
			if (span <= 1000) {
				ToastUtil.showToast(LocationActivty.this, R.string.greater_than_1000);
				mBtnStart.setText(R.string.btn_start);
				return;
			}
		}
		mMapUtil = MapUtil.getBaiduLocationInstance(getApplicationContext(), LocationMode.Hight_Accuracy,
				"bd09ll", span, this);
		mMapUtil.startBaiduLocation();
	}
	
	private void initBaiduLocation() {
		int span;
		if (TextUtils.isEmpty(mLocationSpan) || mLocationSpan.equals("0")) {
			span = -1;
		} else {
			if (!TextUtils.isDigitsOnly(mLocationSpan)) {
				ToastUtil.showToast(LocationActivty.this, R.string.invalid_num);
				mBtnStart.setText(R.string.btn_start);
				return;
			}
			span = Integer.parseInt(mLocationSpan) * 1000;
			if (span <= 1000) {
				ToastUtil.showToast(LocationActivty.this, R.string.greater_than_1000);
				mBtnStart.setText(R.string.btn_start);
				return;
			}
		}
        //baidu
//        mLocationClient = new LocationClient(getApplicationContext());
		if (WakeUpCpuService.mLocationClient == null) {
			mLocationClient = new LocationClient(getApplicationContext());
			WakeUpCpuService.mLocationClient = mLocationClient;
		} else {
			mLocationClient = WakeUpCpuService.mLocationClient;
			clearBaiduLocation();
			mLocationClient = new LocationClient(getApplicationContext());
			WakeUpCpuService.mLocationClient = mLocationClient;
		}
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
        mLocationClient.registerLocationListener(this);
        mTimeBaidu = System.currentTimeMillis();
        if (mLocationClient.isStarted()) {
        	mLocationClient.stop();
        }
        mLocationClient.start();                 //定位SDK start之后会默认发起一次定位请求，开发者无须判断isstart并主动调用request
	}
	
	private void clearAmapLocation() {
		if (mLocationManagerProxy != null) {
			//移除定位请求
			mLocationManagerProxy.removeUpdates(this);
			// 销毁定位
			mLocationManagerProxy.destroy();
		}
	}
	
	private void clearBaiduLocation() {
		mLocationClient.unRegisterLocationListener(this);
		mLocationClient.stop();
	}

}
