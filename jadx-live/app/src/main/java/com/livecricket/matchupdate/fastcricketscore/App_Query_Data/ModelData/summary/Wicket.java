package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Wicket {

    @SerializedName("InningsBallId")
    @Expose
    private Integer inningsBallId;

    @SerializedName("Order")
    @Expose
    private Integer order;

    @SerializedName("OverBallDisplay")
    @Expose
    private String overBallDisplay;

    @SerializedName("PlayerId")
    @Expose
    private Integer playerId;

    @SerializedName("Runs")
    @Expose
    private Integer runs;

    public Integer getInningsBallId() {
        return this.inningsBallId;
    }

    public Integer getOrder() {
        return this.order;
    }

    public String getOverBallDisplay() {
        return this.overBallDisplay;
    }

    public Integer getPlayerId() {
        return this.playerId;
    }

    public Integer getRuns() {
        return this.runs;
    }

    public void setInningsBallId(Integer num) {
        this.inningsBallId = num;
    }

    public void setOrder(Integer num) {
        this.order = num;
    }

    public void setOverBallDisplay(String str) {
        this.overBallDisplay = str;
    }

    public void setPlayerId(Integer num) {
        this.playerId = num;
    }

    public void setRuns(Integer num) {
        this.runs = num;
    }
}
