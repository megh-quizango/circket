package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.Color;
import d9.h0;
import d9.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidColor_androidKt {
    public static final long fromColorLong(Color.Companion companion, long j10) {
        long j11 = 63 & j10;
        if (j11 >= 16) {
            j10 = (j10 & (-64)) | (j11 + 1);
        }
        h0 h0Var = i0.k;
        return Color.m4128constructorimpl(j10);
    }

    /* JADX INFO: renamed from: toColorLong-8_81llA, reason: not valid java name */
    public static final long m3996toColorLong8_81llA(long j10) {
        long j11 = 63 & j10;
        h0 h0Var = i0.k;
        return Long.compare(Long.MIN_VALUE ^ j11, -9223372036854775792L) < 0 ? j10 : (j10 & (-64)) | (j11 - 1);
    }
}
