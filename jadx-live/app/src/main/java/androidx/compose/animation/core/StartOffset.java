package androidx.compose.animation.core;

import d9.o;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class StartOffset {
    private final long value;

    private /* synthetic */ StartOffset(long j10) {
        this.value = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ StartOffset m165boximpl(long j10) {
        return new StartOffset(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static long m167constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ long m168constructorimpl$default(int i10, int i11, int i12, k kVar) {
        if ((i12 & 2) != 0) {
            i11 = StartOffsetType.Companion.m183getDelayEo1U57Q();
        }
        return m166constructorimpl(i10, i11);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m169equalsimpl(long j10, Object obj) {
        return (obj instanceof StartOffset) && j10 == ((StartOffset) obj).m175unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m170equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getOffsetMillis-impl, reason: not valid java name */
    public static final int m171getOffsetMillisimpl(long j10) {
        return Math.abs((int) j10);
    }

    /* JADX INFO: renamed from: getOffsetType-Eo1U57Q, reason: not valid java name */
    public static final int m172getOffsetTypeEo1U57Q(long j10) {
        boolean z10 = j10 > 0;
        if (z10) {
            return StartOffsetType.Companion.m184getFastForwardEo1U57Q();
        }
        if (z10) {
            throw new o();
        }
        return StartOffsetType.Companion.m183getDelayEo1U57Q();
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m173hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m174toStringimpl(long j10) {
        return "StartOffset(value=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return m169equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m173hashCodeimpl(this.value);
    }

    public String toString() {
        return m174toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m175unboximpl() {
        return this.value;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m166constructorimpl(int i10, int i11) {
        return m167constructorimpl(i10 * i11);
    }
}
