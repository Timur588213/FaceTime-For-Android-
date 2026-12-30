package com.push.facetimeforandroid;

import android.Manifest;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.widget.*;
import android.graphics.Color;

public class MainActivity extends Activity {
    private WebView web;
    private EditText linkInput;
    private static final String HOME = "https://facetime.apple.com/";

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("FaceTime For Android");
        title.setTextSize(22);
        title.setTextColor(Color.rgb(25, 35, 30));
        title.setPadding(20, 20, 20, 8);
        title.setTypeface(null, 1);
        page.addView(title);

        TextView hint = new TextView(this);
        hint.setText("Вставь ссылку-приглашение FaceTime от пользователя iPhone:");
        hint.setTextSize(15);
        hint.setTextColor(Color.DKGRAY);
        hint.setPadding(20, 4, 20, 8);
        page.addView(hint);

        linkInput = new EditText(this);
        linkInput.setSingleLine(true);
        linkInput.setHint("https://facetime.apple.com/…");
        linkInput.setInputType(android.text.InputType.TYPE_TEXT_VARIATION_URI);
        linkInput.setPadding(16, 8, 16, 8);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(20, 0, 20, 8);
        page.addView(linkInput, lp);

        Button join = new Button(this);
        join.setText("Открыть звонок FaceTime");
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, -2);
        bp.setMargins(20, 0, 20, 12);
        page.addView(join, bp);

        web = new WebView(this);
        web.setBackgroundColor(Color.WHITE);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        web.setWebChromeClient(new WebChromeClient() {
            @Override public void onPermissionRequest(PermissionRequest request) {
                runOnUiThread(() -> {
                    String host = request.getOrigin().getHost();
                    if ("facetime.apple.com".equals(host)) {
                        request.grant(request.getResources());
                    } else {
                        request.deny();
                    }
                });
            }
        });
        web.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String u = request.getUrl().toString();
                return !u.startsWith("https://facetime.apple.com/");
            }
        });
        page.addView(web, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(page);

        join.setOnClickListener(v -> openEnteredLink());
        web.loadUrl(HOME);
    }

    private void openEnteredLink() {
        String u = linkInput.getText().toString().trim();
        if (u.isEmpty()) { web.loadUrl(HOME); return; }
        if (!u.startsWith("https://facetime.apple.com/")) {
            Toast.makeText(this, "Нужна ссылка FaceTime от пользователя iPhone", Toast.LENGTH_LONG).show();
            return;
        }
        web.loadUrl(u);
    }

    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
