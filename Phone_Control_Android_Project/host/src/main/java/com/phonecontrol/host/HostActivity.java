package com.phonecontrol.host;

import android.app.*;
import android.content.*;
import android.media.projection.*;
import android.os.*;
import android.provider.Settings;
import android.view.*;
import android.widget.*;

public class HostActivity extends Activity {
    private static final int REQUEST_CAPTURE = 42;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this); l.setOrientation(1); l.setPadding(28,40,28,28);
        l.setBackgroundColor(0xff101827);
        TextView title = new TextView(this); title.setText("PHONE CONTROL · HOST"); title.setTextColor(-1); title.setTextSize(22);
        TextView info = new TextView(this); info.setTextColor(0xffcbd5e1); info.setText("1. Подключи оба телефона к одной Wi‑Fi сети.\n2. Разреши захват экрана кнопкой ниже.\n3. При необходимости отдельно включи службу управления в настройках Accessibility.\n\nЭто прототип: сетевой показ экрана и удалённые жесты ещё не подключены.");
        Button capture = new Button(this); capture.setText("Разрешить захват экрана");
        capture.setOnClickListener(v -> { MediaProjectionManager m=(MediaProjectionManager)getSystemService(MEDIA_PROJECTION_SERVICE); startActivityForResult(m.createScreenCaptureIntent(), REQUEST_CAPTURE); });
        Button access = new Button(this); access.setText("Открыть настройки Accessibility");
        access.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        l.addView(title); l.addView(info); l.addView(capture); l.addView(access); setContentView(l);
    }
    @Override protected void onActivityResult(int r,int c,Intent d) {
        super.onActivityResult(r,c,d);
        if(r==REQUEST_CAPTURE && c==RESULT_OK && d!=null) {
            Intent i=new Intent(this,CaptureService.class);
            i.putExtra("code",c); i.putExtra("data",d);
            if(Build.VERSION.SDK_INT>=26) startForegroundService(i); else startService(i);
            Toast.makeText(this,"Разрешение получено. Прототип захвата запущен.",Toast.LENGTH_LONG).show();
        }
    }
}
