package androidx.compose.ui.unit;

import androidx.compose.runtime.Stable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class DensityKt {
    @Stable
    public static final Density Density(float f, float f8) {
        return new DensityImpl(f, f8);
    }

    public static /* synthetic */ Density Density$default(float f, float f8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f8 = 1.0f;
        }
        return Density(f, f8);
    }
}
