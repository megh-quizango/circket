package ga;

import d9.r0;
import ea.c0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends k9.j implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2206j = 0;
    public int k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(z zVar, Object obj, i9.e eVar) {
        super(2, eVar);
        this.n = zVar;
        this.m = obj;
    }

    @Override // k9.a
    public final i9.e create(Object obj, i9.e eVar) {
        switch (this.f2206j) {
            case 0:
                p pVar = new p((z) this.n, this.m, eVar);
                pVar.l = obj;
                return pVar;
            default:
                p pVar2 = new p((ha.k) this.m, (ia.f) this.n, eVar);
                pVar2.l = obj;
                return pVar2;
        }
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) obj;
        i9.e eVar = (i9.e) obj2;
        switch (this.f2206j) {
        }
        return ((p) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        int i10 = this.f2206j;
        Object obj2 = this.n;
        Object obj3 = this.m;
        Object objA = r0.f1833a;
        switch (i10) {
            case 0:
                j9.a aVar = j9.a.f2417j;
                int i11 = this.k;
                try {
                    if (i11 == 0) {
                        com.bumptech.glide.d.p0(obj);
                        z zVar = (z) obj2;
                        int i12 = d9.u.f1836j;
                        this.k = 1;
                        if (zVar.e(this, obj3) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        com.bumptech.glide.d.p0(obj);
                    }
                    int i13 = d9.u.f1836j;
                    objD = objA;
                } catch (Throwable th) {
                    int i14 = d9.u.f1836j;
                    objD = com.bumptech.glide.d.D(th);
                }
                if (objD instanceof d9.t) {
                    l lVar = n.b;
                    Throwable thA = d9.u.a(objD);
                    lVar.getClass();
                    objA = l.a(thA);
                } else {
                    n.b.getClass();
                }
                return new n(objA);
            default:
                j9.a aVar2 = j9.a.f2417j;
                int i15 = this.k;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                    return objA;
                }
                com.bumptech.glide.d.p0(obj);
                y yVarH = ((ia.f) obj2).h((c0) this.l);
                this.k = 1;
                Object objH = ha.m.h((ha.k) obj3, yVarH, true, this);
                if (objH != aVar2) {
                    objH = objA;
                }
                return objH == aVar2 ? aVar2 : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(ha.k kVar, ia.f fVar, i9.e eVar) {
        super(2, eVar);
        this.m = kVar;
        this.n = fVar;
    }
}
