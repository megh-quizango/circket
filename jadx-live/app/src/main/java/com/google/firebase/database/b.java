package com.google.firebase.database;

import ga.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1510j;
    public final /* synthetic */ w k;
    public final /* synthetic */ DataSnapshot l;
    public final /* synthetic */ String m;

    public /* synthetic */ b(w wVar, DataSnapshot dataSnapshot, String str, int i10) {
        this.f1510j = i10;
        this.k = wVar;
        this.l = dataSnapshot;
        this.m = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1510j) {
            case 0:
                DatabaseKt$childEvents$1$listener$1.onChildAdded$lambda$0(this.k, this.l, this.m);
                break;
            case 1:
                DatabaseKt$childEvents$1$listener$1.onChildMoved$lambda$3(this.k, this.l, this.m);
                break;
            default:
                DatabaseKt$childEvents$1$listener$1.onChildChanged$lambda$1(this.k, this.l, this.m);
                break;
        }
    }
}
