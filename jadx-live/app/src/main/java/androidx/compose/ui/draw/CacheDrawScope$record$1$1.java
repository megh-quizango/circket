package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CacheDrawScope$record$1$1 extends t implements c {
    final /* synthetic */ c $block;
    final /* synthetic */ Density $density;
    final /* synthetic */ LayoutDirection $layoutDirection;
    final /* synthetic */ Density $prevDensity;
    final /* synthetic */ LayoutDirection $prevLayoutDirection;
    final /* synthetic */ ContentDrawScope $scope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheDrawScope$record$1$1(c cVar, ContentDrawScope contentDrawScope, Density density, LayoutDirection layoutDirection, Density density2, LayoutDirection layoutDirection2) {
        super(1);
        this.$block = cVar;
        this.$scope = contentDrawScope;
        this.$density = density;
        this.$layoutDirection = layoutDirection;
        this.$prevDensity = density2;
        this.$prevLayoutDirection = layoutDirection2;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        DrawContext drawContext = drawScope.getDrawContext();
        Density density = this.$density;
        LayoutDirection layoutDirection = this.$layoutDirection;
        drawContext.setDensity(density);
        drawContext.setLayoutDirection(layoutDirection);
        try {
            this.$block.invoke(this.$scope);
        } finally {
            DrawContext drawContext2 = drawScope.getDrawContext();
            Density density2 = this.$prevDensity;
            LayoutDirection layoutDirection2 = this.$prevLayoutDirection;
            drawContext2.setDensity(density2);
            drawContext2.setLayoutDirection(layoutDirection2);
        }
    }
}
