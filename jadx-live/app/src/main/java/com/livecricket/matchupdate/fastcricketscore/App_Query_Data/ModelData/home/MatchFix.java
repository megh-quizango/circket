package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.home;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class MatchFix {

    @SerializedName("ResponseError")
    @Expose
    private Boolean responseError;

    @SerializedName("CompletedFixtures")
    @Expose
    private ArrayList<CompletedFixture> completedFixtures = null;

    @SerializedName("InProgressFixtures")
    @Expose
    private ArrayList<CompletedFixture> inProgressFixtures = null;

    @SerializedName("UpcomingFixtures")
    @Expose
    private ArrayList<CompletedFixture> upcomingFixtures = null;

    public ArrayList<CompletedFixture> getCompletedFixtures() {
        return this.completedFixtures;
    }

    public ArrayList<CompletedFixture> getInProgressFixtures() {
        return this.inProgressFixtures;
    }

    public Boolean getResponseError() {
        return this.responseError;
    }

    public ArrayList<CompletedFixture> getUpcomingFixtures() {
        return this.upcomingFixtures;
    }

    public void setCompletedFixtures(ArrayList<CompletedFixture> arrayList) {
        this.completedFixtures = arrayList;
    }

    public void setInProgressFixtures(ArrayList<CompletedFixture> arrayList) {
        this.inProgressFixtures = arrayList;
    }

    public void setResponseError(Boolean bool) {
        this.responseError = bool;
    }

    public void setUpcomingFixtures(ArrayList<CompletedFixture> arrayList) {
        this.upcomingFixtures = arrayList;
    }
}
