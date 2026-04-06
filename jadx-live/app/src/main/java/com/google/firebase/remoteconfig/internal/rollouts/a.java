package com.google.firebase.remoteconfig.internal.rollouts;

import com.google.firebase.remoteconfig.interop.rollouts.RolloutsState;
import com.google.firebase.remoteconfig.interop.rollouts.RolloutsStateSubscriber;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1555j;
    public final /* synthetic */ RolloutsStateSubscriber k;
    public final /* synthetic */ RolloutsState l;

    public /* synthetic */ a(RolloutsStateSubscriber rolloutsStateSubscriber, RolloutsState rolloutsState, int i10) {
        this.f1555j = i10;
        this.k = rolloutsStateSubscriber;
        this.l = rolloutsState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1555j) {
            case 0:
                this.k.onRolloutsStateChanged(this.l);
                break;
            default:
                this.k.onRolloutsStateChanged(this.l);
                break;
        }
    }
}
