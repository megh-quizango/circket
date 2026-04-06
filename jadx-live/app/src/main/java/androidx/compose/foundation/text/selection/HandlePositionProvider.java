package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class HandlePositionProvider implements PopupPositionProvider {
    public static final int $stable = 0;
    private final Alignment handleReferencePoint;
    private final OffsetProvider positionProvider;
    private long prevPosition = Offset.Companion.m3904getZeroF1C5BW0();

    public HandlePositionProvider(Alignment alignment, OffsetProvider offsetProvider) {
        this.handleReferencePoint = alignment;
        this.positionProvider = offsetProvider;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo345calculatePositionllwVHH4(IntRect intRect, long j10, LayoutDirection layoutDirection, long j11) {
        long jMo988provideF1C5BW0 = this.positionProvider.mo988provideF1C5BW0();
        if (!OffsetKt.m3907isSpecifiedk4lQ0M(jMo988provideF1C5BW0)) {
            jMo988provideF1C5BW0 = this.prevPosition;
        }
        this.prevPosition = jMo988provideF1C5BW0;
        return IntOffset.m6971plusqkQi6aY(IntOffset.m6971plusqkQi6aY(intRect.m6996getTopLeftnOccac(), IntOffsetKt.m6984roundk4lQ0M(jMo988provideF1C5BW0)), this.handleReferencePoint.mo3605alignKFBX0sM(j11, IntSize.Companion.m7015getZeroYbymL2g(), layoutDirection));
    }
}
