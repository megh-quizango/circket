package androidx.navigation;

import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import d9.l;
import d9.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;
import z9.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavGraphViewModelLazyKt {

    /* JADX INFO: renamed from: androidx.navigation.NavGraphViewModelLazyKt$navGraphViewModels$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements a {
        final /* synthetic */ l $backStackEntry;
        final /* synthetic */ q $backStackEntry$metadata;
        final /* synthetic */ a $factoryProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, l lVar, q qVar) {
            super(0);
            this.$factoryProducer = aVar;
            this.$backStackEntry = lVar;
            this.$backStackEntry$metadata = qVar;
        }

        @Override // s9.a
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory factory;
            a aVar = this.$factoryProducer;
            if (aVar != null && (factory = (ViewModelProvider.Factory) aVar.invoke()) != null) {
                return factory;
            }
            NavBackStackEntry backStackEntry = (NavBackStackEntry) this.$backStackEntry.getValue();
            s.c(backStackEntry, "backStackEntry");
            ViewModelProvider.Factory defaultViewModelProviderFactory = backStackEntry.getDefaultViewModelProviderFactory();
            s.c(defaultViewModelProviderFactory, "backStackEntry.defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @MainThread
    public static final <VM extends ViewModel> l navGraphViewModels(Fragment navGraphViewModels, @IdRes int i10, a aVar) {
        s.h(navGraphViewModels, "$this$navGraphViewModels");
        new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(m.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(navGraphViewModels, i10)), null);
        s.n();
        throw null;
    }

    public static l navGraphViewModels$default(Fragment navGraphViewModels, int i10, a aVar, int i11, Object obj) {
        s.h(navGraphViewModels, "$this$navGraphViewModels");
        new NavGraphViewModelLazyKt$navGraphViewModels$storeProducer$1(m.b(new NavGraphViewModelLazyKt$navGraphViewModels$backStackEntry$2(navGraphViewModels, i10)), null);
        s.n();
        throw null;
    }
}
