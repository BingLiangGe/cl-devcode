/*
 * Copyright (c) 2014-2018 Chenlaisoft Co.Ltd. All rights reserved.
 */

package com.chenlai.cl_util_hub.adapter;

import com.chenlai.cl_util_hub.R;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

/**
 *  TODO
 * 
 * @author cl_0027	
 */
public class MainListViewAdapter extends BaseAdapter {

	private Context mContext;
	
	private LayoutInflater mInflater;
	
	private String[] mLabelName;
	
	private Class[] mClasses;
	
	public MainListViewAdapter(Context context, String[] labelName, Class[] classes) {
		this.mContext = context;
		this.mLabelName = labelName;
		this.mClasses = classes;
		this.mInflater = LayoutInflater.from(mContext);
	}
	
	@Override
	public int getCount() {
		return mClasses.length;
	}

	@Override
	public Object getItem(int position) {
		return position;
	}

	@Override
	public long getItemId(int position) {
		return 0;
	}

	@Override
	public View getView(int position, View convertView, ViewGroup parent) {
		ViewHolder holder;
		if (convertView == null) {
			convertView = mInflater.inflate(R.layout.item_main_listview, null);
			
			holder = new ViewHolder();
			holder.tv = (TextView) convertView.findViewById(R.id.tv_item_main);
			
			convertView.setTag(holder);
		} else {
			holder = (ViewHolder) convertView.getTag();
		}
		
		holder.tv.setText(mLabelName[position]);
		return convertView;
	}
	
	class ViewHolder {
		TextView tv;
	}

}

