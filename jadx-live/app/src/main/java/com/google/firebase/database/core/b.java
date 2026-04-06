package com.google.firebase.database.core;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.connection.ConnectionTokenProvider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1515j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f1515j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1515j) {
            case 0:
                ((ConnectionTokenProvider.GetTokenCallback) this.k).onSuccess((String) this.l);
                break;
            case 1:
                ((ConnectionTokenProvider.GetTokenCallback) this.k).onError((String) this.l);
                break;
            default:
                ((TaskCompletionSource) this.k).trySetResult((DataSnapshot) this.l);
                break;
        }
    }
}
