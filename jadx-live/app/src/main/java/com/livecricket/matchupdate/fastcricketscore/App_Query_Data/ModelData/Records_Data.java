package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class Records_Data {
    private String Pos;
    private String TopPlayerName;
    private String TopRecords;
    private String countriname;
    private int countryimg;

    public Records_Data(String str, int i10, String str2, String str3, String str4) {
        this.Pos = str;
        this.TopPlayerName = str3;
        this.TopRecords = str4;
        this.countryimg = i10;
        this.countriname = str2;
    }

    public String getCountriname() {
        return this.countriname;
    }

    public int getCountryimg() {
        return this.countryimg;
    }

    public String getPos() {
        return this.Pos;
    }

    public String getTopPlayerName() {
        return this.TopPlayerName;
    }

    public String getTopRecords() {
        return this.TopRecords;
    }

    public void setCountriname(String str) {
        this.countriname = str;
    }

    public void setCountryimg(int i10) {
        this.countryimg = i10;
    }

    public void setPos(String str) {
        this.Pos = str;
    }

    public void setTopPlayerName(String str) {
        this.TopPlayerName = str;
    }

    public void setTopRecords(String str) {
        this.TopRecords = str;
    }
}
