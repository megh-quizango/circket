package com.livecricket.matchupdate.fastcricketscore.Service;

import com.livecricket.matchupdate.fastcricketscore.Models.DON_DataModel;
import g8.l;
import retrofit2.http.GET;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public interface NewApiServiceFantasy {
    @GET("getdata")
    l<DON_DataModel> getAllPrediction();
}
