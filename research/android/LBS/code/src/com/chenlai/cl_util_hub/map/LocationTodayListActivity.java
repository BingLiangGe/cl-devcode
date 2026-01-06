package com.chenlai.cl_util_hub.map;

import java.util.ArrayList;
import java.util.Calendar;

import com.chenlai.app.common.util.LogUtil;
import com.chenlai.cl_util_hub.Constant;
import com.chenlai.cl_util_hub.R;
import com.chenlai.cl_util_hub.db.Dao;
import com.chenlai.cl_util_hub.db.UtilHubTables;
import com.chenlai.cl_util_hub.entity.LocationEntity;
import com.chenlai.cl_util_hub.map.amap.AMapTodayActivity;
import com.chenlai.cl_util_hub.map.baidumap.BaiduMapTodayActivity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;

public class LocationTodayListActivity extends Activity {
	
	private TextView mTvType;
	
	private ListView mLvLocation;
	
	private int mVisibleLastIndex;
	
	private ArrayList<ArrayList<LocationEntity>> mData;
	
	private int mMaptype ;
	
	  private int mCurrentPage = 1; //默认在第一页
	  
//	  private static final int lineSize = 7;    //每次显示数 
	  
	  private int mPageSize = 20;  //默认共一页
	  
	  private int mTotalPageNum = 1;
	  
	  private int mAllRecorders = 0;  //全部记录数

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_location_today_list);
		initView();
	}
	
	private void initView() {
		mLvLocation = (ListView) this.findViewById(R.id.lv_location_today_list);
		mData = getLocations(mCurrentPage++, mPageSize, mMaptype);
		mLvLocation.setAdapter(new LocationAdapter(mData, this));
//		getLocations(mCurrentPage, mPageSize, mMaptype);
		findViewById(R.id.baidumap).setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				Intent intent = new Intent(LocationTodayListActivity.this, BaiduMapTodayActivity.class);
				startActivity(intent);
			}
		});
		findViewById(R.id.amap).setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				Intent intent = new Intent(LocationTodayListActivity.this, AMapTodayActivity.class);
				startActivity(intent);
			}
		});
		
	}
	
	private ArrayList<ArrayList<LocationEntity>> getLocations(int currentPage, int pageSize, int maptype) {
		int beginIndex = (currentPage - 1) * pageSize;
		int endIndex = currentPage * pageSize;
		ArrayList<ArrayList<LocationEntity>> data = new ArrayList<ArrayList<LocationEntity>>();
		
		Calendar cal = Calendar.getInstance();
		int year = cal.get(Calendar.YEAR);
		int month = cal.get(Calendar.MONTH) + 1;
		int day = cal.get(Calendar.DATE);
		String template = "%d-%02d-%02d %02d:00:00";
		for (int i  = 0; i  < 22; i = i + 2) {
			String dateBeginStr = String.format(template, year, month, day, i); 
			String dateEndStr = String.format(template, year, month, day, i + 2); 
			ArrayList<LocationEntity> dataTemp = new ArrayList<LocationEntity>();
			ArrayList<LocationEntity> dataTemp1 = Dao.getLocationList(this, 
					 UtilHubTables.Location.LATITUDE + "!=" + "4.9E-324"
					+ " and " + UtilHubTables.Location.LOCATTYPE + "=" + LocationEntity.AMAP
					+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") >= " + "datetime('" + dateBeginStr +"')"   
					+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") <=" + "datetime('" + dateEndStr +"')"
					+ " limit 1" );
			if (dataTemp1 != null) {
				dataTemp.addAll(dataTemp1);
			}
			ArrayList<LocationEntity> dataTemp2 = Dao.getLocationList(this, 
					 UtilHubTables.Location.LATITUDE + "!=" + "4.9E-324"
					+ " and " + UtilHubTables.Location.LOCATTYPE + "=" + LocationEntity.BAIDUMAP
					+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") >= " + "datetime('" + dateBeginStr +"')"   
					+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") <=" + "datetime('" + dateEndStr +"')"
					+ " limit 1" );
			if (dataTemp2 != null) {
				dataTemp.addAll(dataTemp2);
			}
			if (!dataTemp.isEmpty()) {
				data.add(dataTemp);
			}
		}
		return data;
	}
	
	class LocationAdapter extends BaseAdapter {
		
		private ArrayList<ArrayList<LocationEntity>> mData;
		
		private LayoutInflater mInflater;

		public LocationAdapter(ArrayList<ArrayList<LocationEntity>> data, Context context) {
			mData = data;
			mInflater = LayoutInflater.from(context);
		}
		
		@Override
		public int getCount() {
			return mData == null ? 0 : mData.size();
		}

		@Override
		public Object getItem(int position) {
			return mData == null ? null : mData.get(position);
		}

		@Override
		public long getItemId(int position) {
			return 0;
		}

		@Override
		public View getView(int position, View convertView, ViewGroup parent) {
			ViewHolder holder;
			if (convertView == null) {
				convertView = mInflater.inflate(R.layout.item_location_today, null);
				holder = new ViewHolder();
				holder.mTvTime = (TextView) convertView.findViewById(R.id.tv_item_today_location_time);
				holder.mTvAMapLatLng = (TextView) convertView.findViewById(R.id.tv_item_today_location_amap_loc_latlng);
				holder.mTvAMapLocation = (TextView) convertView.findViewById(R.id.tv_item_today_location_amap_loc);
				holder.mTvBaiduLatLng = (TextView) convertView.findViewById(R.id.tv_item_today_location_baidmap_loc_latlng);
				holder.mTvBaiduLocation = (TextView) convertView.findViewById(R.id.tv_item_today_location_baidmap_loc_loc);
				convertView.setTag(holder);
			} else {
				holder = (ViewHolder) convertView.getTag();
			}
			ArrayList<LocationEntity> entityList = mData.get(position);
			if (!entityList.isEmpty()) {
				switch (entityList.size()) {
				case 1:
					LocationEntity entity = entityList.get(0);
					switch (entity.getType()) {
					case LocationEntity.AMAP:
						holder.mTvTime.setText(entity.getTime());
						holder.mTvAMapLatLng.setText(entity.getLatLngStr());
						String mapType = entity.getType() == LocationEntity.AMAP ? "高德地图: \n" : "百度地图: \n";
						holder.mTvAMapLocation.setText(mapType + entity.getAddress());
						holder.mTvBaiduLocation.setText("百度地图\n缺失");
						break;
					case LocationEntity.BAIDUMAP:
						holder.mTvTime.setText(entity.getTime());
						holder.mTvAMapLocation.setText("高德地图\n缺失");
						holder.mTvBaiduLatLng.setText(entity.getLatLngStr());
						String mapType2 = entity.getType() == LocationEntity.AMAP ? "高德地图: \n" : "百度地图: \n";
						holder.mTvBaiduLocation.setText(mapType2 + entity.getAddress());
						break;
					default:
						break;
					}
					break;
				default:
					LocationEntity entity1 = entityList.get(0);
					holder.mTvTime.setText(entity1.getTime());
					String mapType = entity1.getType() == LocationEntity.AMAP ? "高德地图: \n" : "百度地图: \n";
					holder.mTvAMapLatLng.setText(entity1.getLatLngStr());
					holder.mTvAMapLocation.setText(mapType + entity1.getAddress() == null ? "缺失" : entity1.getAddress());
					LocationEntity entity2 = entityList.get(1);
					String mapType2 = entity2.getType() == LocationEntity.AMAP ? "高德地图: \n" : "百度地图: \n";
					holder.mTvBaiduLatLng.setText(entity2.getLatLngStr());
					holder.mTvBaiduLocation.setText(mapType2 + entity2.getAddress() == null ? "缺失" : entity2.getAddress());
					break;
				}
			}
			return convertView;
		}
		
		class ViewHolder {
			TextView mTvTime;
			
			TextView mTvAMapLatLng;
			
			TextView mTvAMapLocation;
			
			TextView mTvBaiduLatLng;
			
			TextView mTvBaiduLocation;
		}
		
	}
}
