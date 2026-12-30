package tr.sahabe.atlasi;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/** Uygulamanın tek ekranı: assets içindeki sayfayı internetsiz gösterir. */
public class MainActivity extends Activity {
    private WebView web;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(0xFF07444C);
        getWindow().setNavigationBarColor(0xFF0A5660);
        web = new WebView(this);
        web.setBackgroundColor(0xFF0A5660);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true); // sayfa kendi paketimizden gelir
        s.setDomStorageEnabled(true); // okunanlar ve favoriler cihazda saklanır
        web.setWebViewClient(new WebViewClient() {
            @Override
            @SuppressWarnings("deprecation")
            public boolean shouldOverrideUrlLoading(WebView v, String url) {
                if (url.startsWith("file:///android_asset/")) return false;
                try { // kaynak bağlantılarını telefonun tarayıcısında aç
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
                } catch (ActivityNotFoundException e) {
                    // tarayıcı yoksa bir şey yapma
                }
                return true;
            }
        });
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html#" + (dark(getResources().getConfiguration()) ? "dark" : "light"));
    }

    private static boolean dark(Configuration c) {
        return (c.uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
    }

    @Override
    public void onConfigurationChanged(Configuration c) {
        super.onConfigurationChanged(c);
        web.evaluateJavascript("document.documentElement.dataset.theme='" + (dark(c) ? "dark" : "light") + "'", null);
    }

    @Override
    public void onBackPressed() {
        web.evaluateJavascript("window.appBack?appBack():false", new ValueCallback<String>() {
            @Override
            public void onReceiveValue(String handled) {
                if (!"true".equals(handled)) finish();
            }
        });
    }

    @Override
    protected void onDestroy() {
        web.destroy();
        super.onDestroy();
    }
}
