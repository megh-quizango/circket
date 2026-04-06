package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.firebase.crashlytics.internal.concurrency.b;
import k1.f;
import n1.a0;
import n1.l;
import t1.h;
import t1.j;
import x1.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f1062a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        a0.b(context);
        l lVar = new l();
        lVar.c = f.f2449j;
        if (queryParameter == null) {
            throw new NullPointerException("Null backendName");
        }
        lVar.f2682a = queryParameter;
        lVar.c = a.b(iIntValue);
        if (queryParameter2 != null) {
            lVar.b = Base64.decode(queryParameter2, 0);
        }
        j jVar = a0.a().d;
        jVar.e.execute(new h(jVar, lVar.a(), i10, new b(1)));
    }
}
