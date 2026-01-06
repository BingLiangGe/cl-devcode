package com.chenlai.cl_util_hub.ui.capture;

import java.io.IOException;
import java.text.DateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.EnumSet;
import java.util.Map;

import com.chenlai.cl_util_hub.R;
import com.chenlai.cl_util_hub.ui.capture.camera.CameraManager;
import com.chenlai.cl_util_hub.ui.capture.clipboard.ClipboardInterface;
import com.chenlai.cl_util_hub.ui.capture.decode.DecodeFormatManager;
import com.chenlai.cl_util_hub.ui.capture.decode.DecodeHandler;
import com.chenlai.cl_util_hub.ui.capture.decode.DecodeHintManager;
import com.chenlai.cl_util_hub.ui.capture.handler.CaptureActivityHandler;
import com.chenlai.cl_util_hub.ui.capture.intent.IntentSource;
import com.chenlai.cl_util_hub.ui.capture.intent.Intents;
import com.chenlai.cl_util_hub.ui.capture.result.ResultButtonListener;
import com.chenlai.cl_util_hub.ui.capture.result.ResultHandler;
import com.chenlai.cl_util_hub.ui.capture.result.ResultHandlerFactory;
import com.chenlai.cl_util_hub.ui.capture.result.supplement.SupplementalInfoRetriever;
import com.chenlai.cl_util_hub.ui.capture.util.AmbientLightManager;
import com.chenlai.cl_util_hub.ui.capture.util.BeepManager;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * 
 * 该界面会自动打开照相机并自动执行后台线程来进行扫描.界面还包含一个"框框"来帮助用
 * 户定位扫描. 当成功扫描后会显示条码信息
 * 
 * @author Hunter Xie
 */
public class CaptureActivity extends Activity implements
		SurfaceHolder.Callback {
	
	/**  */
	private static final String TAG = CaptureActivity.class.getSimpleName();

	/** 默认intent反应的时间 */
	private static final long DEFAULT_INTENT_RESULT_DURATION_MS = 1500L;
	/** 批量扫描的延迟时间 */
	private static final long BULK_MODE_SCAN_DELAY_MS = 1000L;

	/** 历史扫描的请求码 */
	public static final int HISTORY_REQUEST_CODE = 0x0000bacc;

	/** 扫码结果的MetaData类型 */
	private static final Collection<ResultMetadataType> DISPLAYABLE_METADATA_TYPES = EnumSet
			.of(ResultMetadataType.ISSUE_NUMBER, // 一些期刊的发行编码
					ResultMetadataType.SUGGESTED_PRICE, // 一些商品的价格
					ResultMetadataType.ERROR_CORRECTION_LEVEL, // 误差校正
					ResultMetadataType.POSSIBLE_COUNTRY); // 国家码 比如"US/CA"

	/** 相机管理类 */
	private CameraManager mCameraManager;
	
	/** 扫描处理handler */
	private CaptureActivityHandler mHandler;
	
	/** 当前的扫描结果 */
	private Result mSavedResultToShow;
	
	/** 中间定位框 */
	private ViewfinderView mViewfinderView;
	
	/** 状态文本 */
	private TextView mStatusView;
	
	/** 扫描结果 */
	private View mResultView;
	
	/** 最后扫描结果 */
	private Result mLastResult;
	
	/** 是否启动了 */
	private boolean mHasSurface;
	
	/** 是否复制到剪切板 */
	private boolean mCopyToClipboard;
	
	/**  */
	private IntentSource mSource;
	
	/**  */
	private String mSourceUrl;
//	private ScanFromWebPageManager scanFromWebPageManager;
	
	/**  */
	private Collection<BarcodeFormat> mDecodeFormats;
	
	/** 解析的提示, 比如设置字符集 */
	private Map<DecodeHintType, ?> mDecodeHints;
	
	/** 字符集 */
	private String mCharacterSet;
	
//	private HistoryManager historyManager;
	private InactivityTimer mInactivityTimer;

	/** 音效管理  */
	private BeepManager mBeepManager;

	/** 灯光 */
	private AmbientLightManager mAmbientLightManager;
	
	private Bitmap mBitmap;
	
	private int mWidth;
	
	private int mHeight;
	
	private int mScale;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		
		Window window = getWindow();
		window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
		setContentView(R.layout.activity_capture);

		//实例化一些管理类: 音效, 灯光, 内部控制器
		mHasSurface = false;
		mInactivityTimer = new InactivityTimer(this);
		mBeepManager = new BeepManager(this);
		mAmbientLightManager = new AmbientLightManager(this);
		//设定基础设定值
		PreferenceManager.setDefaultValues(this, R.xml.preferences, false);
	}

	@Override
	protected void onResume() {
		super.onResume();

		// historyManager must be initialized here to update the history
		// preference
//		historyManager = new HistoryManager(this);
//		historyManager.trimHistory();

		// CameraManager must be initialized here, not in onCreate(). This is
		// necessary because we don't
		// want to open the camera driver and measure the screen size if we're
		// going to show the help on
		// first launch. That led to bugs where the scanning rectangle was the
		// wrong size and partially
		// off screen.
		// 初始化相机, 当锁屏或者从别的页面返回时都重新初始化
		mCameraManager = new CameraManager(getApplication());
		// 扫描框
		mViewfinderView = (ViewfinderView) findViewById(R.id.viewfinder_view);
		mViewfinderView.setCameraManager(mCameraManager);
		// 结果视图和状态视图
		mResultView = findViewById(R.id.result_view);
		mStatusView = (TextView) findViewById(R.id.status_view);
		// CaptureActivityHandler初始化置空
		mHandler = null;
		mLastResult = null;

		SharedPreferences prefs = PreferenceManager
				.getDefaultSharedPreferences(this);
		
		resetStatusView();
		mBeepManager.updatePrefs();
		mAmbientLightManager.start(mCameraManager);

		mInactivityTimer.onResume();
		Intent intent = getIntent();
		mCopyToClipboard = prefs.getBoolean(
				PreferencesActivity.KEY_COPY_TO_CLIPBOARD, true)
				&& (intent == null || intent.getBooleanExtra(
						Intents.Scan.SAVE_HISTORY, true));
		mSource = IntentSource.NONE;
		mSourceUrl = null;
//		scanFromWebPageManager = null;
		mDecodeFormats = null;
		mCharacterSet = null;

		if (intent != null) {
			String action = intent.getAction();
			String dataString = intent.getDataString();
			if (Intents.Scan.ACTION.equals(action)) {
				// Scan the formats the intent requested, and return the result
				// to the calling activity.
				mSource = IntentSource.NATIVE_APP_INTENT;
				mDecodeFormats = DecodeFormatManager.parseDecodeFormats(intent);
				mDecodeHints = DecodeHintManager.parseDecodeHints(intent);

				if (intent.hasExtra(Intents.Scan.WIDTH)
						&& intent.hasExtra(Intents.Scan.HEIGHT)) {
					int width = intent.getIntExtra(Intents.Scan.WIDTH, 0);
					int height = intent.getIntExtra(Intents.Scan.HEIGHT, 0);
					if (width > 0 && height > 0) {
						mCameraManager.setManualFramingRect(width, height);
					}
				}
				if (intent.hasExtra(Intents.Scan.CAMERA_ID)) {
					int cameraId = intent.getIntExtra(Intents.Scan.CAMERA_ID,
							-1);
					if (cameraId >= 0) {
						mCameraManager.setManualCameraId(cameraId);
					}
				}
				String customPromptMessage = intent
						.getStringExtra(Intents.Scan.PROMPT_MESSAGE);
				if (customPromptMessage != null) {
					mStatusView.setText(customPromptMessage);
				}
			} else if (dataString != null
					&& dataString.contains("http://www.google")
					&& dataString.contains("/m/products/scan")) {

				// Scan only products and send the result to mobile Product
				// Search.
				mSource = IntentSource.PRODUCT_SEARCH_LINK;
				mSourceUrl = dataString;
				mDecodeFormats = DecodeFormatManager.PRODUCT_FORMATS;

			} 
			mCharacterSet = intent.getStringExtra(Intents.Scan.CHARACTER_SET);

		}

		SurfaceView surfaceView = (SurfaceView) findViewById(R.id.preview_view);
		SurfaceHolder surfaceHolder = surfaceView.getHolder();
		if (mHasSurface) {
			// The activity was paused but not stopped, so the surface still
			// exists. Therefore
			// surfaceCreated() won't be called, so init the camera here.
			initCamera(surfaceHolder);
		} else {
			// Install the callback and wait for surfaceCreated() to init the
			// camera.
			surfaceHolder.addCallback(this);
		}
	}

	@Override
	protected void onPause() {
		if (mHandler != null) {
			mHandler.quitSynchronously();
			mHandler = null;
		}
		mInactivityTimer.onPause();
		mAmbientLightManager.stop();
		mBeepManager.close();
		mCameraManager.closeDriver();
		// historyManager = null; // Keep for onActivityResult
		if (!mHasSurface) {
			SurfaceView surfaceView = (SurfaceView) findViewById(R.id.preview_view);
			SurfaceHolder surfaceHolder = surfaceView.getHolder();
			surfaceHolder.removeCallback(this);
		}
		super.onPause();
	}

	@Override
	protected void onDestroy() {
		mInactivityTimer.shutdown();
		super.onDestroy();
	}

	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
		switch (keyCode) {
		case KeyEvent.KEYCODE_BACK:
			if (mSource == IntentSource.NATIVE_APP_INTENT) {
				setResult(RESULT_CANCELED);
				finish();
				return true;
			}
			if ((mSource == IntentSource.NONE || mSource == IntentSource.ZXING_LINK)
					&& mLastResult != null) {
				restartPreviewAfterDelay(0L);
				return true;
			}
			break;
		case KeyEvent.KEYCODE_FOCUS:
		case KeyEvent.KEYCODE_CAMERA:
			// Handle these events so they don't launch the Camera app
			return true;
			// Use volume up/down to turn on light
		case KeyEvent.KEYCODE_VOLUME_DOWN:
			mCameraManager.setTorch(false);
			return true;
		case KeyEvent.KEYCODE_VOLUME_UP:
			mCameraManager.setTorch(true);
			return true;
		}
		return super.onKeyDown(keyCode, event);
	}

	@Override
	public boolean onCreateOptionsMenu(Menu menu) {
		MenuInflater menuInflater = getMenuInflater();
		menuInflater.inflate(R.menu.capture, menu);
		return super.onCreateOptionsMenu(menu);
	}

	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		Intent intent = new Intent(Intent.ACTION_VIEW);
		intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_WHEN_TASK_RESET);
		switch (item.getItemId()) {
//		case R.id.menu_share:
//			intent.setClassName(this, ShareActivity.class.getName());
//			startActivity(intent);
//			break;
		case R.id.menu_settings:
			intent.setClassName(this, PreferencesActivity.class.getName());
			startActivity(intent);
			break;
		case R.id.menu_local:
			Intent intentPhote = new Intent();
			intentPhote.setAction(Intent.ACTION_PICK);
			intentPhote.setType("image/*");
			Intent intent2 =  Intent.createChooser(intentPhote, "选择图片");
			startActivityForResult(intent2, 1);
			break;
		default:
			return super.onOptionsItemSelected(item);
		}
		return true;
	}

	@Override
	public void onActivityResult(int requestCode, int resultCode, Intent intent) {
		if (resultCode == RESULT_OK) {
//			if (requestCode == HISTORY_REQUEST_CODE) {
//				int itemNumber = intent.getIntExtra(
//						Intents.History.ITEM_NUMBER, -1);
//				if (itemNumber >= 0) {
//					HistoryItem historyItem = historyManager
//							.buildHistoryItem(itemNumber);
//					decodeOrStoreSavedBitmap(null, historyItem.getResult());
//				}
//			}
			switch (requestCode) {
			case 1:
				String imgPath = null;
				String[] proj = new String[]{MediaStore.Images.Media.DATA};
				Cursor cursor = this.getContentResolver().query(intent.getData(), proj, null, null, null);
				if(cursor.moveToFirst()){
					int columnIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATA);
					System.out.println(columnIndex);
					//获取到用户选择的二维码图片的绝对路径
					imgPath = cursor.getString(columnIndex);
				}
				cursor.close();
				if (imgPath == null) {
					return;
				}
				//获取到待解析的图片
				BitmapFactory.Options options = new BitmapFactory.Options(); 
				//如果我们把inJustDecodeBounds设为true，那么BitmapFactory.decodeFile(String path, Options opt)
				//并不会真的返回一个Bitmap给你，它仅仅会把它的宽，高取回来给你
				options.inJustDecodeBounds = true;
				//此时的bitmap是null，这段代码之后，options.outWidth 和 options.outHeight就是我们想要的宽和高了
				Bitmap bitmap = BitmapFactory.decodeFile(imgPath,options);
				options.inSampleSize = options.outHeight / 400;
				mScale = options.inSampleSize;
				mWidth = options.outWidth;
				mHeight = options.outHeight;
				if(options.inSampleSize <= 0){
					//防止其值小于或等于0
					options.inSampleSize = 1; 
					mScale = options.inSampleSize;
				}
				//辅助节约的内存设置
				// options.inPreferredConfig = Bitmap.Config.ARGB_4444;    // 默认是Bitmap.Config.ARGB_8888
				// options.inPurgeable = true; 
				// options.inInputShareable = true; 
				options.inJustDecodeBounds = false;
				bitmap = BitmapFactory.decodeFile(imgPath, options); 
				mBitmap = bitmap;
				break;

			default:
				break;
			}
		}
	}

	private void decodeOrStoreSavedBitmap(Bitmap bitmap, Result result) {
		// Bitmap isn't used yet -- will be used soon
		if (mHandler == null) {
			mSavedResultToShow = result;
		} else {
			if (result != null) {
				mSavedResultToShow = result;
			}
			if (mSavedResultToShow != null) {
				Message message = Message.obtain(mHandler,
						R.id.decode_succeeded, mSavedResultToShow);
				mHandler.sendMessage(message);
			}
			mSavedResultToShow = null;
		}
	}

	@Override
	public void surfaceCreated(SurfaceHolder holder) {
		if (holder == null) {
			Log.e(TAG,
					"*** WARNING *** surfaceCreated() gave us a null surface!");
		}
		if (!mHasSurface) {
			mHasSurface = true;
			initCamera(holder);
		}
	}

	@Override
	public void surfaceDestroyed(SurfaceHolder holder) {
		mHasSurface = false;
	}

	@Override
	public void surfaceChanged(SurfaceHolder holder, int format, int width,
			int height) {

	}

	/**
	 * 当扫到了条码, 就在此方法进行条码解析的判断, 
	 * 然后在handleDecodeInternally进行解析(在CaptureActivityHandler里调用)
	 * A valid barcode has been found, so give an indication of success and show
	 * the results.
	 *
	 * @param rawResult
	 *            The contents of the barcode.
	 * @param scaleFactor
	 *            amount by which thumbnail was scaled
	 * @param barcode
	 *            A greyscale bitmap of the camera data which was decoded.
	 */
	public void handleDecode(Result rawResult, Bitmap barcode, float scaleFactor) {
		mInactivityTimer.onActivity();
		mLastResult = rawResult;
		//根据Result里面的类型对ResultHandler进行子类的实例化,包括URI网址等...
		ResultHandler resultHandler = ResultHandlerFactory.makeResultHandler(
				this, rawResult);

		boolean fromLiveScan = barcode != null;
		if (fromLiveScan) {
//			historyManager.addHistoryItem(rawResult, resultHandler);
			// Then not from history, so beep/vibrate and we have an image to
			// draw on
			mBeepManager.playBeepSoundAndVibrate();
			drawResultPoints(barcode, scaleFactor, rawResult);
		}

		//一般正常扫描source类型为None
		switch (mSource) {
		case NATIVE_APP_INTENT:
		case PRODUCT_SEARCH_LINK:
			handleDecodeExternally(rawResult, resultHandler, barcode);
			break;
//		case ZXING_LINK:
//			if (scanFromWebPageManager == null
//					|| !scanFromWebPageManager.isScanFromWebPage()) {
//				handleDecodeInternally(rawResult, resultHandler, barcode);
//			} else {
//				handleDecodeExternally(rawResult, resultHandler, barcode);
//			}
//			break;
		case NONE:
			SharedPreferences prefs = PreferenceManager
					.getDefaultSharedPreferences(this);
			//判断是否批量扫描
			if (fromLiveScan
					&& prefs.getBoolean(PreferencesActivity.KEY_BULK_MODE,
							false)) {
				Toast.makeText(
						getApplicationContext(),
						getResources()
								.getString(R.string.msg_bulk_mode_scanned)
								+ " (" + rawResult.getText() + ')',
						Toast.LENGTH_SHORT).show();
				// Wait a moment or else it will scan the same barcode
				// continuously about 3 times
				restartPreviewAfterDelay(BULK_MODE_SCAN_DELAY_MS);
			} else {
				handleDecodeInternally(rawResult, resultHandler, barcode);
			}
			break;
		}
	}

	public ViewfinderView getViewfinderView() {
		return mViewfinderView;
	}

	public Handler getHandler() {
		return mHandler;
	}

	public CameraManager getCameraManager() {
		return mCameraManager;
	}

	private int getCurrentOrientation() {
		int rotation = getWindowManager().getDefaultDisplay().getRotation();
		switch (rotation) {
		case Surface.ROTATION_0:
		case Surface.ROTATION_90:
			return ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE;
		default:
			return ActivityInfo.SCREEN_ORIENTATION_REVERSE_LANDSCAPE;
		}
	}

	/**
	 * Superimpose a line for 1D or dots for 2D to highlight the key features of
	 * the barcode.
	 *
	 * @param barcode
	 *            A bitmap of the captured image.
	 * @param scaleFactor
	 *            amount by which thumbnail was scaled
	 * @param rawResult
	 *            The decoded results which contains the points to draw.
	 */
	private void drawResultPoints(Bitmap barcode, float scaleFactor,
			Result rawResult) {
		ResultPoint[] points = rawResult.getResultPoints();
		if (points != null && points.length > 0) {
			Canvas canvas = new Canvas(barcode);
			Paint paint = new Paint();
			paint.setColor(getResources().getColor(R.color.result_points));
			if (points.length == 2) {
				paint.setStrokeWidth(4.0f);
				drawLine(canvas, paint, points[0], points[1], scaleFactor);
			} else if (points.length == 4
					&& (rawResult.getBarcodeFormat() == BarcodeFormat.UPC_A || rawResult
							.getBarcodeFormat() == BarcodeFormat.EAN_13)) {
				// Hacky special case -- draw two lines, for the barcode and
				// metadata
				drawLine(canvas, paint, points[0], points[1], scaleFactor);
				drawLine(canvas, paint, points[2], points[3], scaleFactor);
			} else {
				paint.setStrokeWidth(10.0f);
				for (ResultPoint point : points) {
					if (point != null) {
						canvas.drawPoint(scaleFactor * point.getX(),
								scaleFactor * point.getY(), paint);
					}
				}
			}
		}
	}

	private static void drawLine(Canvas canvas, Paint paint, ResultPoint a,
			ResultPoint b, float scaleFactor) {
		if (a != null && b != null) {
			canvas.drawLine(scaleFactor * a.getX(), scaleFactor * a.getY(),
					scaleFactor * b.getX(), scaleFactor * b.getY(), paint);
		}
	}

	// Put up our own UI for how to handle the decoded contents.
	/**
	 * 解析条码并成相显示UI展示信息 
	 *
	 * @param rawResult
	 * @param resultHandler
	 * @param barcode
	 */
	private void handleDecodeInternally(Result rawResult,
			ResultHandler resultHandler, Bitmap barcode) {

		CharSequence displayContents = resultHandler.getDisplayContents();

		//是否黏贴到剪切板
		if (mCopyToClipboard && !resultHandler.areContentsSecure()) {
			ClipboardInterface.setText(displayContents, this);
		}

		SharedPreferences prefs = PreferenceManager
				.getDefaultSharedPreferences(this);

		//判断是否设置了自动打开web搜索
		if (resultHandler.getDefaultButtonID() != null
				&& prefs.getBoolean(PreferencesActivity.KEY_AUTO_OPEN_WEB,
						false)) {
			// 不同类型的ResultHandler处理不同的按钮触发事件
			resultHandler.handleButtonPress(resultHandler.getDefaultButtonID());
			return;
		}

		// 隐藏扫描框, 显示结果视图
		mStatusView.setVisibility(View.GONE);
		mViewfinderView.setVisibility(View.GONE);
		mResultView.setVisibility(View.VISIBLE);

		ImageView barcodeImageView = (ImageView) findViewById(R.id.barcode_image_view);
		if (barcode == null) {
			barcodeImageView.setImageBitmap(BitmapFactory.decodeResource(
					getResources(), R.drawable.launcher_icon));
		} else {
			barcodeImageView.setImageBitmap(barcode);
		}

		TextView formatTextView = (TextView) findViewById(R.id.format_text_view);
		formatTextView.setText(rawResult.getBarcodeFormat().toString());

		TextView typeTextView = (TextView) findViewById(R.id.type_text_view);
		typeTextView.setText(resultHandler.getType().toString());

		DateFormat formatter = DateFormat.getDateTimeInstance(DateFormat.SHORT,
				DateFormat.SHORT);
		TextView timeTextView = (TextView) findViewById(R.id.time_text_view);
		timeTextView
				.setText(formatter.format(new Date(rawResult.getTimestamp())));

		TextView metaTextView = (TextView) findViewById(R.id.meta_text_view);
		View metaTextViewLabel = findViewById(R.id.meta_text_view_label);
		metaTextView.setVisibility(View.GONE);
		metaTextViewLabel.setVisibility(View.GONE);
		//处理条码类型
		Map<ResultMetadataType, Object> metadata = rawResult
				.getResultMetadata();
		if (metadata != null) {
			StringBuilder metadataText = new StringBuilder(20);
			for (Map.Entry<ResultMetadataType, Object> entry : metadata
					.entrySet()) {
				if (DISPLAYABLE_METADATA_TYPES.contains(entry.getKey())) {
					metadataText.append(entry.getValue()).append('\n');
				}
			}
			if (metadataText.length() > 0) {
				metadataText.setLength(metadataText.length() - 1);
				metaTextView.setText(metadataText);
				metaTextView.setVisibility(View.VISIBLE);
				metaTextViewLabel.setVisibility(View.VISIBLE);
			}
		}

		TextView contentsTextView = (TextView) findViewById(R.id.contents_text_view);
		contentsTextView.setText(displayContents);
		int scaledSize = Math.max(22, 32 - displayContents.length() / 4);
		contentsTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, scaledSize);

		TextView supplementTextView = (TextView) findViewById(R.id.contents_supplement_text_view);
		supplementTextView.setText("");
		supplementTextView.setOnClickListener(null);
		// 条码的更多补充信息
		if (PreferenceManager.getDefaultSharedPreferences(this).getBoolean(
				PreferencesActivity.KEY_SUPPLEMENTAL, true)) {
			SupplementalInfoRetriever.maybeInvokeRetrieval(supplementTextView,
					resultHandler.getResult(), this);
		}

		int buttonCount = resultHandler.getButtonCount();
		ViewGroup buttonView = (ViewGroup) findViewById(R.id.result_button_view);
		buttonView.requestFocus();
		for (int x = 0; x < ResultHandler.MAX_BUTTON_COUNT; x++) {
			TextView button = (TextView) buttonView.getChildAt(x);
			if (x < buttonCount) {
				button.setVisibility(View.VISIBLE);
				button.setText(resultHandler.getButtonText(x));
				button.setOnClickListener(new ResultButtonListener(
						resultHandler, x));
			} else {
				button.setVisibility(View.GONE);
			}
		}

	}

	/** 
	 * Briefly show the contents of the barcode, then handle the result outside
	 * Barcode Scanner.
	 * @param rawResult
	 * @param resultHandler
	 * @param barcode
	 */
	private void handleDecodeExternally(Result rawResult,
			ResultHandler resultHandler, Bitmap barcode) {

		if (barcode != null) {
			mViewfinderView.drawResultBitmap(barcode);
		}

		long resultDurationMS;
		if (getIntent() == null) {
			resultDurationMS = DEFAULT_INTENT_RESULT_DURATION_MS;
		} else {
			resultDurationMS = getIntent().getLongExtra(
					Intents.Scan.RESULT_DISPLAY_DURATION_MS,
					DEFAULT_INTENT_RESULT_DURATION_MS);
		}

		if (resultDurationMS > 0) {
			String rawResultString = String.valueOf(rawResult);
			if (rawResultString.length() > 32) {
				rawResultString = rawResultString.substring(0, 32) + " ...";
			}
			mStatusView.setText(getString(resultHandler.getDisplayTitle())
					+ " : " + rawResultString);
		}

		if (mCopyToClipboard && !resultHandler.areContentsSecure()) {
			CharSequence text = resultHandler.getDisplayContents();
			ClipboardInterface.setText(text, this);
		}

		if (mSource == IntentSource.NATIVE_APP_INTENT) {

			// Hand back whatever action they requested - this can be changed to
			// Intents.Scan.ACTION when
			// the deprecated intent is retired.
			Intent intent = new Intent(getIntent().getAction());
			intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_WHEN_TASK_RESET);
			intent.putExtra(Intents.Scan.RESULT, rawResult.toString());
			intent.putExtra(Intents.Scan.RESULT_FORMAT, rawResult
					.getBarcodeFormat().toString());
			byte[] rawBytes = rawResult.getRawBytes();
			if (rawBytes != null && rawBytes.length > 0) {
				intent.putExtra(Intents.Scan.RESULT_BYTES, rawBytes);
			}
			Map<ResultMetadataType, ?> metadata = rawResult.getResultMetadata();
			if (metadata != null) {
				if (metadata.containsKey(ResultMetadataType.UPC_EAN_EXTENSION)) {
					intent.putExtra(Intents.Scan.RESULT_UPC_EAN_EXTENSION,
							metadata.get(ResultMetadataType.UPC_EAN_EXTENSION)
									.toString());
				}
				Number orientation = (Number) metadata
						.get(ResultMetadataType.ORIENTATION);
				if (orientation != null) {
					intent.putExtra(Intents.Scan.RESULT_ORIENTATION,
							orientation.intValue());
				}
				String ecLevel = (String) metadata
						.get(ResultMetadataType.ERROR_CORRECTION_LEVEL);
				if (ecLevel != null) {
					intent.putExtra(Intents.Scan.RESULT_ERROR_CORRECTION_LEVEL,
							ecLevel);
				}
				@SuppressWarnings("unchecked")
				Iterable<byte[]> byteSegments = (Iterable<byte[]>) metadata
						.get(ResultMetadataType.BYTE_SEGMENTS);
				if (byteSegments != null) {
					int i = 0;
					for (byte[] byteSegment : byteSegments) {
						intent.putExtra(
								Intents.Scan.RESULT_BYTE_SEGMENTS_PREFIX + i,
								byteSegment);
						i++;
					}
				}
			}
			sendReplyMessage(R.id.return_scan_result, intent, resultDurationMS);

		} else if (mSource == IntentSource.PRODUCT_SEARCH_LINK) {

			// Reformulate the URL which triggered us into a query, so that the
			// request goes to the same
			// TLD as the scan URL.
			int end = mSourceUrl.lastIndexOf("/scan");
			String replyURL = mSourceUrl.substring(0, end) + "?q="
					+ resultHandler.getDisplayContents() + "&source=zxing";
			sendReplyMessage(R.id.launch_product_query, replyURL,
					resultDurationMS);

		} 
//		else if (source == IntentSource.ZXING_LINK) {
//
//			if (scanFromWebPageManager != null
//					&& scanFromWebPageManager.isScanFromWebPage()) {
//				String replyURL = scanFromWebPageManager.buildReplyURL(
//						rawResult, resultHandler);
//				scanFromWebPageManager = null;
//				sendReplyMessage(R.id.launch_product_query, replyURL,
//						resultDurationMS);
//			}
//
//		}
	}

	private void sendReplyMessage(int id, Object arg, long delayMS) {
		if (mHandler != null) {
			Message message = Message.obtain(mHandler, id, arg);
			if (delayMS > 0L) {
				mHandler.sendMessageDelayed(message, delayMS);
			} else {
				mHandler.sendMessage(message);
			}
		}
	}

	/**
	 * 
	 * 初始化相机
	 *
	 * @param surfaceHolder
	 */
	private void initCamera(SurfaceHolder surfaceHolder) {
		if (surfaceHolder == null) {
			throw new IllegalStateException("No SurfaceHolder provided");
		}
		if (mCameraManager.isOpen()) {
			Log.w(TAG,
					"initCamera() while already open -- late SurfaceView callback?");
			return;
		}
		try {
			mCameraManager.openDriver(surfaceHolder);
			// Creating the handler starts the preview, which can also throw a
			// RuntimeException.
			if (mHandler == null) {
				mHandler = new CaptureActivityHandler(this, mDecodeFormats,
						mDecodeHints, mCharacterSet, mCameraManager);
			}
			decodeOrStoreSavedBitmap(null, null);
		} catch (IOException ioe) {
			Log.w(TAG, ioe);
			displayFrameworkBugMessageAndExit();
		} catch (RuntimeException e) {
			// Barcode Scanner has seen crashes in the wild of this variety:
			// java.?lang.?RuntimeException: Fail to connect to camera service
			Log.w(TAG, "Unexpected error initializing camera", e);
			displayFrameworkBugMessageAndExit();
		}
		// 本地选取图片的处理
		if (mBitmap != null) {
			DecodeHandler handlerDecode = (DecodeHandler) mHandler.getDecodeThread().getHandler();
			Message msg = handlerDecode.obtainMessage(R.id.decode);
			int[] data = new int[mBitmap.getWidth() * mBitmap.getHeight()];  
			byte[] bitmapPixels = new byte[mBitmap.getWidth() * mBitmap.getHeight()];  
		    mBitmap.getPixels(data, 0, mBitmap.getWidth(), 0, 0, mBitmap.getWidth(), mBitmap.getHeight());  
		    // 将int数组转换为byte数组  
		    for (int i = 0; i < data.length; i++) {  
		        bitmapPixels[i] = (byte) data[i];  
		    }  
			msg.obj = mBitmap;
			msg.arg1 = mWidth;
			msg.arg2 = mHeight;
			Bundle bundle = new Bundle();
			// 是否为本地图片的标志
			bundle.putBoolean("local", true);
			msg.setData(bundle);
			msg.sendToTarget();
		}
	}

	private void displayFrameworkBugMessageAndExit() {
		AlertDialog.Builder builder = new AlertDialog.Builder(this);
		builder.setTitle(getString(R.string.app_name));
		builder.setMessage(getString(R.string.msg_camera_framework_bug));
		builder.setPositiveButton(R.string.button_ok, new FinishListener(this));
		builder.setOnCancelListener(new FinishListener(this));
		builder.show();
	}

	/**
	 * 
	 * 重新启动扫描
	 *
	 * @param delayMS 延迟多少启动
	 */
	public void restartPreviewAfterDelay(long delayMS) {
		if (mHandler != null) {
			mHandler.sendEmptyMessageDelayed(R.id.restart_preview, delayMS);
		}
		resetStatusView();
	}

	/**
	 * 
	 * 重置视图
	 *
	 */
	private void resetStatusView() {
		mResultView.setVisibility(View.GONE);
		mStatusView.setText(R.string.msg_default_status);
		mStatusView.setVisibility(View.VISIBLE);
		mViewfinderView.setVisibility(View.VISIBLE);
		mLastResult = null;
	}

	public void drawViewfinder() {
		mViewfinderView.drawViewfinder();
	}
}
