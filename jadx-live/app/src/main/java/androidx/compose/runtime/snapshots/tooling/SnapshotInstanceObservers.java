package androidx.compose.runtime.snapshots.tooling;

import androidx.compose.runtime.ExperimentalComposeRuntimeApi;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
@ExperimentalComposeRuntimeApi
public final class SnapshotInstanceObservers {
    public static final int $stable = 0;
    private final c readObserver;
    private final c writeObserver;

    /* JADX WARN: Multi-variable type inference failed */
    public SnapshotInstanceObservers() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final c getReadObserver() {
        return this.readObserver;
    }

    public final c getWriteObserver() {
        return this.writeObserver;
    }

    public SnapshotInstanceObservers(c cVar, c cVar2) {
        this.readObserver = cVar;
        this.writeObserver = cVar2;
    }

    public /* synthetic */ SnapshotInstanceObservers(c cVar, c cVar2, int i10, k kVar) {
        this((i10 & 1) != 0 ? null : cVar, (i10 & 2) != 0 ? null : cVar2);
    }
}
