package androidx.compose.ui.draw;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.shadow.DropShadowPainter;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import d9.r0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class BlockDropShadowNode extends Modifier.Node implements DrawModifierNode, ObserverModifierNode, DropShadowScope {
    public static final int $stable = 0;
    private c block;
    private boolean blockRead;
    private Brush brush;
    private Density densityObject;
    private float radius;
    private DropShadowPainter shadowPainter;
    private Shape shape;
    private float spread;
    private Shadow targetShadow;
    private long offset = Offset.Companion.m3904getZeroF1C5BW0();
    private long color = Color.Companion.m4158getBlack0d7_KjU();
    private float alpha = 1.0f;
    private int blendMode = BlendMode.Companion.m4073getSrcOver0nO6VwU();

    /* JADX INFO: renamed from: androidx.compose.ui.draw.BlockDropShadowNode$obtainPainter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements a {
        public AnonymousClass1() {
            super(0);
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m3651invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m3651invoke() {
            BlockDropShadowNode.this.block.invoke(BlockDropShadowNode.this);
        }
    }

    public BlockDropShadowNode(Shape shape, c cVar) {
        this.shape = shape;
        this.block = cVar;
    }

    private final void invalidateShadow() {
        this.targetShadow = null;
        this.shadowPainter = null;
        DrawModifierNodeKt.invalidateDraw(this);
    }

    private final DropShadowPainter obtainPainter() {
        if (!this.blockRead) {
            this.blockRead = true;
            ObserverModifierNodeKt.observeReads(this, new AnonymousClass1());
        }
        Shadow shadow = this.targetShadow;
        DropShadowPainter dropShadowPainter = this.shadowPainter;
        Brush brush = getBrush();
        float fMo370toDpu2uoSUM = mo370toDpu2uoSUM(getRadius());
        float fMo370toDpu2uoSUM2 = mo370toDpu2uoSUM(getSpread());
        float fMo370toDpu2uoSUM3 = mo370toDpu2uoSUM(Float.intBitsToFloat((int) (mo3647getOffsetF1C5BW0() >> 32)));
        long jM6895constructorimpl = DpOffset.m6895constructorimpl((((long) Float.floatToRawIntBits(mo370toDpu2uoSUM(Float.intBitsToFloat((int) (mo3647getOffsetF1C5BW0() & 4294967295L))))) & 4294967295L) | (((long) Float.floatToRawIntBits(fMo370toDpu2uoSUM3)) << 32));
        if (dropShadowPainter != null && shadow != null && Dp.m6844equalsimpl0(shadow.m4846getRadiusD9Ej5fM(), fMo370toDpu2uoSUM) && Dp.m6844equalsimpl0(shadow.m4847getSpreadD9Ej5fM(), fMo370toDpu2uoSUM2) && Color.m4133equalsimpl0(shadow.m4844getColor0d7_KjU(), mo3646getColor0d7_KjU()) && s.b(shadow.getBrush(), brush) && shadow.getAlpha() == getAlpha() && BlendMode.m4042equalsimpl0(shadow.m4843getBlendMode0nO6VwU(), mo3645getBlendMode0nO6VwU()) && DpOffset.m6899equalsimpl0(shadow.m4845getOffsetRKDOV3M(), jM6895constructorimpl)) {
            return dropShadowPainter;
        }
        Shadow shadow2 = brush != null ? new Shadow(fMo370toDpu2uoSUM, brush, fMo370toDpu2uoSUM2, jM6895constructorimpl, getAlpha(), mo3645getBlendMode0nO6VwU(), (k) null) : new Shadow(fMo370toDpu2uoSUM, mo3646getColor0d7_KjU(), fMo370toDpu2uoSUM2, jM6895constructorimpl, getAlpha(), mo3645getBlendMode0nO6VwU(), (k) null);
        this.targetShadow = shadow2;
        DropShadowPainter dropShadowPainterCreateDropShadowPainter = DelegatableNodeKt.requireGraphicsContext(this).getShadowContext().createDropShadowPainter(this.shape, shadow2);
        this.shadowPainter = dropShadowPainterCreateDropShadowPainter;
        return dropShadowPainterCreateDropShadowPainter;
    }

    private final void setBlock(c cVar) {
        if (this.block != cVar) {
            this.block = cVar;
            this.blockRead = false;
            DrawModifierNodeKt.invalidateDraw(this);
        }
    }

    private final void updateDensity() {
        Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
        if (s.b(this.densityObject, densityRequireDensity)) {
            return;
        }
        this.densityObject = densityRequireDensity;
        this.block.invoke(this);
        invalidateShadow();
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        Painter.m4825drawx_KDEd0$default(obtainPainter(), contentDrawScope, contentDrawScope.mo4700getSizeNHjbRc(), 0.0f, null, 6, null);
        contentDrawScope.drawContent();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof BlockDropShadowNode)) {
            BlockDropShadowNode blockDropShadowNode = (BlockDropShadowNode) obj;
            return getAlpha() == blockDropShadowNode.getAlpha() && s.b(this.shape, blockDropShadowNode.shape) && this.block == blockDropShadowNode.block && getRadius() == blockDropShadowNode.getRadius() && getSpread() == blockDropShadowNode.getSpread() && Offset.m3885equalsimpl0(mo3647getOffsetF1C5BW0(), blockDropShadowNode.mo3647getOffsetF1C5BW0()) && Color.m4133equalsimpl0(mo3646getColor0d7_KjU(), blockDropShadowNode.mo3646getColor0d7_KjU()) && s.b(getBrush(), blockDropShadowNode.getBrush()) && BlendMode.m4042equalsimpl0(mo3645getBlendMode0nO6VwU(), blockDropShadowNode.mo3645getBlendMode0nO6VwU());
        }
        return false;
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    public float getAlpha() {
        return this.alpha;
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    /* JADX INFO: renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public int mo3645getBlendMode0nO6VwU() {
        return this.blendMode;
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    public Brush getBrush() {
        return this.brush;
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public long mo3646getColor0d7_KjU() {
        return this.color;
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
        Density density = this.densityObject;
        if (density != null) {
            return density.getDensity();
        }
        return 1.0f;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        Density density = this.densityObject;
        if (density != null) {
            return density.getFontScale();
        }
        return 1.0f;
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    /* JADX INFO: renamed from: getOffset-F1C5BW0, reason: not valid java name */
    public long mo3647getOffsetF1C5BW0() {
        return this.offset;
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    public float getRadius() {
        return this.radius;
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    public float getSpread() {
        return this.spread;
    }

    public int hashCode() {
        int iM4139hashCodeimpl = (Color.m4139hashCodeimpl(mo3646getColor0d7_KjU()) + ((Offset.m3890hashCodeimpl(mo3647getOffsetF1C5BW0()) + ((Float.hashCode(getSpread()) + ((Float.hashCode(getRadius()) + ((this.block.hashCode() + ((this.shape.hashCode() + (Float.hashCode(getAlpha()) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Brush brush = getBrush();
        return BlendMode.m4043hashCodeimpl(mo3645getBlendMode0nO6VwU()) + ((iM4139hashCodeimpl + (brush != null ? brush.hashCode() : 0)) * 31);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        super.onAttach();
        updateDensity();
    }

    @Override // androidx.compose.ui.node.DelegatableNode
    public void onDensityChange() {
        if (isAttached()) {
            updateDensity();
        }
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
        invalidateShadow();
        this.blockRead = false;
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    public void setAlpha(float f) {
        if (this.alpha == f) {
            return;
        }
        this.alpha = f;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    /* JADX INFO: renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public void mo3648setBlendModes9anfk8(int i10) {
        if (BlendMode.m4042equalsimpl0(this.blendMode, i10)) {
            return;
        }
        this.blendMode = i10;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    public void setBrush(Brush brush) {
        if (s.b(this.brush, brush)) {
            return;
        }
        this.brush = brush;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    /* JADX INFO: renamed from: setColor-8_81llA, reason: not valid java name */
    public void mo3649setColor8_81llA(long j10) {
        if (j10 == 16) {
            j10 = Color.Companion.m4158getBlack0d7_KjU();
        }
        if (Color.m4133equalsimpl0(this.color, j10)) {
            return;
        }
        this.color = j10;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    /* JADX INFO: renamed from: setOffset-k-4lQ0M, reason: not valid java name */
    public void mo3650setOffsetk4lQ0M(long j10) {
        if (Offset.m3885equalsimpl0(this.offset, j10)) {
            return;
        }
        this.offset = j10;
        DrawModifierNodeKt.invalidateDraw(this);
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    public void setRadius(float f) {
        if (this.radius == f) {
            return;
        }
        this.radius = f;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.ShadowScope
    public void setSpread(float f) {
        if (this.spread == f) {
            return;
        }
        this.spread = f;
        invalidateShadow();
    }

    public final void update(Shape shape, c cVar) {
        this.shape = shape;
        setBlock(cVar);
    }
}
