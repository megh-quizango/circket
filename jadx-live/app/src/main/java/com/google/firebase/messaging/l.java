package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.WithinAppServiceConnection;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l implements Continuation, OnCompleteListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1540j;
    public final /* synthetic */ Object k;

    public /* synthetic */ l(Object obj, int i10) {
        this.f1540j = i10;
        this.k = obj;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        switch (this.f1540j) {
            case 1:
                WakeLockHolder.completeWakefulIntent((Intent) this.k);
                break;
            case 2:
                ((WithinAppServiceConnection.BindRequest) this.k).finish();
                break;
            default:
                ((ScheduledFuture) this.k).cancel(false);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return ((GmsRpc) this.k).lambda$extractResponseWhenComplete$0(task);
    }
}
