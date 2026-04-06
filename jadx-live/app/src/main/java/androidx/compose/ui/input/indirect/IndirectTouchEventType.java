package androidx.compose.ui.input.indirect;

import androidx.compose.ui.ExperimentalIndirectTouchTypeApi;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalIndirectTouchTypeApi
public final class IndirectTouchEventType {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int Unknown = m4946constructorimpl(0);
    private static final int Press = m4946constructorimpl(1);
    private static final int Release = m4946constructorimpl(2);
    private static final int Move = m4946constructorimpl(3);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @ExperimentalIndirectTouchTypeApi
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getMove-LxEHWp8, reason: not valid java name */
        public final int m4952getMoveLxEHWp8() {
            return IndirectTouchEventType.Move;
        }

        /* JADX INFO: renamed from: getPress-LxEHWp8, reason: not valid java name */
        public final int m4953getPressLxEHWp8() {
            return IndirectTouchEventType.Press;
        }

        /* JADX INFO: renamed from: getRelease-LxEHWp8, reason: not valid java name */
        public final int m4954getReleaseLxEHWp8() {
            return IndirectTouchEventType.Release;
        }

        /* JADX INFO: renamed from: getUnknown-LxEHWp8, reason: not valid java name */
        public final int m4955getUnknownLxEHWp8() {
            return IndirectTouchEventType.Unknown;
        }

        private Companion() {
        }
    }

    private /* synthetic */ IndirectTouchEventType(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ IndirectTouchEventType m4945boximpl(int i10) {
        return new IndirectTouchEventType(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m4946constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4947equalsimpl(int i10, Object obj) {
        return (obj instanceof IndirectTouchEventType) && i10 == ((IndirectTouchEventType) obj).m4951unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4948equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4949hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4950toStringimpl(int i10) {
        return m4948equalsimpl0(i10, Press) ? "Press" : m4948equalsimpl0(i10, Release) ? "Release" : m4948equalsimpl0(i10, Move) ? "Move" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m4947equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m4949hashCodeimpl(this.value);
    }

    public String toString() {
        return m4950toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4951unboximpl() {
        return this.value;
    }
}
