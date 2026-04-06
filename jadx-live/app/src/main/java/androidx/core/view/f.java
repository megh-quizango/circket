package androidx.core.view;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import java.io.Serializable;
import kotlin.jvm.internal.l0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements LifecycleEventObserver {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f482j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Serializable l;
    public final /* synthetic */ Object m;

    public /* synthetic */ f(Object obj, Serializable serializable, Object obj2, int i10) {
        this.f482j = i10;
        this.k = obj;
        this.l = serializable;
        this.m = obj2;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.f482j) {
            case 0:
                ((MenuHostHelper) this.k).lambda$addMenuProvider$1((Lifecycle.State) this.l, (MenuProvider) this.m, lifecycleOwner, event);
                break;
            case 1:
                LifecycleEffectKt.LifecycleStartEffectImpl$lambda$0$0$0((LifecycleStartStopEffectScope) this.k, (l0) this.l, (s9.c) this.m, lifecycleOwner, event);
                break;
            default:
                LifecycleEffectKt.LifecycleResumeEffectImpl$lambda$0$0$0((LifecycleResumePauseEffectScope) this.k, (l0) this.l, (s9.c) this.m, lifecycleOwner, event);
                break;
        }
    }
}
