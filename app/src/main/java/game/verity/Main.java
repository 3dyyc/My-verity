package game.verity;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
public class Main extends Activity {
 WebView w;
 public class Storage {
 @android.webkit.JavascriptInterface public String load(){return getSharedPreferences("verity",0).getString("state","");}
 @android.webkit.JavascriptInterface public void save(String value){getSharedPreferences("verity",0).edit().putString("state",value).commit();}
 }
 public void onCreate(Bundle b){super.onCreate(b);setVolumeControlStream(android.media.AudioManager.STREAM_MUSIC);w=new WebView(this);w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);w.getSettings().setMediaPlaybackRequiresUserGesture(false);w.addJavascriptInterface(new Storage(),"NativeSave");setContentView(w);w.loadUrl("file:///android_asset/index.html");}
 public void onBackPressed(){w.evaluateJavascript("back()",v->{if(!"true".equals(v))super.onBackPressed();});}
}