package androidx.compose.ui.node;

import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeDrawScope$record$1 extends t implements c {
    final /* synthetic */ c $block;
    final /* synthetic */ DrawModifierNode $currentDrawNode;
    final /* synthetic */ LayoutNodeDrawScope this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LayoutNodeDrawScope$record$1(LayoutNodeDrawScope layoutNodeDrawScope, DrawModifierNode drawModifierNode, c cVar) {
        super(1);
        this.this$0 = layoutNodeDrawScope;
        this.$currentDrawNode = drawModifierNode;
        this.$block = cVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.node.DrawModifierNode] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.node.DrawModifierNode] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.compose.ui.graphics.drawscope.DrawContext] */
    /* JADX WARN: Type inference failed for: r2v5 */
    public final void invoke(DrawScope drawScope) throws Throwable {
        LayoutNodeDrawScope layoutNodeDrawScope;
        Density density;
        LayoutDirection layoutDirection;
        Canvas canvas;
        long jMo4621getSizeNHjbRc;
        GraphicsLayer graphicsLayer;
        c cVar;
        Density density2;
        LayoutDirection layoutDirection2;
        Canvas canvas2;
        long jMo4621getSizeNHjbRc2;
        GraphicsLayer graphicsLayer2;
        ?? drawContext = this.this$0.drawNode;
        this.this$0.drawNode = this.$currentDrawNode;
        try {
            layoutNodeDrawScope = this.this$0;
            density = drawScope.getDrawContext().getDensity();
            layoutDirection = drawScope.getDrawContext().getLayoutDirection();
            canvas = drawScope.getDrawContext().getCanvas();
            jMo4621getSizeNHjbRc = drawScope.getDrawContext().mo4621getSizeNHjbRc();
            graphicsLayer = drawScope.getDrawContext().getGraphicsLayer();
            cVar = this.$block;
            density2 = layoutNodeDrawScope.getDrawContext().getDensity();
            layoutDirection2 = layoutNodeDrawScope.getDrawContext().getLayoutDirection();
            canvas2 = layoutNodeDrawScope.getDrawContext().getCanvas();
            jMo4621getSizeNHjbRc2 = layoutNodeDrawScope.getDrawContext().mo4621getSizeNHjbRc();
            graphicsLayer2 = layoutNodeDrawScope.getDrawContext().getGraphicsLayer();
        } catch (Throwable th) {
            th = th;
            this.this$0.drawNode = drawContext;
            throw th;
        }
        try {
            drawContext = layoutNodeDrawScope.getDrawContext();
            drawContext.setDensity(density);
            drawContext.setLayoutDirection(layoutDirection);
            drawContext.setCanvas(canvas);
            drawContext.mo4622setSizeuvyYCjk(jMo4621getSizeNHjbRc);
            drawContext.setGraphicsLayer(graphicsLayer);
            canvas.save();
            try {
                cVar.invoke(layoutNodeDrawScope);
                canvas.restore();
                DrawContext drawContext2 = layoutNodeDrawScope.getDrawContext();
                drawContext2.setDensity(density2);
                drawContext2.setLayoutDirection(layoutDirection2);
                drawContext2.setCanvas(canvas2);
                drawContext2.mo4622setSizeuvyYCjk(jMo4621getSizeNHjbRc2);
                drawContext2.setGraphicsLayer(graphicsLayer2);
                this.this$0.drawNode = drawContext;
            } finally {
            }
        } catch (Throwable th2) {
            th = th2;
            drawContext = drawContext;
            this.this$0.drawNode = drawContext;
            throw th;
        }
    }
}
