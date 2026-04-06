package androidx.navigation;

import androidx.lifecycle.ViewModelStore;
import d9.l;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;
import z9.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1 extends t implements a {
    final /* synthetic */ l $backStackEntry;
    final /* synthetic */ q $backStackEntry$metadata;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(l lVar, q qVar) {
        super(0);
        this.$backStackEntry = lVar;
        this.$backStackEntry$metadata = qVar;
    }

    @Override // s9.a
    public final ViewModelStore invoke() {
        NavBackStackEntry backStackEntry = (NavBackStackEntry) this.$backStackEntry.getValue();
        s.c(backStackEntry, "backStackEntry");
        ViewModelStore viewModelStore = backStackEntry.getViewModelStore();
        s.c(viewModelStore, "backStackEntry.viewModelStore");
        return viewModelStore;
    }
}
