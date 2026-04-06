package h0;

import f1.i;
import java.io.File;
import y0.r;
import y0.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2212a;
    public final Object b;
    public final Object c;
    public final Object d;

    public c(i iVar, r rVar) {
        this.d = new t(this);
        this.c = iVar;
        this.b = rVar;
    }

    public void a() {
        e.a((e) this.d, this, false);
    }

    public File b() {
        File file;
        synchronized (((e) this.d)) {
            try {
                d dVar = (d) this.b;
                if (dVar.f != this) {
                    throw new IllegalStateException();
                }
                if (!dVar.e) {
                    ((boolean[]) this.c)[0] = true;
                }
                file = dVar.d[0];
                ((e) this.d).f2214j.mkdirs();
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public c(e eVar, d dVar) {
        this.d = eVar;
        this.b = dVar;
        this.c = dVar.e ? null : new boolean[eVar.p];
    }
}
