package androidx.compose.ui.focus;

import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Focusability {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int Always = m3816constructorimpl(1);
    private static final int SystemDefined = m3816constructorimpl(0);
    private static final int Never = m3816constructorimpl(2);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getAlways-LCbbffg, reason: not valid java name */
        public final int m3822getAlwaysLCbbffg() {
            return Focusability.Always;
        }

        /* JADX INFO: renamed from: getNever-LCbbffg, reason: not valid java name */
        public final int m3823getNeverLCbbffg() {
            return Focusability.Never;
        }

        /* JADX INFO: renamed from: getSystemDefined-LCbbffg, reason: not valid java name */
        public final int m3824getSystemDefinedLCbbffg() {
            return Focusability.SystemDefined;
        }

        private Companion() {
        }
    }

    private /* synthetic */ Focusability(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Focusability m3814boximpl(int i10) {
        return new Focusability(i10);
    }

    /* JADX INFO: renamed from: canFocus-impl$ui_release, reason: not valid java name */
    public static final boolean m3815canFocusimpl$ui_release(int i10, CompositionLocalConsumerModifierNode compositionLocalConsumerModifierNode) {
        if (m3818equalsimpl0(i10, Always)) {
            return true;
        }
        if (m3818equalsimpl0(i10, SystemDefined)) {
            return !InputMode.m4934equalsimpl0(((InputModeManager) CompositionLocalConsumerModifierNodeKt.currentValueOf(compositionLocalConsumerModifierNode, CompositionLocalsKt.getLocalInputModeManager())).mo4940getInputModeaOaMEAU(), InputMode.Companion.m4939getTouchaOaMEAU());
        }
        if (m3818equalsimpl0(i10, Never)) {
            return false;
        }
        throw new IllegalStateException("Unknown Focusability");
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m3816constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3817equalsimpl(int i10, Object obj) {
        return (obj instanceof Focusability) && i10 == ((Focusability) obj).m3821unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3818equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3819hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3820toStringimpl(int i10) {
        if (m3818equalsimpl0(i10, Always)) {
            return "Always";
        }
        if (m3818equalsimpl0(i10, SystemDefined)) {
            return "SystemDefined";
        }
        if (m3818equalsimpl0(i10, Never)) {
            return "Never";
        }
        throw new IllegalStateException("Unknown Focusability");
    }

    public boolean equals(Object obj) {
        return m3817equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m3819hashCodeimpl(this.value);
    }

    public String toString() {
        return m3820toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3821unboximpl() {
        return this.value;
    }
}
