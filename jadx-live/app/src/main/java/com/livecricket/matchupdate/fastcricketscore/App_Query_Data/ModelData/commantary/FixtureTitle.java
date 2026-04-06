package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class FixtureTitle {

    @SerializedName("FixtureName")
    @Expose
    private String fixtureName;

    @SerializedName("Score")
    @Expose
    private String score;

    public String getFixtureName() {
        return this.fixtureName;
    }

    public String getScore() {
        return this.score;
    }

    public void setFixtureName(String str) {
        this.fixtureName = str;
    }

    public void setScore(String str) {
        this.score = str;
    }
}
