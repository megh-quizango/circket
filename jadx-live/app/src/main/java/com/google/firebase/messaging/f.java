package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1534j;
    public final /* synthetic */ FirebaseMessaging k;
    public final /* synthetic */ TaskCompletionSource l;

    public /* synthetic */ f(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource, int i10) {
        this.f1534j = i10;
        this.k = firebaseMessaging;
        this.l = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1534j) {
            case 0:
                this.k.lambda$deleteToken$9(this.l);
                break;
            case 1:
                this.k.lambda$getToken$7(this.l);
                break;
            default:
                this.k.lambda$deleteToken$8(this.l);
                break;
        }
    }
}
