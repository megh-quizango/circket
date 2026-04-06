package androidx.compose.material3;

import com.bumptech.glide.d;
import d9.r0;
import ea.k;
import j9.f;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.TooltipStateImpl$show$cancellableShow$1", f = "Tooltip.kt", l = {646}, m = "invokeSuspend")
public final class TooltipStateImpl$show$cancellableShow$1 extends j implements s9.c {
    Object L$0;
    int label;
    final /* synthetic */ TooltipStateImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipStateImpl$show$cancellableShow$1(TooltipStateImpl tooltipStateImpl, i9.e<? super TooltipStateImpl$show$cancellableShow$1> eVar) {
        super(1, eVar);
        this.this$0 = tooltipStateImpl;
    }

    @Override // k9.a
    public final i9.e<r0> create(i9.e<?> eVar) {
        return new TooltipStateImpl$show$cancellableShow$1(this.this$0, eVar);
    }

    @Override // s9.c
    public final Object invoke(i9.e<? super r0> eVar) {
        return ((TooltipStateImpl$show$cancellableShow$1) create(eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            TooltipStateImpl tooltipStateImpl = this.this$0;
            this.L$0 = tooltipStateImpl;
            this.label = 1;
            k kVar = new k(f.b(this), 1);
            kVar.u();
            tooltipStateImpl.getTransition().setTargetState$animation_core_release(Boolean.TRUE);
            tooltipStateImpl.job = kVar;
            if (kVar.t() == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
        }
        return r0.f1833a;
    }
}
