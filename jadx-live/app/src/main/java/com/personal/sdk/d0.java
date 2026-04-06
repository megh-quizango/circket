package com.personal.sdk;

import android.app.Activity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements OnCompleteListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Activity f1715j;
    public final /* synthetic */ JSONObject k;
    public final /* synthetic */ String l;
    public final /* synthetic */ getDataListner m;
    public final /* synthetic */ BaseSplashActivity n;

    public d0(BaseSplashActivity baseSplashActivity, Activity activity, JSONObject jSONObject, String str, getDataListner getdatalistner) {
        this.n = baseSplashActivity;
        this.f1715j = activity;
        this.k = jSONObject;
        this.l = str;
        this.m = getdatalistner;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean zIsSuccessful = task.isSuccessful();
        getDataListner getdatalistner = this.m;
        JSONObject jSONObject = this.k;
        Activity activity = this.f1715j;
        BaseSplashActivity baseSplashActivity = this.n;
        if (!zIsSuccessful) {
            baseSplashActivity.disPlayAds(activity, jSONObject, "", getdatalistner);
            return;
        }
        StringBuilder sb = new StringBuilder("");
        sb.append(FirebaseRemoteConfig.getInstance().getString("app_id_" + this.l));
        baseSplashActivity.disPlayAds(activity, jSONObject, sb.toString(), getdatalistner);
    }
}
