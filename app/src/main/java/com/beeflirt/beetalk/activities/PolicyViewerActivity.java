package com.beeflirt.beetalk.activities;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import androidx.appcompat.widget.Toolbar;

import com.beeflirt.beetalk.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public class PolicyViewerActivity extends BaseActivity {

    public static final String EXTRA_POLICY_TYPE = "policy_type";
    public static final String POLICY_TYPE_PRIVACY = "privacy";
    public static final String POLICY_TYPE_TERMS = "terms";

    private WebView webView;
    private TextView toolbarTitle;
    private TextView toolbarSubtitle;
    private LinearProgressIndicator progressBar;
    private MaterialButton btnClose;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_policy_viewer);

        // Initialize views
        Toolbar toolbar = findViewById(R.id.toolbar);
        toolbarTitle = findViewById(R.id.toolbar_title);
        toolbarSubtitle = findViewById(R.id.toolbar_subtitle);
        progressBar = findViewById(R.id.progressBar);
        btnClose = findViewById(R.id.btnClose);
        webView = findViewById(R.id.webview);

        // Setup toolbar
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        toolbar.setNavigationOnClickListener(v -> finish());

        if (btnClose != null) {
            btnClose.setOnClickListener(v -> finish());
        }

        // Get policy type from intent
        String policyType = getIntent().getStringExtra(EXTRA_POLICY_TYPE);

        // Load appropriate policy
        if (POLICY_TYPE_PRIVACY.equals(policyType)) {
            toolbarTitle.setText("Privacy Policy");
            if (toolbarSubtitle != null) {
                toolbarSubtitle.setText("BeeTalk Lite • Data & Privacy");
            }
            loadPrivacyPolicy();
        } else if (POLICY_TYPE_TERMS.equals(policyType)) {
            toolbarTitle.setText("Terms of Service");
            if (toolbarSubtitle != null) {
                toolbarSubtitle.setText("BeeTalk Lite • Terms & Rules");
            }
            loadTermsOfService();
        }

        // Configure WebView
        webView.getSettings().setJavaScriptEnabled(false);
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);
        webView.setBackgroundColor(0x00000000);

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (progressBar != null) {
                    if (newProgress < 100) {
                        progressBar.setVisibility(View.VISIBLE);
                        progressBar.setProgress(newProgress);
                    } else {
                        progressBar.setVisibility(View.GONE);
                    }
                }
            }
        });

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                if (progressBar != null) {
                    progressBar.setVisibility(View.GONE);
                }
            }
        });
    }

    private void loadPrivacyPolicy() {
        webView.loadUrl("file:///android_asset/privacy_policy.html");
    }

    private void loadTermsOfService() {
        webView.loadUrl("file:///android_asset/terms_of_service.html");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
