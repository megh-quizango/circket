package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EditingBufferKt {
    /* JADX INFO: renamed from: updateRangeAfterDelete-pWDy79M, reason: not valid java name */
    public static final long m1168updateRangeAfterDeletepWDy79M(long j10, long j11) {
        int iM6302getLengthimpl;
        int iM6304getMinimpl = TextRange.m6304getMinimpl(j10);
        int iM6303getMaximpl = TextRange.m6303getMaximpl(j10);
        if (TextRange.m6308intersects5zctL8(j11, j10)) {
            if (TextRange.m6296contains5zctL8(j11, j10)) {
                iM6304getMinimpl = TextRange.m6304getMinimpl(j11);
                iM6303getMaximpl = iM6304getMinimpl;
            } else {
                if (TextRange.m6296contains5zctL8(j10, j11)) {
                    iM6302getLengthimpl = TextRange.m6302getLengthimpl(j11);
                } else if (TextRange.m6297containsimpl(j11, iM6304getMinimpl)) {
                    iM6304getMinimpl = TextRange.m6304getMinimpl(j11);
                    iM6302getLengthimpl = TextRange.m6302getLengthimpl(j11);
                } else {
                    iM6303getMaximpl = TextRange.m6304getMinimpl(j11);
                }
                iM6303getMaximpl -= iM6302getLengthimpl;
            }
        } else if (iM6303getMaximpl > TextRange.m6304getMinimpl(j11)) {
            iM6304getMinimpl -= TextRange.m6302getLengthimpl(j11);
            iM6302getLengthimpl = TextRange.m6302getLengthimpl(j11);
            iM6303getMaximpl -= iM6302getLengthimpl;
        }
        return TextRangeKt.TextRange(iM6304getMinimpl, iM6303getMaximpl);
    }
}
