package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData.commantary;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Ball {

    @SerializedName("BallDateTime")
    @Expose
    private String ballDateTime;

    @SerializedName("BallNumber")
    @Expose
    private Integer ballNumber;

    @SerializedName("BattingHandId")
    @Expose
    private String battingHandId;

    @SerializedName("BattingPlayerId")
    @Expose
    private Integer battingPlayerId;

    @SerializedName("BowlerPlayerId")
    @Expose
    private Integer bowlerPlayerId;

    @SerializedName("Comments")
    @Expose
    private ArrayList<Comment> comments = null;

    @SerializedName("Extras")
    @Expose
    private Integer extras;

    @SerializedName("FieldingPosition")
    @Expose
    private String fieldingPosition;

    @SerializedName("IsWicket")
    @Expose
    private Boolean isWicket;

    @SerializedName("NonStrikeBattingPlayerId")
    @Expose
    private Integer nonStrikeBattingPlayerId;

    @SerializedName("Runs")
    @Expose
    private Integer runs;

    @SerializedName("RunsConceded")
    @Expose
    private Integer runsConceded;

    @SerializedName("RunsScored")
    @Expose
    private Integer runsScored;

    @SerializedName("ShotAngle")
    @Expose
    private Integer shotAngle;

    @SerializedName("ShotMagnitude")
    @Expose
    private Integer shotMagnitude;

    public String getBallDateTime() {
        return this.ballDateTime;
    }

    public Integer getBallNumber() {
        return this.ballNumber;
    }

    public String getBattingHandId() {
        return this.battingHandId;
    }

    public Integer getBattingPlayerId() {
        return this.battingPlayerId;
    }

    public Integer getBowlerPlayerId() {
        return this.bowlerPlayerId;
    }

    public ArrayList<Comment> getComments() {
        return this.comments;
    }

    public Integer getExtras() {
        return this.extras;
    }

    public String getFieldingPosition() {
        return this.fieldingPosition;
    }

    public Boolean getIsWicket() {
        return this.isWicket;
    }

    public Integer getNonStrikeBattingPlayerId() {
        return this.nonStrikeBattingPlayerId;
    }

    public Integer getRuns() {
        return this.runs;
    }

    public Integer getRunsConceded() {
        return this.runsConceded;
    }

    public Integer getRunsScored() {
        return this.runsScored;
    }

    public Integer getShotAngle() {
        return this.shotAngle;
    }

    public Integer getShotMagnitude() {
        return this.shotMagnitude;
    }

    public void setBallDateTime(String str) {
        this.ballDateTime = str;
    }

    public void setBallNumber(Integer num) {
        this.ballNumber = num;
    }

    public void setBattingHandId(String str) {
        this.battingHandId = str;
    }

    public void setBattingPlayerId(Integer num) {
        this.battingPlayerId = num;
    }

    public void setBowlerPlayerId(Integer num) {
        this.bowlerPlayerId = num;
    }

    public void setComments(ArrayList<Comment> arrayList) {
        this.comments = arrayList;
    }

    public void setExtras(Integer num) {
        this.extras = num;
    }

    public void setFieldingPosition(String str) {
        this.fieldingPosition = str;
    }

    public void setIsWicket(Boolean bool) {
        this.isWicket = bool;
    }

    public void setNonStrikeBattingPlayerId(Integer num) {
        this.nonStrikeBattingPlayerId = num;
    }

    public void setRuns(Integer num) {
        this.runs = num;
    }

    public void setRunsConceded(Integer num) {
        this.runsConceded = num;
    }

    public void setRunsScored(Integer num) {
        this.runsScored = num;
    }

    public void setShotAngle(Integer num) {
        this.shotAngle = num;
    }

    public void setShotMagnitude(Integer num) {
        this.shotMagnitude = num;
    }
}
