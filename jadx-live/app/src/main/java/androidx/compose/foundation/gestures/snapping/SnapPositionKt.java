package androidx.compose.foundation.gestures.snapping;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SnapPositionKt {
    public static final float calculateDistanceToDesiredSnapPosition(int i10, int i11, int i12, int i13, int i14, int i15, SnapPosition snapPosition, int i16) {
        return i14 - snapPosition.position(i10, i13, i11, i12, i15, i16);
    }
}
