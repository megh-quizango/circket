package androidx.compose.ui.hapticfeedback;

import e9.d0;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class HapticFeedbackType {
    public static final Companion Companion = new Companion(null);
    private final int value;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getConfirm-5zf0vsI, reason: not valid java name */
        public final int m4905getConfirm5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4918getConfirm5zf0vsI();
        }

        /* JADX INFO: renamed from: getContextClick-5zf0vsI, reason: not valid java name */
        public final int m4906getContextClick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4919getContextClick5zf0vsI();
        }

        /* JADX INFO: renamed from: getGestureEnd-5zf0vsI, reason: not valid java name */
        public final int m4907getGestureEnd5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4920getGestureEnd5zf0vsI();
        }

        /* JADX INFO: renamed from: getGestureThresholdActivate-5zf0vsI, reason: not valid java name */
        public final int m4908getGestureThresholdActivate5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4921getGestureThresholdActivate5zf0vsI();
        }

        /* JADX INFO: renamed from: getKeyboardTap-5zf0vsI, reason: not valid java name */
        public final int m4909getKeyboardTap5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4922getKeyboardTap5zf0vsI();
        }

        /* JADX INFO: renamed from: getLongPress-5zf0vsI, reason: not valid java name */
        public final int m4910getLongPress5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4923getLongPress5zf0vsI();
        }

        /* JADX INFO: renamed from: getReject-5zf0vsI, reason: not valid java name */
        public final int m4911getReject5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4924getReject5zf0vsI();
        }

        /* JADX INFO: renamed from: getSegmentFrequentTick-5zf0vsI, reason: not valid java name */
        public final int m4912getSegmentFrequentTick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4925getSegmentFrequentTick5zf0vsI();
        }

        /* JADX INFO: renamed from: getSegmentTick-5zf0vsI, reason: not valid java name */
        public final int m4913getSegmentTick5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4926getSegmentTick5zf0vsI();
        }

        /* JADX INFO: renamed from: getTextHandleMove-5zf0vsI, reason: not valid java name */
        public final int m4914getTextHandleMove5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4927getTextHandleMove5zf0vsI();
        }

        /* JADX INFO: renamed from: getToggleOff-5zf0vsI, reason: not valid java name */
        public final int m4915getToggleOff5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4928getToggleOff5zf0vsI();
        }

        /* JADX INFO: renamed from: getToggleOn-5zf0vsI, reason: not valid java name */
        public final int m4916getToggleOn5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4929getToggleOn5zf0vsI();
        }

        /* JADX INFO: renamed from: getVirtualKey-5zf0vsI, reason: not valid java name */
        public final int m4917getVirtualKey5zf0vsI() {
            return PlatformHapticFeedbackType.INSTANCE.m4930getVirtualKey5zf0vsI();
        }

        public final List<HapticFeedbackType> values() {
            return d0.i(HapticFeedbackType.m4898boximpl(m4905getConfirm5zf0vsI()), HapticFeedbackType.m4898boximpl(m4906getContextClick5zf0vsI()), HapticFeedbackType.m4898boximpl(m4907getGestureEnd5zf0vsI()), HapticFeedbackType.m4898boximpl(m4908getGestureThresholdActivate5zf0vsI()), HapticFeedbackType.m4898boximpl(m4909getKeyboardTap5zf0vsI()), HapticFeedbackType.m4898boximpl(m4910getLongPress5zf0vsI()), HapticFeedbackType.m4898boximpl(m4911getReject5zf0vsI()), HapticFeedbackType.m4898boximpl(m4912getSegmentFrequentTick5zf0vsI()), HapticFeedbackType.m4898boximpl(m4913getSegmentTick5zf0vsI()), HapticFeedbackType.m4898boximpl(m4914getTextHandleMove5zf0vsI()), HapticFeedbackType.m4898boximpl(m4915getToggleOff5zf0vsI()), HapticFeedbackType.m4898boximpl(m4916getToggleOn5zf0vsI()), HapticFeedbackType.m4898boximpl(m4917getVirtualKey5zf0vsI()));
        }

        private Companion() {
        }
    }

    private /* synthetic */ HapticFeedbackType(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ HapticFeedbackType m4898boximpl(int i10) {
        return new HapticFeedbackType(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4899constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4900equalsimpl(int i10, Object obj) {
        return (obj instanceof HapticFeedbackType) && i10 == ((HapticFeedbackType) obj).m4904unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4901equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4902hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4903toStringimpl(int i10) {
        Companion companion = Companion;
        return m4901equalsimpl0(i10, companion.m4905getConfirm5zf0vsI()) ? "Confirm" : m4901equalsimpl0(i10, companion.m4906getContextClick5zf0vsI()) ? "ContextClick" : m4901equalsimpl0(i10, companion.m4907getGestureEnd5zf0vsI()) ? "GestureEnd" : m4901equalsimpl0(i10, companion.m4908getGestureThresholdActivate5zf0vsI()) ? "GestureThresholdActivate" : m4901equalsimpl0(i10, companion.m4909getKeyboardTap5zf0vsI()) ? "KeyboardTap" : m4901equalsimpl0(i10, companion.m4910getLongPress5zf0vsI()) ? "LongPress" : m4901equalsimpl0(i10, companion.m4911getReject5zf0vsI()) ? "Reject" : m4901equalsimpl0(i10, companion.m4912getSegmentFrequentTick5zf0vsI()) ? "SegmentFrequentTick" : m4901equalsimpl0(i10, companion.m4913getSegmentTick5zf0vsI()) ? "SegmentTick" : m4901equalsimpl0(i10, companion.m4914getTextHandleMove5zf0vsI()) ? "TextHandleMove" : m4901equalsimpl0(i10, companion.m4915getToggleOff5zf0vsI()) ? "ToggleOff" : m4901equalsimpl0(i10, companion.m4916getToggleOn5zf0vsI()) ? "ToggleOn" : m4901equalsimpl0(i10, companion.m4917getVirtualKey5zf0vsI()) ? "VirtualKey" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m4900equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m4902hashCodeimpl(this.value);
    }

    public String toString() {
        return m4903toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4904unboximpl() {
        return this.value;
    }
}
