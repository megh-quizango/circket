package androidx.compose.ui.unit.fontscaling;

import a5.a;
import androidx.annotation.RestrictTo;
import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class MathUtils {
    public static final int $stable = 0;
    public static final MathUtils INSTANCE = new MathUtils();

    private MathUtils() {
    }

    public final float constrainedMap(float f, float f8, float f10, float f11, float f12) {
        return lerp(f, f8, Math.max(0.0f, Math.min(1.0f, lerpInv(f10, f11, f12))));
    }

    public final float lerp(float f, float f8, float f10) {
        return a.a(f8, f, f10, f);
    }

    public final float lerpInv(float f, float f8, float f10) {
        if (f == f8) {
            return 0.0f;
        }
        return (f10 - f) / (f8 - f);
    }
}
