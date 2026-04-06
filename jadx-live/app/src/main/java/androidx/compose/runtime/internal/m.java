package androidx.compose.runtime.internal;

import androidx.compose.runtime.Composer;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f345j;
    public final /* synthetic */ int k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f345j = i11;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.k = i10;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f345j) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return ComposableLambdaImpl.invoke$lambda$1((ComposableLambdaImpl) this.l, this.m, this.n, this.k, (Composer) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleResumeEffectImpl$lambda$1((LifecycleOwner) this.l, (LifecycleResumePauseEffectScope) this.m, (s9.c) this.n, this.k, (Composer) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return LifecycleEffectKt.LifecycleStartEffectImpl$lambda$1((LifecycleOwner) this.l, (LifecycleStartStopEffectScope) this.m, (s9.c) this.n, this.k, (Composer) obj, iIntValue3);
        }
    }
}
