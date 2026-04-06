package androidx.compose.material3;

import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationBarArrangement {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int EqualWeight = m2005constructorimpl(0);
    private static final int Centered = m2005constructorimpl(1);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getCentered-Ebr7WPU, reason: not valid java name */
        public final int m2011getCenteredEbr7WPU() {
            return NavigationBarArrangement.Centered;
        }

        /* JADX INFO: renamed from: getEqualWeight-Ebr7WPU, reason: not valid java name */
        public final int m2012getEqualWeightEbr7WPU() {
            return NavigationBarArrangement.EqualWeight;
        }

        private Companion() {
        }
    }

    private /* synthetic */ NavigationBarArrangement(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ NavigationBarArrangement m2004boximpl(int i10) {
        return new NavigationBarArrangement(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m2005constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2006equalsimpl(int i10, Object obj) {
        return (obj instanceof NavigationBarArrangement) && i10 == ((NavigationBarArrangement) obj).m2010unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2007equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2008hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2009toStringimpl(int i10) {
        return m2007equalsimpl0(i10, EqualWeight) ? "EqualWeight" : m2007equalsimpl0(i10, Centered) ? "Centered" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m2006equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m2008hashCodeimpl(this.value);
    }

    public String toString() {
        return m2009toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2010unboximpl() {
        return this.value;
    }
}
