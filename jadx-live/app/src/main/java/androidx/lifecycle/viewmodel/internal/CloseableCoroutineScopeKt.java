package androidx.lifecycle.viewmodel.internal;

import ea.c0;
import ea.p0;
import i9.j;
import i9.k;
import ja.p;
import kotlin.jvm.internal.s;
import la.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class CloseableCoroutineScopeKt {
    public static final String VIEW_MODEL_SCOPE_KEY = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY";

    public static final CloseableCoroutineScope asCloseable(c0 c0Var) {
        s.g(c0Var, "<this>");
        return new CloseableCoroutineScope(c0Var);
    }

    public static final CloseableCoroutineScope createViewModelScope() {
        j jVar = k.f2339j;
        try {
            d dVar = p0.f1961a;
            jVar = p.f2435a.m;
        } catch (d9.p | IllegalStateException unused) {
        }
        return new CloseableCoroutineScope(jVar.plus(com.bumptech.glide.d.c()));
    }
}
