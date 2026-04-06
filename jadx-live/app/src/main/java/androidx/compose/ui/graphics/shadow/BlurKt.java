package androidx.compose.ui.graphics.shadow;

import android.graphics.BlurMaskFilter;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BlurKt {
    /* JADX INFO: renamed from: configureShadow-FoewPVk, reason: not valid java name */
    public static final Paint m4834configureShadowFoewPVk(Paint paint, long j10, int i10, BlurMaskFilter blurMaskFilter, int i11) {
        paint.mo4009setColor8_81llA(j10);
        paint.mo4008setBlendModes9anfk8(i10);
        paint.mo4013setStylek9PVt8s(i11);
        Blur_androidKt.setBlurFilter(paint, blurMaskFilter);
        return paint;
    }

    /* JADX INFO: renamed from: configureShadow-FoewPVk$default, reason: not valid java name */
    public static /* synthetic */ Paint m4835configureShadowFoewPVk$default(Paint paint, long j10, int i10, BlurMaskFilter blurMaskFilter, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            j10 = Color.Companion.m4158getBlack0d7_KjU();
        }
        long j11 = j10;
        if ((i12 & 2) != 0) {
            i10 = BlendMode.Companion.m4073getSrcOver0nO6VwU();
        }
        int i13 = i10;
        if ((i12 & 4) != 0) {
            blurMaskFilter = null;
        }
        BlurMaskFilter blurMaskFilter2 = blurMaskFilter;
        if ((i12 & 8) != 0) {
            i11 = PaintingStyle.Companion.m4410getFillTiuSbCo();
        }
        return m4834configureShadowFoewPVk(paint, j11, i13, blurMaskFilter2, i11);
    }
}
