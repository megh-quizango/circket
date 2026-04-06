package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Player implements Serializable {

    @SerializedName("BattingHand")
    @Expose
    private String battingHand;

    @SerializedName("BattingHandId")
    @Expose
    private String battingHandId;

    @SerializedName("Bio")
    @Expose
    private String bio;

    @SerializedName("BirthPlace")
    @Expose
    private String birthPlace;

    @SerializedName("BowlingHand")
    @Expose
    private String bowlingHand;

    @SerializedName("BowlingHandId")
    @Expose
    private String bowlingHandId;

    @SerializedName("BowlingType")
    @Expose
    private String bowlingType;

    @SerializedName("BowlingTypeId")
    @Expose
    private String bowlingTypeId;

    @SerializedName("DOB")
    @Expose
    private String dOB;

    @SerializedName("DidyouKnow")
    @Expose
    private String didyouKnow;

    @SerializedName("DisplayName")
    @Expose
    private String displayName;

    @SerializedName("FirstName")
    @Expose
    private String firstName;

    @SerializedName("Height")
    @Expose
    private String height;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("ImageUrl")
    @Expose
    private String imageUrl;

    @SerializedName("Initials")
    @Expose
    private String initials;

    @SerializedName("IsActive")
    @Expose
    private Boolean isActive;

    @SerializedName("IsCaptain")
    @Expose
    private Boolean isCaptain;

    @SerializedName("IsManOfTheMatch")
    @Expose
    private Boolean isManOfTheMatch;

    @SerializedName("IsManOfTheSeries")
    @Expose
    private Boolean isManOfTheSeries;

    @SerializedName("IsTwelthMan")
    @Expose
    private Boolean isTwelthMan;

    @SerializedName("IsWicketKeeper")
    @Expose
    private Boolean isWicketKeeper;

    @SerializedName("LastName")
    @Expose
    private String lastName;

    @SerializedName("ManOfTheMatchOrder")
    @Expose
    private Integer manOfTheMatchOrder;

    @SerializedName("ManOfTheSeriesOrder")
    @Expose
    private Integer manOfTheSeriesOrder;

    @SerializedName("MiddleName")
    @Expose
    private String middleName;

    @SerializedName("Order")
    @Expose
    private Integer order;

    @SerializedName("PlayerDetails")
    @Expose
    private ArrayList<PlayerDetail> playerDetails = null;

    @SerializedName("SitecoreShortGUID")
    @Expose
    private String sitecoreShortGUID;

    @SerializedName("TeamId")
    @Expose
    private Integer teamId;

    @SerializedName("Type")
    @Expose
    private String type;

    public String getBattingHand() {
        return this.battingHand;
    }

    public String getBattingHandId() {
        return this.battingHandId;
    }

    public String getBio() {
        return this.bio;
    }

    public String getBirthPlace() {
        return this.birthPlace;
    }

    public String getBowlingHand() {
        return this.bowlingHand;
    }

    public String getBowlingHandId() {
        return this.bowlingHandId;
    }

    public String getBowlingType() {
        return this.bowlingType;
    }

    public String getBowlingTypeId() {
        return this.bowlingTypeId;
    }

    public String getDOB() {
        return this.dOB;
    }

    public String getDidyouKnow() {
        return this.didyouKnow;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getHeight() {
        return this.height;
    }

    public Integer getId() {
        return this.id;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getInitials() {
        return this.initials;
    }

    public Boolean getIsActive() {
        return this.isActive;
    }

    public Boolean getIsCaptain() {
        return this.isCaptain;
    }

    public Boolean getIsManOfTheMatch() {
        return this.isManOfTheMatch;
    }

    public Boolean getIsManOfTheSeries() {
        return this.isManOfTheSeries;
    }

    public Boolean getIsTwelthMan() {
        return this.isTwelthMan;
    }

    public Boolean getIsWicketKeeper() {
        return this.isWicketKeeper;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Integer getManOfTheMatchOrder() {
        return this.manOfTheMatchOrder;
    }

    public Integer getManOfTheSeriesOrder() {
        return this.manOfTheSeriesOrder;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    public Integer getOrder() {
        return this.order;
    }

    public ArrayList<PlayerDetail> getPlayerDetails() {
        return this.playerDetails;
    }

    public String getSitecoreShortGUID() {
        return this.sitecoreShortGUID;
    }

    public Integer getTeamId() {
        return this.teamId;
    }

    public String getType() {
        return this.type;
    }

    public void setBattingHand(String str) {
        this.battingHand = str;
    }

    public void setBattingHandId(String str) {
        this.battingHandId = str;
    }

    public void setBio(String str) {
        this.bio = str;
    }

    public void setBirthPlace(String str) {
        this.birthPlace = str;
    }

    public void setBowlingHand(String str) {
        this.bowlingHand = str;
    }

    public void setBowlingHandId(String str) {
        this.bowlingHandId = str;
    }

    public void setBowlingType(String str) {
        this.bowlingType = str;
    }

    public void setBowlingTypeId(String str) {
        this.bowlingTypeId = str;
    }

    public void setDOB(String str) {
        this.dOB = str;
    }

    public void setDidyouKnow(String str) {
        this.didyouKnow = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setFirstName(String str) {
        this.firstName = str;
    }

    public void setHeight(String str) {
        this.height = str;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public void setInitials(String str) {
        this.initials = str;
    }

    public void setIsActive(Boolean bool) {
        this.isActive = bool;
    }

    public void setIsCaptain(Boolean bool) {
        this.isCaptain = bool;
    }

    public void setIsManOfTheMatch(Boolean bool) {
        this.isManOfTheMatch = bool;
    }

    public void setIsManOfTheSeries(Boolean bool) {
        this.isManOfTheSeries = bool;
    }

    public void setIsTwelthMan(Boolean bool) {
        this.isTwelthMan = bool;
    }

    public void setIsWicketKeeper(Boolean bool) {
        this.isWicketKeeper = bool;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setManOfTheMatchOrder(Integer num) {
        this.manOfTheMatchOrder = num;
    }

    public void setManOfTheSeriesOrder(Integer num) {
        this.manOfTheSeriesOrder = num;
    }

    public void setMiddleName(String str) {
        this.middleName = str;
    }

    public void setOrder(Integer num) {
        this.order = num;
    }

    public void setPlayerDetails(ArrayList<PlayerDetail> arrayList) {
        this.playerDetails = arrayList;
    }

    public void setSitecoreShortGUID(String str) {
        this.sitecoreShortGUID = str;
    }

    public void setTeamId(Integer num) {
        this.teamId = num;
    }

    public void setType(String str) {
        this.type = str;
    }
}
