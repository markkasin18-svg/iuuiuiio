package com.phonecontrol.remote;

import android.app.*;
import android.os.*;
import android.view.*;
import android.widget.*;

public class RemoteActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l=new LinearLayout(this); l.setOrientation(1); l.setPadding(24,36,24,24); l.setBackgroundColor(0xff101827);
        TextView t=new TextView(this); t.setText("PHONE CONTROL · REMOTE"); t.setTextColor(-1); t.setTextSize(22);
        TextView d=new TextView(this); d.setTextColor(0xffcbd5e1); d.setText("Подключение к Host по локальной сети будет добавлено после реализации защищённого транспорта. Сейчас это интерфейс-каркас, а не рабочий пульт.");
        EditText ip=new EditText(this); ip.setSingleLine(true); ip.setHint("IP-адрес Host, например 192.168.1.20"); ip.setTextColor(-1); ip.setHintTextColor(0xff94a3b8);
        EditText pin=new EditText(this); pin.setSingleLine(true); pin.setHint("PIN-код пары"); pin.setTextColor(-1); pin.setHintTextColor(0xff94a3b8);
        Button connect=new Button(this); connect.setText("Подключиться");
        connect.setOnClickListener(v -> new AlertDialog.Builder(this).setMessage("Сетевое подключение ещё не реализовано в этой версии.").setPositiveButton("ОК",null).show());
        l.addView(t); l.addView(d); l.addView(ip); l.addView(pin); l.addView(connect); setContentView(l);
    }
}
