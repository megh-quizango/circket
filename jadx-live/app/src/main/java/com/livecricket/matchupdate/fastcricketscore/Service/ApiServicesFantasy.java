package com.livecricket.matchupdate.fastcricketscore.Service;

import b9.f;
import com.livecricket.matchupdate.fastcricketscore.Models.DON_DataModel;
import g8.l;
import h8.b;
import h8.e;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class ApiServicesFantasy {
    public static l<DON_DataModel> getPrediction() {
        l<DON_DataModel> lVarSubscribeOn = RetrofitConnectionFantasy.callPrediction().getAllPrediction().subscribeOn(f.b);
        e eVar = b.f2233a;
        if (eVar != null) {
            return lVarSubscribeOn.observeOn(eVar).timeout(10L, TimeUnit.SECONDS);
        }
        throw new NullPointerException("scheduler == null");
    }
}
