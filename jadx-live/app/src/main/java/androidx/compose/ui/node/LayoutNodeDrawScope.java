package androidx.compose.ui.node;

import androidx.annotation.FloatRange;
import androidx.compose.foundation.b;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.e;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class LayoutNodeDrawScope implements DrawScope, ContentDrawScope {
    public static final int $stable = 0;
    private final CanvasDrawScope canvasDrawScope;
    private DrawModifierNode drawNode;

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutNodeDrawScope() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: draw-eZhPAX0$ui_release, reason: not valid java name */
    public final void m5766draweZhPAX0$ui_release(Canvas canvas, long j10, NodeCoordinator nodeCoordinator, Modifier.Node node, GraphicsLayer graphicsLayer) {
        int iM5856constructorimpl = NodeKind.m5856constructorimpl(4);
        Modifier.Node nodePop = node;
        MutableVector mutableVector = null;
        while (nodePop != null) {
            if (nodePop instanceof DrawModifierNode) {
                m5767drawDirecteZhPAX0$ui_release(canvas, j10, nodeCoordinator, (DrawModifierNode) nodePop, graphicsLayer);
            } else if ((nodePop.getKindSet$ui_release() & iM5856constructorimpl) != 0 && (nodePop instanceof DelegatingNode)) {
                int i10 = 0;
                for (Modifier.Node delegate$ui_release = ((DelegatingNode) nodePop).getDelegate$ui_release(); delegate$ui_release != null; delegate$ui_release = delegate$ui_release.getChild$ui_release()) {
                    if ((delegate$ui_release.getKindSet$ui_release() & iM5856constructorimpl) != 0) {
                        i10++;
                        if (i10 == 1) {
                            nodePop = delegate$ui_release;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (nodePop != null) {
                                mutableVector.add(nodePop);
                                nodePop = null;
                            }
                            mutableVector.add(delegate$ui_release);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            nodePop = DelegatableNodeKt.pop(mutableVector);
        }
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawArc-illE91I */
    public void mo4597drawArcillE91I(Brush brush, float f, float f8, boolean z10, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4597drawArcillE91I(brush, f, f8, z10, j10, j11, f10, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawArc-yD3GUKo */
    public void mo4598drawArcyD3GUKo(long j10, float f, float f8, boolean z10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4598drawArcyD3GUKo(j10, f, f8, z10, j11, j12, f10, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-V9BoPsw */
    public void mo4599drawCircleV9BoPsw(Brush brush, float f, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4599drawCircleV9BoPsw(brush, f, j10, f8, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg */
    public void mo4600drawCircleVaOC9Bg(long j10, float f, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4600drawCircleVaOC9Bg(j10, f, j11, f8, drawStyle, colorFilter, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    @Override // androidx.compose.ui.graphics.drawscope.ContentDrawScope
    public void drawContent() {
        Canvas canvas = getDrawContext().getCanvas();
        DrawModifierNode drawModifierNode = this.drawNode;
        if (drawModifierNode == null) {
            throw b.l("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        Modifier.Node nodeNextDrawNode = LayoutNodeDrawScopeKt.nextDrawNode(drawModifierNode);
        if (nodeNextDrawNode == 0) {
            NodeCoordinator nodeCoordinatorM5696requireCoordinator64DMado = DelegatableNodeKt.m5696requireCoordinator64DMado(drawModifierNode, NodeKind.m5856constructorimpl(4));
            if (nodeCoordinatorM5696requireCoordinator64DMado.getTail() == drawModifierNode.getNode()) {
                nodeCoordinatorM5696requireCoordinator64DMado = nodeCoordinatorM5696requireCoordinator64DMado.getWrapped$ui_release();
                s.d(nodeCoordinatorM5696requireCoordinator64DMado);
            }
            nodeCoordinatorM5696requireCoordinator64DMado.performDraw(canvas, getDrawContext().getGraphicsLayer());
            return;
        }
        int iM5856constructorimpl = NodeKind.m5856constructorimpl(4);
        MutableVector mutableVector = null;
        while (nodeNextDrawNode != 0) {
            if (nodeNextDrawNode instanceof DrawModifierNode) {
                performDraw((DrawModifierNode) nodeNextDrawNode, canvas, getDrawContext().getGraphicsLayer());
            } else if ((nodeNextDrawNode.getKindSet$ui_release() & iM5856constructorimpl) != 0 && (nodeNextDrawNode instanceof DelegatingNode)) {
                Modifier.Node delegate$ui_release = ((DelegatingNode) nodeNextDrawNode).getDelegate$ui_release();
                int i10 = 0;
                nodeNextDrawNode = nodeNextDrawNode;
                while (delegate$ui_release != null) {
                    if ((delegate$ui_release.getKindSet$ui_release() & iM5856constructorimpl) != 0) {
                        i10++;
                        if (i10 == 1) {
                            nodeNextDrawNode = delegate$ui_release;
                        } else {
                            if (mutableVector == null) {
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            }
                            if (nodeNextDrawNode != 0) {
                                mutableVector.add(nodeNextDrawNode);
                                nodeNextDrawNode = 0;
                            }
                            mutableVector.add(delegate$ui_release);
                        }
                    }
                    delegate$ui_release = delegate$ui_release.getChild$ui_release();
                    nodeNextDrawNode = nodeNextDrawNode;
                }
                if (i10 == 1) {
                }
            }
            nodeNextDrawNode = DelegatableNodeKt.pop(mutableVector);
        }
    }

    /* JADX INFO: renamed from: drawDirect-eZhPAX0$ui_release, reason: not valid java name */
    public final void m5767drawDirecteZhPAX0$ui_release(Canvas canvas, long j10, NodeCoordinator nodeCoordinator, DrawModifierNode drawModifierNode, GraphicsLayer graphicsLayer) {
        DrawModifierNode drawModifierNode2 = this.drawNode;
        this.drawNode = drawModifierNode;
        CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
        LayoutDirection layoutDirection = nodeCoordinator.getLayoutDirection();
        Density density = canvasDrawScope.getDrawContext().getDensity();
        LayoutDirection layoutDirection2 = canvasDrawScope.getDrawContext().getLayoutDirection();
        Canvas canvas2 = canvasDrawScope.getDrawContext().getCanvas();
        long jMo4621getSizeNHjbRc = canvasDrawScope.getDrawContext().mo4621getSizeNHjbRc();
        GraphicsLayer graphicsLayer2 = canvasDrawScope.getDrawContext().getGraphicsLayer();
        DrawContext drawContext = canvasDrawScope.getDrawContext();
        drawContext.setDensity(nodeCoordinator);
        drawContext.setLayoutDirection(layoutDirection);
        drawContext.setCanvas(canvas);
        drawContext.mo4622setSizeuvyYCjk(j10);
        drawContext.setGraphicsLayer(graphicsLayer);
        canvas.save();
        try {
            drawModifierNode.draw(this);
            canvas.restore();
            DrawContext drawContext2 = canvasDrawScope.getDrawContext();
            drawContext2.setDensity(density);
            drawContext2.setLayoutDirection(layoutDirection2);
            drawContext2.setCanvas(canvas2);
            drawContext2.mo4622setSizeuvyYCjk(jMo4621getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer2);
            this.drawNode = drawModifierNode2;
        } catch (Throwable th) {
            canvas.restore();
            DrawContext drawContext3 = canvasDrawScope.getDrawContext();
            drawContext3.setDensity(density);
            drawContext3.setLayoutDirection(layoutDirection2);
            drawContext3.setCanvas(canvas2);
            drawContext3.mo4622setSizeuvyYCjk(jMo4621getSizeNHjbRc);
            drawContext3.setGraphicsLayer(graphicsLayer2);
            throw th;
        }
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    @e
    /* JADX INFO: renamed from: drawImage-9jGpkUE */
    public /* synthetic */ void mo4601drawImage9jGpkUE(ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4601drawImage9jGpkUE(imageBitmap, j10, j11, j12, j13, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawImage-AZ2fEMs */
    public void mo4602drawImageAZ2fEMs(ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11) {
        this.canvasDrawScope.mo4602drawImageAZ2fEMs(imageBitmap, j10, j11, j12, j13, f, drawStyle, colorFilter, i10, i11);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawImage-gbVJVH8 */
    public void mo4603drawImagegbVJVH8(ImageBitmap imageBitmap, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4603drawImagegbVJVH8(imageBitmap, j10, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawLine-1RTmtNc */
    public void mo4604drawLine1RTmtNc(Brush brush, long j10, long j11, float f, int i10, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i11) {
        this.canvasDrawScope.mo4604drawLine1RTmtNc(brush, j10, j11, f, i10, pathEffect, f8, colorFilter, i11);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawLine-NGM6Ib0 */
    public void mo4605drawLineNGM6Ib0(long j10, long j11, long j12, float f, int i10, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i11) {
        this.canvasDrawScope.mo4605drawLineNGM6Ib0(j10, j11, j12, f, i10, pathEffect, f8, colorFilter, i11);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawOval-AsUm42w */
    public void mo4606drawOvalAsUm42w(Brush brush, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4606drawOvalAsUm42w(brush, j10, j11, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawOval-n-J9OG0 */
    public void mo4607drawOvalnJ9OG0(long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4607drawOvalnJ9OG0(j10, j11, j12, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-GBMwjPU */
    public void mo4608drawPathGBMwjPU(Path path, Brush brush, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4608drawPathGBMwjPU(path, brush, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-LG529CI */
    public void mo4609drawPathLG529CI(Path path, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4609drawPathLG529CI(path, j10, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPoints-F8ZwMP8 */
    public void mo4610drawPointsF8ZwMP8(List<Offset> list, int i10, long j10, float f, int i11, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i12) {
        this.canvasDrawScope.mo4610drawPointsF8ZwMP8(list, i10, j10, f, i11, pathEffect, f8, colorFilter, i12);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPoints-Gsft0Ws */
    public void mo4611drawPointsGsft0Ws(List<Offset> list, int i10, Brush brush, float f, int i11, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i12) {
        this.canvasDrawScope.mo4611drawPointsGsft0Ws(list, i10, brush, f, i11, pathEffect, f8, colorFilter, i12);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-AsUm42w */
    public void mo4612drawRectAsUm42w(Brush brush, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4612drawRectAsUm42w(brush, j10, j11, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-n-J9OG0 */
    public void mo4613drawRectnJ9OG0(long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4613drawRectnJ9OG0(j10, j11, j12, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ */
    public void mo4614drawRoundRectZuiqVtQ(Brush brush, long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4614drawRoundRectZuiqVtQ(brush, j10, j11, j12, f, drawStyle, colorFilter, i10);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA */
    public void mo4615drawRoundRectuAw5IA(long j10, long j11, long j12, long j13, DrawStyle drawStyle, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, ColorFilter colorFilter, int i10) {
        this.canvasDrawScope.mo4615drawRoundRectuAw5IA(j10, j11, j12, j13, drawStyle, f, colorFilter, i10);
    }

    public final CanvasDrawScope getCanvasDrawScope() {
        return this.canvasDrawScope;
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: getCenter-F1C5BW0 */
    public long mo4699getCenterF1C5BW0() {
        return this.canvasDrawScope.mo4699getCenterF1C5BW0();
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.canvasDrawScope.getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public DrawContext getDrawContext() {
        return this.canvasDrawScope.getDrawContext();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.canvasDrawScope.getFontScale();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public LayoutDirection getLayoutDirection() {
        return this.canvasDrawScope.getLayoutDirection();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: getSize-NH-jbRc */
    public long mo4700getSizeNHjbRc() {
        return this.canvasDrawScope.mo4700getSizeNHjbRc();
    }

    public final void performDraw(DrawModifierNode drawModifierNode, Canvas canvas, GraphicsLayer graphicsLayer) {
        NodeCoordinator nodeCoordinatorM5696requireCoordinator64DMado = DelegatableNodeKt.m5696requireCoordinator64DMado(drawModifierNode, NodeKind.m5856constructorimpl(4));
        nodeCoordinatorM5696requireCoordinator64DMado.getLayoutNode().getMDrawScope$ui_release().m5767drawDirecteZhPAX0$ui_release(canvas, IntSizeKt.m7022toSizeozmzZPI(nodeCoordinatorM5696requireCoordinator64DMado.mo5551getSizeYbymL2g()), nodeCoordinatorM5696requireCoordinator64DMado, drawModifierNode, graphicsLayer);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: record-JVtK1S4 */
    public void mo4701recordJVtK1S4(GraphicsLayer graphicsLayer, long j10, c cVar) {
        graphicsLayer.m4794recordmLhObY(this, getLayoutDirection(), j10, new LayoutNodeDrawScope$record$1(this, this.drawNode, cVar));
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    public int mo367roundToPxR2X_6o(long j10) {
        return this.canvasDrawScope.mo367roundToPxR2X_6o(j10);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    public int mo368roundToPx0680j_4(float f) {
        return this.canvasDrawScope.mo368roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    @Stable
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public float mo369toDpGaN1DYA(long j10) {
        return this.canvasDrawScope.mo369toDpGaN1DYA(j10);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo370toDpu2uoSUM(float f) {
        return this.canvasDrawScope.mo370toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    public long mo372toDpSizekrfVVM(long j10) {
        return this.canvasDrawScope.mo372toDpSizekrfVVM(j10);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toPx--R2X_6o */
    public float mo373toPxR2X_6o(long j10) {
        return this.canvasDrawScope.mo373toPxR2X_6o(j10);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toPx-0680j_4 */
    public float mo374toPx0680j_4(float f) {
        return this.canvasDrawScope.mo374toPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    public Rect toRect(DpRect dpRect) {
        return this.canvasDrawScope.toRect(dpRect);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    public long mo375toSizeXkaWNTQ(long j10) {
        return this.canvasDrawScope.mo375toSizeXkaWNTQ(j10);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    @Stable
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public long mo376toSp0xMU5do(float f) {
        return this.canvasDrawScope.mo376toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo377toSpkPz2Gy4(float f) {
        return this.canvasDrawScope.mo377toSpkPz2Gy4(f);
    }

    public LayoutNodeDrawScope(CanvasDrawScope canvasDrawScope) {
        this.canvasDrawScope = canvasDrawScope;
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM */
    public float mo371toDpu2uoSUM(int i10) {
        return this.canvasDrawScope.mo371toDpu2uoSUM(i10);
    }

    @Override // androidx.compose.ui.unit.Density
    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    public long mo378toSpkPz2Gy4(int i10) {
        return this.canvasDrawScope.mo378toSpkPz2Gy4(i10);
    }

    public /* synthetic */ LayoutNodeDrawScope(CanvasDrawScope canvasDrawScope, int i10, k kVar) {
        this((i10 & 1) != 0 ? new CanvasDrawScope() : canvasDrawScope);
    }
}
