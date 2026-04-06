package androidx.lifecycle.compose;

import androidx.compose.runtime.Composer;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f527j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ LifecycleOwner n;
    public final /* synthetic */ s9.c o;
    public final /* synthetic */ int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f528q;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, LifecycleOwner lifecycleOwner, s9.c cVar, int i10, int i11, int i12) {
        this.f527j = i12;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
        this.n = lifecycleOwner;
        this.o = cVar;
        this.p = i10;
        this.f528q = i11;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f527j) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffect$lambda$5(this.k, this.l, this.m, this.n, this.o, this.p, this.f528q, (Composer) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffect$lambda$5(this.k, this.l, this.m, this.n, this.o, this.p, this.f528q, (Composer) obj, iIntValue2);
        }
    }
}
