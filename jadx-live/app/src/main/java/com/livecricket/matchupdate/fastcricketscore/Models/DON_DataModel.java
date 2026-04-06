package com.livecricket.matchupdate.fastcricketscore.Models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class DON_DataModel {

    @SerializedName("ResponseCode")
    @Expose
    private Integer responseCode;

    @SerializedName("ResponseMsg")
    @Expose
    private String responseMsg;

    @SerializedName("Result")
    @Expose
    private Boolean result;

    @SerializedName("ResultData")
    @Expose
    private List<DON_ResultDatum> resultData;

    public Integer getResponseCode() {
        return this.responseCode;
    }

    public String getResponseMsg() {
        return this.responseMsg;
    }

    public Boolean getResult() {
        return this.result;
    }

    public List<DON_ResultDatum> getResultData() {
        return this.resultData;
    }

    public void setResponseCode(Integer num) {
        this.responseCode = num;
    }

    public void setResponseMsg(String str) {
        this.responseMsg = str;
    }

    public void setResult(Boolean bool) {
        this.result = bool;
    }

    public void setResultData(List<DON_ResultDatum> list) {
        this.resultData = list;
    }
}
