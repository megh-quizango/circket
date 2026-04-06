package t;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import r.a0;
import r.w;
import z.y;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class g implements n, u.a, l {
    public final String b;
    public final w c;
    public final u.p d;
    public final u.e e;
    public final z.b f;
    public boolean h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f3599a = new Path();
    public final c g = new c();

    public g(w wVar, a0.a aVar, z.b bVar) {
        this.b = bVar.f4035a;
        this.c = wVar;
        u.e eVarA = bVar.c.a();
        this.d = (u.p) eVarA;
        u.e eVarA2 = bVar.b.a();
        this.e = eVarA2;
        this.f = bVar;
        aVar.g(eVarA);
        aVar.g(eVarA2);
        eVarA.a(this);
        eVarA2.a(this);
    }

    @Override // u.a
    public final void a() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // t.d
    public final void b(List list, List list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            d dVar = (d) arrayList.get(i10);
            if (dVar instanceof u) {
                u uVar = (u) dVar;
                if (uVar.c == y.f4063j) {
                    this.g.f3595a.add(uVar);
                    uVar.d(this);
                }
            }
            i10++;
        }
    }

    @Override // x.g
    public final void d(x.f fVar, int i10, ArrayList arrayList, x.f fVar2) {
        e0.i.g(fVar, i10, arrayList, fVar2, this);
    }

    @Override // x.g
    public final void e(f0.c cVar, Object obj) {
        if (obj == a0.f) {
            this.d.k(cVar);
        } else if (obj == a0.f2986i) {
            this.e.k(cVar);
        }
    }

    @Override // t.d
    public final String getName() {
        return this.b;
    }

    @Override // t.n
    public final Path getPath() {
        boolean z10 = this.h;
        Path path = this.f3599a;
        if (z10) {
            return path;
        }
        path.reset();
        z.b bVar = this.f;
        if (bVar.e) {
            this.h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.f();
        float f = pointF.x / 2.0f;
        float f8 = pointF.y / 2.0f;
        float f10 = f * 0.55228f;
        float f11 = f8 * 0.55228f;
        path.reset();
        if (bVar.d) {
            float f12 = -f8;
            path.moveTo(0.0f, f12);
            float f13 = 0.0f - f10;
            float f14 = -f;
            float f15 = 0.0f - f11;
            path.cubicTo(f13, f12, f14, f15, f14, 0.0f);
            float f16 = f11 + 0.0f;
            path.cubicTo(f14, f16, f13, f8, 0.0f, f8);
            float f17 = f10 + 0.0f;
            path.cubicTo(f17, f8, f, f16, f, 0.0f);
            path.cubicTo(f, f15, f17, f12, 0.0f, f12);
        } else {
            float f18 = -f8;
            path.moveTo(0.0f, f18);
            float f19 = f10 + 0.0f;
            float f20 = 0.0f - f11;
            path.cubicTo(f19, f18, f, f20, f, 0.0f);
            float f21 = f11 + 0.0f;
            path.cubicTo(f, f21, f19, f8, 0.0f, f8);
            float f22 = 0.0f - f10;
            float f23 = -f;
            path.cubicTo(f22, f8, f23, f21, f23, 0.0f);
            path.cubicTo(f23, f20, f22, f18, 0.0f, f18);
        }
        PointF pointF2 = (PointF) this.e.f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.g.a(path);
        this.h = true;
        return path;
    }
}
