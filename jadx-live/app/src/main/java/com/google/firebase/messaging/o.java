package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Continuation, OnCompleteListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f1543j;
    public final /* synthetic */ Object k;

    public /* synthetic */ o(Object obj, Object obj2) {
        this.f1543j = obj;
        this.k = obj2;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((EnhancedIntentService) this.f1543j).lambda$onStartCommand$1((Intent) this.k, task);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return ((RequestDeduplicator) this.f1543j).lambda$getOrStartGetTokenRequest$0((String) this.k, task);
    }
}
