package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Over {

    @SerializedName("Balls")
    @Expose
    private ArrayList<Ball> balls = null;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("OverNumber")
    @Expose
    private Integer overNumber;

    @SerializedName("Runrate")
    @Expose
    private Double runrate;

    @SerializedName("RunsConceded")
    @Expose
    private Integer runsConceded;

    @SerializedName("RunsExtras")
    @Expose
    private Integer runsExtras;

    @SerializedName("TotalInningRuns")
    @Expose
    private Integer totalInningRuns;

    @SerializedName("TotalInningWickets")
    @Expose
    private Integer totalInningWickets;

    @SerializedName("TotalRuns")
    @Expose
    private Integer totalRuns;

    @SerializedName("Wickets")
    @Expose
    private Integer wickets;

    public ArrayList<Ball> getBalls() {
        return this.balls;
    }

    public Integer getId() {
        return this.id;
    }

    public Integer getOverNumber() {
        return this.overNumber;
    }

    public Double getRunrate() {
        return this.runrate;
    }

    public Integer getRunsConceded() {
        return this.runsConceded;
    }

    public Integer getRunsExtras() {
        return this.runsExtras;
    }

    public Integer getTotalInningRuns() {
        return this.totalInningRuns;
    }

    public Integer getTotalInningWickets() {
        return this.totalInningWickets;
    }

    public Integer getTotalRuns() {
        return this.totalRuns;
    }

    public Integer getWickets() {
        return this.wickets;
    }

    public void setBalls(ArrayList<Ball> arrayList) {
        this.balls = arrayList;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setOverNumber(Integer num) {
        this.overNumber = num;
    }

    public void setRunrate(Double d) {
        this.runrate = d;
    }

    public void setRunsConceded(Integer num) {
        this.runsConceded = num;
    }

    public void setRunsExtras(Integer num) {
        this.runsExtras = num;
    }

    public void setTotalInningRuns(Integer num) {
        this.totalInningRuns = num;
    }

    public void setTotalInningWickets(Integer num) {
        this.totalInningWickets = num;
    }

    public void setTotalRuns(Integer num) {
        this.totalRuns = num;
    }

    public void setWickets(Integer num) {
        this.wickets = num;
    }
}
