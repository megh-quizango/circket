package androidx.compose.ui.graphics.drawscope;

import a5.a;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.DegreesKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import d9.e;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DrawScopeKt {
    /* JADX INFO: renamed from: clipPath-KD09W0M, reason: not valid java name */
    public static final void m4740clipPathKD09W0M(DrawScope drawScope, Path path, int i10, c cVar) {
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4623clipPathmtrdDE(path, i10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: clipPath-KD09W0M$default, reason: not valid java name */
    public static /* synthetic */ void m4741clipPathKD09W0M$default(DrawScope drawScope, Path path, int i10, c cVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = ClipOp.Companion.m4121getIntersectrtfAjoo();
        }
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4623clipPathmtrdDE(path, i10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: clipRect-rOu3jXo, reason: not valid java name */
    public static final void m4742clipRectrOu3jXo(DrawScope drawScope, float f, float f8, float f10, float f11, int i10, c cVar) {
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4624clipRectN_I0leg(f, f8, f10, f11, i10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: clipRect-rOu3jXo$default, reason: not valid java name */
    public static /* synthetic */ void m4743clipRectrOu3jXo$default(DrawScope drawScope, float f, float f8, float f10, float f11, int i10, c cVar, int i11, Object obj) {
        float f12 = (i11 & 1) != 0 ? 0.0f : f;
        float f13 = (i11 & 2) != 0 ? 0.0f : f8;
        if ((i11 & 4) != 0) {
            f10 = Float.intBitsToFloat((int) (drawScope.mo4700getSizeNHjbRc() >> 32));
        }
        float f14 = f10;
        if ((i11 & 8) != 0) {
            f11 = Float.intBitsToFloat((int) (drawScope.mo4700getSizeNHjbRc() & 4294967295L));
        }
        float f15 = f11;
        if ((i11 & 16) != 0) {
            i10 = ClipOp.Companion.m4121getIntersectrtfAjoo();
        }
        int i12 = i10;
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4624clipRectN_I0leg(f12, f13, f14, f15, i12);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    @e
    /* JADX INFO: renamed from: draw-GRGpd60, reason: not valid java name */
    public static final /* synthetic */ void m4744drawGRGpd60(DrawScope drawScope, Density density, LayoutDirection layoutDirection, Canvas canvas, long j10, c cVar) {
        Density density2 = drawScope.getDrawContext().getDensity();
        LayoutDirection layoutDirection2 = drawScope.getDrawContext().getLayoutDirection();
        Canvas canvas2 = drawScope.getDrawContext().getCanvas();
        long jMo4621getSizeNHjbRc = drawScope.getDrawContext().mo4621getSizeNHjbRc();
        GraphicsLayer graphicsLayer = drawScope.getDrawContext().getGraphicsLayer();
        DrawContext drawContext = drawScope.getDrawContext();
        drawContext.setDensity(density);
        drawContext.setLayoutDirection(layoutDirection);
        drawContext.setCanvas(canvas);
        drawContext.mo4622setSizeuvyYCjk(j10);
        drawContext.setGraphicsLayer(null);
        canvas.save();
        try {
            cVar.invoke(drawScope);
        } finally {
            canvas.restore();
            DrawContext drawContext2 = drawScope.getDrawContext();
            drawContext2.setDensity(density2);
            drawContext2.setLayoutDirection(layoutDirection2);
            drawContext2.setCanvas(canvas2);
            drawContext2.mo4622setSizeuvyYCjk(jMo4621getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer);
        }
    }

    /* JADX INFO: renamed from: draw-ymL40Pk, reason: not valid java name */
    public static final void m4745drawymL40Pk(DrawScope drawScope, Density density, LayoutDirection layoutDirection, Canvas canvas, long j10, GraphicsLayer graphicsLayer, c cVar) {
        Density density2 = drawScope.getDrawContext().getDensity();
        LayoutDirection layoutDirection2 = drawScope.getDrawContext().getLayoutDirection();
        Canvas canvas2 = drawScope.getDrawContext().getCanvas();
        long jMo4621getSizeNHjbRc = drawScope.getDrawContext().mo4621getSizeNHjbRc();
        GraphicsLayer graphicsLayer2 = drawScope.getDrawContext().getGraphicsLayer();
        DrawContext drawContext = drawScope.getDrawContext();
        drawContext.setDensity(density);
        drawContext.setLayoutDirection(layoutDirection);
        drawContext.setCanvas(canvas);
        drawContext.mo4622setSizeuvyYCjk(j10);
        drawContext.setGraphicsLayer(graphicsLayer);
        canvas.save();
        try {
            cVar.invoke(drawScope);
        } finally {
            canvas.restore();
            DrawContext drawContext2 = drawScope.getDrawContext();
            drawContext2.setDensity(density2);
            drawContext2.setLayoutDirection(layoutDirection2);
            drawContext2.setCanvas(canvas2);
            drawContext2.mo4622setSizeuvyYCjk(jMo4621getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer2);
        }
    }

    /* JADX INFO: renamed from: draw-ymL40Pk$default, reason: not valid java name */
    public static /* synthetic */ void m4746drawymL40Pk$default(DrawScope drawScope, Density density, LayoutDirection layoutDirection, Canvas canvas, long j10, GraphicsLayer graphicsLayer, c cVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            graphicsLayer = null;
        }
        Density density2 = drawScope.getDrawContext().getDensity();
        LayoutDirection layoutDirection2 = drawScope.getDrawContext().getLayoutDirection();
        Canvas canvas2 = drawScope.getDrawContext().getCanvas();
        long jMo4621getSizeNHjbRc = drawScope.getDrawContext().mo4621getSizeNHjbRc();
        GraphicsLayer graphicsLayer2 = drawScope.getDrawContext().getGraphicsLayer();
        DrawContext drawContext = drawScope.getDrawContext();
        drawContext.setDensity(density);
        drawContext.setLayoutDirection(layoutDirection);
        drawContext.setCanvas(canvas);
        drawContext.mo4622setSizeuvyYCjk(j10);
        drawContext.setGraphicsLayer(graphicsLayer);
        canvas.save();
        try {
            cVar.invoke(drawScope);
        } finally {
            canvas.restore();
            DrawContext drawContext2 = drawScope.getDrawContext();
            drawContext2.setDensity(density2);
            drawContext2.setLayoutDirection(layoutDirection2);
            drawContext2.setCanvas(canvas2);
            drawContext2.mo4622setSizeuvyYCjk(jMo4621getSizeNHjbRc);
            drawContext2.setGraphicsLayer(graphicsLayer2);
        }
    }

    public static final void drawIntoCanvas(DrawScope drawScope, c cVar) {
        cVar.invoke(drawScope.getDrawContext().getCanvas());
    }

    public static final void inset(DrawScope drawScope, float f, float f8, float f10, float f11, c cVar) {
        drawScope.getDrawContext().getTransform().inset(f, f8, f10, f11);
        try {
            cVar.invoke(drawScope);
        } finally {
            drawScope.getDrawContext().getTransform().inset(-f, -f8, -f10, -f11);
        }
    }

    public static /* synthetic */ void inset$default(DrawScope drawScope, float f, float f8, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        drawScope.getDrawContext().getTransform().inset(f, f8, f, f8);
        try {
            cVar.invoke(drawScope);
        } finally {
            float f10 = -f;
            float f11 = -f8;
            drawScope.getDrawContext().getTransform().inset(f10, f11, f10, f11);
        }
    }

    /* JADX INFO: renamed from: rotate-Rg1IO4c, reason: not valid java name */
    public static final void m4747rotateRg1IO4c(DrawScope drawScope, float f, long j10, c cVar) {
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4627rotateUv8p0NA(f, j10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: rotate-Rg1IO4c$default, reason: not valid java name */
    public static /* synthetic */ void m4748rotateRg1IO4c$default(DrawScope drawScope, float f, long j10, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = drawScope.mo4699getCenterF1C5BW0();
        }
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4627rotateUv8p0NA(f, j10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: rotateRad-Rg1IO4c, reason: not valid java name */
    public static final void m4749rotateRadRg1IO4c(DrawScope drawScope, float f, long j10, c cVar) {
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4627rotateUv8p0NA(DegreesKt.degrees(f), j10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: rotateRad-Rg1IO4c$default, reason: not valid java name */
    public static /* synthetic */ void m4750rotateRadRg1IO4c$default(DrawScope drawScope, float f, long j10, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = drawScope.mo4699getCenterF1C5BW0();
        }
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4627rotateUv8p0NA(DegreesKt.degrees(f), j10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: scale-Fgt4K4Q, reason: not valid java name */
    public static final void m4751scaleFgt4K4Q(DrawScope drawScope, float f, float f8, long j10, c cVar) {
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4628scale0AR0LA0(f, f8, j10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: scale-Fgt4K4Q$default, reason: not valid java name */
    public static /* synthetic */ void m4752scaleFgt4K4Q$default(DrawScope drawScope, float f, float f8, long j10, c cVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = drawScope.mo4699getCenterF1C5BW0();
        }
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4628scale0AR0LA0(f, f8, j10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: scale-Rg1IO4c, reason: not valid java name */
    public static final void m4753scaleRg1IO4c(DrawScope drawScope, float f, long j10, c cVar) {
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4628scale0AR0LA0(f, f, j10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    /* JADX INFO: renamed from: scale-Rg1IO4c$default, reason: not valid java name */
    public static /* synthetic */ void m4754scaleRg1IO4c$default(DrawScope drawScope, float f, long j10, c cVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = drawScope.mo4699getCenterF1C5BW0();
        }
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4628scale0AR0LA0(f, f, j10);
            cVar.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    public static final void translate(DrawScope drawScope, float f, float f8, c cVar) {
        drawScope.getDrawContext().getTransform().translate(f, f8);
        try {
            cVar.invoke(drawScope);
        } finally {
            drawScope.getDrawContext().getTransform().translate(-f, -f8);
        }
    }

    public static /* synthetic */ void translate$default(DrawScope drawScope, float f, float f8, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        drawScope.getDrawContext().getTransform().translate(f, f8);
        try {
            cVar.invoke(drawScope);
        } finally {
            drawScope.getDrawContext().getTransform().translate(-f, -f8);
        }
    }

    public static final void withTransform(DrawScope drawScope, c cVar, c cVar2) {
        DrawContext drawContext = drawScope.getDrawContext();
        long jMo4621getSizeNHjbRc = drawContext.mo4621getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            cVar.invoke(drawContext.getTransform());
            cVar2.invoke(drawScope);
        } finally {
            a.x(drawContext, jMo4621getSizeNHjbRc);
        }
    }

    public static final void inset(DrawScope drawScope, float f, c cVar) {
        drawScope.getDrawContext().getTransform().inset(f, f, f, f);
        try {
            cVar.invoke(drawScope);
        } finally {
            float f8 = -f;
            drawScope.getDrawContext().getTransform().inset(f8, f8, f8, f8);
        }
    }

    public static final void inset(DrawScope drawScope, float f, float f8, c cVar) {
        drawScope.getDrawContext().getTransform().inset(f, f8, f, f8);
        try {
            cVar.invoke(drawScope);
        } finally {
            float f10 = -f;
            float f11 = -f8;
            drawScope.getDrawContext().getTransform().inset(f10, f11, f10, f11);
        }
    }
}
