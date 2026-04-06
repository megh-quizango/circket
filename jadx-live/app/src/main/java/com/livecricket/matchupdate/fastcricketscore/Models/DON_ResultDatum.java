package com.livecricket.matchupdate.fastcricketscore.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class DON_ResultDatum {

    @SerializedName("a_id")
    @Expose
    private Integer aId;

    @SerializedName("category_name")
    @Expose
    private String categoryName;

    @SerializedName("local_id")
    @Expose
    private Integer localId;

    @SerializedName("match_category")
    @Expose
    private String matchCategory;

    @SerializedName("match_date")
    @Expose
    private String matchDate;

    @SerializedName("match_id")
    @Expose
    private String matchId;

    @SerializedName("prediction_img")
    @Expose
    private String predictionImg;

    @SerializedName("team1data")
    @Expose
    private List<DON_Team1datum> team1data;

    @SerializedName("team2data")
    @Expose
    private List<DON_Team2datum> team2data;

    @SerializedName("tournament_name")
    @Expose
    private String tournamentName;

    @SerializedName("visitor_id")
    @Expose
    private Integer visitorId;

    public String getCategoryName() {
        return this.categoryName;
    }

    public Integer getLocalId() {
        return this.localId;
    }

    public String getMatchCategory() {
        return this.matchCategory;
    }

    public String getMatchDate() {
        return this.matchDate;
    }

    public String getMatchId() {
        return this.matchId;
    }

    public String getPredictionImg() {
        return this.predictionImg;
    }

    public List<DON_Team1datum> getTeam1data() {
        return this.team1data;
    }

    public List<DON_Team2datum> getTeam2data() {
        return this.team2data;
    }

    public String getTournamentName() {
        return this.tournamentName;
    }

    public Integer getVisitorId() {
        return this.visitorId;
    }

    public Integer getaId() {
        return this.aId;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public void setLocalId(Integer num) {
        this.localId = num;
    }

    public void setMatchCategory(String str) {
        this.matchCategory = str;
    }

    public void setMatchDate(String str) {
        this.matchDate = str;
    }

    public void setMatchId(String str) {
        this.matchId = str;
    }

    public void setPredictionImg(String str) {
        this.predictionImg = str;
    }

    public void setTeam1data(List<DON_Team1datum> list) {
        this.team1data = list;
    }

    public void setTeam2data(List<DON_Team2datum> list) {
        this.team2data = list;
    }

    public void setTournamentName(String str) {
        this.tournamentName = str;
    }

    public void setVisitorId(Integer num) {
        this.visitorId = num;
    }

    public void setaId(Integer num) {
        this.aId = num;
    }
}
