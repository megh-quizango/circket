package androidx.lifecycle.compose;

import androidx.compose.runtime.Composer;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f525j;
    public final /* synthetic */ Object[] k;
    public final /* synthetic */ LifecycleOwner l;
    public final /* synthetic */ s9.c m;
    public final /* synthetic */ int n;
    public final /* synthetic */ int o;

    public /* synthetic */ d(Object[] objArr, LifecycleOwner lifecycleOwner, s9.c cVar, int i10, int i11, int i12) {
        this.f525j = i12;
        this.k = objArr;
        this.l = lifecycleOwner;
        this.m = cVar;
        this.n = i10;
        this.o = i11;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f525j) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffect$lambda$7(this.k, this.l, this.m, this.n, this.o, (Composer) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffect$lambda$7(this.k, this.l, this.m, this.n, this.o, (Composer) obj, iIntValue2);
        }
    }
}
