package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Video {

    @SerializedName("Duration")
    @Expose
    private String duration;

    @SerializedName("Economics")
    @Expose
    private String economics;

    @SerializedName("PublishedDate")
    @Expose
    private String publishedDate;

    @SerializedName("ThumbnailUrl")
    @Expose
    private String thumbnailUrl;

    @SerializedName("Title")
    @Expose
    private String title;

    @SerializedName("VideoId")
    @Expose
    private String videoId;

    @SerializedName("VideoStillUrl")
    @Expose
    private String videoStillUrl;

    public String getDuration() {
        return this.duration;
    }

    public String getEconomics() {
        return this.economics;
    }

    public String getPublishedDate() {
        return this.publishedDate;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoStillUrl() {
        return this.videoStillUrl;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public void setEconomics(String str) {
        this.economics = str;
    }

    public void setPublishedDate(String str) {
        this.publishedDate = str;
    }

    public void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public void setVideoStillUrl(String str) {
        this.videoStillUrl = str;
    }
}
