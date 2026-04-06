package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class MatchReport {

    @SerializedName("AuthorId")
    @Expose
    private Integer authorId;

    @SerializedName("ContentUrl")
    @Expose
    private String contentUrl;

    @SerializedName("CreatedDate")
    @Expose
    private String createdDate;

    @SerializedName("HasVideo")
    @Expose
    private Boolean hasVideo;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("ImageUrl")
    @Expose
    private String imageUrl;

    @SerializedName("IsFeatured")
    @Expose
    private Boolean isFeatured;

    @SerializedName("IsMatchReport")
    @Expose
    private Boolean isMatchReport;

    @SerializedName("Location")
    @Expose
    private String location;

    @SerializedName("PopularityRating")
    @Expose
    private String popularityRating;

    @SerializedName("PublishedDate")
    @Expose
    private String publishedDate;

    @SerializedName("PullQuote")
    @Expose
    private String pullQuote;

    @SerializedName("PullQuoteCite")
    @Expose
    private String pullQuoteCite;

    @SerializedName("StandFirst")
    @Expose
    private String standFirst;

    @SerializedName("Title")
    @Expose
    private String title;

    @SerializedName("Fixtures")
    @Expose
    private ArrayList<Object> fixtures = null;

    @SerializedName("Players")
    @Expose
    private ArrayList<Object> players = null;

    @SerializedName("Teams")
    @Expose
    private ArrayList<Object> teams = null;

    public Integer getAuthorId() {
        return this.authorId;
    }

    public String getContentUrl() {
        return this.contentUrl;
    }

    public String getCreatedDate() {
        return this.createdDate;
    }

    public ArrayList<Object> getFixtures() {
        return this.fixtures;
    }

    public Boolean getHasVideo() {
        return this.hasVideo;
    }

    public Integer getId() {
        return this.id;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public Boolean getIsFeatured() {
        return this.isFeatured;
    }

    public Boolean getIsMatchReport() {
        return this.isMatchReport;
    }

    public String getLocation() {
        return this.location;
    }

    public ArrayList<Object> getPlayers() {
        return this.players;
    }

    public String getPopularityRating() {
        return this.popularityRating;
    }

    public String getPublishedDate() {
        return this.publishedDate;
    }

    public String getPullQuote() {
        return this.pullQuote;
    }

    public String getPullQuoteCite() {
        return this.pullQuoteCite;
    }

    public String getStandFirst() {
        return this.standFirst;
    }

    public ArrayList<Object> getTeams() {
        return this.teams;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAuthorId(Integer num) {
        this.authorId = num;
    }

    public void setContentUrl(String str) {
        this.contentUrl = str;
    }

    public void setCreatedDate(String str) {
        this.createdDate = str;
    }

    public void setFixtures(ArrayList<Object> arrayList) {
        this.fixtures = arrayList;
    }

    public void setHasVideo(Boolean bool) {
        this.hasVideo = bool;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setIsFeatured(Boolean bool) {
        this.isFeatured = bool;
    }

    public void setIsMatchReport(Boolean bool) {
        this.isMatchReport = bool;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setPlayers(ArrayList<Object> arrayList) {
        this.players = arrayList;
    }

    public void setPopularityRating(String str) {
        this.popularityRating = str;
    }

    public void setPublishedDate(String str) {
        this.publishedDate = str;
    }

    public void setPullQuote(String str) {
        this.pullQuote = str;
    }

    public void setPullQuoteCite(String str) {
        this.pullQuoteCite = str;
    }

    public void setStandFirst(String str) {
        this.standFirst = str;
    }

    public void setTeams(ArrayList<Object> arrayList) {
        this.teams = arrayList;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
