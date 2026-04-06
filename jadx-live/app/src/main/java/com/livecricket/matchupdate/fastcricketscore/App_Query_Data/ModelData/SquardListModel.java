package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SquardListModel {
    private int Colour;
    private String batting_style;
    private String bowling_style;
    private String nationality;
    private String player_name;
    private String player_price;
    private int player_profile;
    private int player_status;
    private String role;

    public SquardListModel(int i10, String str, String str2, int i11, String str3, String str4, String str5, String str6) {
        this.player_profile = i10;
        this.player_name = str;
        this.player_price = str2;
        this.player_status = i11;
        this.role = str3;
        this.batting_style = str4;
        this.bowling_style = str5;
        this.nationality = str6;
    }

    public String getBatting_style() {
        return this.batting_style;
    }

    public String getBowling_style() {
        return this.bowling_style;
    }

    public int getColour() {
        return this.Colour;
    }

    public String getNationality() {
        return this.nationality;
    }

    public String getPlayer_name() {
        return this.player_name;
    }

    public String getPlayer_price() {
        return this.player_price;
    }

    public int getPlayer_profile() {
        return this.player_profile;
    }

    public int getPlayer_status() {
        return this.player_status;
    }

    public String getRole() {
        return this.role;
    }

    public void setBatting_style(String str) {
        this.batting_style = str;
    }

    public void setBowling_style(String str) {
        this.bowling_style = str;
    }

    public void setColour(int i10) {
        this.Colour = i10;
    }

    public void setNationality(String str) {
        this.nationality = str;
    }

    public void setPlayer_name(String str) {
        this.player_name = str;
    }

    public void setPlayer_price(String str) {
        this.player_price = str;
    }

    public void setPlayer_profile(int i10) {
        this.player_profile = i10;
    }

    public void setPlayer_status(int i10) {
        this.player_status = i10;
    }

    public void setRole(String str) {
        this.role = str;
    }
}
