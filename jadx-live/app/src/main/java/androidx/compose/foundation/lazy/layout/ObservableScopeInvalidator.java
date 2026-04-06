package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import d9.r0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ObservableScopeInvalidator {
    private final MutableState<r0> state;

    private /* synthetic */ ObservableScopeInvalidator(MutableState mutableState) {
        this.state = mutableState;
    }

    /* JADX INFO: renamed from: attachToScope-impl, reason: not valid java name */
    public static final void m869attachToScopeimpl(MutableState<r0> mutableState) {
        mutableState.getValue();
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ObservableScopeInvalidator m870boximpl(MutableState mutableState) {
        return new ObservableScopeInvalidator(mutableState);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static MutableState<r0> m871constructorimpl(MutableState<r0> mutableState) {
        return mutableState;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ MutableState m872constructorimpl$default(MutableState mutableState, int i10, k kVar) {
        if ((i10 & 1) != 0) {
            mutableState = SnapshotStateKt.mutableStateOf(r0.f1833a, SnapshotStateKt.neverEqualPolicy());
        }
        return m871constructorimpl(mutableState);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m873equalsimpl(MutableState<r0> mutableState, Object obj) {
        return (obj instanceof ObservableScopeInvalidator) && s.b(mutableState, ((ObservableScopeInvalidator) obj).m878unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m874equalsimpl0(MutableState<r0> mutableState, MutableState<r0> mutableState2) {
        return s.b(mutableState, mutableState2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m875hashCodeimpl(MutableState<r0> mutableState) {
        return mutableState.hashCode();
    }

    /* JADX INFO: renamed from: invalidateScope-impl, reason: not valid java name */
    public static final void m876invalidateScopeimpl(MutableState<r0> mutableState) {
        mutableState.setValue(r0.f1833a);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m877toStringimpl(MutableState<r0> mutableState) {
        return "ObservableScopeInvalidator(state=" + mutableState + ')';
    }

    public boolean equals(Object obj) {
        return m873equalsimpl(this.state, obj);
    }

    public int hashCode() {
        return m875hashCodeimpl(this.state);
    }

    public String toString() {
        return m877toStringimpl(this.state);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ MutableState m878unboximpl() {
        return this.state;
    }
}
