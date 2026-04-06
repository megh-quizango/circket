package com.livecricket.matchupdate.fastcricketscore.Models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class UrlModel implements Parcelable {
    public static final Parcelable.Creator<UrlModel> CREATOR = new Parcelable.Creator<UrlModel>() { // from class: com.livecricket.matchupdate.fastcricketscore.Models.UrlModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UrlModel createFromParcel(Parcel parcel) {
            return new UrlModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public UrlModel[] newArray(int i10) {
            return new UrlModel[i10];
        }
    };
    private String banner;
    private String hide_logo;
    private String hide_logo_bottom;
    private boolean isRedirect;
    private String link;
    private String name;
    private String web;

    public UrlModel() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBanner() {
        return this.banner;
    }

    public String getHideBottomLogo() {
        return this.hide_logo_bottom;
    }

    public String getHideLogo() {
        return this.hide_logo;
    }

    public String getLink() {
        return this.link;
    }

    public String getName() {
        return this.name;
    }

    public String getWeb() {
        return this.web;
    }

    public boolean isRedirect() {
        return this.isRedirect;
    }

    public void setBanner(String str) {
        this.banner = str;
    }

    public void setHideBottomLogo(String str) {
        this.hide_logo_bottom = str;
    }

    public void setHideLogo(String str) {
        this.hide_logo = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRedirect(boolean z10) {
        this.isRedirect = z10;
    }

    public void setWeb(String str) {
        this.web = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.banner);
        parcel.writeByte(this.isRedirect ? (byte) 1 : (byte) 0);
        parcel.writeString(this.link);
        parcel.writeString(this.name);
        parcel.writeString(this.web);
        parcel.writeString(this.hide_logo);
        parcel.writeString(this.hide_logo_bottom);
    }

    public UrlModel(Parcel parcel) {
        this.banner = parcel.readString();
        this.isRedirect = parcel.readByte() != 0;
        this.link = parcel.readString();
        this.name = parcel.readString();
        this.web = parcel.readString();
        this.hide_logo = parcel.readString();
        this.hide_logo_bottom = parcel.readString();
    }
}
