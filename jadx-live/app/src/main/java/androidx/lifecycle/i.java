package androidx.lifecycle;

import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.State;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import java.io.Serializable;
import kotlin.jvm.internal.l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f536j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ i(LifecycleOwner lifecycleOwner, LifecycleOwner lifecycleOwner2, s9.c cVar, int i10) {
        this.f536j = i10;
        this.l = lifecycleOwner;
        this.m = lifecycleOwner2;
        this.k = cVar;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        switch (this.f536j) {
            case 0:
                return Transformations.switchMap$lambda$0((s9.c) this.k, (l0) this.l, (MediatorLiveData) this.m, obj);
            case 1:
                return LifecycleEffectKt.LifecycleEventEffect$lambda$1$0((LifecycleOwner) this.k, (Lifecycle.Event) this.l, (State) this.m, (DisposableEffectScope) obj);
            case 2:
                return LifecycleEffectKt.LifecycleStartEffectImpl$lambda$0$0((LifecycleOwner) this.l, (LifecycleStartStopEffectScope) this.m, (s9.c) this.k, (DisposableEffectScope) obj);
            default:
                return LifecycleEffectKt.LifecycleResumeEffectImpl$lambda$0$0((LifecycleOwner) this.l, (LifecycleResumePauseEffectScope) this.m, (s9.c) this.k, (DisposableEffectScope) obj);
        }
    }

    public /* synthetic */ i(Object obj, Serializable serializable, Object obj2, int i10) {
        this.f536j = i10;
        this.k = obj;
        this.l = serializable;
        this.m = obj2;
    }
}
