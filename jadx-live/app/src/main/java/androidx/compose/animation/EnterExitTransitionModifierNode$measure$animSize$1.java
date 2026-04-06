package androidx.compose.animation;

import androidx.compose.ui.unit.IntSize;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EnterExitTransitionModifierNode$measure$animSize$1 extends t implements c {
    final /* synthetic */ long $target;
    final /* synthetic */ EnterExitTransitionModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionModifierNode$measure$animSize$1(EnterExitTransitionModifierNode enterExitTransitionModifierNode, long j10) {
        super(1);
        this.this$0 = enterExitTransitionModifierNode;
        this.$target = j10;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return IntSize.m7002boximpl(m86invokeYEO4UFw((EnterExitState) obj));
    }

    /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
    public final long m86invokeYEO4UFw(EnterExitState enterExitState) {
        return this.this$0.m83sizeByStateUzc_VyU(enterExitState, this.$target);
    }
}
