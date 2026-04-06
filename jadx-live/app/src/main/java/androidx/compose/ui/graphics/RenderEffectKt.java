package androidx.compose.ui.graphics;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class RenderEffectKt {
    @Stable
    /* JADX INFO: renamed from: BlurEffect-3YTHUZs, reason: not valid java name */
    public static final BlurEffect m4451BlurEffect3YTHUZs(float f, float f8, int i10) {
        return new BlurEffect(null, f, f8, i10, null);
    }

    /* JADX INFO: renamed from: BlurEffect-3YTHUZs$default, reason: not valid java name */
    public static /* synthetic */ BlurEffect m4452BlurEffect3YTHUZs$default(float f, float f8, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = TileMode.Companion.m4521getClamp3opZhB0();
        }
        return m4451BlurEffect3YTHUZs(f, f8, i10);
    }

    @Stable
    public static final OffsetEffect OffsetEffect(float f, float f8) {
        return new OffsetEffect(null, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(f8)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)), null);
    }
}
