package com.livecricket.matchupdate.fastcricketscore.App_Query_Data.ModelData;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class StoriesItem {

    @SerializedName(FirebaseAnalytics.Param.CONTENT)
    private List<String> content;

    @SerializedName("description")
    private String description;

    @SerializedName("image")
    private String image;

    @SerializedName("news_id")
    private int newsId;

    @SerializedName("pub_date")
    private String pubDate;

    @SerializedName("title")
    private String title;

    public List<String> getContent() {
        return this.content;
    }

    public String getDescription() {
        return this.description;
    }

    public String getImage() {
        return this.image;
    }

    public int getNewsId() {
        return this.newsId;
    }

    public String getPubDate() {
        return this.pubDate;
    }

    public String getTitle() {
        return this.title;
    }
}
