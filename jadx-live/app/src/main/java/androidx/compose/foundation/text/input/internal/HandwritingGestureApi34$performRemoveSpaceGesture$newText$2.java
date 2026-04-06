package androidx.compose.foundation.text.input.internal;

import ba.k;
import ba.n;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class HandwritingGestureApi34$performRemoveSpaceGesture$newText$2 extends t implements s9.c {
    final /* synthetic */ j0 $firstMatchStart;
    final /* synthetic */ j0 $lastMatchEnd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandwritingGestureApi34$performRemoveSpaceGesture$newText$2(j0 j0Var, j0 j0Var2) {
        super(1);
        this.$firstMatchStart = j0Var;
        this.$lastMatchEnd = j0Var2;
    }

    @Override // s9.c
    public final CharSequence invoke(k kVar) {
        j0 j0Var = this.$firstMatchStart;
        if (j0Var.f2477j == -1) {
            j0Var.f2477j = ((n) kVar).a().f4030j;
        }
        this.$lastMatchEnd.f2477j = ((n) kVar).a().k + 1;
        return "";
    }
}
