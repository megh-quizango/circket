package com.google.firebase.messaging;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements SuccessContinuation {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1533j;
    public final /* synthetic */ String k;

    public /* synthetic */ e(String str, int i10) {
        this.f1533j = i10;
        this.k = str;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        switch (this.f1533j) {
            case 0:
                return FirebaseMessaging.lambda$subscribeToTopic$10(this.k, (TopicsSubscriber) obj);
            default:
                return FirebaseMessaging.lambda$unsubscribeFromTopic$11(this.k, (TopicsSubscriber) obj);
        }
    }
}
