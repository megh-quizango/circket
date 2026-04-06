package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Scorecard implements Serializable {

    @SerializedName("Fixture")
    @Expose
    private Fixture fixture;

    @SerializedName("FixtureTitle")
    @Expose
    private FixtureTitle fixtureTitle;

    @SerializedName("Players")
    @Expose
    private ArrayList<Player> players = null;

    @SerializedName("ResponseError")
    @Expose
    private Boolean responseError;

    public Fixture getFixture() {
        return this.fixture;
    }

    public FixtureTitle getFixtureTitle() {
        return this.fixtureTitle;
    }

    public ArrayList<Player> getPlayers() {
        return this.players;
    }

    public Boolean getResponseError() {
        return this.responseError;
    }

    public void setFixture(Fixture fixture) {
        this.fixture = fixture;
    }

    public void setFixtureTitle(FixtureTitle fixtureTitle) {
        this.fixtureTitle = fixtureTitle;
    }

    public void setPlayers(ArrayList<Player> arrayList) {
        this.players = arrayList;
    }

    public void setResponseError(Boolean bool) {
        this.responseError = bool;
    }
}
