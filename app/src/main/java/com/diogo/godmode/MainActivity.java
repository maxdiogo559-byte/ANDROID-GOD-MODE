package com.diogo.godmode;
import android.app.*; import android.os.*; import android.content.*; import android.provider.Settings; import android.graphics.Color; import android.view.*; import android.widget.*; import java.io.File;
public class MainActivity extends Activity {
 final int green=Color.rgb(0,255,120); LinearLayout root; TextView info;
 public void onCreate(Bundle b){super.onCreate(b); getWindow().setStatusBarColor(Color.BLACK); getWindow().setNavigationBarColor(Color.BLACK);
 root=new LinearLayout(this); root.setOrientation(1); root.setPadding(22,28,22,24); root.setBackgroundColor(Color.rgb(5,10,8));
 ScrollView sc=new ScrollView(this); sc.addView(root); setContentView(sc);
 TextView title=new TextView(this); title.setText("ANDROID GOD MODE"); title.setTextColor(green); title.setTextSize(25); title.setTypeface(null,1); root.addView(title);
 TextView sub=new TextView(this); sub.setText("PAINEL DE CONTROLE • ANDROID"); sub.setTextColor(Color.LTGRAY); sub.setTextSize(11); sub.setPadding(0,5,0,22); root.addView(sub);
 info=new TextView(this); info.setTextColor(Color.WHITE); info.setTextSize(14); info.setPadding(14,14,14,14); info.setBackgroundColor(Color.rgb(15,28,21)); root.addView(info); updateInfo();
 section("ATALHOS DO SISTEMA");
 addButton("Opções do desenvolvedor",Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS);
 addButton("Acessibilidade",Settings.ACTION_ACCESSIBILITY_SETTINGS);
 addButton("Acesso às notificações","android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
 addButton("Gerenciar aplicativos",Settings.ACTION_MANAGE_APPLICATIONS_SETTINGS);
 addButton("Uso da bateria",Intent.ACTION_POWER_USAGE_SUMMARY);
 addButton("Informações do aparelho",Settings.ACTION_DEVICE_INFO_SETTINGS);
 addButton("Configurações gerais",Settings.ACTION_SETTINGS);
 section("DIAGNÓSTICO"); addActionButton("Atualizar informações",this::updateInfo);
 TextView note=new TextView(this); note.setText("\nAlgumas funções avançadas exigem autorização do Android, ADB, Shizuku ou root. Este app não desbloqueia permissões protegidas nem altera o sistema escondido."); note.setTextColor(Color.GRAY); note.setTextSize(12); note.setPadding(2,18,2,20); root.addView(note);
 }
 void section(String s){TextView t=new TextView(this);t.setText("\n"+s);t.setTextColor(green);t.setTextSize(13);t.setTypeface(null,1);t.setPadding(0,18,0,8);root.addView(t);}
 void addButton(String label,String action){Button b=new Button(this);b.setText(label);style(b);root.addView(b);b.setOnClickListener(v->{try{startActivity(new Intent(action));}catch(Exception e){Toast.makeText(this,"Configuração indisponível",Toast.LENGTH_SHORT).show();}});}
 void addActionButton(String label,Runnable run){Button b=new Button(this);b.setText(label);style(b);root.addView(b);b.setOnClickListener(v->run.run());}
 void style(Button b){b.setTextColor(green);b.setAllCaps(false);b.setTextSize(14);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(20,38,27)));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.setMargins(0,5,0,5);b.setLayoutParams(p);}
 void updateInfo(){String storage="Indisponível";try{File f=android.os.Environment.getDataDirectory();storage=(f.getFreeSpace()/1073741824L)+" GB livres / "+(f.getTotalSpace()/1073741824L)+" GB";}catch(Exception e){} Intent battery=registerReceiver(null,new IntentFilter(Intent.ACTION_BATTERY_CHANGED));String bat=battery==null?"?":battery.getIntExtra("level",-1)+"%";info.setText("MODELO: "+Build.MANUFACTURER+" "+Build.MODEL+"\nANDROID: "+Build.VERSION.RELEASE+" (API "+Build.VERSION.SDK_INT+")\nBATERIA: "+bat+"\nARMAZENAMENTO: "+storage);}
}
