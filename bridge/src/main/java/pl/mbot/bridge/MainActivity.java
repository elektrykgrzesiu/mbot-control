package pl.mbot.bridge;
import android.app.*;import android.os.*;import android.content.*;import android.media.projection.*;import android.provider.Settings;import android.widget.*;import android.graphics.Color;import android.net.wifi.WifiManager;
public class MainActivity extends Activity {
 TextView status;
 @Override public void onCreate(Bundle b){super.onCreate(b);LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(32,48,32,32);setContentView(l);TextView title=new TextView(this);title.setText("MBOT Bridge 4.0 / test");title.setTextSize(26);l.addView(title);status=new TextView(this);status.setTextSize(17);l.addView(status);button(l,"1. Włącz usługę dotyku",()->startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));button(l,"2. Zezwól na obraz i uruchom",()->{if(TouchService.instance==null){Toast.makeText(this,"Najpierw włącz usługę dotyku",1).show();return;} if(BridgeService.running){refresh();return;}startActivityForResult(getSystemService(MediaProjectionManager.class).createScreenCaptureIntent(),10);});button(l,"Zatrzymaj udostępnianie",()->{stopService(new Intent(this,BridgeService.class));refresh();});button(l,"Odśwież adres",this::refresh);refresh();}
 void button(LinearLayout l,String s,Runnable r){Button b=new Button(this);b.setText(s);b.setOnClickListener(v->r.run());l.addView(b);}
 void refresh(){status.setText("Adres Wi-Fi: "+ip()+":8765\nKlucz sesji: "+(BridgeService.running?BridgeService.key:"—")+"\nUżywaj tylko w zaufanej sieci domowej. Nie udostępniaj portu w internecie.\nAndroid może wymagać ponownej zgody na obraz po uśpieniu.");}
 String ip(){int i=getApplicationContext().getSystemService(WifiManager.class).getConnectionInfo().getIpAddress();return (i&255)+"."+((i>>8)&255)+"."+((i>>16)&255)+"."+((i>>24)&255);}
 @Override protected void onResume(){super.onResume();if(status!=null)refresh();}
 @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(r==10&&c==RESULT_OK&&d!=null){Intent i=new Intent(this,BridgeService.class).putExtra("result",c).putExtra("consent",d);startForegroundService(i);new Handler().postDelayed(this::refresh,700);}}
}
