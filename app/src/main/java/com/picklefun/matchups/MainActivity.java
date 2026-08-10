package com.picklefun.matchups;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * Single-screen WebView host for Pickle Fun Matchups.
 *
 * The whole app is the bundled HTML at assets/index.html. This Activity just
 * gives it a full-screen WebView with JavaScript, DOM storage (for the app's
 * autosave), audio playback without a user-gesture, and — crucially for the
 * "Announcement" feature — permission to capture the microphone so the page's
 * getUserMedia() call succeeds and can be routed to a Bluetooth speaker.
 */
public class MainActivity extends Activity {

    private WebView webView;
    private static final int REQ_MIC = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);                    // localStorage autosave
        settings.setMediaPlaybackRequiresUserGesture(false);    // let audio/mic start
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);

        webView.setWebViewClient(new WebViewClient());

        // Grant in-page media permission requests (this is what unlocks
        // getUserMedia({audio:...}) inside a WebView).
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onPermissionRequest(final PermissionRequest request) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        request.grant(request.getResources());
                    }
                });
            }
        });

        // Ask the OS for the runtime microphone permission up front.
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{ Manifest.permission.RECORD_AUDIO }, REQ_MIC);
        }

        webView.loadUrl("file:///android_asset/index.html");
    }

    // Let the hardware back button navigate WebView history before exiting.
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK && webView != null && webView.canGoBack()) {
            webView.goBack();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}
