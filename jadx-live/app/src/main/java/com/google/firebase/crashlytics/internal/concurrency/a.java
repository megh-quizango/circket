package com.google.firebase.crashlytics.internal.concurrency;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Continuation {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1498j;
    public final /* synthetic */ Callable k;

    public /* synthetic */ a(Callable callable, int i10) {
        this.f1498j = i10;
        this.k = callable;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        switch (this.f1498j) {
            case 0:
                return CrashlyticsWorker.lambda$submit$0(this.k, task);
            case 1:
                return CrashlyticsWorker.lambda$submitTask$2(this.k, task);
            case 2:
                return CrashlyticsWorker.lambda$submitTask$3(this.k, task);
            default:
                return CrashlyticsWorker.lambda$submitTaskOnSuccess$4(this.k, task);
        }
    }
}
