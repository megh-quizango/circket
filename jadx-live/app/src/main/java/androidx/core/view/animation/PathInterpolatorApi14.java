package androidx.core.view.animation;

import a5.a;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
class PathInterpolatorApi14 implements Interpolator {
    private static final float PRECISION = 0.002f;
    private final float[] mX;
    private final float[] mY;

    public PathInterpolatorApi14(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i10 = (int) (length / 0.002f);
        int i11 = i10 + 1;
        this.mX = new float[i11];
        this.mY = new float[i11];
        float[] fArr = new float[2];
        for (int i12 = 0; i12 < i11; i12++) {
            pathMeasure.getPosTan((i12 * length) / i10, fArr, null);
            this.mX[i12] = fArr[0];
            this.mY[i12] = fArr[1];
        }
    }

    private static Path createCubic(float f, float f8, float f10, float f11) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f8, f10, f11, 1.0f, 1.0f);
        return path;
    }

    private static Path createQuad(float f, float f8) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.quadTo(f, f8, 1.0f, 1.0f);
        return path;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.mX.length - 1;
        int i10 = 0;
        while (length - i10 > 1) {
            int i11 = (i10 + length) / 2;
            if (f < this.mX[i11]) {
                length = i11;
            } else {
                i10 = i11;
            }
        }
        float[] fArr = this.mX;
        float f8 = fArr[length];
        float f10 = fArr[i10];
        float f11 = f8 - f10;
        if (f11 == 0.0f) {
            return this.mY[i10];
        }
        float f12 = (f - f10) / f11;
        float[] fArr2 = this.mY;
        float f13 = fArr2[i10];
        return a.a(fArr2[length], f13, f12, f13);
    }

    public PathInterpolatorApi14(float f, float f8) {
        this(createQuad(f, f8));
    }

    public PathInterpolatorApi14(float f, float f8, float f10, float f11) {
        this(createCubic(f, f8, f10, f11));
    }
}
