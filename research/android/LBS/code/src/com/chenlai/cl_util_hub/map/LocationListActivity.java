package com.chenlai.cl_util_hub.map;

import java.util.ArrayList;

import com.chenlai.app.common.util.LogUtil;
import com.chenlai.cl_util_hub.Constant;
import com.chenlai.cl_util_hub.R;
import com.chenlai.cl_util_hub.db.Dao;
import com.chenlai.cl_util_hub.db.UtilHubTables;
import com.chenlai.cl_util_hub.entity.LocationEntity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AbsListView.OnScrollListener;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;

public class LocationListActivity extends Activity {
	
	private TextView mTvType;
	
	private ListView mLvLocation;
	
	private int mVisibleLastIndex;
	
	private ArrayList<LocationEntity> mData;
	
	private int mMaptype ;
	
	  private int mCurrentPage = 1; //默认在第一页
	  
//	  private static final int lineSize = 7;    //每次显示数 
	  
	  private int mPageSize = 20;  //默认共一页
	  
	  private int mTotalPageNum = 1;
	  
	  private int mAllRecorders = 0;  //全部记录数

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_location_list);
		initView();
	}
	
	private void initView() {
		mTvType = (TextView) this.findViewById(R.id.tv_location_list_type);
		mLvLocation = (ListView) this.findViewById(R.id.lv_location_list);
		mLvLocation.setOnScrollListener(new OnScrollListener() {
			
			@Override
			public void onScrollStateChanged(AbsListView view, int scrollState) {
				int itemsLastIndex = 0;
				itemsLastIndex = view.getAdapter().getCount() - 1;
				    //数据集最后一项的索引    
	            int lastIndex = itemsLastIndex;// + 1 
	            LogUtil.e(scrollState + ",  " + OnScrollListener.SCROLL_STATE_IDLE + ", mVisibleLastIndex " + mVisibleLastIndex + ", " + lastIndex);
	            if (scrollState == OnScrollListener.SCROLL_STATE_IDLE && mVisibleLastIndex == lastIndex
	            		&& mCurrentPage < mTotalPageNum) {    
	            	ArrayList<LocationEntity> data = getLocations(mCurrentPage++, mPageSize, mMaptype);
	            	if (data != null) {
	            		mData.addAll(data);
	            	}
	            	((LocationAdapter)mLvLocation.getAdapter()).notifyDataSetChanged();
	            }
			}
			
			@Override
			public void onScroll(AbsListView view, int firstVisibleItem,
					int visibleItemCount, int totalItemCount) {
	            mVisibleLastIndex = firstVisibleItem + visibleItemCount - 1;
			}
		});
		mMaptype = 0;
		Intent intent = getIntent();
		if (intent == null) {
			mMaptype = LocationEntity.BAIDUMAP;
		} else {
			mMaptype = intent.getIntExtra(Constant.KEY_MAP_TYPE, LocationEntity.BAIDUMAP);
		}
		switch (mMaptype) {
		case LocationEntity.AMAP:
			mTvType.setText("高德地图");
			break;
		case LocationEntity.BAIDUMAP:
			mTvType.setText("百度地图");
			break;
		default:
			break;
		}
		mAllRecorders = Dao.getLocationListCount(this, 
				UtilHubTables.Location.LOCATTYPE + "=" + mMaptype
				+ " and " + UtilHubTables.Location.LATITUDE + "!=" + "4.9E-324");
		mTotalPageNum = (mAllRecorders + mPageSize - 1) / mPageSize;
		mData = getLocations(mCurrentPage++, mPageSize, mMaptype);
		mLvLocation.setAdapter(new LocationAdapter(mData, this));
//		getLocations(mCurrentPage, mPageSize, mMaptype);
		
	}
	
	private ArrayList<LocationEntity> getLocations(int currentPage, int pageSize, int maptype) {
		int beginIndex = (currentPage - 1) * pageSize;
		int endIndex = currentPage * pageSize;
		ArrayList<LocationEntity> data = Dao.getLocationList(this, 
				UtilHubTables.Location.LOCATTYPE + "=" + maptype
				+ " and " + UtilHubTables.Location.LATITUDE + "!=" + "4.9E-324"
				+ " and datetime(" + UtilHubTables.Location.LOCATTIME + ") > " + "datetime('2015-07-31 00:00:00')"   
				+ " limit " + beginIndex + ", " + endIndex);
		return data;
	}
	
	class LocationAdapter extends BaseAdapter {
		
		private ArrayList<LocationEntity> mData;
		
		private LayoutInflater mInflater;

		public LocationAdapter(ArrayList<LocationEntity> data, Context context) {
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
				convertView = mInflater.inflate(R.layout.item_location, null);
				holder = new ViewHolder();
				holder.mTvTime = (TextView) convertView.findViewById(R.id.tv_item_location_time);
				holder.mTvLatLng = (TextView) convertView.findViewById(R.id.tv_item_location_latlng);
				holder.mTvLocation = (TextView) convertView.findViewById(R.id.tv_item_location_location);
				convertView.setTag(holder);
			} else {
				holder = (ViewHolder) convertView.getTag();
			}
			LocationEntity entity = mData.get(position);
			holder.mTvTime.setText(entity.getTime());
			holder.mTvLatLng.setText(entity.getLatLngStr());
			holder.mTvLocation.setText(entity.getAddress());
			return convertView;
		}
		
		class ViewHolder {
			TextView mTvTime;
			
			TextView mTvLatLng;
			
			TextView mTvLocation;
		}
		
	}
}
