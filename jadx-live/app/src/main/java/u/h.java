package u;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0.a f3717a;
    public final a b;
    public final f c;
    public final i d;
    public final i e;
    public final i f;
    public final i g;
    public Matrix h;

    public h(a aVar, a0.a aVar2, c0.i iVar) {
        this.b = aVar;
        this.f3717a = aVar2;
        e eVarA = iVar.f932a.a();
        this.c = (f) eVarA;
        eVarA.a(this);
        aVar2.g(eVarA);
        i iVarA = iVar.b.a();
        this.d = iVarA;
        iVarA.a(this);
        aVar2.g(iVarA);
        i iVarA2 = iVar.c.a();
        this.e = iVarA2;
        iVarA2.a(this);
        aVar2.g(iVarA2);
        i iVarA3 = iVar.d.a();
        this.f = iVarA3;
        iVarA3.a(this);
        aVar2.g(iVarA3);
        i iVarA4 = iVar.e.a();
        this.g = iVarA4;
        iVarA4.a(this);
        aVar2.g(iVarA4);
    }

    @Override // u.a
    public final void a() {
        this.b.a();
    }

    public final e0.b b(Matrix matrix, int i10) {
        float fM = this.e.m() * 0.017453292f;
        float fFloatValue = ((Float) this.f.f()).floatValue();
        double d = fM;
        float fSin = ((float) Math.sin(d)) * fFloatValue;
        float fCos = ((float) Math.cos(d + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = ((Float) this.g.f()).floatValue();
        int iIntValue = ((Integer) this.c.f()).intValue();
        e0.b bVar = new e0.b(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((((Float) this.d.f()).floatValue() * i10) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        bVar.c(matrix);
        if (this.h == null) {
            this.h = new Matrix();
        }
        this.f3717a.f70w.e().invert(this.h);
        bVar.c(this.h);
        return bVar;
    }

    public final void c(f0.c cVar) {
        this.d.k(new g(cVar));
    }
}
