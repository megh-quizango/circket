package c0;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class m implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f936a;

    public m(int i10) {
        this.f936a = i10;
    }

    @Override // c0.f0
    public final Object a(d0.d dVar, float f) {
        float[] fArrCopyOf;
        int iArgb;
        int iArgb2;
        float f8;
        int i10;
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        char c = 0;
        boolean z10 = dVar.j() == 1;
        if (z10) {
            dVar.a();
        }
        while (dVar.e()) {
            arrayList.add(Float.valueOf((float) dVar.g()));
        }
        int i12 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f936a = 2;
        }
        if (z10) {
            dVar.c();
        }
        if (this.f936a == -1) {
            this.f936a = arrayList.size() / 4;
        }
        int i13 = this.f936a;
        float[] fArr = new float[i13];
        int[] iArr = new int[i13];
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < this.f936a * 4) {
            int i17 = i14 / 4;
            double dFloatValue = ((Float) arrayList.get(i14)).floatValue();
            int i18 = i14 % 4;
            if (i18 != 0) {
                if (i18 == i11) {
                    i15 = (int) (dFloatValue * 255.0d);
                } else if (i18 == 2) {
                    i16 = (int) (dFloatValue * 255.0d);
                } else if (i18 == 3) {
                    iArr[i17] = Color.argb(255, i15, i16, (int) (dFloatValue * 255.0d));
                }
                i10 = i11;
            } else {
                if (i17 > 0) {
                    i10 = i11;
                    float f10 = (float) dFloatValue;
                    if (fArr[i17 - 1] >= f10) {
                        fArr[i17] = f10 + 0.01f;
                    }
                } else {
                    i10 = i11;
                }
                fArr[i17] = (float) dFloatValue;
            }
            i14++;
            i11 = i10;
        }
        int i19 = i11;
        z.d dVar2 = new z.d(fArr, iArr);
        int i20 = this.f936a * 4;
        if (arrayList.size() <= i20) {
            return dVar2;
        }
        int size = (arrayList.size() - i20) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i21 = 0;
        while (i20 < arrayList.size()) {
            if (i20 % 2 == 0) {
                fArr2[i21] = ((Float) arrayList.get(i20)).floatValue();
            } else {
                fArr3[i21] = ((Float) arrayList.get(i20)).floatValue();
                i21++;
            }
            i20++;
        }
        float[] fArr4 = dVar2.f4036a;
        if (fArr4.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size == 0) {
            fArrCopyOf = fArr4;
        } else {
            int length = fArr4.length + size;
            fArrCopyOf = new float[length];
            int i22 = 0;
            int i23 = 0;
            int i24 = 0;
            for (int i25 = 0; i25 < length; i25++) {
                float f11 = i23 < fArr4.length ? fArr4[i23] : Float.NaN;
                float f12 = i24 < size ? fArr2[i24] : Float.NaN;
                if (Float.isNaN(f12) || f11 < f12) {
                    fArrCopyOf[i25] = f11;
                    i23++;
                } else if (Float.isNaN(f11) || f12 < f11) {
                    fArrCopyOf[i25] = f12;
                    i24++;
                } else {
                    fArrCopyOf[i25] = f11;
                    i23++;
                    i24++;
                    i22++;
                }
            }
            if (i22 != 0) {
                fArrCopyOf = Arrays.copyOf(fArrCopyOf, length - i22);
            }
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i26 = 0;
        while (i26 < length2) {
            float f13 = fArrCopyOf[i26];
            int iBinarySearch = Arrays.binarySearch(fArr4, f13);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f13);
            char c10 = c;
            int[] iArr3 = dVar2.b;
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f14 = fArr3[iBinarySearch2];
                if (iArr3.length >= 2 && f13 != fArr4[c10]) {
                    for (int i27 = i19; i27 < fArr4.length; i27++) {
                        float f15 = fArr4[i27];
                        if (f15 >= f13 || i27 == fArr4.length - 1) {
                            if (i27 != fArr4.length - 1 || f13 < f15) {
                                int i28 = i27 - 1;
                                float f16 = fArr4[i28];
                                int iC = e0.c.c((f13 - f16) / (f15 - f16), iArr3[i28], iArr3[i27]);
                                iArgb = Color.argb((int) (f14 * 255.0f), Color.red(iC), Color.green(iC), Color.blue(iC));
                            } else {
                                iArgb = Color.argb((int) (f14 * 255.0f), Color.red(iArr3[i27]), Color.green(iArr3[i27]), Color.blue(iArr3[i27]));
                            }
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                iArgb = iArr3[c10];
                iArr2[i26] = iArgb;
            } else {
                int i29 = iArr3[iBinarySearch];
                if (size >= i12 && f13 > fArr2[c10]) {
                    for (int i30 = i19; i30 < size; i30++) {
                        float f17 = fArr2[i30];
                        if (f17 >= f13 || i30 == size - 1) {
                            if (f17 <= f13) {
                                f8 = fArr3[i30];
                            } else {
                                int i31 = i30 - 1;
                                float f18 = fArr2[i31];
                                f8 = e0.i.f(fArr3[i31], fArr3[i30], (f13 - f18) / (f17 - f18));
                            }
                            iArgb2 = Color.argb((int) (f8 * 255.0f), Color.red(i29), Color.green(i29), Color.blue(i29));
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                iArgb2 = Color.argb((int) (fArr3[c10] * 255.0f), Color.red(i29), Color.green(i29), Color.blue(i29));
                iArr2[i26] = iArgb2;
            }
            i26++;
            c = c10;
            i12 = 2;
        }
        return new z.d(fArrCopyOf, iArr2);
    }
}
