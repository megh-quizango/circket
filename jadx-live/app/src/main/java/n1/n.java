package n1;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.ConnectivityManager;
import java.io.InputStream;
import javax.inject.Provider;
import p0.d0;
import p0.e0;
import p0.k0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements e0, f1.j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2684j;
    public Context k;

    public /* synthetic */ n() {
        this.f2684j = 0;
    }

    public o a() {
        Context context = this.k;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        o oVar = new o();
        oVar.f2685j = p1.a.a(s.f2690a);
        com.bumptech.glide.load.data.i iVar = new com.bumptech.glide.load.data.i(context);
        oVar.k = iVar;
        w1.c cVar = w1.b.f3951a;
        w1.e eVar = w1.d.f3952a;
        oVar.l = p1.a.a(new o1.l(oVar.k, new o1.j(iVar, cVar, eVar)));
        oVar.m = new u1.s(oVar.k, u1.e.f3748a, u1.h.f3750a);
        Provider providerA = p1.a.a(new u1.g(oVar.k));
        oVar.n = providerA;
        oVar.o = p1.a.a(new u1.p(cVar, eVar, u1.j.f3751a, oVar.m, providerA));
        s1.e eVar2 = new s1.e(oVar.k, oVar.o, new s1.d(cVar), eVar);
        oVar.p = eVar2;
        Provider provider = oVar.f2685j;
        Provider provider2 = oVar.l;
        Provider provider3 = oVar.o;
        oVar.f2686q = new s1.b(provider, provider2, eVar2, provider3, provider3);
        com.bumptech.glide.load.data.i iVar2 = oVar.k;
        Provider provider4 = oVar.l;
        Provider provider5 = oVar.o;
        oVar.f2687r = new t1.k(iVar2, provider4, provider5, oVar.p, oVar.f2685j, provider5, cVar, eVar, provider5);
        Provider provider6 = oVar.f2685j;
        Provider provider7 = oVar.o;
        oVar.f2688s = p1.a.a(new b0(cVar, eVar, oVar.f2686q, oVar.f2687r, new t1.m(provider6, provider7, oVar.p, provider7)));
        return oVar;
    }

    @Override // p0.e0
    public d0 b(k0 k0Var) {
        switch (this.f2684j) {
            case 1:
                return new p0.n(this.k, this);
            case 2:
                return new p0.n(this.k, this);
            case 3:
                return new p0.n(this.k, this);
            case 4:
                return new p0.n(this.k, k0Var.b(Integer.class, AssetFileDescriptor.class));
            default:
                return new p0.n(this.k, k0Var.b(Integer.class, InputStream.class));
        }
    }

    @Override // f1.j
    public Object get() {
        return (ConnectivityManager) this.k.getSystemService("connectivity");
    }

    public /* synthetic */ n(Context context, int i10) {
        this.f2684j = i10;
        this.k = context;
    }
}
