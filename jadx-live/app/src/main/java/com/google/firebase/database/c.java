package com.google.firebase.database;

import ea.f0;
import ga.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1511j;
    public final /* synthetic */ w k;
    public final /* synthetic */ DataSnapshot l;

    public /* synthetic */ c(w wVar, DataSnapshot dataSnapshot, int i10) {
        this.f1511j = i10;
        this.k = wVar;
        this.l = dataSnapshot;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1511j) {
            case 0:
                DatabaseKt$childEvents$1$listener$1.onChildRemoved$lambda$2(this.k, this.l);
                break;
            default:
                f0.h0(this.k, this.l);
                break;
        }
    }
}
