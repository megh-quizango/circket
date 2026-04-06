package androidx.compose.ui.platform;

import d9.r0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$2 extends t implements s9.a {
    final /* synthetic */ l0 $disposer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$2(l0 l0Var) {
        super(0);
        this.$disposer = l0Var;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m6053invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m6053invoke() {
        ((s9.a) this.$disposer.f2480j).invoke();
    }
}
