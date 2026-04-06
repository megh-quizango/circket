package androidx.compose.animation;

import androidx.compose.ui.unit.IntOffset;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EnterExitTransitionModifierNode$measure$slideOffset$1 extends t implements c {
    final /* synthetic */ long $target;
    final /* synthetic */ EnterExitTransitionModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionModifierNode$measure$slideOffset$1(EnterExitTransitionModifierNode enterExitTransitionModifierNode, long j10) {
        super(1);
        this.this$0 = enterExitTransitionModifierNode;
        this.$target = j10;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return IntOffset.m6958boximpl(m88invokeBjo55l4((EnterExitState) obj));
    }

    /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
    public final long m88invokeBjo55l4(EnterExitState enterExitState) {
        return this.this$0.m84slideTargetValueByStateoFUgxo0(enterExitState, this.$target);
    }
}
