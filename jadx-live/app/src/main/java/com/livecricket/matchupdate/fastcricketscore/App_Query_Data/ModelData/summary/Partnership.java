package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Partnership {

    @SerializedName("FirstPlayerBallsFaced")
    @Expose
    private Integer firstPlayerBallsFaced;

    @SerializedName("FirstPlayerId")
    @Expose
    private Integer firstPlayerId;

    @SerializedName("FirstPlayerIsOnStrike")
    @Expose
    private Boolean firstPlayerIsOnStrike;

    @SerializedName("FirstPlayerRunsScored")
    @Expose
    private Integer firstPlayerRunsScored;

    @SerializedName("IsCurrent")
    @Expose
    private Boolean isCurrent;

    @SerializedName("Runrate")
    @Expose
    private Double runrate;

    @SerializedName("SecondPlayerBallsFaced")
    @Expose
    private Integer secondPlayerBallsFaced;

    @SerializedName("SecondPlayerId")
    @Expose
    private Integer secondPlayerId;

    @SerializedName("SecondPlayerIsOnStrike")
    @Expose
    private Boolean secondPlayerIsOnStrike;

    @SerializedName("SecondPlayerRunsScored")
    @Expose
    private Integer secondPlayerRunsScored;

    @SerializedName("TotalBallsFaced")
    @Expose
    private Integer totalBallsFaced;

    @SerializedName("TotalRunsScored")
    @Expose
    private Integer totalRunsScored;

    public Integer getFirstPlayerBallsFaced() {
        return this.firstPlayerBallsFaced;
    }

    public Integer getFirstPlayerId() {
        return this.firstPlayerId;
    }

    public Boolean getFirstPlayerIsOnStrike() {
        return this.firstPlayerIsOnStrike;
    }

    public Integer getFirstPlayerRunsScored() {
        return this.firstPlayerRunsScored;
    }

    public Boolean getIsCurrent() {
        return this.isCurrent;
    }

    public Double getRunrate() {
        return this.runrate;
    }

    public Integer getSecondPlayerBallsFaced() {
        return this.secondPlayerBallsFaced;
    }

    public Integer getSecondPlayerId() {
        return this.secondPlayerId;
    }

    public Boolean getSecondPlayerIsOnStrike() {
        return this.secondPlayerIsOnStrike;
    }

    public Integer getSecondPlayerRunsScored() {
        return this.secondPlayerRunsScored;
    }

    public Integer getTotalBallsFaced() {
        return this.totalBallsFaced;
    }

    public Integer getTotalRunsScored() {
        return this.totalRunsScored;
    }

    public void setFirstPlayerBallsFaced(Integer num) {
        this.firstPlayerBallsFaced = num;
    }

    public void setFirstPlayerId(Integer num) {
        this.firstPlayerId = num;
    }

    public void setFirstPlayerIsOnStrike(Boolean bool) {
        this.firstPlayerIsOnStrike = bool;
    }

    public void setFirstPlayerRunsScored(Integer num) {
        this.firstPlayerRunsScored = num;
    }

    public void setIsCurrent(Boolean bool) {
        this.isCurrent = bool;
    }

    public void setRunrate(Double d) {
        this.runrate = d;
    }

    public void setSecondPlayerBallsFaced(Integer num) {
        this.secondPlayerBallsFaced = num;
    }

    public void setSecondPlayerId(Integer num) {
        this.secondPlayerId = num;
    }

    public void setSecondPlayerIsOnStrike(Boolean bool) {
        this.secondPlayerIsOnStrike = bool;
    }

    public void setSecondPlayerRunsScored(Integer num) {
        this.secondPlayerRunsScored = num;
    }

    public void setTotalBallsFaced(Integer num) {
        this.totalBallsFaced = num;
    }

    public void setTotalRunsScored(Integer num) {
        this.totalRunsScored = num;
    }
}
