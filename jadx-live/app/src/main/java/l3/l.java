package l3;

import g0.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends h {
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;

    public /* synthetic */ l(Object obj, int i10) {
        this.k = i10;
        this.l = obj;
    }

    @Override // l3.h
    public final void a() {
        switch (this.k) {
            case 0:
                synchronized (((n) this.l).f) {
                    try {
                        if (((n) this.l).k.get() > 0 && ((n) this.l).k.decrementAndGet() > 0) {
                            ((n) this.l).b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        n nVar = (n) this.l;
                        if (nVar.m != null) {
                            nVar.b.a("Unbind from service.", new Object[0]);
                            n nVar2 = (n) this.l;
                            nVar2.f2556a.unbindService(nVar2.l);
                            n nVar3 = (n) this.l;
                            nVar3.g = false;
                            nVar3.m = null;
                            nVar3.l = null;
                        }
                        ((n) this.l).c();
                        return;
                    } finally {
                    }
                }
            default:
                n nVar4 = (n) ((o0) this.l).k;
                nVar4.b.a("unlinkToDeath", new Object[0]);
                ((c) nVar4.m).f2550j.unlinkToDeath(nVar4.f2558j, 0);
                nVar4.m = null;
                nVar4.g = false;
                return;
        }
    }
}
