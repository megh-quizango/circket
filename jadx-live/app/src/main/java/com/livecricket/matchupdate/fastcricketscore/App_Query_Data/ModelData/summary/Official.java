package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.summary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Official {

    @SerializedName("FirstName")
    @Expose
    private String firstName;

    @SerializedName("HasRetired")
    @Expose
    private Boolean hasRetired;

    @SerializedName("Initials")
    @Expose
    private String initials;

    @SerializedName("LastName")
    @Expose
    private String lastName;

    @SerializedName("UmpireType")
    @Expose
    private String umpireType;

    public String getFirstName() {
        return this.firstName;
    }

    public Boolean getHasRetired() {
        return this.hasRetired;
    }

    public String getInitials() {
        return this.initials;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getUmpireType() {
        return this.umpireType;
    }

    public void setFirstName(String str) {
        this.firstName = str;
    }

    public void setHasRetired(Boolean bool) {
        this.hasRetired = bool;
    }

    public void setInitials(String str) {
        this.initials = str;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setUmpireType(String str) {
        this.umpireType = str;
    }
}
