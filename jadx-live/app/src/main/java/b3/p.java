package b3;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r[] f876a = new r[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final r g = new r();
    public final float[] h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f877i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f878j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    public p() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.f876a[i10] = new r();
            this.b[i10] = new Matrix();
            this.c[i10] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(n nVar, float[] fArr, float f, RectF rectF, h hVar, Path path) {
        Matrix[] matrixArr;
        float[] fArr2;
        int i10;
        r[] rVarArr;
        char c;
        Matrix[] matrixArr2;
        char c10;
        int i11;
        path.rewind();
        Path path2 = this.e;
        path2.rewind();
        Path path3 = this.f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i12 = 0;
        while (true) {
            matrixArr = this.c;
            fArr2 = this.h;
            rVarArr = this.f876a;
            c = 0;
            matrixArr2 = this.b;
            if (i12 >= 4) {
                break;
            }
            d cVar = fArr == null ? i12 != 1 ? i12 != 2 ? i12 != 3 ? nVar.f : nVar.e : nVar.h : nVar.g : new c(fArr[i12]);
            e eVar = i12 != 1 ? i12 != 2 ? i12 != 3 ? nVar.b : nVar.f869a : nVar.d : nVar.c;
            r rVar = rVarArr[i12];
            eVar.getClass();
            eVar.a(rVar, f, cVar.a(rectF));
            int i13 = i12 + 1;
            float f8 = (i13 % 4) * 90;
            matrixArr2[i12].reset();
            PointF pointF = this.d;
            if (i12 == 1) {
                i11 = i12;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i12 == 2) {
                i11 = i12;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i12 != 3) {
                i11 = i12;
                pointF.set(rectF.right, rectF.top);
            } else {
                i11 = i12;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i11].setTranslate(pointF.x, pointF.y);
            matrixArr2[i11].preRotate(f8);
            r rVar2 = rVarArr[i11];
            fArr2[0] = rVar2.c;
            fArr2[1] = rVar2.d;
            matrixArr2[i11].mapPoints(fArr2);
            matrixArr[i11].reset();
            matrixArr[i11].setTranslate(fArr2[0], fArr2[1]);
            matrixArr[i11].preRotate(f8);
            i12 = i13;
        }
        char c11 = 1;
        int i14 = 0;
        for (i10 = 4; i14 < i10; i10 = 4) {
            r rVar3 = rVarArr[i14];
            fArr2[c] = rVar3.f879a;
            fArr2[c11] = rVar3.b;
            matrixArr2[i14].mapPoints(fArr2);
            if (i14 == 0) {
                path.moveTo(fArr2[c], fArr2[c11]);
            } else {
                path.lineTo(fArr2[c], fArr2[c11]);
            }
            rVarArr[i14].c(matrixArr2[i14], path);
            if (hVar != null) {
                r rVar4 = rVarArr[i14];
                Matrix matrix = matrixArr2[i14];
                i iVar = hVar.f849a;
                BitSet bitSet = iVar.n;
                rVar4.getClass();
                bitSet.set(i14, (boolean) c);
                s[] sVarArr = iVar.l;
                rVar4.b(rVar4.f);
                sVarArr[i14] = new q(new ArrayList(rVar4.h), new Matrix(matrix));
            }
            int i15 = i14 + 1;
            int i16 = i15 % 4;
            r rVar5 = rVarArr[i14];
            fArr2[0] = rVar5.c;
            fArr2[1] = rVar5.d;
            matrixArr2[i14].mapPoints(fArr2);
            r rVar6 = rVarArr[i16];
            float f10 = rVar6.f879a;
            float[] fArr3 = this.f877i;
            fArr3[0] = f10;
            fArr3[1] = rVar6.b;
            matrixArr2[i16].mapPoints(fArr3);
            r[] rVarArr2 = rVarArr;
            float fMax = Math.max(((float) Math.hypot(fArr2[0] - fArr3[0], fArr2[1] - fArr3[1])) - 0.001f, 0.0f);
            r rVar7 = rVarArr2[i14];
            fArr2[0] = rVar7.c;
            fArr2[1] = rVar7.d;
            matrixArr2[i14].mapPoints(fArr2);
            float fAbs = (i14 == 1 || i14 == 3) ? Math.abs(rectF.centerX() - fArr2[0]) : Math.abs(rectF.centerY() - fArr2[1]);
            r rVar8 = this.g;
            rVar8.e(0.0f, 0.0f, 270.0f, 0.0f);
            (i14 != 1 ? i14 != 2 ? i14 != 3 ? nVar.f871j : nVar.f870i : nVar.l : nVar.k).a(fMax, fAbs, f, rVar8);
            Path path4 = this.f878j;
            path4.reset();
            rVar8.c(matrixArr[i14], path4);
            if (this.l && (b(path4, i14) || b(path4, i16))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr2[0] = rVar8.f879a;
                c11 = 1;
                fArr2[1] = rVar8.b;
                matrixArr[i14].mapPoints(fArr2);
                path2.moveTo(fArr2[0], fArr2[1]);
                rVar8.c(matrixArr[i14], path2);
            } else {
                c11 = 1;
                rVar8.c(matrixArr[i14], path);
            }
            if (hVar != null) {
                Matrix matrix2 = matrixArr[i14];
                i iVar2 = hVar.f849a;
                c10 = 0;
                iVar2.n.set(i14 + 4, false);
                s[] sVarArr2 = iVar2.m;
                rVar8.b(rVar8.f);
                sVarArr2[i14] = new q(new ArrayList(rVar8.h), new Matrix(matrix2));
            } else {
                c10 = 0;
            }
            i14 = i15;
            c = c10;
            rVarArr = rVarArr2;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public final boolean b(Path path, int i10) {
        Path path2 = this.k;
        path2.reset();
        this.f876a[i10].c(this.b[i10], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}
