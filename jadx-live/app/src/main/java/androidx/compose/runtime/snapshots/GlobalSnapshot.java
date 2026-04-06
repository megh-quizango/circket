package androidx.compose.runtime.snapshots;

import androidx.activity.v;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.tooling.SnapshotInstanceObservers;
import androidx.compose.runtime.snapshots.tooling.SnapshotObserverKt;
import d9.q;
import d9.r0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class GlobalSnapshot extends MutableSnapshot {
    public static final int $stable = 8;

    public GlobalSnapshot(long j10, SnapshotIdSet snapshotIdSet) {
        super(j10, snapshotIdSet, null, new v(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 _init_$lambda$2(Object obj) {
        synchronized (SnapshotKt.getLock()) {
            List list = SnapshotKt.globalWriteObservers;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((s9.c) list.get(i10)).invoke(obj);
            }
        }
        return r0.f1833a;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public SnapshotApplyResult apply() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public void dispose() {
        synchronized (SnapshotKt.getLock()) {
            releasePinnedSnapshotLocked$runtime();
        }
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: nestedActivated$runtime, reason: merged with bridge method [inline-methods] */
    public Void mo3587nestedActivated$runtime(Snapshot snapshot) {
        throw androidx.compose.foundation.b.k();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: nestedDeactivated$runtime, reason: merged with bridge method [inline-methods] */
    public Void mo3588nestedDeactivated$runtime(Snapshot snapshot) {
        throw androidx.compose.foundation.b.k();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public void notifyObjectsInitialized$runtime() {
        SnapshotKt.advanceGlobalSnapshot();
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    public MutableSnapshot takeNestedMutableSnapshot(final s9.c cVar, s9.c cVar2) {
        final s9.c cVar3;
        Map map;
        PersistentList persistentList = SnapshotObserverKt.observers;
        if (persistentList != null) {
            q qVarMergeObservers = SnapshotObserverKt.mergeObservers(persistentList, null, false, cVar, cVar2);
            SnapshotInstanceObservers snapshotInstanceObservers = (SnapshotInstanceObservers) qVarMergeObservers.f1832j;
            s9.c readObserver = snapshotInstanceObservers.getReadObserver();
            s9.c writeObserver = snapshotInstanceObservers.getWriteObserver();
            map = (Map) qVarMergeObservers.k;
            cVar = readObserver;
            cVar3 = writeObserver;
        } else {
            cVar3 = cVar2;
            map = null;
        }
        MutableSnapshot mutableSnapshot = (MutableSnapshot) SnapshotKt.takeNewSnapshot(new s9.c() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$takeNestedMutableSnapshot$1$1
            @Override // s9.c
            public final MutableSnapshot invoke(SnapshotIdSet snapshotIdSet) {
                long j10;
                synchronized (SnapshotKt.getLock()) {
                    j10 = SnapshotKt.nextSnapshotId;
                    SnapshotKt.nextSnapshotId += (long) 1;
                }
                return new MutableSnapshot(j10, snapshotIdSet, cVar, cVar3);
            }
        });
        if (persistentList != null) {
            SnapshotObserverKt.dispatchCreatedObservers(persistentList, null, mutableSnapshot, map);
        }
        return mutableSnapshot;
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    public Snapshot takeNestedSnapshot(final s9.c cVar) {
        Map map;
        PersistentList persistentList = SnapshotObserverKt.observers;
        if (persistentList != null) {
            q qVarMergeObservers = SnapshotObserverKt.mergeObservers(persistentList, null, true, cVar, null);
            SnapshotInstanceObservers snapshotInstanceObservers = (SnapshotInstanceObservers) qVarMergeObservers.f1832j;
            s9.c readObserver = snapshotInstanceObservers.getReadObserver();
            snapshotInstanceObservers.getWriteObserver();
            map = (Map) qVarMergeObservers.k;
            cVar = readObserver;
        } else {
            map = null;
        }
        ReadonlySnapshot readonlySnapshot = (ReadonlySnapshot) SnapshotKt.takeNewSnapshot(new s9.c() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$takeNestedSnapshot$1$1
            @Override // s9.c
            public final ReadonlySnapshot invoke(SnapshotIdSet snapshotIdSet) {
                long j10;
                synchronized (SnapshotKt.getLock()) {
                    j10 = SnapshotKt.nextSnapshotId;
                    SnapshotKt.nextSnapshotId += (long) 1;
                }
                return new ReadonlySnapshot(j10, snapshotIdSet, cVar);
            }
        });
        if (persistentList != null) {
            SnapshotObserverKt.dispatchCreatedObservers(persistentList, null, readonlySnapshot, map);
        }
        return readonlySnapshot;
    }
}
