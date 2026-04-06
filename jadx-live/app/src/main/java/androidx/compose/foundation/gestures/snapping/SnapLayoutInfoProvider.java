package androidx.compose.foundation.gestures.snapping;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface SnapLayoutInfoProvider {
    default float calculateApproachOffset(float f, float f8) {
        return f8;
    }

    float calculateSnapOffset(float f);
}
