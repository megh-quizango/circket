package androidx.compose.ui.layout;

import a5.a;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ValueInsets {
    private final long packedValue;

    private /* synthetic */ ValueInsets(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ValueInsets m5654boximpl(long j10) {
        return new ValueInsets(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5655constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5656equalsimpl(long j10, Object obj) {
        return (obj instanceof ValueInsets) && j10 == ((ValueInsets) obj).m5664unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5657equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getBottom-impl, reason: not valid java name */
    public static final int m5658getBottomimpl(long j10) {
        return (int) (j10 & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: getLeft-impl, reason: not valid java name */
    public static final int m5659getLeftimpl(long j10) {
        return (int) ((j10 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: getRight-impl, reason: not valid java name */
    public static final int m5660getRightimpl(long j10) {
        return (int) ((j10 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: getTop-impl, reason: not valid java name */
    public static final int m5661getTopimpl(long j10) {
        return (int) ((j10 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5662hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5663toStringimpl(long j10) {
        StringBuilder sb = new StringBuilder("ValueInsets(");
        sb.append((int) ((j10 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        sb.append(", ");
        sb.append((int) ((j10 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        sb.append(", ");
        sb.append((int) ((j10 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        sb.append(", ");
        return a.m(sb, (int) (j10 & WebSocketProtocol.PAYLOAD_SHORT_MAX), ')');
    }

    public boolean equals(Object obj) {
        return m5656equalsimpl(this.packedValue, obj);
    }

    public final long getPackedValue() {
        return this.packedValue;
    }

    public int hashCode() {
        return m5662hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m5663toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5664unboximpl() {
        return this.packedValue;
    }
}
