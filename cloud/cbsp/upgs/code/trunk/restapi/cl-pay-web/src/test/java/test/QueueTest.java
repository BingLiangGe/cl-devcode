/*
 * Copyright (c) 2014-2018 ChenlaiSoft Co.Ltd. All rights reserved.
 */

package test;

import com.chenlai.cloud.listener.SaveNotifyListener;
import com.chenlai.cloud.pay.queue.SaveNotifyQueue;
import com.chenlai.cloud.pay.sys.entity.Notify;

/**
 * TODO
 * 
 * @author Administrator
 */
public class QueueTest {

	public static void main(String[] args) throws InterruptedException {
		SaveNotifyListener listener = new SaveNotifyListener();
		listener.start();
		QueueRunner r1 = new QueueRunner(1000, 1000);
		QueueRunner r2 = new QueueRunner(2000, 2000);
		QueueRunner r3 = new QueueRunner(3000, 3000);
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		Thread t3 = new Thread(r3);
		t1.start();
		t2.start();
		t3.start();

	}
}

class QueueRunner implements Runnable {

	private static SaveNotifyQueue notifyQueue = SaveNotifyQueue.getInstance();

	int i = 0;

	int sleepTime = 0;

	public QueueRunner(int i, int sleepTime) {
		this.i = i;
		this.sleepTime = sleepTime;
	}

	@Override
	public void run() {
		while (true) {
			i++;
			Notify item = new Notify();
			item.setNotifyId(i + "");
			notifyQueue.put(item);
			System.out.println("put" + i + " size " + notifyQueue.size());
			try {
				Thread.sleep(sleepTime);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
