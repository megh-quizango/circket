package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class StandingsFlag implements Serializable {
    private static final long serialVersionUID = 6045258989188530668L;

    @SerializedName("CompetitionId")
    @Expose
    private Integer competitionId;

    @SerializedName("HasBonus")
    @Expose
    private Boolean hasBonus;

    @SerializedName("HasDeductedPoints")
    @Expose
    private Boolean hasDeductedPoints;

    @SerializedName("HasDrawn")
    @Expose
    private Boolean hasDrawn;

    @SerializedName("HasLost")
    @Expose
    private Boolean hasLost;

    @SerializedName("HasNetRunRate")
    @Expose
    private Boolean hasNetRunRate;

    @SerializedName("HasNoResult")
    @Expose
    private Boolean hasNoResult;

    @SerializedName("HasPlayed")
    @Expose
    private Boolean hasPlayed;

    @SerializedName("HasPoints")
    @Expose
    private Boolean hasPoints;

    @SerializedName("HasTied")
    @Expose
    private Boolean hasTied;

    @SerializedName("HasWon")
    @Expose
    private Boolean hasWon;

    public Integer getCompetitionId() {
        return this.competitionId;
    }

    public Boolean getHasBonus() {
        return this.hasBonus;
    }

    public Boolean getHasDeductedPoints() {
        return this.hasDeductedPoints;
    }

    public Boolean getHasDrawn() {
        return this.hasDrawn;
    }

    public Boolean getHasLost() {
        return this.hasLost;
    }

    public Boolean getHasNetRunRate() {
        return this.hasNetRunRate;
    }

    public Boolean getHasNoResult() {
        return this.hasNoResult;
    }

    public Boolean getHasPlayed() {
        return this.hasPlayed;
    }

    public Boolean getHasPoints() {
        return this.hasPoints;
    }

    public Boolean getHasTied() {
        return this.hasTied;
    }

    public Boolean getHasWon() {
        return this.hasWon;
    }

    public void setCompetitionId(Integer num) {
        this.competitionId = num;
    }

    public void setHasBonus(Boolean bool) {
        this.hasBonus = bool;
    }

    public void setHasDeductedPoints(Boolean bool) {
        this.hasDeductedPoints = bool;
    }

    public void setHasDrawn(Boolean bool) {
        this.hasDrawn = bool;
    }

    public void setHasLost(Boolean bool) {
        this.hasLost = bool;
    }

    public void setHasNetRunRate(Boolean bool) {
        this.hasNetRunRate = bool;
    }

    public void setHasNoResult(Boolean bool) {
        this.hasNoResult = bool;
    }

    public void setHasPlayed(Boolean bool) {
        this.hasPlayed = bool;
    }

    public void setHasPoints(Boolean bool) {
        this.hasPoints = bool;
    }

    public void setHasTied(Boolean bool) {
        this.hasTied = bool;
    }

    public void setHasWon(Boolean bool) {
        this.hasWon = bool;
    }
}
