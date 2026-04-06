package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface TransformScope {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: transformBy-d-4ec7I$default, reason: not valid java name */
    static /* synthetic */ void m521transformByd4ec7I$default(TransformScope transformScope, float f, long j10, float f8, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformBy-d-4ec7I");
        }
        if ((i10 & 1) != 0) {
            f = 1.0f;
        }
        if ((i10 & 2) != 0) {
            j10 = Offset.Companion.m3904getZeroF1C5BW0();
        }
        if ((i10 & 4) != 0) {
            f8 = 0.0f;
        }
        transformScope.mo406transformByd4ec7I(f, j10, f8);
    }

    /* JADX INFO: renamed from: transformBy-d-4ec7I */
    void mo406transformByd4ec7I(float f, long j10, float f8);
}
