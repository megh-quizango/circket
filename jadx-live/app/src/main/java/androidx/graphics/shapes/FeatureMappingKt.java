package androidx.graphics.shapes;

import androidx.graphics.shapes.Feature;
import d9.q;
import e9.c0;
import e9.d0;
import e9.m0;
import f9.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.s;
import y9.e;
import y9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FeatureMappingKt {
    private static final String LOG_TAG = "FeatureMapping";

    public static final List<ProgressableFeature> doMapping(List<ProgressableFeature> f12, List<ProgressableFeature> f22) {
        s.g(f12, "f1");
        s.g(f22, "f2");
        e it = d0.g(f22).iterator();
        if (!it.l) {
            throw new NoSuchElementException();
        }
        int iNextInt = it.nextInt();
        if (it.l) {
            float fFeatureDistSquared = featureDistSquared(f12.get(0).getFeature(), f22.get(iNextInt).getFeature());
            do {
                int iNextInt2 = it.nextInt();
                float fFeatureDistSquared2 = featureDistSquared(f12.get(0).getFeature(), f22.get(iNextInt2).getFeature());
                if (Float.compare(fFeatureDistSquared, fFeatureDistSquared2) > 0) {
                    iNextInt = iNextInt2;
                    fFeatureDistSquared = fFeatureDistSquared2;
                }
            } while (it.l);
        }
        int size = f12.size();
        int size2 = f22.size();
        ArrayList arrayListJ = d0.j(f22.get(iNextInt));
        int i10 = iNextInt;
        for (int i11 = 1; i11 < size; i11++) {
            int i12 = iNextInt - (size - i11);
            if (i12 <= i10) {
                i12 += size2;
            }
            e it2 = new f(i10 + 1, i12).iterator();
            if (!it2.l) {
                throw new NoSuchElementException();
            }
            int iNextInt3 = it2.nextInt();
            if (it2.l) {
                float fFeatureDistSquared3 = featureDistSquared(f12.get(i11).getFeature(), f22.get(iNextInt3 % size2).getFeature());
                do {
                    int iNextInt4 = it2.nextInt();
                    float fFeatureDistSquared4 = featureDistSquared(f12.get(i11).getFeature(), f22.get(iNextInt4 % size2).getFeature());
                    if (Float.compare(fFeatureDistSquared3, fFeatureDistSquared4) > 0) {
                        iNextInt3 = iNextInt4;
                        fFeatureDistSquared3 = fFeatureDistSquared4;
                    }
                } while (it2.l);
            }
            i10 = iNextInt3;
            arrayListJ.add(f22.get(i10 % size2));
        }
        return arrayListJ;
    }

    public static final float featureDistSquared(Feature f12, Feature f22) {
        s.g(f12, "f1");
        s.g(f22, "f2");
        if ((f12 instanceof Feature.Corner) && (f22 instanceof Feature.Corner) && ((Feature.Corner) f12).getConvex() != ((Feature.Corner) f22).getConvex()) {
            return Float.MAX_VALUE;
        }
        float anchor1X = (((Cubic) m0.H(f12.getCubics())).getAnchor1X() + ((Cubic) m0.B(f12.getCubics())).getAnchor0X()) / 2.0f;
        float anchor1Y = (((Cubic) m0.H(f12.getCubics())).getAnchor1Y() + ((Cubic) m0.B(f12.getCubics())).getAnchor0Y()) / 2.0f;
        float anchor1X2 = (((Cubic) m0.H(f22.getCubics())).getAnchor1X() + ((Cubic) m0.B(f22.getCubics())).getAnchor0X()) / 2.0f;
        float f = anchor1X - anchor1X2;
        float anchor1Y2 = anchor1Y - ((((Cubic) m0.H(f22.getCubics())).getAnchor1Y() + ((Cubic) m0.B(f22.getCubics())).getAnchor0Y()) / 2.0f);
        return (anchor1Y2 * anchor1Y2) + (f * f);
    }

    public static final DoubleMapper featureMapper(List<ProgressableFeature> features1, List<ProgressableFeature> features2) {
        s.g(features1, "features1");
        s.g(features2, "features2");
        b bVarB = c0.b();
        int size = features1.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (features1.get(i10).getFeature() instanceof Feature.Corner) {
                bVarB.add(features1.get(i10));
            }
        }
        b bVarA = c0.a(bVarB);
        b bVarB2 = c0.b();
        int size2 = features2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (features2.get(i11).getFeature() instanceof Feature.Corner) {
                bVarB2.add(features2.get(i11));
            }
        }
        b bVarA2 = c0.a(bVarB2);
        q qVar = bVarA.size() > bVarA2.size() ? new q(doMapping(bVarA2, bVarA), bVarA2) : new q(bVarA, doMapping(bVarA, bVarA2));
        List list = (List) qVar.f1832j;
        List list2 = (List) qVar.k;
        b bVarB3 = c0.b();
        int size3 = list.size();
        for (int i12 = 0; i12 < size3 && i12 != list2.size(); i12++) {
            bVarB3.add(new q(Float.valueOf(((ProgressableFeature) list.get(i12)).getProgress()), Float.valueOf(((ProgressableFeature) list2.get(i12)).getProgress())));
        }
        q[] qVarArr = (q[]) c0.a(bVarB3).toArray(new q[0]);
        return new DoubleMapper((q[]) Arrays.copyOf(qVarArr, qVarArr.length));
    }
}
