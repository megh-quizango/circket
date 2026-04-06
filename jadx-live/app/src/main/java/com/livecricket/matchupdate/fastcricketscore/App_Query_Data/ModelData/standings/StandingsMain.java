package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.standings;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class StandingsMain implements Serializable {
    private static final long serialVersionUID = -1527515015445386534L;

    @SerializedName("ResponseError")
    @Expose
    private Boolean responseError;

    @SerializedName("Standings")
    @Expose
    private ArrayList<Standing> standings = null;

    @SerializedName("StandingsFlag")
    @Expose
    private StandingsFlag standingsFlag;

    public Boolean getResponseError() {
        return this.responseError;
    }

    public ArrayList<Standing> getStandings() {
        return this.standings;
    }

    public StandingsFlag getStandingsFlag() {
        return this.standingsFlag;
    }

    public void setResponseError(Boolean bool) {
        this.responseError = bool;
    }

    public void setStandings(ArrayList<Standing> arrayList) {
        this.standings = arrayList;
    }

    public void setStandingsFlag(StandingsFlag standingsFlag) {
        this.standingsFlag = standingsFlag;
    }
}
