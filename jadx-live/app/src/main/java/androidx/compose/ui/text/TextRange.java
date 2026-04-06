package androidx.compose.ui.text;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class TextRange {
    public static final Companion Companion = new Companion(null);
    private static final long Zero = TextRangeKt.TextRange(0);
    private final long packedValue;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getZero-d9O1mEE, reason: not valid java name */
        public final long m6311getZerod9O1mEE() {
            return TextRange.Zero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ TextRange(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextRange m6294boximpl(long j10) {
        return new TextRange(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m6295constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: contains-5zc-tL8, reason: not valid java name */
    public static final boolean m6296contains5zctL8(long j10, long j11) {
        return (m6304getMinimpl(j10) <= m6304getMinimpl(j11)) & (m6303getMaximpl(j11) <= m6303getMaximpl(j10));
    }

    /* JADX INFO: renamed from: contains-impl, reason: not valid java name */
    public static final boolean m6297containsimpl(long j10, int i10) {
        return i10 < m6303getMaximpl(j10) && m6304getMinimpl(j10) <= i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6298equalsimpl(long j10, Object obj) {
        return (obj instanceof TextRange) && j10 == ((TextRange) obj).m6310unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6299equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getCollapsed-impl, reason: not valid java name */
    public static final boolean m6300getCollapsedimpl(long j10) {
        return m6306getStartimpl(j10) == m6301getEndimpl(j10);
    }

    /* JADX INFO: renamed from: getEnd-impl, reason: not valid java name */
    public static final int m6301getEndimpl(long j10) {
        return (int) (j10 & 4294967295L);
    }

    /* JADX INFO: renamed from: getLength-impl, reason: not valid java name */
    public static final int m6302getLengthimpl(long j10) {
        return m6303getMaximpl(j10) - m6304getMinimpl(j10);
    }

    /* JADX INFO: renamed from: getMax-impl, reason: not valid java name */
    public static final int m6303getMaximpl(long j10) {
        return Math.max(m6306getStartimpl(j10), m6301getEndimpl(j10));
    }

    /* JADX INFO: renamed from: getMin-impl, reason: not valid java name */
    public static final int m6304getMinimpl(long j10) {
        return Math.min(m6306getStartimpl(j10), m6301getEndimpl(j10));
    }

    /* JADX INFO: renamed from: getReversed-impl, reason: not valid java name */
    public static final boolean m6305getReversedimpl(long j10) {
        return m6306getStartimpl(j10) > m6301getEndimpl(j10);
    }

    /* JADX INFO: renamed from: getStart-impl, reason: not valid java name */
    public static final int m6306getStartimpl(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6307hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: intersects-5zc-tL8, reason: not valid java name */
    public static final boolean m6308intersects5zctL8(long j10, long j11) {
        return (m6304getMinimpl(j10) < m6303getMaximpl(j11)) & (m6304getMinimpl(j11) < m6303getMaximpl(j10));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6309toStringimpl(long j10) {
        return "TextRange(" + m6306getStartimpl(j10) + ", " + m6301getEndimpl(j10) + ')';
    }

    public boolean equals(Object obj) {
        return m6298equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m6307hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m6309toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6310unboximpl() {
        return this.packedValue;
    }
}
