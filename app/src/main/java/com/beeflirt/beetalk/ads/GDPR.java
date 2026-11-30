package com.beeflirt.beetalk.ads;

import android.app.Activity;
import android.provider.Settings;
import android.util.Log;

import com.beeflirt.beetalk.BuildConfig;
import com.google.android.libraries.ads.mobile.sdk.MobileAds;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.ump.ConsentDebugSettings;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicBoolean;

public class GDPR {

    private static final String TAG = "GDPR";

    public static ConsentInformation consentInformation;
    public static ConsentDebugSettings debugSettings;
    public static ConsentRequestParameters params;
    private static final AtomicBoolean isMobileAdsInitializeCalled = new AtomicBoolean(false);
    private static volatile boolean adRequestsAllowed;

    public interface ConsentCallback {
        void onReady(boolean canRequestAds);
    }

    public static boolean canRequestAds() {
        return adRequestsAllowed;
    }

    /**
     * Jalankan GDPR consent untuk jaringan yang memerlukan AdMob UMP.
     * Dipanggil untuk mode: ADMOB, ADMOB_APPLOVIN, APPLOVIN_ADMOB (karena AdMob terlibat).
     * Mode APPLOVIN murni tidak memerlukan UMP karena AppLovin punya consent-nya sendiri via MAX SDK.
     */
    public static void loadGdpr(Activity activity, String selectAds, boolean childDirected) {
        loadGdpr(activity, selectAds, childDirected, null);
    }

    public static void loadGdpr(Activity activity, String selectAds, boolean childDirected, ConsentCallback callback) {
        switch (selectAds) {
            case "ADMOB":
            case "ADMOB_APPLOVIN":
            case "APPLOVIN_ADMOB":
                Log.d(TAG, "Requesting UMP consent for: " + selectAds);
                requestAdMobConsent(activity, childDirected, callback);
                break;
            case "APPLOVIN":
                adRequestsAllowed = true;
                Log.d(TAG, "AppLovin-only mode; UMP not required by current integration");
                if (callback != null) callback.onReady(true);
                break;
            default:
                adRequestsAllowed = false;
                Log.w(TAG, "Unknown ad mode: " + selectAds);
                if (callback != null) callback.onReady(false);
        }
    }

    private static void requestAdMobConsent(Activity activity, boolean childDirected, ConsentCallback callback) {
        if (BuildConfig.DEBUG) {
            String androidId = Settings.Secure.getString(
                    activity.getContentResolver(), Settings.Secure.ANDROID_ID);
            String deviceId = (androidId != null) ? md5(androidId).toUpperCase() : "";

            debugSettings = new ConsentDebugSettings.Builder(activity)
                    .setDebugGeography(ConsentDebugSettings.DebugGeography.DEBUG_GEOGRAPHY_DISABLED)
                    .addTestDeviceHashedId(deviceId)
                    .build();

            params = new ConsentRequestParameters.Builder()
                    .setConsentDebugSettings(debugSettings)
                    .setTagForUnderAgeOfConsent(childDirected)
                    .build();
        } else {
            params = new ConsentRequestParameters.Builder()
                    .setTagForUnderAgeOfConsent(childDirected)
                    .build();
        }

        consentInformation = UserMessagingPlatform.getConsentInformation(activity);

        consentInformation.requestConsentInfoUpdate(
                activity,
                params,
                // Success: info consent berhasil diambil
                () -> {
                    UserMessagingPlatform.loadAndShowConsentFormIfRequired(
                            activity,
                            loadAndShowError -> {
                                if (loadAndShowError != null) {
                                    // Log error tapi tetap lanjutkan jika memungkinkan
                                    Log.w(TAG, "Consent form error: " + loadAndShowError.getMessage()
                                            + " (code: " + loadAndShowError.getErrorCode() + ")");
                                }
                                boolean allowed = consentInformation.canRequestAds();
                                adRequestsAllowed = allowed;
                                if (allowed) {
                                    Log.d(TAG, "Consent state allows ads; initializing MobileAds");
                                    initializeMobileAdsSdk(activity);
                                } else {
                                    Log.d(TAG, "Consent state does not allow ads");
                                }
                                if (callback != null) callback.onReady(allowed);
                            }
                    );
                },
                // Failure: gagal mendapatkan info consent
                requestConsentError -> {
                    Log.e(TAG, "Gagal mengambil consent info: " + requestConsentError.getMessage()
                            + " (code: " + requestConsentError.getErrorCode() + ")");
                    boolean allowed = consentInformation.canRequestAds();
                    adRequestsAllowed = allowed;
                    if (allowed) {
                        Log.d(TAG, "Consent request failed but canRequestAds=true; initializing MobileAds");
                        initializeMobileAdsSdk(activity);
                    }
                    if (callback != null) callback.onReady(allowed);
                }
        );

        if (consentInformation.canRequestAds()) {
            adRequestsAllowed = true;
            Log.d(TAG, "Pre-existing consent available; initializing MobileAds");
            initializeMobileAdsSdk(activity);
        }
    }

    private static void initializeMobileAdsSdk(Activity activity) {
        if (isMobileAdsInitializeCalled.getAndSet(true)) {
            Log.d(TAG, "MobileAds sudah diinisialisasi sebelumnya, skip");
            return;
        }
        Log.d(TAG, "Menginisialisasi MobileAds...");
        new Thread(() -> MobileAds.initialize(activity,
                new InitializationConfig.Builder(activity.getString(com.beeflirt.beetalk.R.string.admob_app_id)).build(),
                initializationStatus -> Log.d(TAG, "MobileAds initialized: " + initializationStatus.getAdapterStatusMap())
        )).start();
    }

    /**
     * Hash MD5 untuk device ID (digunakan saat debug mode).
     * Mengembalikan string kosong jika input null atau hashing gagal.
     */
    public static String md5(final String s) {
        if (s == null) return "";
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            digest.update(s.getBytes());
            byte[] messageDigest = digest.digest();

            StringBuilder hexString = new StringBuilder(); // StringBuilder lebih efisien dari StringBuffer
            for (byte b : messageDigest) {
                String h = Integer.toHexString(0xFF & b);
                while (h.length() < 2) h = "0" + h;
                hexString.append(h);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            Log.e(TAG, "MD5 tidak tersedia: " + e.getMessage());
            return "";
        }
    }
}
