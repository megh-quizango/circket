package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.StateFactoryMarker;
import z9.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotLongStateKt {
    public static final long getValue(LongState longState, Object obj, q qVar) {
        return SnapshotLongStateKt__SnapshotLongStateKt.getValue(longState, obj, qVar);
    }

    @StateFactoryMarker
    public static final MutableLongState mutableLongStateOf(long j10) {
        return SnapshotLongStateKt__SnapshotLongStateKt.mutableLongStateOf(j10);
    }

    public static final void setValue(MutableLongState mutableLongState, Object obj, q qVar, long j10) {
        SnapshotLongStateKt__SnapshotLongStateKt.setValue(mutableLongState, obj, qVar, j10);
    }
}
