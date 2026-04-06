package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Channel {

    @SerializedName("ChannelConstantId")
    @Expose
    private Integer channelConstantId;

    @SerializedName("ChannelLogo")
    @Expose
    private String channelLogo;

    @SerializedName("ChannelName")
    @Expose
    private String channelName;

    @SerializedName("ChannelType")
    @Expose
    private String channelType;

    @SerializedName("ChannelURL")
    @Expose
    private String channelURL;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("RegistrationUrl")
    @Expose
    private String registrationUrl;

    public Integer getChannelConstantId() {
        return this.channelConstantId;
    }

    public String getChannelLogo() {
        return this.channelLogo;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public String getChannelType() {
        return this.channelType;
    }

    public String getChannelURL() {
        return this.channelURL;
    }

    public Integer getId() {
        return this.id;
    }

    public String getRegistrationUrl() {
        return this.registrationUrl;
    }

    public void setChannelConstantId(Integer num) {
        this.channelConstantId = num;
    }

    public void setChannelLogo(String str) {
        this.channelLogo = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setChannelType(String str) {
        this.channelType = str;
    }

    public void setChannelURL(String str) {
        this.channelURL = str;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setRegistrationUrl(String str) {
        this.registrationUrl = str;
    }
}
