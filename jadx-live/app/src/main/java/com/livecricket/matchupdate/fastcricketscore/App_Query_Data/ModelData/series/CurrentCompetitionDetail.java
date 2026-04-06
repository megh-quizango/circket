package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.series;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CurrentCompetitionDetail {

    @SerializedName("BannerUrl")
    @Expose
    private String bannerUrl;

    @SerializedName("CompetitionId")
    @Expose
    private Integer competitionId;

    @SerializedName("EndDateTime")
    @Expose
    private String endDateTime;

    @SerializedName("IsTour")
    @Expose
    private boolean isTour;

    @SerializedName("LogoUrl")
    @Expose
    private String logoUrl;

    @SerializedName("Name")
    @Expose
    private String name;

    @SerializedName("Order")
    @Expose
    private Integer order;

    @SerializedName("SeriesUrl")
    @Expose
    private String seriesUrl;

    @SerializedName("StartDateTime")
    @Expose
    private String startDateTime;

    @SerializedName("TourId")
    @Expose
    private Integer tourId;

    @SerializedName("Formats")
    @Expose
    private ArrayList<Format> formats = null;

    @SerializedName("TourCompetitions")
    @Expose
    private ArrayList<TourCompetition> tourCompetitions = null;

    public String getBannerUrl() {
        return this.bannerUrl;
    }

    public Integer getCompetitionId() {
        return this.competitionId;
    }

    public String getEndDateTime() {
        return this.endDateTime;
    }

    public ArrayList<Format> getFormats() {
        return this.formats;
    }

    public boolean getIsTour() {
        return this.isTour;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getName() {
        return this.name;
    }

    public Integer getOrder() {
        return this.order;
    }

    public String getSeriesUrl() {
        return this.seriesUrl;
    }

    public String getStartDateTime() {
        return this.startDateTime;
    }

    public ArrayList<TourCompetition> getTourCompetitions() {
        return this.tourCompetitions;
    }

    public Integer getTourId() {
        return this.tourId;
    }

    public void setBannerUrl(String str) {
        this.bannerUrl = str;
    }

    public void setCompetitionId(Integer num) {
        this.competitionId = num;
    }

    public void setEndDateTime(String str) {
        this.endDateTime = str;
    }

    public void setFormats(ArrayList<Format> arrayList) {
        this.formats = arrayList;
    }

    public void setIsTour(boolean z10) {
        this.isTour = z10;
    }

    public void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrder(Integer num) {
        this.order = num;
    }

    public void setSeriesUrl(String str) {
        this.seriesUrl = str;
    }

    public void setStartDateTime(String str) {
        this.startDateTime = str;
    }

    public void setTourCompetitions(ArrayList<TourCompetition> arrayList) {
        this.tourCompetitions = arrayList;
    }

    public void setTourId(Integer num) {
        this.tourId = num;
    }
}
