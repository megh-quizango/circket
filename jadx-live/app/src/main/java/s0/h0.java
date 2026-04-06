package s0;

import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class h0 implements j0.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f3152a;
    public final m0.b b;

    public h0(s sVar, m0.b bVar) {
        this.f3152a = sVar;
        this.b = bVar;
    }

    @Override // j0.l
    public final boolean a(Object obj, j0.j jVar) {
        this.f3152a.getClass();
        return true;
    }

    @Override // j0.l
    public final l0.i0 b(Object obj, int i10, int i11, j0.j jVar) {
        boolean z10;
        f0 f0Var;
        f1.f fVar;
        InputStream inputStream = (InputStream) obj;
        if (inputStream instanceof f0) {
            f0Var = (f0) inputStream;
            z10 = false;
        } else {
            z10 = true;
            f0Var = new f0(inputStream, this.b);
        }
        ArrayDeque arrayDeque = f1.f.l;
        synchronized (arrayDeque) {
            fVar = (f1.f) arrayDeque.poll();
        }
        if (fVar == null) {
            fVar = new f1.f();
        }
        f1.f fVar2 = fVar;
        fVar2.f1986j = f0Var;
        f1.n nVar = new f1.n(fVar2);
        d0.c cVar = new d0.c(23, f0Var, fVar2);
        try {
            s sVar = this.f3152a;
            f fVarA = sVar.a(new l0.h(nVar, sVar.d, sVar.c), i10, i11, jVar, cVar);
            fVar2.k = null;
            fVar2.f1986j = null;
            synchronized (arrayDeque) {
                arrayDeque.offer(fVar2);
            }
            if (z10) {
                f0Var.release();
            }
            return fVarA;
        } catch (Throwable th) {
            fVar2.k = null;
            fVar2.f1986j = null;
            ArrayDeque arrayDeque2 = f1.f.l;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(fVar2);
                if (!z10) {
                    throw th;
                }
                f0Var.release();
                throw th;
            }
        }
    }
}
