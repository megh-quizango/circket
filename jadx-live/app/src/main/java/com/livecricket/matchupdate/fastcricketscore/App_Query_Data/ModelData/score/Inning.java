package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Inning implements Serializable, Parcelable {
    public static final Parcelable.Creator<Inning> CREATOR = new Parcelable.Creator<Inning>() { // from class: com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.score.Inning.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Inning createFromParcel(Parcel parcel) {
            return new Inning(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Inning[] newArray(int i10) {
            return new Inning[i10];
        }
    };

    @SerializedName("BattingTeamId")
    @Expose
    private Integer battingTeamId;

    @SerializedName("BowlingTeamId")
    @Expose
    private Integer bowlingTeamId;

    @SerializedName("ByesRuns")
    @Expose
    private Integer byesRuns;

    @SerializedName("Day")
    @Expose
    private Integer day;

    @SerializedName("DuckworthLewisOvers")
    @Expose
    private String duckworthLewisOvers;

    @SerializedName("FixtureId")
    @Expose
    private Integer fixtureId;

    @SerializedName("Id")
    @Expose
    private Integer id;

    @SerializedName("InningNumber")
    @Expose
    private Integer inningNumber;

    @SerializedName("IsDeclared")
    @Expose
    private Boolean isDeclared;

    @SerializedName("IsFollowOn")
    @Expose
    private Boolean isFollowOn;

    @SerializedName("IsForfeited")
    @Expose
    private Boolean isForfeited;

    @SerializedName("LegByesRuns")
    @Expose
    private Integer legByesRuns;

    @SerializedName("NoBalls")
    @Expose
    private Integer noBalls;

    @SerializedName("NumberOfWicketsFallen")
    @Expose
    private Integer numberOfWicketsFallen;

    @SerializedName("OvernightRuns")
    @Expose
    private Integer overnightRuns;

    @SerializedName("OvernightWickets")
    @Expose
    private Integer overnightWickets;

    @SerializedName("OversBowled")
    @Expose
    private String oversBowled;

    @SerializedName("Partnership")
    @Expose
    private Partnership partnership;

    @SerializedName("Penalties")
    @Expose
    private Integer penalties;

    @SerializedName("RunsScored")
    @Expose
    private Integer runsScored;

    @SerializedName("TotalExtras")
    @Expose
    private Integer totalExtras;

    @SerializedName("WideBalls")
    @Expose
    private Integer wideBalls;

    @SerializedName("Batsmen")
    @Expose
    private ArrayList<Batsman> batsmen = null;

    @SerializedName("Bowlers")
    @Expose
    private ArrayList<Bowler> bowlers = null;

    @SerializedName("Wickets")
    @Expose
    private ArrayList<Wicket> wickets = null;

    public Inning() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ArrayList<Batsman> getBatsmen() {
        return this.batsmen;
    }

    public Integer getBattingTeamId() {
        return this.battingTeamId;
    }

    public ArrayList<Bowler> getBowlers() {
        return this.bowlers;
    }

    public Integer getBowlingTeamId() {
        return this.bowlingTeamId;
    }

    public Integer getByesRuns() {
        return this.byesRuns;
    }

    public Integer getDay() {
        return this.day;
    }

    public String getDuckworthLewisOvers() {
        return this.duckworthLewisOvers;
    }

    public Integer getFixtureId() {
        return this.fixtureId;
    }

    public Integer getId() {
        return this.id;
    }

    public Integer getInningNumber() {
        return this.inningNumber;
    }

    public Boolean getIsDeclared() {
        return this.isDeclared;
    }

    public Boolean getIsFollowOn() {
        return this.isFollowOn;
    }

    public Boolean getIsForfeited() {
        return this.isForfeited;
    }

    public Integer getLegByesRuns() {
        return this.legByesRuns;
    }

    public Integer getNoBalls() {
        return this.noBalls;
    }

    public Integer getNumberOfWicketsFallen() {
        return this.numberOfWicketsFallen;
    }

    public Integer getOvernightRuns() {
        return this.overnightRuns;
    }

    public Integer getOvernightWickets() {
        return this.overnightWickets;
    }

    public String getOversBowled() {
        return this.oversBowled;
    }

    public Partnership getPartnership() {
        return this.partnership;
    }

    public Integer getPenalties() {
        return this.penalties;
    }

    public Integer getRunsScored() {
        return this.runsScored;
    }

    public Integer getTotalExtras() {
        return this.totalExtras;
    }

    public ArrayList<Wicket> getWickets() {
        return this.wickets;
    }

    public Integer getWideBalls() {
        return this.wideBalls;
    }

    public void setBatsmen(ArrayList<Batsman> arrayList) {
        this.batsmen = arrayList;
    }

    public void setBattingTeamId(Integer num) {
        this.battingTeamId = num;
    }

    public void setBowlers(ArrayList<Bowler> arrayList) {
        this.bowlers = arrayList;
    }

    public void setBowlingTeamId(Integer num) {
        this.bowlingTeamId = num;
    }

    public void setByesRuns(Integer num) {
        this.byesRuns = num;
    }

    public void setDay(Integer num) {
        this.day = num;
    }

    public void setDuckworthLewisOvers(String str) {
        this.duckworthLewisOvers = str;
    }

    public void setFixtureId(Integer num) {
        this.fixtureId = num;
    }

    public void setId(Integer num) {
        this.id = num;
    }

    public void setInningNumber(Integer num) {
        this.inningNumber = num;
    }

    public void setIsDeclared(Boolean bool) {
        this.isDeclared = bool;
    }

    public void setIsFollowOn(Boolean bool) {
        this.isFollowOn = bool;
    }

    public void setIsForfeited(Boolean bool) {
        this.isForfeited = bool;
    }

    public void setLegByesRuns(Integer num) {
        this.legByesRuns = num;
    }

    public void setNoBalls(Integer num) {
        this.noBalls = num;
    }

    public void setNumberOfWicketsFallen(Integer num) {
        this.numberOfWicketsFallen = num;
    }

    public void setOvernightRuns(Integer num) {
        this.overnightRuns = num;
    }

    public void setOvernightWickets(Integer num) {
        this.overnightWickets = num;
    }

    public void setOversBowled(String str) {
        this.oversBowled = str;
    }

    public void setPartnership(Partnership partnership) {
        this.partnership = partnership;
    }

    public void setPenalties(Integer num) {
        this.penalties = num;
    }

    public void setRunsScored(Integer num) {
        this.runsScored = num;
    }

    public void setTotalExtras(Integer num) {
        this.totalExtras = num;
    }

    public void setWickets(ArrayList<Wicket> arrayList) {
        this.wickets = arrayList;
    }

    public void setWideBalls(Integer num) {
        this.wideBalls = num;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.id.intValue());
        }
        if (this.fixtureId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.fixtureId.intValue());
        }
        if (this.inningNumber == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.inningNumber.intValue());
        }
        if (this.battingTeamId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.battingTeamId.intValue());
        }
        if (this.bowlingTeamId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bowlingTeamId.intValue());
        }
        Boolean bool = this.isDeclared;
        int i11 = 2;
        parcel.writeByte((byte) (bool == null ? 0 : bool.booleanValue() ? 1 : 2));
        Boolean bool2 = this.isFollowOn;
        parcel.writeByte((byte) (bool2 == null ? 0 : bool2.booleanValue() ? 1 : 2));
        Boolean bool3 = this.isForfeited;
        if (bool3 == null) {
            i11 = 0;
        } else if (bool3.booleanValue()) {
            i11 = 1;
        }
        parcel.writeByte((byte) i11);
        if (this.overnightRuns == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.overnightRuns.intValue());
        }
        if (this.overnightWickets == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.overnightWickets.intValue());
        }
        if (this.byesRuns == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.byesRuns.intValue());
        }
        if (this.legByesRuns == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.legByesRuns.intValue());
        }
        if (this.noBalls == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.noBalls.intValue());
        }
        if (this.penalties == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.penalties.intValue());
        }
        if (this.totalExtras == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.totalExtras.intValue());
        }
        if (this.wideBalls == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.wideBalls.intValue());
        }
        parcel.writeString(this.oversBowled);
        if (this.runsScored == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.runsScored.intValue());
        }
        if (this.numberOfWicketsFallen == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.numberOfWicketsFallen.intValue());
        }
        if (this.day == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.day.intValue());
        }
        parcel.writeString(this.duckworthLewisOvers);
    }

    public Inning(Parcel parcel) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.fixtureId = null;
        } else {
            this.fixtureId = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.inningNumber = null;
        } else {
            this.inningNumber = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.battingTeamId = null;
        } else {
            this.battingTeamId = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.bowlingTeamId = null;
        } else {
            this.bowlingTeamId = Integer.valueOf(parcel.readInt());
        }
        byte b = parcel.readByte();
        if (b == 0) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(b == 1);
        }
        this.isDeclared = boolValueOf;
        byte b5 = parcel.readByte();
        if (b5 == 0) {
            boolValueOf2 = null;
        } else {
            boolValueOf2 = Boolean.valueOf(b5 == 1);
        }
        this.isFollowOn = boolValueOf2;
        byte b10 = parcel.readByte();
        if (b10 == 0) {
            boolValueOf3 = null;
        } else {
            boolValueOf3 = Boolean.valueOf(b10 == 1);
        }
        this.isForfeited = boolValueOf3;
        if (parcel.readByte() == 0) {
            this.overnightRuns = null;
        } else {
            this.overnightRuns = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.overnightWickets = null;
        } else {
            this.overnightWickets = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.byesRuns = null;
        } else {
            this.byesRuns = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.legByesRuns = null;
        } else {
            this.legByesRuns = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.noBalls = null;
        } else {
            this.noBalls = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.penalties = null;
        } else {
            this.penalties = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.totalExtras = null;
        } else {
            this.totalExtras = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.wideBalls = null;
        } else {
            this.wideBalls = Integer.valueOf(parcel.readInt());
        }
        this.oversBowled = parcel.readString();
        if (parcel.readByte() == 0) {
            this.runsScored = null;
        } else {
            this.runsScored = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.numberOfWicketsFallen = null;
        } else {
            this.numberOfWicketsFallen = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.day = null;
        } else {
            this.day = Integer.valueOf(parcel.readInt());
        }
        this.duckworthLewisOvers = parcel.readString();
    }
}
