package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Batsman {

    @SerializedName("BallsFaced")
    @Expose
    private Integer ballsFaced;

    @SerializedName("BattingMinutes")
    @Expose
    private Integer battingMinutes;

    @SerializedName("BattingOrder")
    @Expose
    private Integer battingOrder;

    @SerializedName("BattingStartDay")
    @Expose
    private Integer battingStartDay;

    @SerializedName("BowledByPlayerId")
    @Expose
    private Integer bowledByPlayerId;

    @SerializedName("DismissalText")
    @Expose
    private String dismissalText;

    @SerializedName("DismissalTypeId")
    @Expose
    private String dismissalTypeId;

    @SerializedName("DismissedByPlayerId")
    @Expose
    private Integer dismissedByPlayerId;

    @SerializedName("FoursScored")
    @Expose
    private Integer foursScored;

    @SerializedName("IsBatting")
    @Expose
    private Boolean isBatting;

    @SerializedName("IsOnStrike")
    @Expose
    private Boolean isOnStrike;

    @SerializedName("IsOut")
    @Expose
    private Boolean isOut;

    @SerializedName("PlayerId")
    @Expose
    private Integer playerId;

    @SerializedName("RunsScored")
    @Expose
    private Integer runsScored;

    @SerializedName("SixesScored")
    @Expose
    private Integer sixesScored;

    @SerializedName("StrikeRate")
    @Expose
    private Double strikeRate;

    @SerializedName("Videos")
    @Expose
    private ArrayList<Video> videos = null;

    public Integer getBallsFaced() {
        return this.ballsFaced;
    }

    public Integer getBattingMinutes() {
        return this.battingMinutes;
    }

    public Integer getBattingOrder() {
        return this.battingOrder;
    }

    public Integer getBattingStartDay() {
        return this.battingStartDay;
    }

    public Integer getBowledByPlayerId() {
        return this.bowledByPlayerId;
    }

    public String getDismissalText() {
        return this.dismissalText;
    }

    public String getDismissalTypeId() {
        return this.dismissalTypeId;
    }

    public Integer getDismissedByPlayerId() {
        return this.dismissedByPlayerId;
    }

    public Integer getFoursScored() {
        return this.foursScored;
    }

    public Boolean getIsBatting() {
        return this.isBatting;
    }

    public Boolean getIsOnStrike() {
        return this.isOnStrike;
    }

    public Boolean getIsOut() {
        return this.isOut;
    }

    public Integer getPlayerId() {
        return this.playerId;
    }

    public Integer getRunsScored() {
        return this.runsScored;
    }

    public Integer getSixesScored() {
        return this.sixesScored;
    }

    public Double getStrikeRate() {
        return this.strikeRate;
    }

    public ArrayList<Video> getVideos() {
        return this.videos;
    }

    public void setBallsFaced(Integer num) {
        this.ballsFaced = num;
    }

    public void setBattingMinutes(Integer num) {
        this.battingMinutes = num;
    }

    public void setBattingOrder(Integer num) {
        this.battingOrder = num;
    }

    public void setBattingStartDay(Integer num) {
        this.battingStartDay = num;
    }

    public void setBowledByPlayerId(Integer num) {
        this.bowledByPlayerId = num;
    }

    public void setDismissalText(String str) {
        this.dismissalText = str;
    }

    public void setDismissalTypeId(String str) {
        this.dismissalTypeId = str;
    }

    public void setDismissedByPlayerId(Integer num) {
        this.dismissedByPlayerId = num;
    }

    public void setFoursScored(Integer num) {
        this.foursScored = num;
    }

    public void setIsBatting(Boolean bool) {
        this.isBatting = bool;
    }

    public void setIsOnStrike(Boolean bool) {
        this.isOnStrike = bool;
    }

    public void setIsOut(Boolean bool) {
        this.isOut = bool;
    }

    public void setPlayerId(Integer num) {
        this.playerId = num;
    }

    public void setRunsScored(Integer num) {
        this.runsScored = num;
    }

    public void setSixesScored(Integer num) {
        this.sixesScored = num;
    }

    public void setStrikeRate(Double d) {
        this.strikeRate = d;
    }

    public void setVideos(ArrayList<Video> arrayList) {
        this.videos = arrayList;
    }
}
