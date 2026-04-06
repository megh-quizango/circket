package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends n1 implements i9.e, c0 {
    public final i9.j l;

    public a(i9.j jVar, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            J((i1) jVar.get(h1.f1945j));
        }
        this.l = jVar.plus(this);
    }

    @Override // ea.n1
    public final void I(w wVar) {
        f0.F(this.l, wVar);
    }

    @Override // ea.n1
    public final void S(Object obj) {
        if (!(obj instanceof v)) {
            b0(obj);
        } else {
            v vVar = (v) obj;
            a0(vVar.f1969a, v.b.get(vVar) != 0);
        }
    }

    public void a0(Throwable th, boolean z10) {
    }

    public void b0(Object obj) {
    }

    public final void c0(d0 d0Var, a aVar, s9.e eVar) {
        Object objInvoke;
        int iOrdinal = d0Var.ordinal();
        if (iOrdinal == 0) {
            com.bumptech.glide.d.o0(eVar, aVar, this);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                kotlin.jvm.internal.s.g(eVar, "<this>");
                i9.e eVarB = j9.f.b(j9.f.a(eVar, aVar, this));
                int i10 = d9.u.f1836j;
                eVarB.resumeWith(d9.r0.f1833a);
                return;
            }
            if (iOrdinal != 3) {
                throw new d9.o();
            }
            try {
                i9.j jVar = this.l;
                Object objC = ja.z.c(jVar, null);
                try {
                    if (eVar instanceof k9.a) {
                        kotlin.jvm.internal.p0.d(2, eVar);
                        objInvoke = eVar.invoke(aVar, this);
                    } else {
                        objInvoke = j9.f.c(this, eVar, aVar);
                    }
                    ja.z.a(jVar, objC);
                    if (objInvoke != j9.a.f2417j) {
                        int i11 = d9.u.f1836j;
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    ja.z.a(jVar, objC);
                    throw th;
                }
            } catch (Throwable th2) {
                int i12 = d9.u.f1836j;
                resumeWith(com.bumptech.glide.d.D(th2));
            }
        }
    }

    @Override // i9.e
    public final i9.j getContext() {
        return this.l;
    }

    @Override // ea.c0
    public final i9.j getCoroutineContext() {
        return this.l;
    }

    @Override // i9.e
    public final void resumeWith(Object obj) {
        Throwable thA = d9.u.a(obj);
        if (thA != null) {
            obj = new v(thA, false, 2, null);
        }
        Object objO = O(obj);
        if (objO == p1.b) {
            return;
        }
        u(objO);
    }

    @Override // ea.n1
    public final String y() {
        return getClass().getSimpleName().concat(" was cancelled");
    }
}
