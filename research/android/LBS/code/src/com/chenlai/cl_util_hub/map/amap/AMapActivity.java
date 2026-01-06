package com.chenlai.cl_util_hub.map.amap;

import java.util.ArrayList;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.LocationManagerProxy;
import com.amap.api.location.LocationProviderProxy;
import com.amap.api.maps.AMap;
import com.amap.api.maps.AMap.OnInfoWindowClickListener;
import com.amap.api.maps.AMap.OnMarkerClickListener;
import com.amap.api.maps.CameraUpdate;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.MapView;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.PolylineOptions;
import com.chenlai.app.common.util.ToastUtil;
import com.chenlai.cl_util_hub.R;

import android.app.Activity;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuItem;

public class AMapActivity extends Activity implements AMapLocationListener, OnMarkerClickListener, OnInfoWindowClickListener {
	
	/** 地图控件  */
    private MapView mMapView;
    
    /** 地图控制 */
    private AMap mAMap;
    
    /** 经纬度点 */
    private LatLng mLatLng;
    
    /** 定位 */
    private LocationManagerProxy mLocationManagerProxy;
    
    private Marker mCenterMaker;
    
    private BitmapDescriptor mBDrCenter;
    
    private BitmapDescriptor mBDrCenterChange;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_amap);
	    mMapView = (MapView) findViewById(R.id.map_amap);
	    // 必须要写
	    mMapView.onCreate(savedInstanceState);
	    mAMap = mMapView.getMap();
	    initView();
	    setAMapMarker();
	    setAMapPolyLine();
	}


	/**
	 * onResume, onPause, onSaveInstanceState, onDestroy方法必须重写
	 */
	@Override
	protected void onResume() {
		super.onResume();
		mMapView.onResume();
	}

	@Override
	protected void onPause() {
		super.onPause();
		mMapView.onPause();

		if (mLocationManagerProxy != null) {
			//移除定位请求
			mLocationManagerProxy.removeUpdates(this);
			// 销毁定位
			mLocationManagerProxy.destroy();
		}
	}

	@Override
	protected void onSaveInstanceState(Bundle outState) {
		super.onSaveInstanceState(outState);
		mMapView.onSaveInstanceState(outState);
	}

	@Override
	protected void onDestroy() {
		super.onDestroy();
		mMapView.onDestroy();
		mBDrCenter.recycle();
		mBDrCenterChange.recycle();
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		getMenuInflater().inflate(R.menu.amap, menu);
		return true;
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		int id = item.getItemId();
		if (id == R.id.action_settings) {
			return true;
		}
		return super.onOptionsItemSelected(item);
	}
	
	private void initView() {
		// 22.546409, 113.940367 (万利达坐标值)
		// 实例化坐标点
		mLatLng = new LatLng(22.546409, 113.940367);
		// 生成CameraUpdate, 一般刷新地图(移动, 缩放)都用这个对象
		CameraUpdate camerUpdate = CameraUpdateFactory.newLatLngZoom(mLatLng, 16f);
		// 移动地图
		mAMap.moveCamera(camerUpdate);
		
		mLocationManagerProxy = LocationManagerProxy.getInstance(this);
		
		new Handler().postAtTime(new Runnable() {
			
			@Override
			public void run() {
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
		                LocationProviderProxy.AMapNetwork, 60 * 1000, 15f, AMapActivity.this);
//		        mLocationManagerProxy.setGpsEnable(false);
			}
		}, 3000);
		
		mAMap.setOnMarkerClickListener(this);
		mAMap.setOnInfoWindowClickListener(this);
	}

	private void setAMapMarker() {
		String latLngStr = "经度: %f, 纬度: %f";
		latLngStr = String.format(latLngStr, mLatLng.latitude, mLatLng.longitude);
		mBDrCenter = BitmapDescriptorFactory.fromResource(R.drawable.icon_gcoding);
		mBDrCenterChange = BitmapDescriptorFactory.fromResource(R.drawable.ic_launcher);
		MarkerOptions moCenter = new MarkerOptions().position(mLatLng).icon(mBDrCenter).title(latLngStr).snippet("sinpet" + latLngStr);
		mCenterMaker = mAMap.addMarker(moCenter);
		mCenterMaker.showInfoWindow();
	}
	
	private void setAMapPolyLine() {
		double mLat = mLatLng.latitude;
		double mLng = mLatLng.longitude;
		LatLng p1 = new LatLng(mLat + 0.010, mLng);
		LatLng p2 = new LatLng(mLat + 0.020, mLng + 0.009);
		LatLng p3 = new LatLng(mLat + 0.030, mLng);
		ArrayList<LatLng> lines = new ArrayList<LatLng>();
		lines.add(p1);
		lines.add(p2);
		lines.add(p3);
		PolylineOptions polyLine = new PolylineOptions().addAll(lines).color(Color.RED);
		mAMap.addPolyline(polyLine);		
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
        if(aMapLocation != null && aMapLocation.getAMapException().getErrorCode() == 0){
            //获取位置信息
            Double geoLat = aMapLocation.getLatitude();
            Double geoLng = aMapLocation.getLongitude();   
    		mLatLng = new LatLng(geoLat, geoLng);
    		CameraUpdate camerUpdate = CameraUpdateFactory.newLatLngZoom(mLatLng, 16f);
//    		mAMap.moveCamera(camerUpdate);
    		mAMap.animateCamera(camerUpdate);
    		mCenterMaker.setPosition(mLatLng);
        }
	}


	@Override
	public boolean onMarkerClick(Marker marker) {
		if (marker.isInfoWindowShown()) {
			marker.hideInfoWindow();
		} else {
			String toastStr = marker.getTitle() + "\nlanLng:" + marker.getPosition();
			ToastUtil.showToast(AMapActivity.this, toastStr);
			marker.showInfoWindow();
		}
		return true;
	}


	@Override
	public void onInfoWindowClick(Marker marker) {
		LatLng oldLatLng = marker.getPosition();
		String toastStr = "点击了infowindow: " + marker.getTitle() + "\nlanLng:" + oldLatLng;
		ToastUtil.showToast(AMapActivity.this, toastStr);
		marker.setIcon(mBDrCenterChange);
		LatLng newLatLng = new LatLng(oldLatLng.latitude + 0.005f, oldLatLng.longitude+ 0.005f);
		marker.setPosition(newLatLng);
	}
	
}
