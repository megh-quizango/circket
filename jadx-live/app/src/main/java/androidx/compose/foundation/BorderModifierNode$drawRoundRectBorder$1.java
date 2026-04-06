package androidx.compose.foundation;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNode$drawRoundRectBorder$1 extends t implements c {
    final /* synthetic */ long $borderSize;
    final /* synthetic */ Stroke $borderStroke;
    final /* synthetic */ Brush $brush;
    final /* synthetic */ long $cornerRadius;
    final /* synthetic */ boolean $fillArea;
    final /* synthetic */ float $halfStroke;
    final /* synthetic */ float $strokeWidth;
    final /* synthetic */ long $topLeft;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BorderModifierNode$drawRoundRectBorder$1(boolean z10, Brush brush, long j10, float f, float f8, long j11, long j12, Stroke stroke) {
        super(1);
        this.$fillArea = z10;
        this.$brush = brush;
        this.$cornerRadius = j10;
        this.$halfStroke = f;
        this.$strokeWidth = f8;
        this.$topLeft = j11;
        this.$borderSize = j12;
        this.$borderStroke = stroke;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ContentDrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(ContentDrawScope contentDrawScope) {
        contentDrawScope.drawContent();
        if (this.$fillArea) {
            DrawScope.m4695drawRoundRectZuiqVtQ$default(contentDrawScope, this.$brush, 0L, 0L, this.$cornerRadius, 0.0f, null, null, 0, 246, null);
            return;
        }
        float fM3848getXimpl = CornerRadius.m3848getXimpl(this.$cornerRadius);
        float f = this.$halfStroke;
        if (fM3848getXimpl >= f) {
            DrawScope.m4695drawRoundRectZuiqVtQ$default(contentDrawScope, this.$brush, this.$topLeft, this.$borderSize, BorderKt.m249shrinkKibmq7A(this.$cornerRadius, f), 0.0f, this.$borderStroke, null, 0, 208, null);
            return;
        }
        float f8 = this.$strokeWidth;
        float fM3957getWidthimpl = Size.m3957getWidthimpl(contentDrawScope.mo4700getSizeNHjbRc()) - this.$strokeWidth;
        float fM3954getHeightimpl = Size.m3954getHeightimpl(contentDrawScope.mo4700getSizeNHjbRc()) - this.$strokeWidth;
        int iM4120getDifferencertfAjoo = ClipOp.Companion.m4120getDifferencertfAjoo();
        Brush brush = this.$brush;
        long j10 = this.$cornerRadius;
        DrawContext drawContext = contentDrawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4624clipRectN_I0leg(f8, f8, fM3957getWidthimpl, fM3954getHeightimpl, iM4120getDifferencertfAjoo);
            DrawScope.m4695drawRoundRectZuiqVtQ$default(contentDrawScope, brush, 0L, 0L, j10, 0.0f, null, null, 0, 246, null);
        } finally {
            a5.a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }
}
