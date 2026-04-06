package com.google.firebase.crashlytics.internal.concurrency;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1499j;

    public /* synthetic */ b(int i10) {
        this.f1499j = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1499j) {
            case 0:
                CrashlyticsWorker.lambda$await$6();
                break;
            default:
                int i10 = AlarmManagerSchedulerBroadcastReceiver.f1062a;
                break;
        }
    }
}
