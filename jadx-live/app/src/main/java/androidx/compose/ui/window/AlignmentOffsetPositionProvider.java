package androidx.compose.ui.window;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
public final class AlignmentOffsetPositionProvider implements PopupPositionProvider {
    public static final int $stable = 0;
    private final Alignment alignment;
    private final long offset;

    public /* synthetic */ AlignmentOffsetPositionProvider(Alignment alignment, long j10, k kVar) {
        this(alignment, j10);
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo345calculatePositionllwVHH4(IntRect intRect, long j10, LayoutDirection layoutDirection, long j11) {
        Alignment alignment = this.alignment;
        IntSize.Companion companion = IntSize.Companion;
        long jMo3605alignKFBX0sM = alignment.mo3605alignKFBX0sM(companion.m7015getZeroYbymL2g(), intRect.m6994getSizeYbymL2g(), layoutDirection);
        return IntOffset.m6971plusqkQi6aY(IntOffset.m6971plusqkQi6aY(IntOffset.m6971plusqkQi6aY(intRect.m6996getTopLeftnOccac(), jMo3605alignKFBX0sM), IntOffset.m6975unaryMinusnOccac(this.alignment.mo3605alignKFBX0sM(companion.m7015getZeroYbymL2g(), j11, layoutDirection))), IntOffset.m6961constructorimpl((((long) (IntOffset.m6967getXimpl(this.offset) * (layoutDirection == LayoutDirection.Ltr ? 1 : -1))) << 32) | (((long) IntOffset.m6968getYimpl(this.offset)) & 4294967295L)));
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    /* JADX INFO: renamed from: getOffset-nOcc-ac, reason: not valid java name */
    public final long m7098getOffsetnOccac() {
        return this.offset;
    }

    private AlignmentOffsetPositionProvider(Alignment alignment, long j10) {
        this.alignment = alignment;
        this.offset = j10;
    }
}
