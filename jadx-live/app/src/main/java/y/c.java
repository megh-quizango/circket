package y;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c extends m0.c {
    public c(List<f0.a> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            f0.a aVar = list.get(i10);
            z.d dVar = (z.d) aVar.b;
            z.d dVar2 = (z.d) aVar.c;
            if (dVar != null && dVar2 != null) {
                float[] fArr = dVar.f4036a;
                int length = fArr.length;
                float[] fArr2 = dVar2.f4036a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f = Float.NaN;
                    int i11 = 0;
                    for (int i12 = 0; i12 < length2; i12++) {
                        float f8 = fArr3[i12];
                        if (f8 != f) {
                            fArr3[i11] = f8;
                            i11++;
                            f = fArr3[i12];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i11);
                    aVar = new f0.a(dVar.b(fArrCopyOfRange), dVar2.b(fArrCopyOfRange));
                }
            }
            list.set(i10, aVar);
        }
        super(list);
    }

    @Override // y.o
    public final u.e a() {
        return new u.j((List) this.b);
    }
}
