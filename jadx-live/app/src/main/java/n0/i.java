package n0;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements b {
    public final File b;
    public final long c;
    public h0.e e;
    public final d0.c d = new d0.c(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f2660a = new p();

    public i(File file, long j10) {
        this.b = file;
        this.c = j10;
    }

    @Override // n0.b
    public final File a(j0.g gVar) {
        String strA = this.f2660a.a(gVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strA + " for for Key: " + gVar);
        }
        try {
            a4.g gVarF = c().f(strA);
            if (gVarF != null) {
                return ((File[]) gVarF.k)[0];
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // n0.b
    public final void b(j0.g gVar, l0.h hVar) {
        d dVar;
        boolean z10;
        String strA = this.f2660a.a(gVar);
        d0.c cVar = this.d;
        synchronized (cVar) {
            dVar = (d) ((HashMap) cVar.k).get(strA);
            if (dVar == null) {
                e eVar = (e) cVar.l;
                synchronized (eVar.f2657a) {
                    dVar = (d) eVar.f2657a.poll();
                }
                if (dVar == null) {
                    dVar = new d();
                }
                ((HashMap) cVar.k).put(strA, dVar);
            }
            dVar.b++;
        }
        dVar.f2656a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strA + " for for Key: " + gVar);
            }
            try {
                h0.e eVarC = c();
                if (eVarC.f(strA) == null) {
                    h0.c cVarD = eVarC.d(strA);
                    if (cVarD == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strA));
                    }
                    try {
                        if (((j0.c) hVar.k).a(hVar.l, cVarD.b(), (j0.j) hVar.m)) {
                            h0.e.a((h0.e) cVarD.d, cVarD, true);
                            cVarD.f2212a = true;
                        }
                        if (!z10) {
                            try {
                                cVarD.a();
                            } catch (IOException unused) {
                            }
                        }
                    } finally {
                        if (!cVarD.f2212a) {
                            try {
                                cVarD.a();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
        } finally {
            this.d.o(strA);
        }
    }

    public final synchronized h0.e c() {
        try {
            if (this.e == null) {
                this.e = h0.e.h(this.b, this.c);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }
}
