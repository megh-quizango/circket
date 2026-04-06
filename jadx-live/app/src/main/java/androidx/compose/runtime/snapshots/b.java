package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.tooling.SnapshotObserverKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f385j;
    public final /* synthetic */ s9.c k;
    public final /* synthetic */ s9.c l;

    public /* synthetic */ b(int i10, s9.c cVar, s9.c cVar2) {
        this.f385j = i10;
        this.k = cVar;
        this.l = cVar2;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f385j) {
            case 0:
                return SnapshotKt.mergedReadObserver$lambda$2(this.k, this.l, obj);
            case 1:
                return SnapshotKt.mergedWriteObserver$lambda$3(this.k, this.l, obj);
            default:
                return SnapshotObserverKt.mergeObservers$lambda$6(this.k, this.l, obj);
        }
    }
}
