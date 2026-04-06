package f1;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f1989j;
    public volatile Object k;

    public /* synthetic */ i(Object obj) {
        this.f1989j = obj;
    }

    public n0.b a() {
        if (((n0.b) this.k) == null) {
            synchronized (this) {
                try {
                    if (((n0.b) this.k) == null) {
                        n0.h hVar = (n0.h) ((n0.a) this.f1989j);
                        File fileD = hVar.b.d();
                        n0.i iVar = null;
                        if (fileD != null && (fileD.isDirectory() || fileD.mkdirs())) {
                            iVar = new n0.i(fileD, hVar.f2659a);
                        }
                        this.k = iVar;
                    }
                    if (((n0.b) this.k) == null) {
                        this.k = new n0.c();
                    }
                } finally {
                }
            }
        }
        return (n0.b) this.k;
    }

    @Override // f1.j
    public Object get() {
        if (this.k == null) {
            synchronized (this) {
                try {
                    if (this.k == null) {
                        Object obj = ((j) this.f1989j).get();
                        h.c(obj, "Argument must not be null");
                        this.k = obj;
                    }
                } finally {
                }
            }
        }
        return this.k;
    }

    public i(int i10) {
        this.f1989j = new Object[i10];
    }
}
