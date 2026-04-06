package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Player implements Serializable, Parcelable {
    public static final Parcelable.Creator<Player> CREATOR = new Parcelable.Creator<Player>() { // from class: com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Player.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Player createFromParcel(Parcel parcel) {
            return new Player(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Player[] newArray(int i10) {
            return new Player[i10];
        }
    };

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

    public Player() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11 = 0;
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.id.intValue());
        }
        if (this.teamId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.teamId.intValue());
        }
        Boolean bool = this.isCaptain;
        parcel.writeByte((byte) (bool == null ? 0 : bool.booleanValue() ? 1 : 2));
        Boolean bool2 = this.isWicketKeeper;
        parcel.writeByte((byte) (bool2 == null ? 0 : bool2.booleanValue() ? 1 : 2));
        Boolean bool3 = this.isTwelthMan;
        parcel.writeByte((byte) (bool3 == null ? 0 : bool3.booleanValue() ? 1 : 2));
        Boolean bool4 = this.isManOfTheMatch;
        parcel.writeByte((byte) (bool4 == null ? 0 : bool4.booleanValue() ? 1 : 2));
        Boolean bool5 = this.isManOfTheSeries;
        parcel.writeByte((byte) (bool5 == null ? 0 : bool5.booleanValue() ? 1 : 2));
        if (this.manOfTheMatchOrder == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.manOfTheMatchOrder.intValue());
        }
        if (this.manOfTheSeriesOrder == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.manOfTheSeriesOrder.intValue());
        }
        if (this.order == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.order.intValue());
        }
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.middleName);
        parcel.writeString(this.initials);
        parcel.writeString(this.displayName);
        parcel.writeString(this.type);
        parcel.writeString(this.battingHandId);
        parcel.writeString(this.bowlingHandId);
        parcel.writeString(this.bowlingTypeId);
        parcel.writeString(this.battingHand);
        parcel.writeString(this.bowlingHand);
        parcel.writeString(this.bowlingType);
        parcel.writeString(this.dOB);
        parcel.writeString(this.birthPlace);
        parcel.writeString(this.imageUrl);
        parcel.writeString(this.height);
        parcel.writeString(this.didyouKnow);
        parcel.writeString(this.bio);
        Boolean bool6 = this.isActive;
        if (bool6 != null) {
            i11 = bool6.booleanValue() ? 1 : 2;
        }
        parcel.writeByte((byte) i11);
        parcel.writeString(this.sitecoreShortGUID);
    }

    public Player(Parcel parcel) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        Boolean boolValueOf6 = null;
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.teamId = null;
        } else {
            this.teamId = Integer.valueOf(parcel.readInt());
        }
        byte b = parcel.readByte();
        if (b == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(b == 1);
        }
        this.isCaptain = boolValueOf;
        byte b5 = parcel.readByte();
        if (b5 == 0) {
            boolValueOf2 = null;
        } else {
            boolValueOf2 = Boolean.valueOf(b5 == 1);
        }
        this.isWicketKeeper = boolValueOf2;
        byte b10 = parcel.readByte();
        if (b10 == 0) {
            boolValueOf3 = null;
        } else {
            boolValueOf3 = Boolean.valueOf(b10 == 1);
        }
        this.isTwelthMan = boolValueOf3;
        byte b11 = parcel.readByte();
        if (b11 == 0) {
            boolValueOf4 = null;
        } else {
            boolValueOf4 = Boolean.valueOf(b11 == 1);
        }
        this.isManOfTheMatch = boolValueOf4;
        byte b12 = parcel.readByte();
        if (b12 == 0) {
            boolValueOf5 = null;
        } else {
            boolValueOf5 = Boolean.valueOf(b12 == 1);
        }
        this.isManOfTheSeries = boolValueOf5;
        if (parcel.readByte() == 0) {
            this.manOfTheMatchOrder = null;
        } else {
            this.manOfTheMatchOrder = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.manOfTheSeriesOrder = null;
        } else {
            this.manOfTheSeriesOrder = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.order = null;
        } else {
            this.order = Integer.valueOf(parcel.readInt());
        }
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.middleName = parcel.readString();
        this.initials = parcel.readString();
        this.displayName = parcel.readString();
        this.type = parcel.readString();
        this.battingHandId = parcel.readString();
        this.bowlingHandId = parcel.readString();
        this.bowlingTypeId = parcel.readString();
        this.battingHand = parcel.readString();
        this.bowlingHand = parcel.readString();
        this.bowlingType = parcel.readString();
        this.dOB = parcel.readString();
        this.birthPlace = parcel.readString();
        this.imageUrl = parcel.readString();
        this.height = parcel.readString();
        this.didyouKnow = parcel.readString();
        this.bio = parcel.readString();
        byte b13 = parcel.readByte();
        if (b13 != 0) {
            boolValueOf6 = Boolean.valueOf(b13 == 1);
        }
        this.isActive = boolValueOf6;
        this.sitecoreShortGUID = parcel.readString();
    }
}
