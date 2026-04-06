package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Summary {

    @SerializedName("Fixture")
    @Expose
    private Fixture fixture;

    @SerializedName("FixtureTitle")
    @Expose
    private FixtureTitle fixtureTitle;

    @SerializedName("HasCommentary")
    @Expose
    private Boolean hasCommentary;

    @SerializedName("HasScoreCard")
    @Expose
    private Boolean hasScoreCard;

    @SerializedName("MatchReport")
    @Expose
    private MatchReport matchReport;

    @SerializedName("Players")
    @Expose
    private ArrayList<Player> players = null;

    public Fixture getFixture() {
        return this.fixture;
    }

    public FixtureTitle getFixtureTitle() {
        return this.fixtureTitle;
    }

    public Boolean getHasCommentary() {
        return this.hasCommentary;
    }

    public Boolean getHasScoreCard() {
        return this.hasScoreCard;
    }

    public MatchReport getMatchReport() {
        return this.matchReport;
    }

    public ArrayList<Player> getPlayers() {
        return this.players;
    }

    public void setFixture(Fixture fixture) {
        this.fixture = fixture;
    }

    public void setFixtureTitle(FixtureTitle fixtureTitle) {
        this.fixtureTitle = fixtureTitle;
    }

    public void setHasCommentary(Boolean bool) {
        this.hasCommentary = bool;
    }

    public void setHasScoreCard(Boolean bool) {
        this.hasScoreCard = bool;
    }

    public void setMatchReport(MatchReport matchReport) {
        this.matchReport = matchReport;
    }

    public void setPlayers(ArrayList<Player> arrayList) {
        this.players = arrayList;
    }
}
