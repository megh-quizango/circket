package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class AwayTeam {

    @SerializedName("BackgroundImageUrl")
    @Expose
    private String backgroundImageUrl;

    @SerializedName("BattingBonus")
    @Expose
    private Double battingBonus;

    @SerializedName("BowlingBonus")
    @Expose
    private Double bowlingBonus;

    @SerializedName("FixtureId")
    @Expose
    private Integer fixtureId;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("IsActive")
    @Expose
    private Boolean isActive;

    @SerializedName("IsHomeTeam")
    @Expose
    private Boolean isHomeTeam;

    @SerializedName("IsMatchWinner")
    @Expose
    private Boolean isMatchWinner;

    @SerializedName("IsTossWinner")
    @Expose
    private Boolean isTossWinner;

    @SerializedName("LegacyTeamId")
    @Expose
    private Integer legacyTeamId;

    @SerializedName("LogoUrl")
    @Expose
    private String logoUrl;

    @SerializedName("Name")
    @Expose
    private String name;

    @SerializedName("ShortName")
    @Expose
    private String shortName;

    @SerializedName("TeamColor")
    @Expose
    private String teamColor;

    @SerializedName("TeambadgeImageUrl")
    @Expose
    private String teambadgeImageUrl;

    public String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public Double getBattingBonus() {
        return this.battingBonus;
    }

    public Double getBowlingBonus() {
        return this.bowlingBonus;
    }

    public Integer getFixtureId() {
        return this.fixtureId;
    }

    public Integer getId() {
        return this.id;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Boolean getIsHomeTeam() {
        return this.isHomeTeam;
    }

    public Boolean getIsMatchWinner() {
        return this.isMatchWinner;
    }

    public Boolean getIsTossWinner() {
        return this.isTossWinner;
    }

    public Integer getLegacyTeamId() {
        return this.legacyTeamId;
    }

    public String getLogoUrl() {
        return this.logoUrl;
    }

    public String getName() {
        return this.name;
    }

    public String getShortName() {
        return this.shortName;
    }

    public String getTeamColor() {
        return this.teamColor;
    }

    public String getTeambadgeImageUrl() {
        return this.teambadgeImageUrl;
    }

    public void setBackgroundImageUrl(String str) {
        this.backgroundImageUrl = str;
    }

    public void setBattingBonus(Double d) {
        this.battingBonus = d;
    }

    public void setBowlingBonus(Double d) {
        this.bowlingBonus = d;
    }

    public void setFixtureId(Integer num) {
        this.fixtureId = num;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setIsActive(Boolean bool) {
        this.isActive = bool;
    }

    public void setIsHomeTeam(Boolean bool) {
        this.isHomeTeam = bool;
    }

    public void setIsMatchWinner(Boolean bool) {
        this.isMatchWinner = bool;
    }

    public void setIsTossWinner(Boolean bool) {
        this.isTossWinner = bool;
    }

    public void setLegacyTeamId(Integer num) {
        this.legacyTeamId = num;
    }

    public void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setShortName(String str) {
        this.shortName = str;
    }

    public void setTeamColor(String str) {
        this.teamColor = str;
    }

    public void setTeambadgeImageUrl(String str) {
        this.teambadgeImageUrl = str;
    }
}
