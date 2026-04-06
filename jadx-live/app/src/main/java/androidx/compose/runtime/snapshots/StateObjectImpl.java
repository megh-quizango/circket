package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class StateObjectImpl implements StateObject {
    public static final int $stable = 8;
    private final AtomicInt readerKind = new AtomicInt(0);

    /* JADX INFO: renamed from: isReadIn-h_f27i8$runtime, reason: not valid java name */
    public final boolean m3603isReadInh_f27i8$runtime(int i10) {
        return (i10 & ReaderKind.m3591constructorimpl(this.readerKind.get())) != 0;
    }

    /* JADX INFO: renamed from: recordReadIn-h_f27i8$runtime, reason: not valid java name */
    public final void m3604recordReadInh_f27i8$runtime(int i10) {
        int iM3591constructorimpl;
        do {
            iM3591constructorimpl = ReaderKind.m3591constructorimpl(this.readerKind.get());
            if ((iM3591constructorimpl & i10) != 0) {
                return;
            }
        } while (!this.readerKind.compareAndSet(iM3591constructorimpl, ReaderKind.m3591constructorimpl(iM3591constructorimpl | i10)));
    }
}
