package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import ga.w;
import ha.n1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements LifecycleEventObserver {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f534j;
    public final /* synthetic */ Object k;

    public /* synthetic */ g(Object obj, int i10) {
        this.f534j = i10;
        this.k = obj;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        switch (this.f534j) {
            case 0:
                LifecycleKt$eventFlow$1.invokeSuspend$lambda$0((w) this.k, lifecycleOwner, event);
                break;
            default:
                Lifecycle._get_currentStateFlow_$lambda$0((n1) this.k, lifecycleOwner, event);
                break;
        }
    }
}
