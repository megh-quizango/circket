package com.google.firebase.remoteconfig;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Callable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1548j;
    public final /* synthetic */ Object k;

    public /* synthetic */ b(Object obj, int i10) {
        this.f1548j = i10;
        this.k = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f1548j) {
            case 0:
                return ((FirebaseRemoteConfig) this.k).lambda$reset$6();
            case 1:
                return ((FirebaseRemoteConfig) this.k).getInfo();
            default:
                return ((RemoteConfigComponent) this.k).getDefault();
        }
    }
}
