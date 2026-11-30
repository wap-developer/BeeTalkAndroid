package com.beeflirt.beetalk.ads;


import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.beeflirt.beetalk.R;
import com.beeflirt.beetalk.adsconfig.SettingAds;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;

public class SmallBanner {

    private static final String TAG = "SmallBanner";
    public static boolean isAdMobLoaded = false;
    public static MaxAdView adViewMax;
    public static AdView adViewAdmob;


    public static void ApplovinMax(Activity activity, RelativeLayout layAds, String idBanner, String placement) {
        Log.d(TAG, "Loading AppLovin banner...");

        adViewMax = new MaxAdView(idBanner, activity);
        final MaxAdView currentAdView = adViewMax;
        adViewMax.setListener(new MaxAdViewAdListener() {
            @Override
            public void onAdExpanded(@NonNull MaxAd maxAd) {
                // Ad expanded to fullscreen, no action needed here
            }

            @Override
            public void onAdCollapsed(@NonNull MaxAd maxAd) {

            }

            @Override
            public void onAdLoaded(@NonNull MaxAd maxAd) {
                Log.d(TAG, "onAdLoaded: " + maxAd);
                // Banner sudah attached sebelum loadAd(), cukup pastikan visible
                if (currentAdView != null) {
                    currentAdView.setVisibility(android.view.View.VISIBLE);
                }
            }

            @Override
            public void onAdDisplayed(@NonNull MaxAd maxAd) {

            }

            @Override
            public void onAdHidden(@NonNull MaxAd maxAd) {

            }

            @Override
            public void onAdClicked(@NonNull MaxAd maxAd) {

            }

            @Override
            public void onAdLoadFailed(@NonNull String s, @NonNull MaxError maxError) {
                Log.d(TAG, "onAdLoadFailed: " + maxError);
                // Retry setelah 5 detik jika view masih aktif dan belum diganti
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    if (!activity.isFinishing() && !activity.isDestroyed() && currentAdView != null && currentAdView == adViewMax) {
                        if (SettingAds.isPlacementEnabled(placement, SettingAds.NETWORK_APPLOVIN)) {
                            currentAdView.loadAd();
                        }
                    }
                }, 5000);
            }

            @Override
            public void onAdDisplayFailed(@NonNull MaxAd maxAd, @NonNull MaxError maxError) {
                Log.d(TAG, "onAdDisplayFailed: " + maxError);
            }
        });

        // Set background color for banners to be fully functional
        adViewMax.setBackgroundColor(android.graphics.Color.TRANSPARENT);

        // Attach the MAX view at same centered size as banner container.
        int width = ViewGroup.LayoutParams.MATCH_PARENT;
        int heightPx = activity.getResources().getDimensionPixelSize(R.dimen.banner_height);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, heightPx);
        layoutParams.addRule(RelativeLayout.CENTER_IN_PARENT);
        adViewMax.setLayoutParams(layoutParams);
        adViewMax.setVisibility(android.view.View.GONE); // sembunyikan dulu
        if (layAds != null) {
            layAds.setVisibility(android.view.View.VISIBLE);
            layAds.removeAllViews();
            layAds.addView(adViewMax);
        }

        // Load ad
        adViewMax.loadAd();
    }

    public static void Admob(Activity activity, RelativeLayout layAds, String idBanner) {
        if (idBanner == null || idBanner.trim().isEmpty()) {
            idBanner = SettingAds.ADMOB_BANNER;
        }

        adViewAdmob = new AdView(activity);
        final AdView currentAdView = adViewAdmob;
        AdSize adSize = getAdSize(activity);
        BannerAdRequest adRequest = new BannerAdRequest.Builder(idBanner, adSize).build();
        final AdLoadCallback<BannerAd> callback = new AdLoadCallback<BannerAd>() {
            @Override
            public void onAdLoaded(@NonNull BannerAd ad) {
                Log.d(TAG, "AdMob banner loaded successfully");
                isAdMobLoaded = true;
                ad.setAdEventCallback(new BannerAdEventCallback() {});
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                Log.e(TAG, "AdMob banner failed: " + error.getMessage());
                isAdMobLoaded = false;
                new Handler(Looper.getMainLooper()).postDelayed(() -> {
                    if (!activity.isFinishing() && !activity.isDestroyed() && currentAdView == adViewAdmob) {
                        currentAdView.loadAd(adRequest, this);
                    }
                }, 3000);
            }
        };

        if (layAds != null) {
            layAds.setVisibility(android.view.View.VISIBLE);
            layAds.removeAllViews();
            layAds.addView(adViewAdmob, new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, adSize.getHeightInPixels(activity)));
        }

        adViewAdmob.loadAd(adRequest, callback);
    }

    /**
     * AppLovin sebagai PRIMARY, AdMob sebagai BACKUP.
     * Jika AppLovin gagal load → otomatis load AdMob.
     * SELECT_MAIN_ADS = "APPLOVIN_ADMOB"
     */
    public static void ApplovinMaxWithAdmobBackup(Activity activity, RelativeLayout layAds,
                                                   String idApplovin, String idAdmobBackup, String placement) {
        Log.d(TAG, "Loading AppLovin (primary) | AdMob (backup)...");

        adViewMax = new MaxAdView(idApplovin, activity);
        final MaxAdView currentAdView = adViewMax;
        adViewMax.setListener(new MaxAdViewAdListener() {
            @Override public void onAdExpanded(@NonNull MaxAd maxAd) {}
            @Override public void onAdCollapsed(@NonNull MaxAd maxAd) {}
            @Override public void onAdDisplayed(@NonNull MaxAd maxAd) {}
            @Override public void onAdHidden(@NonNull MaxAd maxAd) {}
            @Override public void onAdClicked(@NonNull MaxAd maxAd) {}

            @Override
            public void onAdLoaded(@NonNull MaxAd maxAd) {
                Log.d(TAG, "AppLovin (primary) loaded ✓");
                if (currentAdView != null) {
                    currentAdView.setVisibility(android.view.View.VISIBLE);
                }
            }

            @Override
            public void onAdLoadFailed(@NonNull String s, @NonNull MaxError maxError) {
                Log.w(TAG, "AppLovin (primary) gagal → fallback ke AdMob. Error: " + maxError);
                // Bersihkan AppLovin yang gagal
                if (currentAdView != null) {
                    currentAdView.destroy();
                }
                if (adViewMax == currentAdView) {
                    adViewMax = null;
                }
                // Fallback ke AdMob (satu kali, tanpa rekursif)
                if (!activity.isFinishing() && !activity.isDestroyed()
                        && SettingAds.isPlacementEnabled(placement, SettingAds.NETWORK_ADMOB)) {
                    Admob(activity, layAds, idAdmobBackup);
                }
            }

            @Override
            public void onAdDisplayFailed(@NonNull MaxAd maxAd, @NonNull MaxError maxError) {
                Log.d(TAG, "onAdDisplayFailed: " + maxError);
            }
        });

        adViewMax.setBackgroundColor(android.graphics.Color.TRANSPARENT);

        int width = ViewGroup.LayoutParams.MATCH_PARENT;
        int heightPx = activity.getResources().getDimensionPixelSize(R.dimen.banner_height);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, heightPx);
        layoutParams.addRule(RelativeLayout.CENTER_IN_PARENT);
        adViewMax.setLayoutParams(layoutParams);
        adViewMax.setVisibility(android.view.View.GONE);
        if (layAds != null) {
            layAds.removeAllViews();
            layAds.addView(adViewMax);
        }

        adViewMax.loadAd();
    }

    /**
     * AdMob sebagai PRIMARY, AppLovin sebagai BACKUP.
     * Jika AdMob gagal load → otomatis load AppLovin.
     * SELECT_MAIN_ADS = "ADMOB_APPLOVIN"
     */
    public static void AdmobWithApplovinBackup(Activity activity, RelativeLayout layAds,
                                                String idAdmob, String idApplovinBackup, String placement) {
        if (idAdmob == null || idAdmob.trim().isEmpty()) {
            idAdmob = SettingAds.ADMOB_BANNER;
        }

        Log.d(TAG, "Loading AdMob (primary) | AppLovin (backup)...");

        adViewAdmob = new AdView(activity);
        final AdView currentAdView = adViewAdmob;
        AdSize adSize = getAdSize(activity);
        BannerAdRequest adRequest = new BannerAdRequest.Builder(idAdmob, adSize).build();
        final AdLoadCallback<BannerAd> callback = new AdLoadCallback<BannerAd>() {
            @Override
            public void onAdLoaded(@NonNull BannerAd ad) {
                Log.d(TAG, "AdMob (primary) loaded ✓");
                isAdMobLoaded = true;
                ad.setAdEventCallback(new BannerAdEventCallback() {});
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                Log.w(TAG, "AdMob (primary) gagal → fallback ke AppLovin. Error: " + error.getMessage());
                isAdMobLoaded = false;
                currentAdView.destroy();
                if (adViewAdmob == currentAdView) adViewAdmob = null;
                if (!activity.isFinishing() && !activity.isDestroyed()
                        && SettingAds.isPlacementEnabled(placement, SettingAds.NETWORK_APPLOVIN)) {
                    ApplovinMax(activity, layAds, idApplovinBackup, placement);
                }
            }
        };

        if (layAds != null) {
            layAds.setVisibility(android.view.View.VISIBLE);
            layAds.removeAllViews();
            layAds.addView(adViewAdmob, new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, adSize.getHeightInPixels(activity)));
        }
        adViewAdmob.loadAd(adRequest, callback);
    }

    // Method ini tidak lagi digunakan karena adViewMax sudah di-attach sebelum loadAd()
    // Visibility diatur langsung di onAdLoaded
    private static void showAppLovinBanner(RelativeLayout layads, Activity activity) {
        if (layads != null && adViewMax != null) {
            adViewMax.setVisibility(android.view.View.VISIBLE);
        }
    }

    private static AdSize getAdSize(Activity activity) {
        int adWidthDp;

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // API 30+: gunakan WindowMetrics (tidak deprecated)
            android.graphics.Rect bounds = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
            android.view.WindowInsets windowInsets = activity.getWindowManager()
                    .getCurrentWindowMetrics().getWindowInsets();
            android.graphics.Insets insets = windowInsets.getInsetsIgnoringVisibility(
                    android.view.WindowInsets.Type.systemBars());
            int adWidthPx = bounds.width() - insets.left - insets.right;
            adWidthDp = (int) (adWidthPx / activity.getResources().getDisplayMetrics().density);
        } else {
            // API < 30: fallback dengan DisplayMetrics
            DisplayMetrics outMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(outMetrics);
            adWidthDp = (int) (outMetrics.widthPixels / outMetrics.density);
        }

        if (adWidthDp <= 0) {
            return AdSize.BANNER;
        }

        // AnchoredAdaptiveBanner = ukuran adaptif untuk banner tetap (bukan scrollable)
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(activity, adWidthDp);
    }

}
