package game.verity;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
public class Main extends Activity {
 WebView w;
 public void onCreate(Bundle b){super.onCreate(b);w=new WebView(this);w.getSettings().setJavaScriptEnabled(true);w.getSettings().setDomStorageEnabled(true);setContentView(w);w.loadUrl("file:///android_asset/index.html");}
 public void onBackPressed(){w.evaluateJavascript("back()",v->{if(!"true".equals(v))super.onBackPressed();});}
}