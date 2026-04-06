package androidx.lifecycle.compose;

import androidx.compose.runtime.Composer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f522j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ LifecycleOwner l;
    public final /* synthetic */ d9.h m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;

    public /* synthetic */ a(Object obj, LifecycleOwner lifecycleOwner, d9.h hVar, int i10, int i11, int i12) {
        this.f522j = i12;
        this.k = obj;
        this.l = lifecycleOwner;
        this.m = hVar;
        this.n = i10;
        this.o = i11;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f522j) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffect$lambda$1(this.k, this.l, (s9.c) this.m, this.n, this.o, (Composer) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffect$lambda$1(this.k, this.l, (s9.c) this.m, this.n, this.o, (Composer) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleEventEffect$lambda$2((Lifecycle.Event) this.k, this.l, (s9.a) this.m, this.n, this.o, (Composer) obj, iIntValue3);
        }
    }
}
