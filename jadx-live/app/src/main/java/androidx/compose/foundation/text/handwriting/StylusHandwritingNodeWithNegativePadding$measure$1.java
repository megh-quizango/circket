package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class StylusHandwritingNodeWithNegativePadding$measure$1 extends t implements c {
    final /* synthetic */ int $paddingHorizontalPx;
    final /* synthetic */ int $paddingVerticalPx;
    final /* synthetic */ Placeable $placeable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylusHandwritingNodeWithNegativePadding$measure$1(Placeable placeable, int i10, int i11) {
        super(1);
        this.$placeable = placeable;
        this.$paddingHorizontalPx = i10;
        this.$paddingVerticalPx = i11;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        Placeable.PlacementScope.place$default(placementScope, this.$placeable, -this.$paddingHorizontalPx, -this.$paddingVerticalPx, 0.0f, 4, null);
    }
}
