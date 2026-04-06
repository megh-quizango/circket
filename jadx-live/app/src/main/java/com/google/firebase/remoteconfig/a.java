package com.google.firebase.remoteconfig;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Continuation, SuccessContinuation {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1547j;
    public final /* synthetic */ Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f1547j = i10;
        this.k = obj;
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        return ((FirebaseRemoteConfig) this.k).lambda$fetchAndActivate$1((Void) obj);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f1547j) {
            case 0:
                return Boolean.valueOf(((FirebaseRemoteConfig) this.k).processActivatePutTask(task));
            default:
                return FirebaseRemoteConfig.lambda$ensureInitialized$0((Task) this.k, task);
        }
    }
}
