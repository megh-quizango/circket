package androidx.compose.ui.draw;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BlurKt {
    @Stable
    /* JADX INFO: renamed from: blur-1fqS-gw, reason: not valid java name */
    public static final Modifier m3653blur1fqSgw(Modifier modifier, float f, float f8, Shape shape) {
        int iM4522getDecal3opZhB0;
        boolean z10;
        if (shape != null) {
            iM4522getDecal3opZhB0 = TileMode.Companion.m4521getClamp3opZhB0();
            z10 = true;
        } else {
            iM4522getDecal3opZhB0 = TileMode.Companion.m4522getDecal3opZhB0();
            z10 = false;
        }
        float f10 = 0;
        return ((Dp.m6838compareTo0680j_4(f, Dp.m6839constructorimpl(f10)) <= 0 || Dp.m6838compareTo0680j_4(f8, Dp.m6839constructorimpl(f10)) <= 0) && !z10) ? modifier : GraphicsLayerModifierKt.graphicsLayer(modifier, new BlurKt$blur$1(f, f8, iM4522getDecal3opZhB0, shape, z10));
    }

    /* JADX INFO: renamed from: blur-1fqS-gw$default, reason: not valid java name */
    public static /* synthetic */ Modifier m3654blur1fqSgw$default(Modifier modifier, float f, float f8, BlurredEdgeTreatment blurredEdgeTreatment, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            blurredEdgeTreatment = BlurredEdgeTreatment.m3657boximpl(BlurredEdgeTreatment.Companion.m3664getRectangleGoahg());
        }
        return m3653blur1fqSgw(modifier, f, f8, blurredEdgeTreatment.m3663unboximpl());
    }

    @Stable
    /* JADX INFO: renamed from: blur-F8QBwvs, reason: not valid java name */
    public static final Modifier m3655blurF8QBwvs(Modifier modifier, float f, Shape shape) {
        return m3653blur1fqSgw(modifier, f, f, shape);
    }

    /* JADX INFO: renamed from: blur-F8QBwvs$default, reason: not valid java name */
    public static /* synthetic */ Modifier m3656blurF8QBwvs$default(Modifier modifier, float f, BlurredEdgeTreatment blurredEdgeTreatment, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            blurredEdgeTreatment = BlurredEdgeTreatment.m3657boximpl(BlurredEdgeTreatment.Companion.m3664getRectangleGoahg());
        }
        return m3655blurF8QBwvs(modifier, f, blurredEdgeTreatment.m3663unboximpl());
    }
}
