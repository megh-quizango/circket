package ea;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y extends i9.a implements i9.g {
    public static final a Key = new a(null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends i9.b {
        public a(kotlin.jvm.internal.k kVar) {
            super(i9.f.f2338j, new androidx.compose.ui.text.f(9));
        }
    }

    public y() {
        super(i9.f.f2338j);
    }

    public static /* synthetic */ y limitedParallelism$default(y yVar, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return yVar.limitedParallelism(i10, str);
    }

    public abstract void dispatch(i9.j jVar, Runnable runnable);

    public void dispatchYield(i9.j jVar, Runnable runnable) {
        dispatch(jVar, runnable);
    }

    @Override // i9.a, i9.j
    public <E extends i9.h> E get(i9.i key) {
        E e;
        kotlin.jvm.internal.s.g(key, "key");
        if (key instanceof i9.b) {
            i9.b bVar = (i9.b) key;
            i9.i key2 = getKey();
            kotlin.jvm.internal.s.g(key2, "key");
            if ((key2 == bVar || bVar.k == key2) && (e = (E) bVar.f2335j.invoke(this)) != null) {
                return e;
            }
        } else if (i9.f.f2338j == key) {
            return this;
        }
        return null;
    }

    @Override // i9.g
    public final <T> i9.e<T> interceptContinuation(i9.e<? super T> eVar) {
        return new ja.f(this, eVar);
    }

    public boolean isDispatchNeeded(i9.j jVar) {
        return true;
    }

    public y limitedParallelism(int i10, String str) {
        com.bumptech.glide.d.w(i10);
        return new ja.h(this, i10, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (((i9.h) r3.f2335j.invoke(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (i9.f.f2338j == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        return i9.k.f2339j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        return r2;
     */
    @Override // i9.a, i9.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public i9.j minusKey(i9.i r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.s.g(r3, r0)
            boolean r1 = r3 instanceof i9.b
            if (r1 == 0) goto L25
            i9.b r3 = (i9.b) r3
            i9.i r1 = r2.getKey()
            kotlin.jvm.internal.s.g(r1, r0)
            if (r1 == r3) goto L1a
            i9.i r0 = r3.k
            if (r0 != r1) goto L19
            goto L1a
        L19:
            return r2
        L1a:
            s9.c r3 = r3.f2335j
            java.lang.Object r3 = r3.invoke(r2)
            i9.h r3 = (i9.h) r3
            if (r3 == 0) goto L2c
            goto L29
        L25:
            i9.f r0 = i9.f.f2338j
            if (r0 != r3) goto L2c
        L29:
            i9.k r3 = i9.k.f2339j
            return r3
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.y.minusKey(i9.i):i9.j");
    }

    @d9.e
    public final y plus(y yVar) {
        return yVar;
    }

    @Override // i9.g
    public final void releaseInterceptedContinuation(i9.e<?> eVar) {
        kotlin.jvm.internal.s.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ja.f fVar = (ja.f) eVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ja.f.f2427q;
        while (atomicReferenceFieldUpdater.get(fVar) == ja.g.b) {
        }
        Object obj = atomicReferenceFieldUpdater.get(fVar);
        k kVar = obj instanceof k ? (k) obj : null;
        if (kVar != null) {
            kVar.l();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + f0.w(this);
    }

    @d9.e
    public /* synthetic */ y limitedParallelism(int i10) {
        return limitedParallelism(i10, null);
    }
}
