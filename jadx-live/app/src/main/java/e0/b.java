package e0;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1853a;
    public float b;
    public float c;
    public int d;
    public float[] e;

    public b() {
        this.f1853a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0;
    }

    public final void a(int i10, s.a aVar) {
        int iAlpha = Color.alpha(this.d);
        int iC = i.c(i10);
        Matrix matrix = l.f1881a;
        int i11 = (int) ((((iAlpha / 255.0f) * iC) / 255.0f) * 255.0f);
        if (i11 <= 0) {
            aVar.clearShadowLayer();
        } else {
            aVar.setShadowLayer(Math.max(this.f1853a, Float.MIN_VALUE), this.b, this.c, Color.argb(i11, Color.red(this.d), Color.green(this.d), Color.blue(this.d)));
        }
    }

    public final void b(int i10) {
        this.d = Color.argb(Math.round((i.c(i10) * Color.alpha(this.d)) / 255.0f), Color.red(this.d), Color.green(this.d), Color.blue(this.d));
    }

    public final void c(Matrix matrix) {
        if (this.e == null) {
            this.e = new float[2];
        }
        float[] fArr = this.e;
        fArr[0] = this.b;
        fArr[1] = this.c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.e;
        this.b = fArr2[0];
        this.c = fArr2[1];
        this.f1853a = matrix.mapRadius(this.f1853a);
    }

    public b(float f, float f8, float f10, int i10) {
        this.f1853a = f;
        this.b = f8;
        this.c = f10;
        this.d = i10;
        this.e = null;
    }

    public b(b bVar) {
        this.f1853a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0;
        this.f1853a = bVar.f1853a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = null;
    }
}
