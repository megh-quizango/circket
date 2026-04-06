package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.tooling.SnapshotObserver;
import androidx.compose.runtime.snapshots.tooling.SnapshotObserverKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ObserverHandle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f384a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f384a = i10;
        this.b = obj;
    }

    @Override // androidx.compose.runtime.snapshots.ObserverHandle
    public final void dispose() {
        switch (this.f384a) {
            case 0:
                Snapshot.Companion.registerApplyObserver$lambda$3((s9.e) this.b);
                break;
            case 1:
                Snapshot.Companion.registerGlobalWriteObserver$lambda$6((s9.c) this.b);
                break;
            default:
                SnapshotObserverKt.observeSnapshots$lambda$3((SnapshotObserver) this.b);
                break;
        }
    }
}
