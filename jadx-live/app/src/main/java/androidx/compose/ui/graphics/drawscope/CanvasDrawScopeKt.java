package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.InlineClassHelperKt;
import androidx.compose.ui.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CanvasDrawScopeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final DrawTransform asDrawTransform(final DrawContext drawContext) {
        return new DrawTransform() { // from class: androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt.asDrawTransform.1
            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: clipPath-mtrdD-E, reason: not valid java name */
            public void mo4623clipPathmtrdDE(Path path, int i10) {
                drawContext.getCanvas().mo3982clipPathmtrdDE(path, i10);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: clipRect-N_I0leg, reason: not valid java name */
            public void mo4624clipRectN_I0leg(float f, float f8, float f10, float f11, int i10) {
                drawContext.getCanvas().mo3983clipRectN_I0leg(f, f8, f10, f11, i10);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
            public long mo4625getCenterF1C5BW0() {
                return SizeKt.m3967getCenteruvyYCjk(mo4626getSizeNHjbRc());
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
            public long mo4626getSizeNHjbRc() {
                return drawContext.mo4621getSizeNHjbRc();
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public void inset(float f, float f8, float f10, float f11) {
                Canvas canvas = drawContext.getCanvas();
                DrawContext drawContext2 = drawContext;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (mo4626getSizeNHjbRc() >> 32)) - (f10 + f);
                long jM3948constructorimpl = Size.m3948constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (mo4626getSizeNHjbRc() & 4294967295L)) - (f11 + f8))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
                if (!(Float.intBitsToFloat((int) (jM3948constructorimpl >> 32)) >= 0.0f && Float.intBitsToFloat((int) (jM3948constructorimpl & 4294967295L)) >= 0.0f)) {
                    InlineClassHelperKt.throwIllegalArgumentException("Width and height must be greater than or equal to zero");
                }
                drawContext2.mo4622setSizeuvyYCjk(jM3948constructorimpl);
                canvas.translate(f, f8);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: rotate-Uv8p0NA, reason: not valid java name */
            public void mo4627rotateUv8p0NA(float f, long j10) {
                Canvas canvas = drawContext.getCanvas();
                int i10 = (int) (j10 >> 32);
                int i11 = (int) (j10 & 4294967295L);
                canvas.translate(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                canvas.rotate(f);
                canvas.translate(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: scale-0AR0LA0, reason: not valid java name */
            public void mo4628scale0AR0LA0(float f, float f8, long j10) {
                Canvas canvas = drawContext.getCanvas();
                int i10 = (int) (j10 >> 32);
                int i11 = (int) (j10 & 4294967295L);
                canvas.translate(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                canvas.scale(f, f8);
                canvas.translate(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
            public void mo4629transform58bKbWc(float[] fArr) {
                drawContext.getCanvas().mo3984concat58bKbWc(fArr);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public void translate(float f, float f8) {
                drawContext.getCanvas().translate(f, f8);
            }
        };
    }
}
