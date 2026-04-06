package l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2531j;
    public final b1.h k;
    public final /* synthetic */ y l;

    public /* synthetic */ v(y yVar, b1.h hVar, int i10) {
        this.f2531j = i10;
        this.l = yVar;
        this.k = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar;
        switch (this.f2531j) {
            case 0:
                b1.h hVar = this.k;
                hVar.b.a();
                synchronized (hVar.c) {
                    synchronized (this.l) {
                        try {
                            if (this.l.f2534j.f2533j.contains(new w(this.k, f1.h.b))) {
                                y yVar = this.l;
                                b1.h hVar2 = this.k;
                                yVar.getClass();
                                try {
                                    hVar2.g(yVar.f2544z, 5);
                                } finally {
                                }
                            }
                            this.l.d();
                        } finally {
                        }
                        break;
                    }
                }
                return;
            default:
                b1.h hVar3 = this.k;
                hVar3.b.a();
                synchronized (hVar3.c) {
                    synchronized (this.l) {
                        try {
                            if (this.l.f2534j.f2533j.contains(new w(this.k, f1.h.b))) {
                                this.l.B.b();
                                y yVar2 = this.l;
                                b1.h hVar4 = this.k;
                                yVar2.getClass();
                                try {
                                    hVar4.h(yVar2.B, yVar2.f2542x, yVar2.E);
                                    this.l.h(this.k);
                                } finally {
                                }
                            }
                            this.l.d();
                        } finally {
                        }
                    }
                }
                return;
        }
    }
}
