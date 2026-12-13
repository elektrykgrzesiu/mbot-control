package pl.mbot.control;
import android.app.*;import android.os.*;import android.view.*;import android.webkit.*;import android.widget.*;
public class MainActivity extends Activity{
 WebView web;String origin;LinearLayout layout;EditText address;
 @Override public void onCreate(Bundle b){super.onCreate(b);setup();}
 void setup(){if(web!=null){web.destroy();web=null;}layout=new LinearLayout(this);layout.setOrientation(1);layout.setPadding(28,48,28,28);setContentView(layout);TextView t=new TextView(this);t.setText("MBOT Control 4.0");t.setTextSize(28);layout.addView(t);address=new EditText(this);address.setSingleLine(true);address.setHint("IP starego telefonu");address.setText(getPreferences(0).getString("ip",""));layout.addView(address);Button go=new Button(this);go.setText("Otwórz panel");go.setOnClickListener(v->{String ip=address.getText().toString().trim();if(!ip.matches("(?:192\\.168\\.|10\\.|172\\.(?:1[6-9]|2[0-9]|3[01])\\.)[0-9.]+")||!valid(ip)){address.setError("Wpisz lokalny adres IPv4 bez portu");return;}getPreferences(0).edit().putString("ip",ip).apply();open(ip);});layout.addView(go);}
 boolean valid(String ip){String[] a=ip.split("\\.");if(a.length!=4)return false;try{for(String s:a)if(Integer.parseInt(s)<0||Integer.parseInt(s)>255)return false;return true;}catch(Exception e){return false;}}
 void open(String ip){origin="http://"+ip+":8765";web=new WebView(this);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setAllowFileAccess(false);web.getSettings().setAllowContentAccess(false);web.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView w,WebResourceRequest r){return !r.getUrl().toString().startsWith(origin+"/");}});setContentView(web);getWindow().getDecorView().setSystemUiVisibility(5894);web.loadUrl(origin+"/");}
 @Override public void onBackPressed(){if(web!=null){getWindow().getDecorView().setSystemUiVisibility(0);setup();}else super.onBackPressed();}
}
