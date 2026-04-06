package com.google.firebase.database;

import com.bumptech.glide.d;
import ea.f0;
import ga.w;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class DatabaseKt$snapshots$1$listener$1 implements ValueEventListener {
    final /* synthetic */ w $$this$callbackFlow;
    final /* synthetic */ Query $this_snapshots;

    public DatabaseKt$snapshots$1$listener$1(Query query, w wVar) {
        this.$this_snapshots = query;
        this.$$this$callbackFlow = wVar;
    }

    @Override // com.google.firebase.database.ValueEventListener
    public void onCancelled(DatabaseError error) {
        s.g(error, "error");
        d.k(this.$$this$callbackFlow, f0.a("Error getting Query snapshot", error.toException()));
    }

    @Override // com.google.firebase.database.ValueEventListener
    public void onDataChange(DataSnapshot snapshot) {
        s.g(snapshot, "snapshot");
        this.$this_snapshots.repo.scheduleNow(new c(this.$$this$callbackFlow, snapshot, 1));
    }
}
