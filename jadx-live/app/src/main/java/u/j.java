package u;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class j extends l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z.d f3718i;

    public j(List<f0.a> list) {
        super(list);
        int iMax = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            z.d dVar = (z.d) list.get(i10).b;
            if (dVar != null) {
                iMax = Math.max(iMax, dVar.b.length);
            }
        }
        this.f3718i = new z.d(new float[iMax], new int[iMax]);
    }

    @Override // u.e
    public final Object g(f0.a aVar, float f) {
        z.d dVar = (z.d) aVar.b;
        z.d dVar2 = (z.d) aVar.c;
        z.d dVar3 = this.f3718i;
        int[] iArr = dVar3.b;
        float[] fArr = dVar3.f4036a;
        boolean zEquals = dVar.equals(dVar2);
        int[] iArr2 = dVar.b;
        if (zEquals) {
            dVar3.a(dVar);
            return dVar3;
        }
        if (f <= 0.0f) {
            dVar3.a(dVar);
            return dVar3;
        }
        if (f >= 1.0f) {
            dVar3.a(dVar2);
            return dVar3;
        }
        int length = iArr2.length;
        int[] iArr3 = dVar2.b;
        if (length != iArr3.length) {
            StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
            sb.append(iArr2.length);
            sb.append(" vs ");
            throw new IllegalArgumentException(androidx.compose.foundation.b.u(sb, ")", iArr3.length));
        }
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            fArr[i10] = e0.i.f(dVar.f4036a[i10], dVar2.f4036a[i10], f);
            iArr[i10] = e0.c.c(f, iArr2[i10], iArr3[i10]);
        }
        for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
            fArr[length2] = fArr[iArr2.length - 1];
            iArr[length2] = iArr[iArr2.length - 1];
        }
        return dVar3;
    }
}
