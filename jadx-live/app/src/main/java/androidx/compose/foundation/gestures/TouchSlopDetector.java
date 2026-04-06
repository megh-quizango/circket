package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class TouchSlopDetector {
    private final Orientation orientation;
    private long totalPositionChange;

    /* JADX WARN: Multi-variable type inference failed */
    public TouchSlopDetector() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: calculatePostSlopOffset-tuRUvjQ, reason: not valid java name */
    private final long m515calculatePostSlopOffsettuRUvjQ(float f) {
        if (this.orientation == null) {
            long j10 = this.totalPositionChange;
            return Offset.m3892minusMKHz9U(this.totalPositionChange, Offset.m3895timestuRUvjQ(Offset.m3883divtuRUvjQ(j10, Offset.m3886getDistanceimpl(j10)), f));
        }
        float fM518mainAxisk4lQ0M = m518mainAxisk4lQ0M(this.totalPositionChange) - (Math.signum(m518mainAxisk4lQ0M(this.totalPositionChange)) * f);
        float fM517crossAxisk4lQ0M = m517crossAxisk4lQ0M(this.totalPositionChange);
        return this.orientation == Orientation.Horizontal ? OffsetKt.Offset(fM518mainAxisk4lQ0M, fM517crossAxisk4lQ0M) : OffsetKt.Offset(fM517crossAxisk4lQ0M, fM518mainAxisk4lQ0M);
    }

    /* JADX INFO: renamed from: addPointerInputChange-GcwITfU, reason: not valid java name */
    public final Offset m516addPointerInputChangeGcwITfU(PointerInputChange pointerInputChange, float f) {
        long jM3893plusMKHz9U = Offset.m3893plusMKHz9U(this.totalPositionChange, Offset.m3892minusMKHz9U(pointerInputChange.m5415getPositionF1C5BW0(), pointerInputChange.m5416getPreviousPositionF1C5BW0()));
        this.totalPositionChange = jM3893plusMKHz9U;
        if ((this.orientation == null ? Offset.m3886getDistanceimpl(jM3893plusMKHz9U) : Math.abs(m518mainAxisk4lQ0M(jM3893plusMKHz9U))) >= f) {
            return Offset.m3877boximpl(m515calculatePostSlopOffsettuRUvjQ(f));
        }
        return null;
    }

    /* JADX INFO: renamed from: crossAxis-k-4lQ0M, reason: not valid java name */
    public final float m517crossAxisk4lQ0M(long j10) {
        return this.orientation == Orientation.Horizontal ? Offset.m3889getYimpl(j10) : Offset.m3888getXimpl(j10);
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    public final float m518mainAxisk4lQ0M(long j10) {
        return this.orientation == Orientation.Horizontal ? Offset.m3888getXimpl(j10) : Offset.m3889getYimpl(j10);
    }

    public final void reset() {
        this.totalPositionChange = Offset.Companion.m3904getZeroF1C5BW0();
    }

    public TouchSlopDetector(Orientation orientation) {
        this.orientation = orientation;
        this.totalPositionChange = Offset.Companion.m3904getZeroF1C5BW0();
    }

    public /* synthetic */ TouchSlopDetector(Orientation orientation, int i10, k kVar) {
        this((i10 & 1) != 0 ? null : orientation);
    }
}
