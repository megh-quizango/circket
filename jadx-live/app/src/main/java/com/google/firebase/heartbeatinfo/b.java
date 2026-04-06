package com.google.firebase.heartbeatinfo;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1522j;
    public final /* synthetic */ DefaultHeartBeatController k;

    public /* synthetic */ b(DefaultHeartBeatController defaultHeartBeatController, int i10) {
        this.f1522j = i10;
        this.k = defaultHeartBeatController;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f1522j) {
            case 0:
                return this.k.lambda$getHeartBeatsHeader$1();
            default:
                return this.k.lambda$registerHeartBeat$0();
        }
    }
}
