package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Inning implements Serializable {

    @SerializedName("BattingTeamId")
    @Expose
    private Integer battingTeamId;

    @SerializedName("BowlingTeamId")
    @Expose
    private Integer bowlingTeamId;

    @SerializedName("ByesRuns")
    @Expose
    private Integer byesRuns;

    @SerializedName("CurrentRunRate")
    @Expose
    private Double currentRunRate;

    @SerializedName("Day")
    @Expose
    private Integer day;

    @SerializedName("DuckworthLewisOvers")
    @Expose
    private String duckworthLewisOvers;

    @SerializedName("FixtureId")
    @Expose
    private Integer fixtureId;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("InningNumber")
    @Expose
    private Integer inningNumber;

    @SerializedName("IsDeclared")
    @Expose
    private Boolean isDeclared;

    @SerializedName("IsFollowOn")
    @Expose
    private Boolean isFollowOn;

    @SerializedName("IsForfeited")
    @Expose
    private Boolean isForfeited;

    @SerializedName("LegByesRuns")
    @Expose
    private Integer legByesRuns;

    @SerializedName("NoBalls")
    @Expose
    private Integer noBalls;

    @SerializedName("NumberOfWicketsFallen")
    @Expose
    private Integer numberOfWicketsFallen;

    @SerializedName("OvernightRuns")
    @Expose
    private Integer overnightRuns;

    @SerializedName("OvernightWickets")
    @Expose
    private Integer overnightWickets;

    @SerializedName("OversBowled")
    @Expose
    private String oversBowled;

    @SerializedName("Penalties")
    @Expose
    private Integer penalties;

    @SerializedName("RunsScored")
    @Expose
    private Integer runsScored;

    @SerializedName("TotalExtras")
    @Expose
    private Integer totalExtras;

    @SerializedName("WideBalls")
    @Expose
    private Integer wideBalls;

    @SerializedName("Batsmen")
    @Expose
    private ArrayList<Batsman> batsmen = null;

    @SerializedName("Bowlers")
    @Expose
    private ArrayList<Bowler> bowlers = null;

    @SerializedName("Overs")
    @Expose
    private ArrayList<Over> overs = null;

    public ArrayList<Batsman> getBatsmen() {
        return this.batsmen;
    }

    public Integer getBattingTeamId() {
        return this.battingTeamId;
    }

    public ArrayList<Bowler> getBowlers() {
        return this.bowlers;
    }

    public Integer getBowlingTeamId() {
        return this.bowlingTeamId;
    }

    public Integer getByesRuns() {
        return this.byesRuns;
    }

    public Double getCurrentRunRate() {
        return this.currentRunRate;
    }

    public Integer getDay() {
        return this.day;
    }

    public String getDuckworthLewisOvers() {
        return this.duckworthLewisOvers;
    }

    public Integer getFixtureId() {
        return this.fixtureId;
    }

    public Integer getId() {
        return this.id;
    }

    public Integer getInningNumber() {
        return this.inningNumber;
    }

    public Boolean getIsDeclared() {
        return this.isDeclared;
    }

    public Boolean getIsFollowOn() {
        return this.isFollowOn;
    }

    public Boolean getIsForfeited() {
        return this.isForfeited;
    }

    public Integer getLegByesRuns() {
        return this.legByesRuns;
    }

    public Integer getNoBalls() {
        return this.noBalls;
    }

    public Integer getNumberOfWicketsFallen() {
        return this.numberOfWicketsFallen;
    }

    public Integer getOvernightRuns() {
        return this.overnightRuns;
    }

    public Integer getOvernightWickets() {
        return this.overnightWickets;
    }

    public ArrayList<Over> getOvers() {
        return this.overs;
    }

    public String getOversBowled() {
        return this.oversBowled;
    }

    public Integer getPenalties() {
        return this.penalties;
    }

    public Integer getRunsScored() {
        return this.runsScored;
    }

    public Integer getTotalExtras() {
        return this.totalExtras;
    }

    public Integer getWideBalls() {
        return this.wideBalls;
    }

    public void setBatsmen(ArrayList<Batsman> arrayList) {
        this.batsmen = arrayList;
    }

    public void setBattingTeamId(Integer num) {
        this.battingTeamId = num;
    }

    public void setBowlers(ArrayList<Bowler> arrayList) {
        this.bowlers = arrayList;
    }

    public void setBowlingTeamId(Integer num) {
        this.bowlingTeamId = num;
    }

    public void setByesRuns(Integer num) {
        this.byesRuns = num;
    }

    public void setCurrentRunRate(Double d) {
        this.currentRunRate = d;
    }

    public void setDay(Integer num) {
        this.day = num;
    }

    public void setDuckworthLewisOvers(String str) {
        this.duckworthLewisOvers = str;
    }

    public void setFixtureId(Integer num) {
        this.fixtureId = num;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setInningNumber(Integer num) {
        this.inningNumber = num;
    }

    public void setIsDeclared(Boolean bool) {
        this.isDeclared = bool;
    }

    public void setIsFollowOn(Boolean bool) {
        this.isFollowOn = bool;
    }

    public void setIsForfeited(Boolean bool) {
        this.isForfeited = bool;
    }

    public void setLegByesRuns(Integer num) {
        this.legByesRuns = num;
    }

    public void setNoBalls(Integer num) {
        this.noBalls = num;
    }

    public void setNumberOfWicketsFallen(Integer num) {
        this.numberOfWicketsFallen = num;
    }

    public void setOvernightRuns(Integer num) {
        this.overnightRuns = num;
    }

    public void setOvernightWickets(Integer num) {
        this.overnightWickets = num;
    }

    public void setOvers(ArrayList<Over> arrayList) {
        this.overs = arrayList;
    }

    public void setOversBowled(String str) {
        this.oversBowled = str;
    }

    public void setPenalties(Integer num) {
        this.penalties = num;
    }

    public void setRunsScored(Integer num) {
        this.runsScored = num;
    }

    public void setTotalExtras(Integer num) {
        this.totalExtras = num;
    }

    public void setWideBalls(Integer num) {
        this.wideBalls = num;
    }
}
