package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class PlayerDetail implements Serializable {

    @SerializedName("DebutDate")
    @Expose
    private String debutDate;

    @SerializedName("GameType")
    @Expose
    private String gameType;

    @SerializedName("GameTypeId")
    @Expose
    private String gameTypeId;

    @SerializedName("ImageUrl")
    @Expose
    private String imageUrl;

    @SerializedName("PlayerId")
    @Expose
    private Integer playerId;

    public String getDebutDate() {
        return this.debutDate;
    }

    public String getGameType() {
        return this.gameType;
    }

    public String getGameTypeId() {
        return this.gameTypeId;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public Integer getPlayerId() {
        return this.playerId;
    }

    public void setDebutDate(String str) {
        this.debutDate = str;
    }

    public void setGameType(String str) {
        this.gameType = str;
    }

    public void setGameTypeId(String str) {
        this.gameTypeId = str;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setPlayerId(Integer num) {
        this.playerId = num;
    }
}
