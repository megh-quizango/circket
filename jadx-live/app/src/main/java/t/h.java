package t;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;
import r.a0;
import r.w;
import u.x;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class h implements f, u.a, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3600a;
    public final s.a b;
    public final a0.a c;
    public final String d;
    public final boolean e;
    public final ArrayList f;
    public final u.f g;
    public final u.k h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x f3601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w f3602j;
    public u.e k;
    public float l;

    public h(w wVar, a0.a aVar, z.s sVar) {
        Path path = new Path();
        this.f3600a = path;
        this.b = new s.a(1);
        this.f = new ArrayList();
        this.c = aVar;
        String str = sVar.c;
        y.d dVar = sVar.e;
        y.a aVar2 = sVar.d;
        this.d = str;
        this.e = sVar.f;
        this.f3602j = wVar;
        if (aVar.k() != null) {
            u.i iVarA = aVar.k().f4033a.a();
            this.k = iVarA;
            iVarA.a(this);
            aVar.g(this.k);
        }
        if (aVar2 == null || dVar == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(sVar.b);
        u.e eVarA = aVar2.a();
        this.g = (u.f) eVarA;
        eVarA.a(this);
        aVar.g(eVarA);
        u.e eVarA2 = dVar.a();
        this.h = (u.k) eVarA2;
        eVarA2.a(this);
        aVar.g(eVarA2);
    }

    @Override // u.a
    public final void a() {
        this.f3602j.invalidateSelf();
    }

    @Override // t.d
    public final void b(List list, List list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            d dVar = (d) list2.get(i10);
            if (dVar instanceof n) {
                this.f.add((n) dVar);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // t.f
    public final void c(Canvas canvas, Matrix matrix, int i10, e0.b bVar) {
        MaskFilter maskFilter;
        ArrayList arrayList = this.f;
        Path path = this.f3600a;
        s.a aVar = this.b;
        if (this.e) {
            return;
        }
        b0.g gVar = r.d.f3000a;
        u.f fVar = this.g;
        float fIntValue = ((Integer) this.h.f()).intValue() / 100.0f;
        aVar.setColor((e0.i.c((int) (i10 * fIntValue)) << 24) | (fVar.m(fVar.b(), fVar.d()) & ViewCompat.MEASURED_SIZE_MASK));
        x xVar = this.f3601i;
        if (xVar != null) {
            aVar.setColorFilter((ColorFilter) xVar.f());
        }
        u.e eVar = this.k;
        if (eVar != null) {
            float fFloatValue = ((Float) eVar.f()).floatValue();
            if (fFloatValue == 0.0f) {
                aVar.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                a0.a aVar2 = this.c;
                if (aVar2.A == fFloatValue) {
                    maskFilter = aVar2.B;
                } else {
                    BlurMaskFilter blurMaskFilter = new BlurMaskFilter(fFloatValue / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    aVar2.B = blurMaskFilter;
                    aVar2.A = fFloatValue;
                    maskFilter = blurMaskFilter;
                }
                aVar.setMaskFilter(maskFilter);
            }
            this.l = fFloatValue;
        }
        if (bVar != null) {
            bVar.a((int) (fIntValue * 255.0f), aVar);
        } else {
            aVar.clearShadowLayer();
        }
        path.reset();
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            path.addPath(((n) arrayList.get(i11)).getPath(), matrix);
        }
        canvas.drawPath(path, aVar);
        b0.g gVar2 = r.d.f3000a;
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        e0.i.g(fVar, i10, arrayList, fVar2, this);
    }

    @Override // x.g
    public final void e(f0.c cVar, Object obj) {
        PointF pointF = a0.f2985a;
        if (obj == 1) {
            this.g.k(cVar);
            return;
        }
        if (obj == 4) {
            this.h.k(cVar);
            return;
        }
        ColorFilter colorFilter = a0.I;
        a0.a aVar = this.c;
        if (obj == colorFilter) {
            x xVar = this.f3601i;
            if (xVar != null) {
                aVar.n(xVar);
            }
            x xVar2 = new x(cVar);
            this.f3601i = xVar2;
            xVar2.a(this);
            aVar.g(this.f3601i);
            return;
        }
        if (obj == a0.e) {
            u.e eVar = this.k;
            if (eVar != null) {
                eVar.k(cVar);
                return;
            }
            x xVar3 = new x(cVar);
            this.k = xVar3;
            xVar3.a(this);
            aVar.g(this.k);
        }
    }

    @Override // t.f
    public final void f(RectF rectF, Matrix matrix, boolean z10) {
        Path path = this.f3600a;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i10 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((n) arrayList.get(i10)).getPath(), matrix);
                i10++;
            }
        }
    }

    @Override // t.d
    public final String getName() {
        return this.d;
    }
}
