package androidx.compose.material3;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SheetState$anchoredDraggableState$2 extends t implements s9.a {
    final /* synthetic */ Density $density;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetState$anchoredDraggableState$2(Density density) {
        super(0);
        this.$density = density;
    }

    @Override // s9.a
    public final Float invoke() {
        return Float.valueOf(this.$density.mo374toPx0680j_4(Dp.m6839constructorimpl(125)));
    }
}
