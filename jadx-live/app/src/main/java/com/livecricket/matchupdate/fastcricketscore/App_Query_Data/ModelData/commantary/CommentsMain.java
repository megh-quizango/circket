package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CommentsMain {

    @SerializedName("AwayTeam")
    @Expose
    private AwayTeam awayTeam;

    @SerializedName("FixtureTitle")
    @Expose
    private FixtureTitle fixtureTitle;

    @SerializedName("HomeTeam")
    @Expose
    private HomeTeam homeTeam;

    @SerializedName("Innings")
    @Expose
    private ArrayList<Inning> innings = null;

    @SerializedName("Players")
    @Expose
    private ArrayList<Player> players = null;

    @SerializedName("ResponseError")
    @Expose
    private Boolean responseError;

    public AwayTeam getAwayTeam() {
        return this.awayTeam;
    }

    public FixtureTitle getFixtureTitle() {
        return this.fixtureTitle;
    }

    public HomeTeam getHomeTeam() {
        return this.homeTeam;
    }

    public ArrayList<Inning> getInnings() {
        return this.innings;
    }

    public ArrayList<Player> getPlayers() {
        return this.players;
    }

    public Boolean getResponseError() {
        return this.responseError;
    }

    public void setAwayTeam(AwayTeam awayTeam) {
        this.awayTeam = awayTeam;
    }

    public void setFixtureTitle(FixtureTitle fixtureTitle) {
        this.fixtureTitle = fixtureTitle;
    }

    public void setHomeTeam(HomeTeam homeTeam) {
        this.homeTeam = homeTeam;
    }

    public void setInnings(ArrayList<Inning> arrayList) {
        this.innings = arrayList;
    }

    public void setPlayers(ArrayList<Player> arrayList) {
        this.players = arrayList;
    }

    public void setResponseError(Boolean bool) {
        this.responseError = bool;
    }
}
