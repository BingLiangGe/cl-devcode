package com.chenlai.app.webview;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.TextView;

public class MainActivity extends Activity {
	
	private TextView mTitleView;
	
	private WebView mWebView;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		mTitleView = (TextView) findViewById(R.id.title);
		mWebView = (WebView) findViewById(R.id.web_view);
		mTitleView.setText(R.string.webview);
		mWebView.loadUrl("file:///android_asset/index.html");
	}
}
