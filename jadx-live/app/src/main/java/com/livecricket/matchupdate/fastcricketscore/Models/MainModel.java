package com.livecricket.matchupdate.fastcricketscore.Models;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class MainModel {
    private String banner;
    private String league_name;
    private List<MatchModel> match;

    public String getBanner() {
        return this.banner;
    }

    public String getLeague_name() {
        return this.league_name;
    }

    public List<MatchModel> getMatch() {
        return this.match;
    }

    public void setBanner(String str) {
        this.banner = str;
    }

    public void setLeague_name(String str) {
        this.league_name = str;
    }

    public void setMatch(List<MatchModel> list) {
        this.match = list;
    }
}
