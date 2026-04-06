package wa;

import kotlin.jvm.internal.s;
import wa.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f3960a;

    public g(e eVar) {
        this.f3960a = eVar;
    }

    @Override // wa.f
    public final void a(z9.c cVar, s9.c cVar2) {
        this.f3960a.h(cVar, cVar2, true);
    }

    @Override // wa.f
    public final void b(z9.c cVar, pa.b serializer) {
        s.g(serializer, "serializer");
        this.f3960a.j(cVar, new a.C0241a(serializer), true);
    }

    @Override // wa.f
    public final void c(z9.c cVar, z9.c cVar2, pa.b bVar) {
        this.f3960a.i(cVar, cVar2, bVar, true);
    }

    @Override // wa.f
    public final void d(z9.c kClass, s9.c provider) {
        s.g(kClass, "kClass");
        s.g(provider, "provider");
        this.f3960a.j(kClass, new a.b(provider), true);
    }

    @Override // wa.f
    public final void e(z9.c cVar, s9.c cVar2) {
        this.f3960a.g(cVar, cVar2, true);
    }
}
