package androidx.navigationevent.compose;

import androidx.navigationevent.NavigationEventDispatcher;
import d9.r0;
import ea.c0;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@k9.e(c = "androidx.navigationevent.compose.RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$2$1", f = "RememberNavigationEventDispatcherOwner.kt", l = {}, m = "invokeSuspend")
public final class RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$2$1 extends j implements s9.e {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ NavigationEventDispatcher $localDispatcher;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$2$1(NavigationEventDispatcher navigationEventDispatcher, boolean z10, i9.e<? super RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$2$1> eVar) {
        super(2, eVar);
        this.$localDispatcher = navigationEventDispatcher;
        this.$enabled = z10;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$2$1(this.$localDispatcher, this.$enabled, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$2$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        com.bumptech.glide.d.p0(obj);
        this.$localDispatcher.setEnabled(this.$enabled);
        return r0.f1833a;
    }
}
