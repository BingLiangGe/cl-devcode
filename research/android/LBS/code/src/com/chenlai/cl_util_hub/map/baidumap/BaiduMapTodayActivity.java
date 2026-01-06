package com.chenlai.cl_util_hub.map.baidumap;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BaiduMap.OnMapClickListener;
import com.baidu.mapapi.map.BaiduMap.OnMarkerClickListener;
import com.baidu.mapapi.map.InfoWindow.OnInfoWindowClickListener;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.InfoWindow;
import com.baidu.mapapi.map.MapPoi;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.OverlayOptions;
import com.baidu.mapapi.map.Polyline;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.model.LatLng;
import com.chenlai.cl_util_hub.R;
import com.chenlai.cl_util_hub.db.Dao;
import com.chenlai.cl_util_hub.db.UtilHubTables;
import com.chenlai.cl_util_hub.entity.LocationEntity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class BaiduMapTodayActivity extends Activity {
	
	/** 地图视图	 */
	private MapView mMapView;
	
	/** 地图控制器	 */
	private BaiduMap mBaiduMap;
	
	private Marker mCenterMark;
	
	private Polyline mPolyLine;
	
	private BitmapDescriptor mCenterDBr;
	
	private BitmapDescriptor mCenterDBrChange;
	
	private PolylineOptions mOosPoly;
	
	private double mLat = 22.546499;
	
	private double mLng = 113.940161;
	
	private int mPolyLineColor = 0xAAFF0000;
	
	private int mPolyLineWidth = 5;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_baidu_map);
		initView();
	}
	
	private void initView() {
		mMapView = (MapView) this.findViewById(R.id.map_baidu);
		mBaiduMap = mMapView.getMap();
		LatLng point = new LatLng(mLat, mLng) ;
		MapStatusUpdate msuCenter = MapStatusUpdateFactory.newLatLngZoom(point, 14.0f);
		mBaiduMap.setMapStatus(msuCenter);
		mCenterDBr = BitmapDescriptorFactory.fromResource(R.drawable.icon_gcoding);
		mCenterDBrChange = BitmapDescriptorFactory.fromResource(R.drawable.ic_launcher);
		OverlayOptions oopCenter = new MarkerOptions().position(point).icon(mCenterDBr);
		// 返回一个marker, 可以往marker设置bundle, 用于点击marker时获取对应数据
//		mCenterMark = (Marker) mBaiduMap.addOverlay(oopCenter);
		Bundle data = new Bundle();
		HashMap<String, Double> latLngMap = new HashMap<String, Double>();
		latLngMap.put("lat", mLat);
		latLngMap.put("lng", mLng);
		data.putSerializable("latlng", latLngMap);
		data.putInt("infowindowtype", 0);
//		mCenterMark.setExtraInfo(data);
		this.setMapMarkClick();
		this.setPolyLine();
	}
	
	private void setMapMarkClick() {
		// 地图点击marker
		mBaiduMap.setOnMarkerClickListener(new OnMarkerClickListener() {
			
			@Override
			public boolean onMarkerClick(final Marker marker) {
				LatLng latLng = marker.getPosition();
				Bundle data = marker.getExtraInfo();
				int type = data.getInt("infowindowtype");
				if (type == 0) {
					LinearLayout linear = new LinearLayout(BaiduMapTodayActivity.this);
					LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
									LinearLayout.LayoutParams.WRAP_CONTENT,
									LinearLayout.LayoutParams.WRAP_CONTENT);
					linear.setLayoutParams(params);
					linear.setOrientation(LinearLayout.VERTICAL);
					Button btnMove = new Button(BaiduMapTodayActivity.this);
					btnMove.setText("移动");
					btnMove.setOnClickListener(new OnClickListener() {
						
						@Override
						public void onClick(View v) {
							Log.e("test", "onclick");
							LatLng latLng = marker.getPosition();
							double lat = latLng.latitude;
							double lng = latLng.longitude;
							//或者 
	//						Bundle data = marker.getExtraInfo();
	//						HashMap<String, Double> map = (HashMap<String, Double>) data.getSerializable("latlng");
	//						double lat = map.get("lat");
	//						double lng = map.get("lng");
							LatLng newLatLng = new LatLng(lat + 0.005, lng + 0.005);
							marker.setPosition(newLatLng);
							mBaiduMap.hideInfoWindow();
						}
					});
					linear.addView(btnMove);
					Button btnChange = new Button(BaiduMapTodayActivity.this);
					btnChange.setText("更换");
					btnChange.setOnClickListener(new OnClickListener() {
						
						@Override
						public void onClick(View v) {
							marker.setIcon(mCenterDBrChange);
							mBaiduMap.hideInfoWindow();
						}
					});
					linear.addView(btnChange);
					Button btnRemove = new Button(BaiduMapTodayActivity.this);
					btnRemove.setText("删除");
					btnRemove.setOnClickListener(new OnClickListener() {
						
						@Override
						public void onClick(View v) {
							marker.remove();
							mBaiduMap.hideInfoWindow();
						}
					});
					linear.addView(btnRemove);
	//				InfoWindow mInfoWindow = new InfoWindow(BitmapDescriptorFactory.fromView(linear), latLng, -47, listener);
					InfoWindow mInfoWindow = new InfoWindow(linear, latLng, -47);
					mBaiduMap.showInfoWindow(mInfoWindow);
				} else if (type ==1) {
					String latlngStr = "经度: %f, 纬度: %f";
					latlngStr = String.format(latlngStr, latLng.latitude, latLng.longitude);
					TextView tv = new TextView(BaiduMapTodayActivity.this);
					tv.setText(latlngStr);
					OnInfoWindowClickListener listener = new OnInfoWindowClickListener() {
						
						@Override
						public void onInfoWindowClick() {
							mBaiduMap.hideInfoWindow();
						}
					};
					InfoWindow mInfoWindow = new InfoWindow(BitmapDescriptorFactory.fromView(tv), latLng, -47, listener);
					mBaiduMap.showInfoWindow(mInfoWindow);
				}
				return true;
			}
		});
		// 点击地图
		mBaiduMap.setOnMapClickListener(new OnMapClickListener() {
			
			@Override
			public boolean onMapPoiClick(MapPoi arg0) {
				// TODO Auto-generated method stub
				return false;
			}
			
			@Override
			public void onMapClick(LatLng arg0) {
				mBaiduMap.hideInfoWindow();
			}
		});
	}
	
	private void setPolyLine() {
		Bundle data = new Bundle();
		data.putInt("infowindowtype", 1);
		ArrayList<LatLng> lines = new ArrayList<LatLng>();
		ArrayList<LocationEntity> locations = getLocations(0, 20, LocationEntity.BAIDUMAP);
		if (locations == null) {
			return;
		}
		if (locations.size() < 2) {
			return;
		}
		for (LocationEntity locationEntity : locations) {
			LatLng p = new LatLng(locationEntity.getLatitude(), locationEntity.getLongitude());
			lines.add(p);
			OverlayOptions oopLine = new MarkerOptions().position(p).icon(mCenterDBr);
			Marker oopLineMarker = (Marker) mBaiduMap.addOverlay(oopLine);
			oopLineMarker.setExtraInfo(data);
		}
//		LatLng p1 = new LatLng(mLat + 0.010, mLng);
//		LatLng p2 = new LatLng(mLat + 0.020, mLng + 0.009);
//		LatLng p3 = new LatLng(mLat + 0.030, mLng);
//		lines.add(p1);
//		lines.add(p2);
//		lines.add(p3);
		mOosPoly = new PolylineOptions().points(lines).width(mPolyLineColor).width(mPolyLineWidth);
		mPolyLine = (Polyline) mBaiduMap.addOverlay(mOosPoly);
//		OverlayOptions oopLine = new MarkerOptions().position(p1).icon(mCenterDBr);
//		Marker oopLineMarker = (Marker) mBaiduMap.addOverlay(oopLine);
//		oopLineMarker.setExtraInfo(data);
//		
//		oopLine = new MarkerOptions().position(p2).icon(mCenterDBr);
//		oopLineMarker = (Marker) mBaiduMap.addOverlay(oopLine);
//		oopLineMarker.setExtraInfo(data);
//		
//		oopLine = new MarkerOptions().position(p3).icon(mCenterDBr);
//		oopLineMarker = (Marker) mBaiduMap.addOverlay(oopLine);
//		oopLineMarker.setExtraInfo(data);
	}

	@Override
	protected void onPause() {
		// MapView的生命周期与Activity同步，当activity挂起时需调用MapView.onPause()
		mMapView.onPause();
		super.onPause();
	}

	@Override
	protected void onResume() {
		// MapView的生命周期与Activity同步，当activity恢复时需调用MapView.onResume()
		mMapView.onResume();
		super.onResume();
	}

	@Override
	protected void onDestroy() {
		// MapView的生命周期与Activity同步，当activity销毁时需调用MapView.destroy()
		mMapView.onDestroy();
		super.onDestroy();
		// 回收 bitmap 资源
		mCenterDBr.recycle();
//		bdA.recycle();
//		bdB.recycle();
//		bdC.recycle();
//		bdD.recycle();
//		bd.recycle();
//		bdGround.recycle();
	}
	
	private ArrayList<LocationEntity> getLocations(int currentPage, int pageSize, int maptype) {
		int beginIndex = (currentPage - 1) * pageSize;
		int endIndex = currentPage * pageSize;
		ArrayList<LocationEntity> data = new ArrayList<LocationEntity>();
		
		Calendar cal = Calendar.getInstance();
		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH) + 1;
		int day = cal.get(Calendar.DATE);
		String template = "%d-%02d-%02d %02d:00:00";
		for (int i  = 0; i  < 22; i = i + 2) {
			String dateBeginStr = String.format(template, year, month, day, i); 
			String dateEndStr = String.format(template, year, month, day, i + 2); 
//			ArrayList<LocationEntity> dataTemp = new ArrayList<LocationEntity>();
//			ArrayList<LocationEntity> dataTemp1 = Dao.getLocationList(this, 
//					 UtilHubTables.Location.LATITUDE + "!=" + "4.9E-324"
//					+ " and " + UtilHubTables.Location.LOCATTYPE + "=" + LocationEntity.AMAP
//					+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") >= " + "datetime('" + dateBeginStr +"')"   
//					+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") <=" + "datetime('" + dateEndStr +"')"
//					+ " limit 1" );
//			if (dataTemp1 != null) {
//				data.addAll(dataTemp1);
//			}
			ArrayList<LocationEntity> dataTemp2 = Dao.getLocationList(this, 
					 UtilHubTables.Location.LATITUDE + "!=" + "4.9E-324"
					+ " and " + UtilHubTables.Location.LOCATTYPE + "=" + LocationEntity.BAIDUMAP
					+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") >= " + "datetime('" + dateBeginStr +"')"   
					+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") <=" + "datetime('" + dateEndStr +"')"
					+ " limit 20" );
			if (dataTemp2 != null) {
				data.addAll(dataTemp2);
			}
		}
		return data;
	}

}
