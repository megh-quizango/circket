package androidx.compose.ui.node;

import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LookaheadPassDelegate$performMeasure$1 extends t implements s9.a {
    final /* synthetic */ long $constraints;
    final /* synthetic */ LookaheadPassDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LookaheadPassDelegate$performMeasure$1(LookaheadPassDelegate lookaheadPassDelegate, long j10) {
        super(0);
        this.this$0 = lookaheadPassDelegate;
        this.$constraints = j10;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m5792invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m5792invoke() {
        LookaheadDelegate lookaheadDelegate = this.this$0.getOuterCoordinator().getLookaheadDelegate();
        s.d(lookaheadDelegate);
        lookaheadDelegate.mo5543measureBRTryo0(this.$constraints);
    }
}
