package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.tasks.OnFailureListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 implements OnFailureListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Activity f1721j;
    public final /* synthetic */ JSONObject k;
    public final /* synthetic */ getDataListner l;
    public final /* synthetic */ BaseSplashActivity m;

    public g0(BaseSplashActivity baseSplashActivity, Activity activity, JSONObject jSONObject, getDataListner getdatalistner) {
        this.m = baseSplashActivity;
        this.f1721j = activity;
        this.k = jSONObject;
        this.l = getdatalistner;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        this.m.disPlayAds(this.f1721j, this.k, "", this.l);
    }
}
