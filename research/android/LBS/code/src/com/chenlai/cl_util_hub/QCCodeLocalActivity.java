package com.chenlai.cl_util_hub;

import java.util.Hashtable;

import com.chenlai.cl_util_hub.ui.capture.luminancesource.RGBLuminanceSource;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.QRCodeReader;

import android.support.v7.app.ActionBarActivity;
import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class QCCodeLocalActivity extends Activity implements OnClickListener {
	private TextView tvResultQc;
	private ImageView imgQc;
	private String  imgPath = null;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_qccode_local);
		
		initView();
	}
	
	private void initView() {
		this.findViewById(R.id.tv_qc_local).setOnClickListener(this);
		tvResultQc = (TextView) this.findViewById(R.id.tv_qc_result);
		imgQc = (ImageView) this.findViewById(R.id.img_qc);
	}
	
	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);
		imgPath = null;
		if(resultCode == RESULT_OK){
			switch (requestCode) {
			case 1:
				String[] proj = new String[]{MediaStore.Images.Media.DATA};
				Cursor cursor = this.getContentResolver().query(data.getData(), proj, null, null, null);
				
				if(cursor.moveToFirst()){
					int columnIndex = cursor.getColumnIndex(MediaStore.Images.Media.DATA);
					System.out.println(columnIndex);
					//获取到用户选择的二维码图片的绝对路径
					imgPath = cursor.getString(columnIndex);
				}
				cursor.close();
				
				//获取解析结果
				Result ret = parseQRcodeBitmap(imgPath);
				if(ret != null) {
					Toast.makeText(this,"解析结果：" + ret.toString(), Toast.LENGTH_LONG).show();
					tvResultQc.setText(ret.toString());
				} else {
					Toast.makeText(this,"解析结果：" + "失败", Toast.LENGTH_SHORT).show();
					tvResultQc.setText("失败");
				}
				break;
//			case PHOTO_PIC:
//				String result = data.getExtras().getString("result");
//				Toast.makeText(this,"解析结果：" + result, Toast.LENGTH_LONG).show();
//				break;

			default:
				break;
			}
		}
		
	}

	@Override
	public void onClick(View v) {
		// TODO Auto-generated method stub
		switch (v.getId()) {
		case R.id.tv_qc_local:

			Intent intentPhote = new Intent();
//			if(android.os.Build.VERSION.SDK_INT < 19){
//				intent1.setAction(Intent.ACTION_GET_CONTENT);
//			}else{
//				intent1.setAction(Intent.ACTION_OPEN_DOCUMENT);
//			}
			intentPhote.setAction(Intent.ACTION_PICK);
			
			intentPhote.setType("image/*");
			
			Intent intent2 =  Intent.createChooser(intentPhote, "选择二维码图片");
			startActivityForResult(intent2, 1);
			break;

		default:
			break;
		}
	}
	
	//解析二维码图片,返回结果封装在Result对象中
	private com.google.zxing.Result  parseQRcodeBitmap(String bitmapPath){
		//解析转换类型UTF-8
		Hashtable<DecodeHintType, String> hints = new Hashtable<DecodeHintType, String>();
		hints.put(DecodeHintType.CHARACTER_SET, "utf-8");
		//获取到待解析的图片
		BitmapFactory.Options options = new BitmapFactory.Options(); 
		//如果我们把inJustDecodeBounds设为true，那么BitmapFactory.decodeFile(String path, Options opt)
		//并不会真的返回一个Bitmap给你，它仅仅会把它的宽，高取回来给你
		options.inJustDecodeBounds = true;
		//此时的bitmap是null，这段代码之后，options.outWidth 和 options.outHeight就是我们想要的宽和高了
		Bitmap bitmap = BitmapFactory.decodeFile(bitmapPath,options);
		//我们现在想取出来的图片的边长（二维码图片是正方形的）设置为400像素
		/**
			options.outHeight = 400;
			options.outWidth = 400;
			options.inJustDecodeBounds = false;
			bitmap = BitmapFactory.decodeFile(bitmapPath, options);
		*/
		//以上这种做法，虽然把bitmap限定到了我们要的大小，但是并没有节约内存，如果要节约内存，我们还需要使用inSimpleSize这个属性
		options.inSampleSize = options.outHeight / 400;
		if(options.inSampleSize <= 0){
			options.inSampleSize = 1; //防止其值小于或等于0
		}
		/**
		 * 辅助节约内存设置
		 * 
		 * options.inPreferredConfig = Bitmap.Config.ARGB_4444;    // 默认是Bitmap.Config.ARGB_8888
		 * options.inPurgeable = true; 
		 * options.inInputShareable = true; 
		 */
		options.inJustDecodeBounds = false;
		bitmap = BitmapFactory.decodeFile(bitmapPath, options); 
		
		imgQc.setImageBitmap(bitmap);
		//新建一个RGBLuminanceSource对象，将bitmap图片传给此对象
		RGBLuminanceSource rgbLuminanceSource = new RGBLuminanceSource(bitmap);
		//将图片转换成二进制图片
		BinaryBitmap binaryBitmap = new BinaryBitmap(new HybridBinarizer(rgbLuminanceSource));
		//初始化解析对象
		QRCodeReader reader = new QRCodeReader();
		//开始解析
		Result result = null;
		try {
			result = reader.decode(binaryBitmap, hints);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		return result;
	}

}
