package com.personal.sdk.BrowserCustomTab;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CustomViewModel implements Serializable {
    String app_logo;
    String appopen_image;
    String banner_native_image;
    int c_id;
    String c_name;
    String c_url;
    String interstitial_image;
    String native_image;
    String small_native_image;

    public String getC_Name() {
        return this.c_name;
    }

    public String getC_appopen_image() {
        return this.appopen_image;
    }

    public int getC_id() {
        return this.c_id;
    }

    public String getC_url() {
        return this.c_url;
    }

    public String get_C_banner_image() {
        return this.banner_native_image;
    }

    public String get_C_interstitial_image() {
        return this.interstitial_image;
    }

    public String get_C_native_image() {
        return this.native_image;
    }

    public String get_C_small_native_image() {
        return this.small_native_image;
    }

    public String get_app_logo() {
        return this.app_logo;
    }

    public void setC_appopen_image(String str) {
        this.appopen_image = str;
    }

    public void setC_id(int i10) {
        this.c_id = i10;
    }

    public void setC_name(String str) {
        this.c_name = str;
    }

    public void setC_url(String str) {
        this.c_url = str;
    }

    public void set_C_banner_image(String str) {
        this.banner_native_image = str;
    }

    public void set_C_interstitial_image(String str) {
        this.interstitial_image = str;
    }

    public void set_C_native_image(String str) {
        this.native_image = str;
    }

    public void set_C_small_native_image(String str) {
        this.small_native_image = str;
    }

    public void set_app_logo(String str) {
        this.app_logo = str;
    }
}
