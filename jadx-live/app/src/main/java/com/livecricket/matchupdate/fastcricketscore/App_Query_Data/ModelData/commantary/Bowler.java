package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Bowler {

    @SerializedName("BallsBowled")
    @Expose
    private Integer ballsBowled;

    @SerializedName("DotBalls")
    @Expose
    private Integer dotBalls;

    @SerializedName("Economy")
    @Expose
    private Double economy;

    @SerializedName("IsOnStrike")
    @Expose
    private Boolean isOnStrike;

    @SerializedName("MaidensBowled")
    @Expose
    private Integer maidensBowled;

    @SerializedName("NoBalls")
    @Expose
    private Integer noBalls;

    @SerializedName("Order")
    @Expose
    private Integer order;

    @SerializedName("OversBowled")
    @Expose
    private String oversBowled;

    @SerializedName("PlayerId")
    @Expose
    private Integer playerId;

    @SerializedName("RunsConceded")
    @Expose
    private Integer runsConceded;

    @SerializedName("WicketsTaken")
    @Expose
    private Integer wicketsTaken;

    @SerializedName("WideBalls")
    @Expose
    private Integer wideBalls;

    public Integer getBallsBowled() {
        return this.ballsBowled;
    }

    public Integer getDotBalls() {
        return this.dotBalls;
    }

    public Double getEconomy() {
        return this.economy;
    }

    public Boolean getIsOnStrike() {
        return this.isOnStrike;
    }

    public Integer getMaidensBowled() {
        return this.maidensBowled;
    }

    public Integer getNoBalls() {
        return this.noBalls;
    }

    public Integer getOrder() {
        return this.order;
    }

    public String getOversBowled() {
        return this.oversBowled;
    }

    public Integer getPlayerId() {
        return this.playerId;
    }

    public Integer getRunsConceded() {
        return this.runsConceded;
    }

    public Integer getWicketsTaken() {
        return this.wicketsTaken;
    }

    public Integer getWideBalls() {
        return this.wideBalls;
    }

    public void setBallsBowled(Integer num) {
        this.ballsBowled = num;
    }

    public void setDotBalls(Integer num) {
        this.dotBalls = num;
    }

    public void setEconomy(Double d) {
        this.economy = d;
    }

    public void setIsOnStrike(Boolean bool) {
        this.isOnStrike = bool;
    }

    public void setMaidensBowled(Integer num) {
        this.maidensBowled = num;
    }

    public void setNoBalls(Integer num) {
        this.noBalls = num;
    }

    public void setOrder(Integer num) {
        this.order = num;
    }

    public void setOversBowled(String str) {
        this.oversBowled = str;
    }

    public void setPlayerId(Integer num) {
        this.playerId = num;
    }

    public void setRunsConceded(Integer num) {
        this.runsConceded = num;
    }

    public void setWicketsTaken(Integer num) {
        this.wicketsTaken = num;
    }

    public void setWideBalls(Integer num) {
        this.wideBalls = num;
    }
}
