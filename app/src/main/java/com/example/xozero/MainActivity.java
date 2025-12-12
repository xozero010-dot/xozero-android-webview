package com.example.xozero;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private Button privacyPolicyButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // إخفاء شريط العنوان (ActionBar) لتبدو كشاشة تطبيق كاملة
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        webView = findViewById(R.id.webView);
        privacyPolicyButton = findViewById(R.id.privacyPolicyButton);

        // 1. إعدادات WebView لتبدو كتطبيق أصلي
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true); // تفعيل JavaScript
        webSettings.setDomStorageEnabled(true); // تفعيل تخزين DOM
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true);

        // 2. منع فتح الروابط في متصفح خارجي
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                // تحميل جميع الروابط داخل WebView نفسه
                view.loadUrl(url);
                return true;
            }
        });

        // 3. تحميل الرابط الرئيسي
        String mainUrl = getString(R.string.main_url);
        webView.loadUrl(mainUrl);

        // 4. إعداد زر سياسة الخصوصية
        privacyPolicyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String privacyPolicyUrl = getString(R.string.privacy_policy_url);
                // فتح رابط سياسة الخصوصية في متصفح خارجي (أو في WebView جديد إذا أردت)
                // هنا سنفتحه في متصفح خارجي ليكون واضحًا للمستخدم
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(privacyPolicyUrl));
                startActivity(browserIntent);
            }
        });
    }

    // 5. التعامل مع زر الرجوع (Back Button)
    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack(); // الرجوع في تاريخ WebView
        } else {
            super.onBackPressed(); // إغلاق التطبيق
        }
    }
}
