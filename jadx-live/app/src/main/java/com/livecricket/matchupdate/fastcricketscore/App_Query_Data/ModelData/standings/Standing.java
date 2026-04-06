package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Standing implements Serializable {
    private static final long serialVersionUID = -1923027203913531438L;

    @SerializedName("BattingBonus")
    @Expose
    private Double battingBonus;

    @SerializedName("Bonus")
    @Expose
    private Double bonus;

    @SerializedName("BowlingBonus")
    @Expose
    private Double bowlingBonus;

    @SerializedName("CompetitionId")
    @Expose
    private Integer competitionId;

    @SerializedName("Deductions")
    @Expose
    private Double deductions;

    @SerializedName("Drawn")
    @Expose
    private Integer drawn;

    @SerializedName("GroupName")
    @Expose
    private String groupName;
    private boolean isGroup = false;

    @SerializedName("LegacyTeamId")
    @Expose
    private Integer legacyTeamId;

    @SerializedName("Lost")
    @Expose
    private Integer lost;

    @SerializedName("MatchTied")
    @Expose
    private Integer matchTied;

    @SerializedName("NetRunRate")
    @Expose
    private Double netRunRate;

    @SerializedName("NoResult")
    @Expose
    private Integer noResult;

    @SerializedName("Played")
    @Expose
    private Integer played;

    @SerializedName("Points")
    @Expose
    private Double points;

    @SerializedName("Position")
    @Expose
    private Integer position;

    @SerializedName("RoundType")
    @Expose
    private String roundType;

    @SerializedName("Team")
    @Expose
    private Team team;

    @SerializedName("TeamId")
    @Expose
    private Integer teamId;

    @SerializedName("TeamName")
    @Expose
    private String teamName;

    @SerializedName("Won")
    @Expose
    private Integer won;

    public Double getBattingBonus() {
        return this.battingBonus;
    }

    public Double getBonus() {
        return this.bonus;
    }

    public Double getBowlingBonus() {
        return this.bowlingBonus;
    }

    public Integer getCompetitionId() {
        return this.competitionId;
    }

    public Double getDeductions() {
        return this.deductions;
    }

    public Integer getDrawn() {
        return this.drawn;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public String getGroupingKey() {
        return getGroupName();
    }

    public Integer getLegacyTeamId() {
        return this.legacyTeamId;
    }

    public Integer getLost() {
        return this.lost;
    }

    public Integer getMatchTied() {
        return this.matchTied;
    }

    public Double getNetRunRate() {
        return this.netRunRate;
    }

    public Integer getNoResult() {
        return this.noResult;
    }

    public Integer getPlayed() {
        return this.played;
    }

    public Double getPoints() {
        return this.points;
    }

    public Integer getPosition() {
        return this.position;
    }

    public String getRoundType() {
        return this.roundType;
    }

    public Team getTeam() {
        return this.team;
    }

    public Integer getTeamId() {
        return this.teamId;
    }

    public String getTeamName() {
        return this.teamName;
    }

    public Integer getWon() {
        return this.won;
    }

    public boolean isGroup() {
        return this.isGroup;
    }

    public void setBattingBonus(Double d) {
        this.battingBonus = d;
    }

    public void setBonus(Double d) {
        this.bonus = d;
    }

    public void setBowlingBonus(Double d) {
        this.bowlingBonus = d;
    }

    public void setCompetitionId(Integer num) {
        this.competitionId = num;
    }

    public void setDeductions(Double d) {
        this.deductions = d;
    }

    public void setDrawn(Integer num) {
        this.drawn = num;
    }

    public void setGroup(boolean z10) {
        this.isGroup = z10;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setLegacyTeamId(Integer num) {
        this.legacyTeamId = num;
    }

    public void setLost(Integer num) {
        this.lost = num;
    }

    public void setMatchTied(Integer num) {
        this.matchTied = num;
    }

    public void setNetRunRate(Double d) {
        this.netRunRate = d;
    }

    public void setNoResult(Integer num) {
        this.noResult = num;
    }

    public void setPlayed(Integer num) {
        this.played = num;
    }

    public void setPoints(Double d) {
        this.points = d;
    }

    public void setPosition(Integer num) {
        this.position = num;
    }

    public void setRoundType(String str) {
        this.roundType = str;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public void setTeamId(Integer num) {
        this.teamId = num;
    }

    public void setTeamName(String str) {
        this.teamName = str;
    }

    public void setWon(Integer num) {
        this.won = num;
    }
}
