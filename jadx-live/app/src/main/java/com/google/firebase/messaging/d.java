package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1532j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f1532j = i10;
        this.k = obj;
        this.l = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1532j) {
            case 0:
                ((FcmLifecycleCallbacks) this.k).lambda$onActivityCreated$0((Intent) this.l);
                break;
            default:
                ((ImageDownload) this.k).lambda$start$0((TaskCompletionSource) this.l);
                break;
        }
    }
}
