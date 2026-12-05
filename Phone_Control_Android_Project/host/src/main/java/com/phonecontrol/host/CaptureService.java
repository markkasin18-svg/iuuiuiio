package com.phonecontrol.host;

import android.app.*;
import android.content.*;
import android.media.projection.*;
import android.os.*;

public class CaptureService extends Service {
    @Override public void onCreate() {
        super.onCreate();
        if(Build.VERSION.SDK_INT>=26) {
            NotificationChannel ch=new NotificationChannel("pc_host","Phone Control",NotificationManager.IMPORTANCE_LOW);
            ((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(ch);
            Notification n=new Notification.Builder(this,"pc_host").setContentTitle("Phone Control активен").setContentText("Захват экрана разрешён владельцем").setSmallIcon(android.R.drawable.ic_menu_view).build();
            startForeground(7,n);
        }
    }
    @Override public int onStartCommand(Intent i,int flags,int id) {
        // MediaProjection token is intentionally not exposed over the network in this starter.
        stopSelf();
        return START_NOT_STICKY;
    }
    @Override public IBinder onBind(Intent i){ return null; }
}
