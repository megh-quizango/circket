package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface Canvas {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: clipRect-mtrdD-E, reason: not valid java name */
        public static void m4110clipRectmtrdDE(Canvas canvas, Rect rect, int i10) {
            Canvas.super.m4107clipRectmtrdDE(rect, i10);
        }

        @Deprecated
        public static void drawArc(Canvas canvas, Rect rect, float f, float f8, boolean z10, Paint paint) {
            Canvas.super.drawArc(rect, f, f8, z10, paint);
        }

        @Deprecated
        public static void drawArcRad(Canvas canvas, Rect rect, float f, float f8, boolean z10, Paint paint) {
            Canvas.super.drawArcRad(rect, f, f8, z10, paint);
        }

        @Deprecated
        public static void drawOval(Canvas canvas, Rect rect, Paint paint) {
            Canvas.super.drawOval(rect, paint);
        }

        @Deprecated
        public static void drawRect(Canvas canvas, Rect rect, Paint paint) {
            Canvas.super.drawRect(rect, paint);
        }

        @Deprecated
        public static void skewRad(Canvas canvas, float f, float f8) {
            Canvas.super.skewRad(f, f8);
        }
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E$default, reason: not valid java name */
    static /* synthetic */ void m4103clipPathmtrdDE$default(Canvas canvas, Path path, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = ClipOp.Companion.m4121getIntersectrtfAjoo();
        }
        canvas.mo3982clipPathmtrdDE(path, i10);
    }

    /* JADX INFO: renamed from: clipRect-N_I0leg$default, reason: not valid java name */
    static /* synthetic */ void m4104clipRectN_I0leg$default(Canvas canvas, float f, float f8, float f10, float f11, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i11 & 16) != 0) {
            i10 = ClipOp.Companion.m4121getIntersectrtfAjoo();
        }
        canvas.mo3983clipRectN_I0leg(f, f8, f10, f11, i10);
    }

    /* JADX INFO: renamed from: clipRect-mtrdD-E$default, reason: not valid java name */
    static /* synthetic */ void m4105clipRectmtrdDE$default(Canvas canvas, Rect rect, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = ClipOp.Companion.m4121getIntersectrtfAjoo();
        }
        canvas.m4107clipRectmtrdDE(rect, i10);
    }

    /* JADX INFO: renamed from: drawImageRect-HPBpro0$default, reason: not valid java name */
    static /* synthetic */ void m4106drawImageRectHPBpro0$default(Canvas canvas, ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, Paint paint, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImageRect-HPBpro0");
        }
        long jM6978getZeronOccac = (i10 & 2) != 0 ? IntOffset.Companion.m6978getZeronOccac() : j10;
        long jM7005constructorimpl = (i10 & 4) != 0 ? IntSize.m7005constructorimpl((((long) imageBitmap.getHeight()) & 4294967295L) | (((long) imageBitmap.getWidth()) << 32)) : j11;
        canvas.mo3987drawImageRectHPBpro0(imageBitmap, jM6978getZeronOccac, jM7005constructorimpl, (i10 & 8) != 0 ? IntOffset.Companion.m6978getZeronOccac() : j12, (i10 & 16) != 0 ? jM7005constructorimpl : j13, paint);
    }

    static /* synthetic */ void scale$default(Canvas canvas, float f, float f8, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale");
        }
        if ((i10 & 2) != 0) {
            f8 = f;
        }
        canvas.scale(f, f8);
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E */
    void mo3982clipPathmtrdDE(Path path, int i10);

    /* JADX INFO: renamed from: clipRect-N_I0leg */
    void mo3983clipRectN_I0leg(float f, float f8, float f10, float f11, int i10);

    /* JADX INFO: renamed from: clipRect-mtrdD-E, reason: not valid java name */
    default void m4107clipRectmtrdDE(Rect rect, int i10) {
        mo3983clipRectN_I0leg(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), i10);
    }

    /* JADX INFO: renamed from: concat-58bKbWc */
    void mo3984concat58bKbWc(float[] fArr);

    void disableZ();

    void drawArc(float f, float f8, float f10, float f11, float f12, float f13, boolean z10, Paint paint);

    default void drawArc(Rect rect, float f, float f8, boolean z10, Paint paint) {
        drawArc(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), f, f8, z10, paint);
    }

    default void drawArcRad(Rect rect, float f, float f8, boolean z10, Paint paint) {
        drawArc(rect, DegreesKt.degrees(f), DegreesKt.degrees(f8), z10, paint);
    }

    /* JADX INFO: renamed from: drawCircle-9KIMszo */
    void mo3985drawCircle9KIMszo(long j10, float f, Paint paint);

    /* JADX INFO: renamed from: drawImage-d-4ec7I */
    void mo3986drawImaged4ec7I(ImageBitmap imageBitmap, long j10, Paint paint);

    /* JADX INFO: renamed from: drawImageRect-HPBpro0 */
    void mo3987drawImageRectHPBpro0(ImageBitmap imageBitmap, long j10, long j11, long j12, long j13, Paint paint);

    /* JADX INFO: renamed from: drawLine-Wko1d7g */
    void mo3988drawLineWko1d7g(long j10, long j11, Paint paint);

    void drawOval(float f, float f8, float f10, float f11, Paint paint);

    default void drawOval(Rect rect, Paint paint) {
        drawOval(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), paint);
    }

    void drawPath(Path path, Paint paint);

    /* JADX INFO: renamed from: drawPoints-O7TthRY */
    void mo3989drawPointsO7TthRY(int i10, List<Offset> list, Paint paint);

    /* JADX INFO: renamed from: drawRawPoints-O7TthRY */
    void mo3990drawRawPointsO7TthRY(int i10, float[] fArr, Paint paint);

    void drawRect(float f, float f8, float f10, float f11, Paint paint);

    default void drawRect(Rect rect, Paint paint) {
        drawRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), paint);
    }

    void drawRoundRect(float f, float f8, float f10, float f11, float f12, float f13, Paint paint);

    /* JADX INFO: renamed from: drawVertices-TPEHhCM */
    void mo3991drawVerticesTPEHhCM(Vertices vertices, int i10, Paint paint);

    void enableZ();

    void restore();

    void rotate(float f);

    void save();

    void saveLayer(Rect rect, Paint paint);

    void scale(float f, float f8);

    void skew(float f, float f8);

    default void skewRad(float f, float f8) {
        skew(DegreesKt.degrees(f), DegreesKt.degrees(f8));
    }

    void translate(float f, float f8);
}
