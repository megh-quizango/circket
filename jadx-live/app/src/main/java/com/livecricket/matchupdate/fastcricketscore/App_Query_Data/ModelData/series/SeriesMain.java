package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.series;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SeriesMain {

    @SerializedName("CurrentCompetitionDetails")
    @Expose
    private ArrayList<CurrentCompetitionDetail> currentCompetitionDetails = null;

    @SerializedName("ResponseError")
    @Expose
    private Boolean responseError;

    public ArrayList<CurrentCompetitionDetail> getCurrentCompetitionDetails() {
        return this.currentCompetitionDetails;
    }

    public Boolean getResponseError() {
        return this.responseError;
    }

    public void setCurrentCompetitionDetails(ArrayList<CurrentCompetitionDetail> arrayList) {
        this.currentCompetitionDetails = arrayList;
    }

    public void setResponseError(Boolean bool) {
        this.responseError = bool;
    }
}
