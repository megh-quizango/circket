package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.series;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class TourCompetition implements Serializable {

    @SerializedName("BannerImageUrl")
    @Expose
    private String bannerImageUrl;

    @SerializedName("DrinksNotificationEnabled")
    @Expose
    private Boolean drinksNotificationEnabled;

    @SerializedName("EndDateTime")
    @Expose
    private String endDateTime;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("ImageUrl")
    @Expose
    private String imageUrl;

    @SerializedName("IsPublished")
    @Expose
    private Boolean isPublished;

    @SerializedName("IsWomensCompetition")
    @Expose
    private Boolean isWomensCompetition;

    @SerializedName("Name")
    @Expose
    private String name;

    @SerializedName("Order")
    @Expose
    private Integer order;

    @SerializedName("RelatedSeriesIds")
    @Expose
    private String relatedSeriesIds;

    @SerializedName("SitecoreId")
    @Expose
    private String sitecoreId;

    @SerializedName("StartDateTime")
    @Expose
    private String startDateTime;

    @SerializedName("StatisticsProvider")
    @Expose
    private String statisticsProvider;

    @SerializedName("ThemeUrl")
    @Expose
    private String themeUrl;

    @SerializedName("TwitterHandle")
    @Expose
    private String twitterHandle;

    @SerializedName("Url")
    @Expose
    private String url;

    @SerializedName("ViewerVerdict")
    @Expose
    private Boolean viewerVerdict;

    public String getBannerImageUrl() {
        return this.bannerImageUrl;
    }

    public Boolean getDrinksNotificationEnabled() {
        return this.drinksNotificationEnabled;
    }

    public String getEndDateTime() {
        return this.endDateTime;
    }

    public Integer getId() {
        return this.id;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public Boolean getIsPublished() {
        return this.isPublished;
    }

    public Boolean getIsWomensCompetition() {
        return this.isWomensCompetition;
    }

    public String getName() {
        return this.name;
    }

    public Integer getOrder() {
        return this.order;
    }

    public String getRelatedSeriesIds() {
        return this.relatedSeriesIds;
    }

    public String getSitecoreId() {
        return this.sitecoreId;
    }

    public String getStartDateTime() {
        return this.startDateTime;
    }

    public String getStatisticsProvider() {
        return this.statisticsProvider;
    }

    public String getThemeUrl() {
        return this.themeUrl;
    }

    public String getTwitterHandle() {
        return this.twitterHandle;
    }

    public String getUrl() {
        return this.url;
    }

    public Boolean getViewerVerdict() {
        return this.viewerVerdict;
    }

    public void setBannerImageUrl(String str) {
        this.bannerImageUrl = str;
    }

    public void setDrinksNotificationEnabled(Boolean bool) {
        this.drinksNotificationEnabled = bool;
    }

    public void setEndDateTime(String str) {
        this.endDateTime = str;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setIsPublished(Boolean bool) {
        this.isPublished = bool;
    }

    public void setIsWomensCompetition(Boolean bool) {
        this.isWomensCompetition = bool;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrder(Integer num) {
        this.order = num;
    }

    public void setRelatedSeriesIds(String str) {
        this.relatedSeriesIds = str;
    }

    public void setSitecoreId(String str) {
        this.sitecoreId = str;
    }

    public void setStartDateTime(String str) {
        this.startDateTime = str;
    }

    public void setStatisticsProvider(String str) {
        this.statisticsProvider = str;
    }

    public void setThemeUrl(String str) {
        this.themeUrl = str;
    }

    public void setTwitterHandle(String str) {
        this.twitterHandle = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setViewerVerdict(Boolean bool) {
        this.viewerVerdict = bool;
    }
}
