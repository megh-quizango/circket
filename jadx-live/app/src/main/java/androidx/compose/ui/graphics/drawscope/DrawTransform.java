package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@DrawScopeMarker
public interface DrawTransform {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
        public static long m4762getCenterF1C5BW0(DrawTransform drawTransform) {
            return DrawTransform.super.mo4625getCenterF1C5BW0();
        }
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E$default, reason: not valid java name */
    static /* synthetic */ void m4756clipPathmtrdDE$default(DrawTransform drawTransform, Path path, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = ClipOp.Companion.m4121getIntersectrtfAjoo();
        }
        drawTransform.mo4623clipPathmtrdDE(path, i10);
    }

    /* JADX INFO: renamed from: clipRect-N_I0leg$default, reason: not valid java name */
    static /* synthetic */ void m4757clipRectN_I0leg$default(DrawTransform drawTransform, float f, float f8, float f10, float f11, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i11 & 1) != 0) {
            f = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f8 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f10 = Float.intBitsToFloat((int) (drawTransform.mo4626getSizeNHjbRc() >> 32));
        }
        if ((i11 & 8) != 0) {
            f11 = Float.intBitsToFloat((int) (drawTransform.mo4626getSizeNHjbRc() & 4294967295L));
        }
        if ((i11 & 16) != 0) {
            i10 = ClipOp.Companion.m4121getIntersectrtfAjoo();
        }
        drawTransform.mo4624clipRectN_I0leg(f, f8, f10, f11, i10);
    }

    /* JADX INFO: renamed from: rotate-Uv8p0NA$default, reason: not valid java name */
    static /* synthetic */ void m4758rotateUv8p0NA$default(DrawTransform drawTransform, float f, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rotate-Uv8p0NA");
        }
        if ((i10 & 2) != 0) {
            j10 = drawTransform.mo4625getCenterF1C5BW0();
        }
        drawTransform.mo4627rotateUv8p0NA(f, j10);
    }

    /* JADX INFO: renamed from: scale-0AR0LA0$default, reason: not valid java name */
    static /* synthetic */ void m4759scale0AR0LA0$default(DrawTransform drawTransform, float f, float f8, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale-0AR0LA0");
        }
        if ((i10 & 4) != 0) {
            j10 = drawTransform.mo4625getCenterF1C5BW0();
        }
        drawTransform.mo4628scale0AR0LA0(f, f8, j10);
    }

    static /* synthetic */ void translate$default(DrawTransform drawTransform, float f, float f8, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
        if ((i10 & 1) != 0) {
            f = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f8 = 0.0f;
        }
        drawTransform.translate(f, f8);
    }

    /* JADX INFO: renamed from: clipPath-mtrdD-E */
    void mo4623clipPathmtrdDE(Path path, int i10);

    /* JADX INFO: renamed from: clipRect-N_I0leg */
    void mo4624clipRectN_I0leg(float f, float f8, float f10, float f11, int i10);

    /* JADX INFO: renamed from: getCenter-F1C5BW0 */
    default long mo4625getCenterF1C5BW0() {
        float f = 2;
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (mo4626getSizeNHjbRc() >> 32)) / f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (mo4626getSizeNHjbRc() & 4294967295L)) / f)) & 4294967295L));
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc */
    long mo4626getSizeNHjbRc();

    void inset(float f, float f8, float f10, float f11);

    /* JADX INFO: renamed from: rotate-Uv8p0NA */
    void mo4627rotateUv8p0NA(float f, long j10);

    /* JADX INFO: renamed from: scale-0AR0LA0 */
    void mo4628scale0AR0LA0(float f, float f8, long j10);

    /* JADX INFO: renamed from: transform-58bKbWc */
    void mo4629transform58bKbWc(float[] fArr);

    void translate(float f, float f8);
}
