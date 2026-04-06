package androidx.compose.ui.text.style;

import e9.d0;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TextAlign {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int Left = m6717constructorimpl(1);
    private static final int Right = m6717constructorimpl(2);
    private static final int Center = m6717constructorimpl(3);
    private static final int Justify = m6717constructorimpl(4);
    private static final int Start = m6717constructorimpl(5);
    private static final int End = m6717constructorimpl(6);
    private static final int Unspecified = m6717constructorimpl(Integer.MIN_VALUE);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getCenter-e0LSkKk, reason: not valid java name */
        public final int m6723getCentere0LSkKk() {
            return TextAlign.Center;
        }

        /* JADX INFO: renamed from: getEnd-e0LSkKk, reason: not valid java name */
        public final int m6724getEnde0LSkKk() {
            return TextAlign.End;
        }

        /* JADX INFO: renamed from: getJustify-e0LSkKk, reason: not valid java name */
        public final int m6725getJustifye0LSkKk() {
            return TextAlign.Justify;
        }

        /* JADX INFO: renamed from: getLeft-e0LSkKk, reason: not valid java name */
        public final int m6726getLefte0LSkKk() {
            return TextAlign.Left;
        }

        /* JADX INFO: renamed from: getRight-e0LSkKk, reason: not valid java name */
        public final int m6727getRighte0LSkKk() {
            return TextAlign.Right;
        }

        /* JADX INFO: renamed from: getStart-e0LSkKk, reason: not valid java name */
        public final int m6728getStarte0LSkKk() {
            return TextAlign.Start;
        }

        /* JADX INFO: renamed from: getUnspecified-e0LSkKk, reason: not valid java name */
        public final int m6729getUnspecifiede0LSkKk() {
            return TextAlign.Unspecified;
        }

        public final List<TextAlign> values() {
            return d0.i(TextAlign.m6716boximpl(m6726getLefte0LSkKk()), TextAlign.m6716boximpl(m6727getRighte0LSkKk()), TextAlign.m6716boximpl(m6723getCentere0LSkKk()), TextAlign.m6716boximpl(m6725getJustifye0LSkKk()), TextAlign.m6716boximpl(m6728getStarte0LSkKk()), TextAlign.m6716boximpl(m6724getEnde0LSkKk()));
        }

        private Companion() {
        }
    }

    private /* synthetic */ TextAlign(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextAlign m6716boximpl(int i10) {
        return new TextAlign(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m6717constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6718equalsimpl(int i10, Object obj) {
        return (obj instanceof TextAlign) && i10 == ((TextAlign) obj).m6722unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6719equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6720hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6721toStringimpl(int i10) {
        return m6719equalsimpl0(i10, Left) ? "Left" : m6719equalsimpl0(i10, Right) ? "Right" : m6719equalsimpl0(i10, Center) ? "Center" : m6719equalsimpl0(i10, Justify) ? "Justify" : m6719equalsimpl0(i10, Start) ? "Start" : m6719equalsimpl0(i10, End) ? "End" : m6719equalsimpl0(i10, Unspecified) ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m6718equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m6720hashCodeimpl(this.value);
    }

    public String toString() {
        return m6721toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m6722unboximpl() {
        return this.value;
    }
}
