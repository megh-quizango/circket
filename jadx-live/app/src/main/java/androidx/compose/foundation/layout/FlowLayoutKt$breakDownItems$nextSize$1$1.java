package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLayoutKt$breakDownItems$nextSize$1$1 extends t implements c {
    final /* synthetic */ l0 $placeableItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLayoutKt$breakDownItems$nextSize$1$1(l0 l0Var) {
        super(1);
        this.$placeableItem = l0Var;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable placeable) {
        this.$placeableItem.f2480j = placeable;
    }
}
