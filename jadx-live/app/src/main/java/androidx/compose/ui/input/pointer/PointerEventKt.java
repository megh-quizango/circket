package androidx.compose.ui.input.pointer;

import androidx.compose.ui.geometry.Offset;
import d9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PointerEventKt {
    @e
    public static final boolean anyChangeConsumed(PointerInputChange pointerInputChange) {
        return pointerInputChange.isConsumed();
    }

    public static final boolean changedToDown(PointerInputChange pointerInputChange) {
        return (pointerInputChange.isConsumed() || pointerInputChange.getPreviousPressed() || !pointerInputChange.getPressed()) ? false : true;
    }

    public static final boolean changedToDownIgnoreConsumed(PointerInputChange pointerInputChange) {
        return !pointerInputChange.getPreviousPressed() && pointerInputChange.getPressed();
    }

    public static final boolean changedToUp(PointerInputChange pointerInputChange) {
        return (pointerInputChange.isConsumed() || !pointerInputChange.getPreviousPressed() || pointerInputChange.getPressed()) ? false : true;
    }

    public static final boolean changedToUpIgnoreConsumed(PointerInputChange pointerInputChange) {
        return pointerInputChange.getPreviousPressed() && !pointerInputChange.getPressed();
    }

    @e
    public static final void consumeAllChanges(PointerInputChange pointerInputChange) {
        pointerInputChange.consume();
    }

    @e
    public static final void consumeDownChange(PointerInputChange pointerInputChange) {
        if (pointerInputChange.getPressed() != pointerInputChange.getPreviousPressed()) {
            pointerInputChange.consume();
        }
    }

    @e
    public static final void consumePositionChange(PointerInputChange pointerInputChange) {
        if (Offset.m3885equalsimpl0(positionChange(pointerInputChange), Offset.Companion.m3904getZeroF1C5BW0())) {
            return;
        }
        pointerInputChange.consume();
    }

    @e
    /* JADX INFO: renamed from: isOutOfBounds-O0kMr_c, reason: not valid java name */
    public static final boolean m5359isOutOfBoundsO0kMr_c(PointerInputChange pointerInputChange, long j10) {
        long jM5415getPositionF1C5BW0 = pointerInputChange.m5415getPositionF1C5BW0();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM5415getPositionF1C5BW0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM5415getPositionF1C5BW0 & 4294967295L));
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return (fIntBitsToFloat > ((float) i10)) | (fIntBitsToFloat < 0.0f) | (fIntBitsToFloat2 < 0.0f) | (fIntBitsToFloat2 > ((float) i11));
    }

    /* JADX INFO: renamed from: isOutOfBounds-jwHxaWs, reason: not valid java name */
    public static final boolean m5360isOutOfBoundsjwHxaWs(PointerInputChange pointerInputChange, long j10, long j11) {
        boolean zM5486equalsimpl0 = PointerType.m5486equalsimpl0(pointerInputChange.m5418getTypeT8wyACA(), PointerType.Companion.m5493getTouchT8wyACA());
        long jM5415getPositionF1C5BW0 = pointerInputChange.m5415getPositionF1C5BW0();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM5415getPositionF1C5BW0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM5415getPositionF1C5BW0 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j11 >> 32));
        float f = zM5486equalsimpl0 ? 1.0f : 0.0f;
        float f8 = fIntBitsToFloat3 * f;
        float f10 = ((int) (j10 >> 32)) + f8;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j11 & 4294967295L)) * f;
        return (fIntBitsToFloat > f10) | (fIntBitsToFloat < (-f8)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j10 & 4294967295L)) + fIntBitsToFloat4);
    }

    public static final long positionChange(PointerInputChange pointerInputChange) {
        return positionChangeInternal(pointerInputChange, false);
    }

    @e
    public static final boolean positionChangeConsumed(PointerInputChange pointerInputChange) {
        return pointerInputChange.isConsumed();
    }

    public static final long positionChangeIgnoreConsumed(PointerInputChange pointerInputChange) {
        return positionChangeInternal(pointerInputChange, true);
    }

    private static final long positionChangeInternal(PointerInputChange pointerInputChange, boolean z10) {
        return (z10 || !pointerInputChange.isConsumed()) ? Offset.m3892minusMKHz9U(pointerInputChange.m5415getPositionF1C5BW0(), pointerInputChange.m5416getPreviousPositionF1C5BW0()) : Offset.Companion.m3904getZeroF1C5BW0();
    }

    public static /* synthetic */ long positionChangeInternal$default(PointerInputChange pointerInputChange, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return positionChangeInternal(pointerInputChange, z10);
    }

    public static final boolean positionChanged(PointerInputChange pointerInputChange) {
        return !Offset.m3885equalsimpl0(positionChangeInternal(pointerInputChange, false), Offset.Companion.m3904getZeroF1C5BW0());
    }

    public static final boolean positionChangedIgnoreConsumed(PointerInputChange pointerInputChange) {
        return !Offset.m3885equalsimpl0(positionChangeInternal(pointerInputChange, true), Offset.Companion.m3904getZeroF1C5BW0());
    }

    private static final int toInt(boolean z10) {
        return z10 ? 1 : 0;
    }
}
