package com.google.firebase.database;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements s9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1507j;
    public final /* synthetic */ Query k;
    public final /* synthetic */ Object l;

    public /* synthetic */ a(Query query, Object obj, int i10) {
        this.f1507j = i10;
        this.k = query;
        this.l = obj;
    }

    @Override // s9.a
    public final Object invoke() {
        switch (this.f1507j) {
            case 0:
                return DatabaseKt$childEvents$1.invokeSuspend$lambda$0(this.k, (ChildEventListener) this.l);
            default:
                return DatabaseKt$snapshots$1.invokeSuspend$lambda$0(this.k, (ValueEventListener) this.l);
        }
    }
}
