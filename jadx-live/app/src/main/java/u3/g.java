package u3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends pa.e {
    @Override // pa.e
    public final o A(p pVar) {
        o oVar;
        o oVar2 = o.c;
        synchronized (pVar) {
            try {
                oVar = pVar.l;
                if (oVar != oVar2) {
                    pVar.l = oVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    @Override // pa.e
    public final void I(o oVar, o oVar2) {
        oVar.b = oVar2;
    }

    @Override // pa.e
    public final void J(o oVar, Thread thread) {
        oVar.f3778a = thread;
    }

    @Override // pa.e
    public final boolean g(p pVar, d dVar, d dVar2) {
        synchronized (pVar) {
            try {
                if (pVar.k != dVar) {
                    return false;
                }
                pVar.k = dVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // pa.e
    public final boolean h(p pVar, Object obj, Object obj2) {
        synchronized (pVar) {
            try {
                if (pVar.f3779j != obj) {
                    return false;
                }
                pVar.f3779j = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // pa.e
    public final boolean i(p pVar, o oVar, o oVar2) {
        synchronized (pVar) {
            try {
                if (pVar.l != oVar) {
                    return false;
                }
                pVar.l = oVar2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // pa.e
    public final d z(p pVar) {
        d dVar;
        d dVar2 = d.d;
        synchronized (pVar) {
            try {
                dVar = pVar.k;
                if (dVar != dVar2) {
                    pVar.k = dVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }
}
