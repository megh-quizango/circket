package com.livecricket.matchupdate.fastcricketscore.Models;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class MatchModel {
    private String banner;
    private String match_name;
    private String tv_name;
    private List<UrlModel> urls;

    public String getBanner() {
        return this.banner;
    }

    public String getMatch_name() {
        return this.match_name;
    }

    public String getTv_name() {
        return this.tv_name;
    }

    public List<UrlModel> getUrls() {
        return this.urls;
    }

    public void setBanner(String str) {
        this.banner = str;
    }

    public void setMatch_name(String str) {
        this.match_name = str;
    }

    public void setTv_name(String str) {
        this.tv_name = str;
    }

    public void setUrls(List<UrlModel> list) {
        this.urls = list;
    }
}
