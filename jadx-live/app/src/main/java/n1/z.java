package n1;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements k1.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f2694a;
    public final String b;
    public final k1.c c;
    public final k1.h d;
    public final a0 e;

    public z(x xVar, String str, k1.c cVar, k1.h hVar, a0 a0Var) {
        this.f2694a = xVar;
        this.b = str;
        this.c = cVar;
        this.d = hVar;
        this.e = a0Var;
    }

    public final void a(k1.a aVar, k1.k kVar) {
        k kVar2 = new k();
        x xVar = this.f2694a;
        if (xVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        kVar2.f2681a = xVar;
        kVar2.c = aVar;
        kVar2.b = this.b;
        k1.h hVar = this.d;
        if (hVar == null) {
            throw new NullPointerException("Null transformer");
        }
        kVar2.d = hVar;
        kVar2.e = this.c;
        String strS = kVar2.e == null ? androidx.compose.foundation.b.s("", " encoding") : "";
        if (!strS.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(strS));
        }
        x xVar2 = kVar2.f2681a;
        String str = kVar2.b;
        k1.a aVar2 = kVar2.c;
        k1.h hVar2 = kVar2.d;
        k1.c cVar = kVar2.e;
        a0 a0Var = this.e;
        s1.c cVar2 = a0Var.c;
        k1.f fVar = aVar2.b;
        k1.g gVar = aVar2.c;
        x xVarD = xVar2.d(fVar);
        i iVar = new i();
        iVar.f = new HashMap();
        iVar.d = Long.valueOf(a0Var.f2666a.a());
        iVar.e = Long.valueOf(a0Var.b.a());
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        iVar.f2675a = str;
        iVar.c = new q(cVar, (byte[]) hVar2.apply(aVar2.f2446a));
        iVar.b = null;
        if (gVar != null && gVar.a() != null) {
            iVar.g = gVar.a();
        }
        s1.a aVar3 = (s1.a) cVar2;
        aVar3.b.execute(new androidx.media3.exoplayer.source.preload.b(aVar3, xVarD, kVar, iVar.c(), 3));
    }
}
