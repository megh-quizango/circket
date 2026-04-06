package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class InfiniteTransition$run$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ InfiniteTransition $tmp2_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniteTransition$run$2(InfiniteTransition infiniteTransition, int i10) {
        super(2);
        this.$tmp2_rcvr = infiniteTransition;
        this.$$changed = i10;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        this.$tmp2_rcvr.run$animation_core_release(composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
    }
}
