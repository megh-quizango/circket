package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.DegreesKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DrawTransformKt {
    public static final void inset(DrawTransform drawTransform, float f, float f8) {
        drawTransform.inset(f, f8, f, f8);
    }

    public static /* synthetic */ void inset$default(DrawTransform drawTransform, float f, float f8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        drawTransform.inset(f, f8, f, f8);
    }

    /* JADX INFO: renamed from: rotateRad-0AR0LA0, reason: not valid java name */
    public static final void m4765rotateRad0AR0LA0(DrawTransform drawTransform, float f, long j10) {
        drawTransform.mo4627rotateUv8p0NA(DegreesKt.degrees(f), j10);
    }

    /* JADX INFO: renamed from: rotateRad-0AR0LA0$default, reason: not valid java name */
    public static /* synthetic */ void m4766rotateRad0AR0LA0$default(DrawTransform drawTransform, float f, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = drawTransform.mo4625getCenterF1C5BW0();
        }
        drawTransform.mo4627rotateUv8p0NA(DegreesKt.degrees(f), j10);
    }

    /* JADX INFO: renamed from: scale-0AR0LA0, reason: not valid java name */
    public static final void m4767scale0AR0LA0(DrawTransform drawTransform, float f, long j10) {
        drawTransform.mo4628scale0AR0LA0(f, f, j10);
    }

    /* JADX INFO: renamed from: scale-0AR0LA0$default, reason: not valid java name */
    public static /* synthetic */ void m4768scale0AR0LA0$default(DrawTransform drawTransform, float f, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = drawTransform.mo4625getCenterF1C5BW0();
        }
        drawTransform.mo4628scale0AR0LA0(f, f, j10);
    }

    public static final void inset(DrawTransform drawTransform, float f) {
        drawTransform.inset(f, f, f, f);
    }
}
