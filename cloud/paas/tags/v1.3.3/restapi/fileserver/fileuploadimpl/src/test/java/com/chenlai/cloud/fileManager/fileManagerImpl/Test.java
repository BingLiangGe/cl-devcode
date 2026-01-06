package com.chenlai.cloud.fileManager.fileManagerImpl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.commons.io.IOUtils;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.chenlai.cloud.paas.filemanager.fileuploadimpl.FastDFSFileUpload;
import com.chenlai.cloud.paas.filemanager.fileupload.IFileUpload;

/**
 * Hello world!
 *
 */
public class Test {
	public static void main(String[] args) throws IOException {

		String configLocation = "classpath:provider.xml";
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(configLocation);

		IFileUpload upload = new FastDFSFileUpload();

		// byte[] bytes = getBytes("D:\\applicationContext.xml");

		System.out.println(upload.uploadFile("1212", "ems", "34534", IOUtils.toByteArray(new FileInputStream("d:\\collBill.txt"))));

		// IFileUpload upload = new FastDFSFileUpload();
		// upload.getFile("group1", "M00/00/01/wKgB81UCoreAWFIpAABel8y0-cA497.jpg");

		// ServerInfo[] fetchStorages = FastDFSFileUpload.getFetchStorages("group1", "M00/00/01/wKgB81UCnIiAI9RXAABel8y0-cA811.jpg");
		// System.out.println(fetchStorages.toString());
		// for(ServerInfo x : fetchStorages){
		// System.out.println(x.getIpAddr());
		// System.out.println(x.getPort());
		// System.out.println(x.);
		// }
		// StorageServer[] storeStorages = FastDFSFileUpload.getStoreStorages("group1");

	}

	public static byte[] getBytes(String filePath) {
		byte[] buffer = null;
		try {
			File file = new File(filePath);
			FileInputStream fis = new FileInputStream(file);
			ByteArrayOutputStream bos = new ByteArrayOutputStream(1000);
			byte[] b = new byte[1000];
			int n;
			while ((n = fis.read(b)) != -1) {
				bos.write(b, 0, n);
			}
			fis.close();
			bos.close();
			buffer = bos.toByteArray();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return buffer;
	}
}
