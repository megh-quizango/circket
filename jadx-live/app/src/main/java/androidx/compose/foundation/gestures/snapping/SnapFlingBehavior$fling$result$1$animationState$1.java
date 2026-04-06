package androidx.compose.foundation.gestures.snapping;

import d9.r0;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SnapFlingBehavior$fling$result$1$animationState$1 extends t implements c {
    final /* synthetic */ c $onRemainingScrollOffsetUpdate;
    final /* synthetic */ i0 $remainingScrollOffset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapFlingBehavior$fling$result$1$animationState$1(i0 i0Var, c cVar) {
        super(1);
        this.$remainingScrollOffset = i0Var;
        this.$onRemainingScrollOffsetUpdate = cVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return r0.f1833a;
    }

    public final void invoke(float f) {
        i0 i0Var = this.$remainingScrollOffset;
        float f8 = i0Var.f2475j - f;
        i0Var.f2475j = f8;
        this.$onRemainingScrollOffsetUpdate.invoke(Float.valueOf(f8));
    }
}
