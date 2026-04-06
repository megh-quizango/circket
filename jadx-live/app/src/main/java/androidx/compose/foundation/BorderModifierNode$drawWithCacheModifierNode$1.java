package androidx.compose.foundation;

import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.unit.Dp;
import d9.o;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNode$drawWithCacheModifierNode$1 extends t implements c {
    final /* synthetic */ BorderModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BorderModifierNode$drawWithCacheModifierNode$1(BorderModifierNode borderModifierNode) {
        super(1);
        this.this$0 = borderModifierNode;
    }

    @Override // s9.c
    public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
        if (cacheDrawScope.mo374toPx0680j_4(this.this$0.m252getWidthD9Ej5fM()) < 0.0f || Size.m3956getMinDimensionimpl(cacheDrawScope.m3669getSizeNHjbRc()) <= 0.0f) {
            return BorderKt.drawContentWithoutBorder(cacheDrawScope);
        }
        float f = 2;
        float fMin = Math.min(Dp.m6844equalsimpl0(this.this$0.m252getWidthD9Ej5fM(), Dp.Companion.m6857getHairlineD9Ej5fM()) ? 1.0f : (float) Math.ceil(cacheDrawScope.mo374toPx0680j_4(this.this$0.m252getWidthD9Ej5fM())), (float) Math.ceil(Size.m3956getMinDimensionimpl(cacheDrawScope.m3669getSizeNHjbRc()) / f));
        float f8 = fMin / f;
        long jOffset = OffsetKt.Offset(f8, f8);
        long jSize = SizeKt.Size(Size.m3957getWidthimpl(cacheDrawScope.m3669getSizeNHjbRc()) - fMin, Size.m3954getHeightimpl(cacheDrawScope.m3669getSizeNHjbRc()) - fMin);
        boolean z10 = f * fMin > Size.m3956getMinDimensionimpl(cacheDrawScope.m3669getSizeNHjbRc());
        Outline outlineMo282createOutlinePq9zytI = this.this$0.getShape().mo282createOutlinePq9zytI(cacheDrawScope.m3669getSizeNHjbRc(), cacheDrawScope.getLayoutDirection(), cacheDrawScope);
        if (outlineMo282createOutlinePq9zytI instanceof Outline.Generic) {
            BorderModifierNode borderModifierNode = this.this$0;
            return borderModifierNode.drawGenericBorder(cacheDrawScope, borderModifierNode.getBrush(), (Outline.Generic) outlineMo282createOutlinePq9zytI, z10, fMin);
        }
        if (outlineMo282createOutlinePq9zytI instanceof Outline.Rounded) {
            BorderModifierNode borderModifierNode2 = this.this$0;
            return borderModifierNode2.m251drawRoundRectBorderJqoCqck(cacheDrawScope, borderModifierNode2.getBrush(), (Outline.Rounded) outlineMo282createOutlinePq9zytI, jOffset, jSize, z10, fMin);
        }
        if (outlineMo282createOutlinePq9zytI instanceof Outline.Rectangle) {
            return BorderKt.m248drawRectBorderNsqcLGU(cacheDrawScope, this.this$0.getBrush(), jOffset, jSize, z10, fMin);
        }
        throw new o();
    }
}
