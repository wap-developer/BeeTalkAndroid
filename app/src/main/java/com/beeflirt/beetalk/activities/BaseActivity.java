package com.beeflirt.beetalk.activities;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;

import android.view.View;
import android.view.ViewGroup;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.beeflirt.beetalk.R;
import com.beeflirt.beetalk.utils.LocaleHelper;

public class BaseActivity extends AppCompatActivity {
    
    // Set to false if an activity wants the content to go below the status bar (e.g. Splash, Login)
    protected boolean applyTopInset = true;
    // Set to false if an activity handles bottom navigation bar inset on its own (e.g. MainActivity with BottomNavigationView)
    protected boolean applyBottomInset = true;
    // Set to true for activities that need keyboard-aware padding (e.g. ChatActivity)
    protected boolean applyImeInset = false;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        getDelegate().setLocalNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        // Mengaktifkan tampilan Edge-to-Edge modern secara global dengan memaksa Light SystemBarStyle
        EdgeToEdge.enable(
                this,
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        );
        // Pastikan window background selalu putih dan Force Dark dimatikan di Android 10-15+
        getWindow().setBackgroundDrawable(new ColorDrawable(Color.WHITE));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            getWindow().getDecorView().setForceDarkAllowed(false);
        }
    }

    @Override
    public void applyOverrideConfiguration(@Nullable Configuration overrideConfiguration) {
        if (overrideConfiguration != null) {
            overrideConfiguration.uiMode = (overrideConfiguration.uiMode & ~Configuration.UI_MODE_NIGHT_MASK)
                    | Configuration.UI_MODE_NIGHT_NO;
        }
        super.applyOverrideConfiguration(overrideConfiguration);
    }

    @Override
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        newConfig.uiMode = (newConfig.uiMode & ~Configuration.UI_MODE_NIGHT_MASK)
                | Configuration.UI_MODE_NIGHT_NO;
        super.onConfigurationChanged(newConfig);
    }

    @Override
    public void setContentView(int layoutResID) {
        super.setContentView(layoutResID);
        setupEdgeToEdgeInsets();
    }

    @Override
    public void setContentView(View view) {
        super.setContentView(view);
        setupEdgeToEdgeInsets();
    }

    @Override
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        super.setContentView(view, params);
        setupEdgeToEdgeInsets();
    }

    private void setupEdgeToEdgeInsets() {
        View rootView = findViewById(android.R.id.content);
        if (rootView != null && rootView instanceof ViewGroup) {
            View child = ((ViewGroup) rootView).getChildAt(0);
            if (child != null) {
                ViewCompat.setOnApplyWindowInsetsListener(child, (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    int bottomPadding = applyBottomInset ? systemBars.bottom : 0;

                    // Jika activity butuh keyboard-aware, tambahkan IME inset
                    if (applyImeInset) {
                        Insets imeInsets = insets.getInsets(WindowInsetsCompat.Type.ime());
                        bottomPadding = Math.max(bottomPadding, imeInsets.bottom);
                    }

                    v.setPadding(
                            systemBars.left,
                            applyTopInset ? systemBars.top : 0,
                            systemBars.right,
                            bottomPadding
                    );
                    return insets;
                });
            }
        }
    }

    @Override
    public void startActivity(Intent intent) {
        super.startActivity(intent);
        overridePendingTransition(R.anim.activity_open_enter, R.anim.activity_open_exit);
    }

    @Override
    public void startActivity(Intent intent, @Nullable Bundle options) {
        super.startActivity(intent, options);
        overridePendingTransition(R.anim.activity_open_enter, R.anim.activity_open_exit);
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.activity_close_enter, R.anim.activity_close_exit);
    }

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.onAttach(newBase));
    }
}
