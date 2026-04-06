package androidx.graphics.path;

import androidx.media3.extractor.ts.TsExtractor;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ConicConverter {
    private int currentQuadratic;
    private int quadraticCount;
    private float[] quadraticData = new float[TsExtractor.TS_STREAM_TYPE_HDMV_DTS];

    public static /* synthetic */ void convert$default(ConicConverter conicConverter, float[] fArr, float f, float f8, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        conicConverter.convert(fArr, f, f8, i10);
    }

    private final native int internalConicToQuadratics(float[] fArr, int i10, float[] fArr2, float f, float f8);

    public static /* synthetic */ boolean nextQuadratic$default(ConicConverter conicConverter, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return conicConverter.nextQuadratic(fArr, i10);
    }

    public final void convert(float[] points, float f, float f8, int i10) {
        s.g(points, "points");
        int iInternalConicToQuadratics = internalConicToQuadratics(points, i10, this.quadraticData, f, f8);
        this.quadraticCount = iInternalConicToQuadratics;
        int i11 = (iInternalConicToQuadratics * 4) + 2;
        if (i11 > this.quadraticData.length) {
            float[] fArr = new float[i11];
            this.quadraticData = fArr;
            this.quadraticCount = internalConicToQuadratics(points, i10, fArr, f, f8);
        }
        this.currentQuadratic = 0;
    }

    public final int getCurrentQuadratic() {
        return this.currentQuadratic;
    }

    public final int getQuadraticCount() {
        return this.quadraticCount;
    }

    public final boolean nextQuadratic(float[] points, int i10) {
        s.g(points, "points");
        int i11 = this.currentQuadratic;
        if (i11 >= this.quadraticCount) {
            return false;
        }
        int i12 = i11 * 4;
        float[] fArr = this.quadraticData;
        points[i10] = fArr[i12];
        points[i10 + 1] = fArr[i12 + 1];
        points[i10 + 2] = fArr[i12 + 2];
        points[i10 + 3] = fArr[i12 + 3];
        points[i10 + 4] = fArr[i12 + 4];
        points[i10 + 5] = fArr[i12 + 5];
        this.currentQuadratic = i11 + 1;
        return true;
    }

    public final void setCurrentQuadratic(int i10) {
        this.currentQuadratic = i10;
    }
}
