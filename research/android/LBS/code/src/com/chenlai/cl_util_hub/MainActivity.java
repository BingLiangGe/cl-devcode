package com.chenlai.cl_util_hub;


import com.chenlai.cl_util_hub.adapter.MainListViewAdapter;
import com.chenlai.cl_util_hub.db.Dao;
import com.chenlai.cl_util_hub.map.GeoCodeActity;
import com.chenlai.cl_util_hub.map.LocationActivty;
import com.chenlai.cl_util_hub.map.amap.AMapActivity;
import com.chenlai.cl_util_hub.map.baidumap.BaiduMapActivity;
import com.chenlai.cl_util_hub.ui.capture.CaptureActivity;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;

public class MainActivity extends Activity {
	
	private String[] mLabelName;
	
	private Class[] mClasses;
	
	private ListView mListView;
	
	private AlarmManager mAlarmManager;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		
		initData();
		initView();
		setAlarm(10);
	}
	
	private void initView() {
		this.mListView = (ListView) this.findViewById(R.id.list_mian);
		if (mLabelName.length == mClasses.length) {
			MainListViewAdapter adapter = new MainListViewAdapter(this, mLabelName, mClasses);
			mListView.setAdapter(adapter);
			mListView.setOnItemClickListener(new OnItemClickListener() {
	
				@Override
				public void onItemClick(AdapterView<?> parent, View view,
						int position, long id) {
					Intent intent = new Intent(MainActivity.this, mClasses[position]);
					startActivity(intent);
				}
			});
		}
	}
	
	private void initData() {
		mLabelName = new String[] {"条码扫描", "本地相册二维码", "高德地图", "百度地图", "定位比较", "编码比较"};
		mClasses = new Class[] {CaptureActivity.class, QCCodeLocalActivity.class, AMapActivity.class,
							BaiduMapActivity.class, LocationActivty.class, GeoCodeActity.class };
		System.out.println(Dao.getLocationList(this, null));
		System.out.println(Dao.getLocationListCount(this, null));
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		// Inflate the menu; this adds items to the action bar if it is present.
		getMenuInflater().inflate(R.menu.main, menu);
		return true;
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		// Handle action bar item clicks here. The action bar will
		// automatically handle clicks on the Home/Up button, so long
		// as you specify a parent activity in AndroidManifest.xml.
		int id = item.getItemId();
		if (id == R.id.action_settings) {
			return true;
		}
		return super.onOptionsItemSelected(item);
	}

	
	/**
	 *  设置闹钟，监听自动上传
	 * @param isAuto
	 * @param interval
	 */
	private void setAlarm(int interval) {
        try {
            Intent intent = new Intent(this, WakeUpCpuService.class);
            intent.setAction(WakeUpCpuService.ACTION);
            intent.putExtra("TIME", "" +interval);
            Log.e("-------开始触发自动上传-------", "-----以当前最大时间---" + interval);
            PendingIntent pi = PendingIntent.getService(this, 0, intent, 0);
            //获取闹钟的实例 
            mAlarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
            long time = System.currentTimeMillis();
            //设置周期闹钟
            mAlarmManager.setRepeating(AlarmManager.RTC_WAKEUP, time + (interval * 60 * 1000), (interval * 60 * 1000), pi);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
