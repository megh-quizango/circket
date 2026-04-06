package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Comment {

    @SerializedName("CommentTypeId")
    @Expose
    private String commentTypeId;

    @SerializedName("Message")
    @Expose
    private String message;

    @SerializedName("OverNumber")
    @Expose
    private Integer overNumber;

    public String getCommentTypeId() {
        return this.commentTypeId;
    }

    public String getMessage() {
        return this.message;
    }

    public Integer getOverNumber() {
        return this.overNumber;
    }

    public void setCommentTypeId(String str) {
        this.commentTypeId = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setOverNumber(Integer num) {
        this.overNumber = num;
    }
}
