package z;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f4036a;
    public final int[] b;

    public d(float[] fArr, int[] iArr) {
        this.f4036a = fArr;
        this.b = iArr;
    }

    public final void a(d dVar) {
        int i10 = 0;
        while (true) {
            int[] iArr = dVar.b;
            if (i10 >= iArr.length) {
                return;
            }
            this.f4036a[i10] = dVar.f4036a[i10];
            this.b[i10] = iArr[i10];
            i10++;
        }
    }

    public final d b(float[] fArr) {
        int iC;
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            float f = fArr[i10];
            float[] fArr2 = this.f4036a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.b;
            if (iBinarySearch >= 0) {
                iC = iArr2[iBinarySearch];
            } else {
                int i11 = -(iBinarySearch + 1);
                if (i11 == 0) {
                    iC = iArr2[0];
                } else if (i11 == iArr2.length - 1) {
                    iC = iArr2[iArr2.length - 1];
                } else {
                    int i12 = i11 - 1;
                    float f8 = fArr2[i12];
                    iC = e0.c.c((f - f8) / (fArr2[i11] - f8), iArr2[i12], iArr2[i11]);
                }
            }
            iArr[i10] = iC;
        }
        return new d(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            d dVar = (d) obj;
            if (Arrays.equals(this.f4036a, dVar.f4036a) && Arrays.equals(this.b, dVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.f4036a) * 31);
    }
}
