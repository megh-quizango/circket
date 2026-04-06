package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Format {

    @SerializedName("AssociatedMatchType")
    @Expose
    private String associatedMatchType;

    @SerializedName("DisplayName")
    @Expose
    private String displayName;

    @SerializedName("SeriesFormatName")
    @Expose
    private String seriesFormatName;

    public String getAssociatedMatchType() {
        return this.associatedMatchType;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getSeriesFormatName() {
        return this.seriesFormatName;
    }

    public void setAssociatedMatchType(String str) {
        this.associatedMatchType = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setSeriesFormatName(String str) {
        this.seriesFormatName = str;
    }
}
