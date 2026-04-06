package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class LiveMatch {
    private String image;
    private List<ServerData> server_data;
    private String title;

    public LiveMatch() {
    }

    public String getImage() {
        return this.image;
    }

    public List<ServerData> getServer_data() {
        return this.server_data;
    }

    public String getTitle() {
        return this.title;
    }

    public LiveMatch(String str, String str2, List<ServerData> list) {
        this.title = str;
        this.image = str2;
        this.server_data = list;
    }
}
