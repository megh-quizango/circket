package androidx.compose.ui.graphics.drawscope;

import androidx.annotation.FloatRange;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import d9.e;
import d9.o;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CanvasDrawScope implements DrawScope {
    private Paint fillPaint;
    private Paint strokePaint;
    private final DrawParams drawParams = new DrawParams(null, null, null, 0, 15, null);
    private final DrawContext drawContext = new DrawContext() { // from class: androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1
        private GraphicsLayer graphicsLayer;
        private final DrawTransform transform = CanvasDrawScopeKt.asDrawTransform(this);

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public Canvas getCanvas() {
            return this.this$0.getDrawParams().getCanvas();
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public Density getDensity() {
            return this.this$0.getDrawParams().getDensity();
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public GraphicsLayer getGraphicsLayer() {
            return this.graphicsLayer;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public LayoutDirection getLayoutDirection() {
            return this.this$0.getDrawParams().getLayoutDirection();
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public long mo4621getSizeNHjbRc() {
            return this.this$0.getDrawParams().m4619getSizeNHjbRc();
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public DrawTransform getTransform() {
            return this.transform;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public void setCanvas(Canvas canvas) {
            this.this$0.getDrawParams().setCanvas(canvas);
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public void setDensity(Density density) {
            this.this$0.getDrawParams().setDensity(density);
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public void setGraphicsLayer(GraphicsLayer graphicsLayer) {
            this.graphicsLayer = graphicsLayer;
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        public void setLayoutDirection(LayoutDirection layoutDirection) {
            this.this$0.getDrawParams().setLayoutDirection(layoutDirection);
        }

        @Override // androidx.compose.ui.graphics.drawscope.DrawContext
        /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
        public void mo4622setSizeuvyYCjk(long j10) {
            this.this$0.getDrawParams().m4620setSizeuvyYCjk(j10);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DrawParams {
        private Canvas canvas;
        private Density density;
        private LayoutDirection layoutDirection;
        private long size;

        public /* synthetic */ DrawParams(Density density, LayoutDirection layoutDirection, Canvas canvas, long j10, k kVar) {
            this(density, layoutDirection, canvas, j10);
        }

        /* JADX INFO: renamed from: copy-Ug5Nnss$default, reason: not valid java name */
        public static /* synthetic */ DrawParams m4616copyUg5Nnss$default(DrawParams drawParams, Density density, LayoutDirection layoutDirection, Canvas canvas, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                density = drawParams.density;
            }
            if ((i10 & 2) != 0) {
                layoutDirection = drawParams.layoutDirection;
            }
            if ((i10 & 4) != 0) {
                canvas = drawParams.canvas;
            }
            if ((i10 & 8) != 0) {
                j10 = drawParams.size;
            }
            Canvas canvas2 = canvas;
            return drawParams.m4618copyUg5Nnss(density, layoutDirection, canvas2, j10);
        }

        public final Density component1() {
            return this.density;
        }

        public final LayoutDirection component2() {
            return this.layoutDirection;
        }

        public final Canvas component3() {
            return this.canvas;
        }

        /* JADX INFO: renamed from: component4-NH-jbRc, reason: not valid java name */
        public final long m4617component4NHjbRc() {
            return this.size;
        }

        /* JADX INFO: renamed from: copy-Ug5Nnss, reason: not valid java name */
        public final DrawParams m4618copyUg5Nnss(Density density, LayoutDirection layoutDirection, Canvas canvas, long j10) {
            return new DrawParams(density, layoutDirection, canvas, j10, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) obj;
            return s.b(this.density, drawParams.density) && this.layoutDirection == drawParams.layoutDirection && s.b(this.canvas, drawParams.canvas) && Size.m3953equalsimpl0(this.size, drawParams.size);
        }

        public final Canvas getCanvas() {
            return this.canvas;
        }

        public final Density getDensity() {
            return this.density;
        }

        public final LayoutDirection getLayoutDirection() {
            return this.layoutDirection;
        }

        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public final long m4619getSizeNHjbRc() {
            return this.size;
        }

        public int hashCode() {
            return Size.m3958hashCodeimpl(this.size) + ((this.canvas.hashCode() + ((this.layoutDirection.hashCode() + (this.density.hashCode() * 31)) * 31)) * 31);
        }

        public final void setCanvas(Canvas canvas) {
            this.canvas = canvas;
        }

        public final void setDensity(Density density) {
            this.density = density;
        }

        public final void setLayoutDirection(LayoutDirection layoutDirection) {
            this.layoutDirection = layoutDirection;
        }

        /* JADX INFO: renamed from: setSize-uvyYCjk, reason: not valid java name */
        public final void m4620setSizeuvyYCjk(long j10) {
            this.size = j10;
        }

        public String toString() {
            return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + ((Object) Size.m3961toStringimpl(this.size)) + ')';
        }

        private DrawParams(Density density, LayoutDirection layoutDirection, Canvas canvas, long j10) {
            this.density = density;
            this.layoutDirection = layoutDirection;
            this.canvas = canvas;
            this.size = j10;
        }

        public /* synthetic */ DrawParams(Density density, LayoutDirection layoutDirection, Canvas canvas, long j10, int i10, k kVar) {
            this((i10 & 1) != 0 ? DrawContextKt.getDefaultDensity() : density, (i10 & 2) != 0 ? LayoutDirection.Ltr : layoutDirection, (i10 & 4) != 0 ? EmptyCanvas.INSTANCE : canvas, (i10 & 8) != 0 ? Size.Companion.m3966getZeroNHjbRc() : j10, null);
        }
    }

    /* JADX INFO: renamed from: configurePaint-2qPWKa0, reason: not valid java name */
    private final Paint m4587configurePaint2qPWKa0(long j10, DrawStyle drawStyle, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, ColorFilter colorFilter, int i10, int i11) {
        Paint paintSelectPaint = selectPaint(drawStyle);
        long jM4595modulate5vOe2sY = m4595modulate5vOe2sY(j10, f);
        if (!Color.m4133equalsimpl0(paintSelectPaint.mo4003getColor0d7_KjU(), jM4595modulate5vOe2sY)) {
            paintSelectPaint.mo4009setColor8_81llA(jM4595modulate5vOe2sY);
        }
        if (paintSelectPaint.getShader() != null) {
            paintSelectPaint.setShader(null);
        }
        if (!s.b(paintSelectPaint.getColorFilter(), colorFilter)) {
            paintSelectPaint.setColorFilter(colorFilter);
        }
        if (!BlendMode.m4042equalsimpl0(paintSelectPaint.mo4002getBlendMode0nO6VwU(), i10)) {
            paintSelectPaint.mo4008setBlendModes9anfk8(i10);
        }
        if (!FilterQuality.m4227equalsimpl0(paintSelectPaint.mo4004getFilterQualityfv9h1I(), i11)) {
            paintSelectPaint.mo4010setFilterQualityvDHp3xo(i11);
        }
        return paintSelectPaint;
    }

    /* JADX INFO: renamed from: configurePaint-2qPWKa0$default, reason: not valid java name */
    public static /* synthetic */ Paint m4588configurePaint2qPWKa0$default(CanvasDrawScope canvasDrawScope, long j10, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i10, int i11, int i12, Object obj) {
        return canvasDrawScope.m4587configurePaint2qPWKa0(j10, drawStyle, f, colorFilter, i10, (i12 & 32) != 0 ? DrawScope.Companion.m4703getDefaultFilterQualityfv9h1I() : i11);
    }

    /* JADX INFO: renamed from: configurePaint-swdJneE, reason: not valid java name */
    private final Paint m4589configurePaintswdJneE(Brush brush, DrawStyle drawStyle, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, ColorFilter colorFilter, int i10, int i11) {
        Paint paintSelectPaint = selectPaint(drawStyle);
        if (brush != null) {
            brush.mo4078applyToPq9zytI(mo4700getSizeNHjbRc(), paintSelectPaint, f);
        } else {
            if (paintSelectPaint.getShader() != null) {
                paintSelectPaint.setShader(null);
            }
            long jMo4003getColor0d7_KjU = paintSelectPaint.mo4003getColor0d7_KjU();
            Color.Companion companion = Color.Companion;
            if (!Color.m4133equalsimpl0(jMo4003getColor0d7_KjU, companion.m4158getBlack0d7_KjU())) {
                paintSelectPaint.mo4009setColor8_81llA(companion.m4158getBlack0d7_KjU());
            }
            if (paintSelectPaint.getAlpha() != f) {
                paintSelectPaint.setAlpha(f);
            }
        }
        if (!s.b(paintSelectPaint.getColorFilter(), colorFilter)) {
            paintSelectPaint.setColorFilter(colorFilter);
        }
        if (!BlendMode.m4042equalsimpl0(paintSelectPaint.mo4002getBlendMode0nO6VwU(), i10)) {
            paintSelectPaint.mo4008setBlendModes9anfk8(i10);
        }
        if (!FilterQuality.m4227equalsimpl0(paintSelectPaint.mo4004getFilterQualityfv9h1I(), i11)) {
            paintSelectPaint.mo4010setFilterQualityvDHp3xo(i11);
        }
        return paintSelectPaint;
    }

    /* JADX INFO: renamed from: configurePaint-swdJneE$default, reason: not valid java name */
    public static /* synthetic */ Paint m4590configurePaintswdJneE$default(CanvasDrawScope canvasDrawScope, Brush brush, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i10, int i11, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            i11 = DrawScope.Companion.m4703getDefaultFilterQualityfv9h1I();
        }
        return canvasDrawScope.m4589configurePaintswdJneE(brush, drawStyle, f, colorFilter, i10, i11);
    }

    /* JADX INFO: renamed from: configureStrokePaint-Q_0CZUI, reason: not valid java name */
    private final Paint m4591configureStrokePaintQ_0CZUI(long j10, float f, float f8, int i10, int i11, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, ColorFilter colorFilter, int i12, int i13) {
        Paint paintObtainStrokePaint = obtainStrokePaint();
        long jM4595modulate5vOe2sY = m4595modulate5vOe2sY(j10, f10);
        if (!Color.m4133equalsimpl0(paintObtainStrokePaint.mo4003getColor0d7_KjU(), jM4595modulate5vOe2sY)) {
            paintObtainStrokePaint.mo4009setColor8_81llA(jM4595modulate5vOe2sY);
        }
        if (paintObtainStrokePaint.getShader() != null) {
            paintObtainStrokePaint.setShader(null);
        }
        if (!s.b(paintObtainStrokePaint.getColorFilter(), colorFilter)) {
            paintObtainStrokePaint.setColorFilter(colorFilter);
        }
        if (!BlendMode.m4042equalsimpl0(paintObtainStrokePaint.mo4002getBlendMode0nO6VwU(), i12)) {
            paintObtainStrokePaint.mo4008setBlendModes9anfk8(i12);
        }
        if (paintObtainStrokePaint.getStrokeWidth() != f) {
            paintObtainStrokePaint.setStrokeWidth(f);
        }
        if (paintObtainStrokePaint.getStrokeMiterLimit() != f8) {
            paintObtainStrokePaint.setStrokeMiterLimit(f8);
        }
        if (!StrokeCap.m4497equalsimpl0(paintObtainStrokePaint.mo4005getStrokeCapKaPHkGw(), i10)) {
            paintObtainStrokePaint.mo4011setStrokeCapBeK7IIE(i10);
        }
        if (!StrokeJoin.m4507equalsimpl0(paintObtainStrokePaint.mo4006getStrokeJoinLxFBmk8(), i11)) {
            paintObtainStrokePaint.mo4012setStrokeJoinWw9F2mQ(i11);
        }
        if (!s.b(paintObtainStrokePaint.getPathEffect(), pathEffect)) {
            paintObtainStrokePaint.setPathEffect(pathEffect);
        }
        if (!FilterQuality.m4227equalsimpl0(paintObtainStrokePaint.mo4004getFilterQualityfv9h1I(), i13)) {
            paintObtainStrokePaint.mo4010setFilterQualityvDHp3xo(i13);
        }
        return paintObtainStrokePaint;
    }

    /* JADX INFO: renamed from: configureStrokePaint-Q_0CZUI$default, reason: not valid java name */
    public static /* synthetic */ Paint m4592configureStrokePaintQ_0CZUI$default(CanvasDrawScope canvasDrawScope, long j10, float f, float f8, int i10, int i11, PathEffect pathEffect, float f10, ColorFilter colorFilter, int i12, int i13, int i14, Object obj) {
        return canvasDrawScope.m4591configureStrokePaintQ_0CZUI(j10, f, f8, i10, i11, pathEffect, f10, colorFilter, i12, (i14 & 512) != 0 ? DrawScope.Companion.m4703getDefaultFilterQualityfv9h1I() : i13);
    }

    /* JADX INFO: renamed from: configureStrokePaint-ho4zsrM, reason: not valid java name */
    private final Paint m4593configureStrokePaintho4zsrM(Brush brush, float f, float f8, int i10, int i11, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, ColorFilter colorFilter, int i12, int i13) {
        Paint paintObtainStrokePaint = obtainStrokePaint();
        if (brush != null) {
            brush.mo4078applyToPq9zytI(mo4700getSizeNHjbRc(), paintObtainStrokePaint, f10);
        } else if (paintObtainStrokePaint.getAlpha() != f10) {
            paintObtainStrokePaint.setAlpha(f10);
        }
        if (!s.b(paintObtainStrokePaint.getColorFilter(), colorFilter)) {
            paintObtainStrokePaint.setColorFilter(colorFilter);
        }
        if (!BlendMode.m4042equalsimpl0(paintObtainStrokePaint.mo4002getBlendMode0nO6VwU(), i12)) {
            paintObtainStrokePaint.mo4008setBlendModes9anfk8(i12);
        }
        if (paintObtainStrokePaint.getStrokeWidth() != f) {
            paintObtainStrokePaint.setStrokeWidth(f);
        }
        if (paintObtainStrokePaint.getStrokeMiterLimit() != f8) {
            paintObtainStrokePaint.setStrokeMiterLimit(f8);
        }
        if (!StrokeCap.m4497equalsimpl0(paintObtainStrokePaint.mo4005getStrokeCapKaPHkGw(), i10)) {
            paintObtainStrokePaint.mo4011setStrokeCapBeK7IIE(i10);
        }
        if (!StrokeJoin.m4507equalsimpl0(paintObtainStrokePaint.mo4006getStrokeJoinLxFBmk8(), i11)) {
            paintObtainStrokePaint.mo4012setStrokeJoinWw9F2mQ(i11);
        }
        if (!s.b(paintObtainStrokePaint.getPathEffect(), pathEffect)) {
            paintObtainStrokePaint.setPathEffect(pathEffect);
        }
        if (!FilterQuality.m4227equalsimpl0(paintObtainStrokePaint.mo4004getFilterQualityfv9h1I(), i13)) {
            paintObtainStrokePaint.mo4010setFilterQualityvDHp3xo(i13);
        }
        return paintObtainStrokePaint;
    }

    /* JADX INFO: renamed from: configureStrokePaint-ho4zsrM$default, reason: not valid java name */
    public static /* synthetic */ Paint m4594configureStrokePaintho4zsrM$default(CanvasDrawScope canvasDrawScope, Brush brush, float f, float f8, int i10, int i11, PathEffect pathEffect, float f10, ColorFilter colorFilter, int i12, int i13, int i14, Object obj) {
        return canvasDrawScope.m4593configureStrokePaintho4zsrM(brush, f, f8, i10, i11, pathEffect, f10, colorFilter, i12, (i14 & 512) != 0 ? DrawScope.Companion.m4703getDefaultFilterQualityfv9h1I() : i13);
    }

    public static /* synthetic */ void getDrawParams$annotations() {
    }

    /* JADX INFO: renamed from: modulate-5vOe2sY, reason: not valid java name */
    private final long m4595modulate5vOe2sY(long j10, float f) {
        return f == 1.0f ? j10 : Color.m4131copywmQWz5c$default(j10, Color.m4134getAlphaimpl(j10) * f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final Paint obtainFillPaint() {
        Paint paint = this.fillPaint;
        if (paint != null) {
            return paint;
        }
        Paint Paint = AndroidPaint_androidKt.Paint();
        Paint.mo4013setStylek9PVt8s(PaintingStyle.Companion.m4410getFillTiuSbCo());
        this.fillPaint = Paint;
        return Paint;
    }

    private final Paint obtainStrokePaint() {
        Paint paint = this.strokePaint;
        if (paint != null) {
            return paint;
        }
        Paint Paint = AndroidPaint_androidKt.Paint();
        Paint.mo4013setStylek9PVt8s(PaintingStyle.Companion.m4411getStrokeTiuSbCo());
        this.strokePaint = Paint;
        return Paint;
    }

    private final Paint selectPaint(DrawStyle drawStyle) {
        if (s.b(drawStyle, Fill.INSTANCE)) {
            return obtainFillPaint();
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new o();
        }
        Paint paintObtainStrokePaint = obtainStrokePaint();
        Stroke stroke = (Stroke) drawStyle;
        if (paintObtainStrokePaint.getStrokeWidth() != stroke.getWidth()) {
            paintObtainStrokePaint.setStrokeWidth(stroke.getWidth());
        }
        if (!StrokeCap.m4497equalsimpl0(paintObtainStrokePaint.mo4005getStrokeCapKaPHkGw(), stroke.m4769getCapKaPHkGw())) {
            paintObtainStrokePaint.mo4011setStrokeCapBeK7IIE(stroke.m4769getCapKaPHkGw());
        }
        if (paintObtainStrokePaint.getStrokeMiterLimit() != stroke.getMiter()) {
            paintObtainStrokePaint.setStrokeMiterLimit(stroke.getMiter());
        }
        if (!StrokeJoin.m4507equalsimpl0(paintObtainStrokePaint.mo4006getStrokeJoinLxFBmk8(), stroke.m4770getJoinLxFBmk8())) {
            paintObtainStrokePaint.mo4012setStrokeJoinWw9F2mQ(stroke.m4770getJoinLxFBmk8());
        }
        if (!s.b(paintObtainStrokePaint.getPathEffect(), stroke.getPathEffect())) {
            paintObtainStrokePaint.setPathEffect(stroke.getPathEffect());
        }
        return paintObtainStrokePaint;
    }

    /* JADX INFO: renamed from: draw-yzxVdVo, reason: not valid java name */
    public final void m4596drawyzxVdVo(Density density, LayoutDirection layoutDirection, Canvas canvas, long j10, c cVar) {
        DrawParams drawParams = getDrawParams();
        Density densityComponent1 = drawParams.component1();
        LayoutDirection layoutDirectionComponent2 = drawParams.component2();
        Canvas canvasComponent3 = drawParams.component3();
        long jM4617component4NHjbRc = drawParams.m4617component4NHjbRc();
        DrawParams drawParams2 = getDrawParams();
        drawParams2.setDensity(density);
        drawParams2.setLayoutDirection(layoutDirection);
        drawParams2.setCanvas(canvas);
        drawParams2.m4620setSizeuvyYCjk(j10);
        canvas.save();
        cVar.invoke(this);
        canvas.restore();
        DrawParams drawParams3 = getDrawParams();
        drawParams3.setDensity(densityComponent1);
        drawParams3.setLayoutDirection(layoutDirectionComponent2);
        drawParams3.setCanvas(canvasComponent3);
        drawParams3.m4620setSizeuvyYCjk(jM4617component4NHjbRc);
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawArc-illE91I, reason: not valid java name */
    public void mo4597drawArcillE91I(Brush brush, float f, float f8, boolean z10, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.drawParams.getCanvas().drawArc(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), f, f8, z10, m4590configurePaintswdJneE$default(this, brush, drawStyle, f10, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawArc-yD3GUKo, reason: not valid java name */
    public void mo4598drawArcyD3GUKo(long j10, float f, float f8, boolean z10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f10, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.drawParams.getCanvas().drawArc(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), f, f8, z10, m4588configurePaint2qPWKa0$default(this, j10, drawStyle, f10, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-V9BoPsw, reason: not valid java name */
    public void mo4599drawCircleV9BoPsw(Brush brush, float f, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.drawParams.getCanvas().mo3985drawCircle9KIMszo(j10, f, m4590configurePaintswdJneE$default(this, brush, drawStyle, f8, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawCircle-VaOC9Bg, reason: not valid java name */
    public void mo4600drawCircleVaOC9Bg(long j10, float f, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.drawParams.getCanvas().mo3985drawCircle9KIMszo(j11, f, m4588configurePaint2qPWKa0$default(this, j10, drawStyle, f8, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    @e
    /* JADX INFO: renamed from: drawImage-9jGpkUE, reason: not valid java name */
    public /* synthetic */ void mo4601drawImage9jGpkUE(ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.drawParams.getCanvas().mo3987drawImageRectHPBpro0(imageBitmap, j10, j11, j12, j13, m4590configurePaintswdJneE$default(this, null, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawImage-AZ2fEMs, reason: not valid java name */
    public void mo4602drawImageAZ2fEMs(ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10, int i11) {
        this.drawParams.getCanvas().mo3987drawImageRectHPBpro0(imageBitmap, j10, j11, j12, j13, m4589configurePaintswdJneE(null, drawStyle, f, colorFilter, i10, i11));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawImage-gbVJVH8, reason: not valid java name */
    public void mo4603drawImagegbVJVH8(ImageBitmap imageBitmap, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.drawParams.getCanvas().mo3986drawImaged4ec7I(imageBitmap, j10, m4590configurePaintswdJneE$default(this, null, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawLine-1RTmtNc, reason: not valid java name */
    public void mo4604drawLine1RTmtNc(Brush brush, long j10, long j11, float f, int i10, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i11) {
        this.drawParams.getCanvas().mo3988drawLineWko1d7g(j10, j11, m4594configureStrokePaintho4zsrM$default(this, brush, f, 4.0f, i10, StrokeJoin.Companion.m4512getMiterLxFBmk8(), pathEffect, f8, colorFilter, i11, 0, 512, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawLine-NGM6Ib0, reason: not valid java name */
    public void mo4605drawLineNGM6Ib0(long j10, long j11, long j12, float f, int i10, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i11) {
        this.drawParams.getCanvas().mo3988drawLineWko1d7g(j11, j12, m4592configureStrokePaintQ_0CZUI$default(this, j10, f, 4.0f, i10, StrokeJoin.Companion.m4512getMiterLxFBmk8(), pathEffect, f8, colorFilter, i11, 0, 512, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawOval-AsUm42w, reason: not valid java name */
    public void mo4606drawOvalAsUm42w(Brush brush, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.drawParams.getCanvas().drawOval(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), m4590configurePaintswdJneE$default(this, brush, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawOval-n-J9OG0, reason: not valid java name */
    public void mo4607drawOvalnJ9OG0(long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.drawParams.getCanvas().drawOval(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), m4588configurePaint2qPWKa0$default(this, j10, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-GBMwjPU, reason: not valid java name */
    public void mo4608drawPathGBMwjPU(Path path, Brush brush, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.drawParams.getCanvas().drawPath(path, m4590configurePaintswdJneE$default(this, brush, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPath-LG529CI, reason: not valid java name */
    public void mo4609drawPathLG529CI(Path path, long j10, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        this.drawParams.getCanvas().drawPath(path, m4588configurePaint2qPWKa0$default(this, j10, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPoints-F8ZwMP8, reason: not valid java name */
    public void mo4610drawPointsF8ZwMP8(List<Offset> list, int i10, long j10, float f, int i11, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i12) {
        this.drawParams.getCanvas().mo3989drawPointsO7TthRY(i10, list, m4592configureStrokePaintQ_0CZUI$default(this, j10, f, 4.0f, i11, StrokeJoin.Companion.m4512getMiterLxFBmk8(), pathEffect, f8, colorFilter, i12, 0, 512, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawPoints-Gsft0Ws, reason: not valid java name */
    public void mo4611drawPointsGsft0Ws(List<Offset> list, int i10, Brush brush, float f, int i11, PathEffect pathEffect, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f8, ColorFilter colorFilter, int i12) {
        this.drawParams.getCanvas().mo3989drawPointsO7TthRY(i10, list, m4594configureStrokePaintho4zsrM$default(this, brush, f, 4.0f, i11, StrokeJoin.Companion.m4512getMiterLxFBmk8(), pathEffect, f8, colorFilter, i12, 0, 512, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-AsUm42w, reason: not valid java name */
    public void mo4612drawRectAsUm42w(Brush brush, long j10, long j11, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.drawParams.getCanvas().drawRect(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), m4590configurePaintswdJneE$default(this, brush, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRect-n-J9OG0, reason: not valid java name */
    public void mo4613drawRectnJ9OG0(long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.drawParams.getCanvas().drawRect(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), m4588configurePaint2qPWKa0$default(this, j10, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-ZuiqVtQ, reason: not valid java name */
    public void mo4614drawRoundRectZuiqVtQ(Brush brush, long j10, long j11, long j12, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, DrawStyle drawStyle, ColorFilter colorFilter, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.drawParams.getCanvas().drawRoundRect(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), m4590configurePaintswdJneE$default(this, brush, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* JADX INFO: renamed from: drawRoundRect-u-Aw5IA, reason: not valid java name */
    public void mo4615drawRoundRectuAw5IA(long j10, long j11, long j12, long j13, DrawStyle drawStyle, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, ColorFilter colorFilter, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.drawParams.getCanvas().drawRoundRect(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i12), Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)), m4588configurePaint2qPWKa0$default(this, j10, drawStyle, f, colorFilter, i10, 0, 32, null));
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.drawParams.getDensity().getDensity();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public DrawContext getDrawContext() {
        return this.drawContext;
    }

    public final DrawParams getDrawParams() {
        return this.drawParams;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.drawParams.getDensity().getFontScale();
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public LayoutDirection getLayoutDirection() {
        return this.drawParams.getLayoutDirection();
    }
}
