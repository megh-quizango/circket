package androidx.lifecycle;

import ea.b2;
import ea.h1;
import ea.p0;
import ha.m;
import i9.k;
import ja.p;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class LifecycleKt {
    public static final LifecycleCoroutineScope getCoroutineScope(Lifecycle lifecycle) {
        LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl;
        s.g(lifecycle, "<this>");
        do {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = (LifecycleCoroutineScopeImpl) lifecycle.getInternalScopeRef().get();
            if (lifecycleCoroutineScopeImpl2 != null) {
                return lifecycleCoroutineScopeImpl2;
            }
            b2 b2VarC = com.bumptech.glide.d.c();
            la.d dVar = p0.f1961a;
            lifecycleCoroutineScopeImpl = new LifecycleCoroutineScopeImpl(lifecycle, com.bumptech.glide.d.e0(p.f2435a.m, b2VarC));
        } while (!lifecycle.getInternalScopeRef().compareAndSet(null, lifecycleCoroutineScopeImpl));
        lifecycleCoroutineScopeImpl.register();
        return lifecycleCoroutineScopeImpl;
    }

    public static final ha.j getEventFlow(Lifecycle lifecycle) {
        s.g(lifecycle, "<this>");
        ha.d dVarD = m.d(new LifecycleKt$eventFlow$1(lifecycle, null));
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        if (dVar2.get(h1.f1945j) == null) {
            return dVar2.equals(k.f2339j) ? dVarD : ia.c.a(dVarD, dVar2, 0, null, 6);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + dVar2).toString());
    }
}
