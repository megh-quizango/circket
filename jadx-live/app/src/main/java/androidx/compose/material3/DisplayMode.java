package androidx.compose.material3;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@ExperimentalMaterial3Api
public final class DisplayMode {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int Picker = m1809constructorimpl(0);
    private static final int Input = m1809constructorimpl(1);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getInput-jFl-4v0, reason: not valid java name */
        public final int m1815getInputjFl4v0() {
            return DisplayMode.Input;
        }

        /* JADX INFO: renamed from: getPicker-jFl-4v0, reason: not valid java name */
        public final int m1816getPickerjFl4v0() {
            return DisplayMode.Picker;
        }

        private Companion() {
        }
    }

    private /* synthetic */ DisplayMode(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ DisplayMode m1808boximpl(int i10) {
        return new DisplayMode(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1809constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1810equalsimpl(int i10, Object obj) {
        return (obj instanceof DisplayMode) && i10 == ((DisplayMode) obj).m1814unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1811equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1812hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1813toStringimpl(int i10) {
        return m1811equalsimpl0(i10, Picker) ? "Picker" : m1811equalsimpl0(i10, Input) ? "Input" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m1810equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m1812hashCodeimpl(this.value);
    }

    public String toString() {
        return m1813toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1814unboximpl() {
        return this.value;
    }
}
