package com.livecricket.matchupdate.fastcricketscore.SplashExit.X_Utils;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class AppSharedPref {
    private static SharedPreferences mSharedPref;

    private AppSharedPref() {
    }

    public static void clearPreference(Context context) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            sharedPreferences.edit().clear().apply();
        }
    }

    public static boolean getBoolean(String str, boolean z10) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean(str, z10);
        }
        return false;
    }

    public static float getFloat(String str, float f) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            return sharedPreferences.getFloat(str, f);
        }
        return 0.0f;
    }

    public static Integer getInteger(String str, int i10) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            return Integer.valueOf(sharedPreferences.getInt(str, i10));
        }
        return 0;
    }

    public static long getLong(String str, long j10) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            return sharedPreferences.getLong(str, j10);
        }
        return 0L;
    }

    public static String getString(String str, String str2) {
        SharedPreferences sharedPreferences = mSharedPref;
        return sharedPreferences != null ? sharedPreferences.getString(str, str2) : "";
    }

    public static void init(Context context) {
        if (mSharedPref == null) {
            mSharedPref = context.getSharedPreferences(context.getPackageName(), 0);
        }
    }

    public static void putBoolean(String str, boolean z10) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(str, z10);
            editorEdit.apply();
        }
    }

    public static void putFloat(String str, float f) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putFloat(str, f);
            editorEdit.apply();
        }
    }

    public static void putInteger(String str, Integer num) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt(str, num.intValue());
            editorEdit.apply();
        }
    }

    public static void putLong(String str, long j10) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putLong(str, j10);
            editorEdit.apply();
        }
    }

    public static void putString(String str, String str2) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        }
    }

    public static void removePreference(String str) {
        SharedPreferences sharedPreferences = mSharedPref;
        if (sharedPreferences != null) {
            sharedPreferences.edit().remove(str).apply();
        }
    }
}
