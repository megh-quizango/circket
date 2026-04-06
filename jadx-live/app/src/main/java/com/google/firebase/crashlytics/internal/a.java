package com.google.firebase.crashlytics.internal;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.database.connection.PersistentConnectionImpl;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import n1.x;
import t1.j;
import u1.o;
import v1.b;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Deferred.DeferredHandler, OnSuccessListener, b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f1490j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ a(PersistentConnectionImpl persistentConnectionImpl, long j10, Task task, Task task2) {
        this.k = persistentConnectionImpl;
        this.f1490j = j10;
        this.l = task;
        this.m = task2;
    }

    @Override // v1.b
    public Object execute() {
        j jVar = (j) this.k;
        Iterable iterable = (Iterable) this.l;
        x xVar = (x) this.m;
        o oVar = (o) jVar.c;
        oVar.getClass();
        if (iterable.iterator().hasNext()) {
            oVar.c(new androidx.media3.exoplayer.analytics.a(19, oVar, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + o.g(iterable)));
        }
        oVar.c(new androidx.media3.exoplayer.upstream.experimental.a(jVar.g.a() + this.f1490j, xVar));
        return null;
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        CrashlyticsNativeComponentDeferredProxy.lambda$prepareNativeSession$1((String) this.k, (String) this.l, this.f1490j, (StaticSessionData) this.m, provider);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((PersistentConnectionImpl) this.k).lambda$tryScheduleReconnect$1(this.f1490j, (Task) this.l, (Task) this.m, (Void) obj);
    }

    public /* synthetic */ a(String str, String str2, long j10, StaticSessionData staticSessionData) {
        this.k = str;
        this.l = str2;
        this.f1490j = j10;
        this.m = staticSessionData;
    }

    public /* synthetic */ a(j jVar, Iterable iterable, x xVar, long j10) {
        this.k = jVar;
        this.l = iterable;
        this.m = xVar;
        this.f1490j = j10;
    }
}
