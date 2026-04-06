package androidx.compose.material3;

import androidx.compose.ui.layout.Placeable;
import d9.r0;
import java.util.List;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CenteredContentMeasurePolicy$measure$5 extends t implements s9.c {
    final /* synthetic */ j0 $barHorizontalPadding;
    final /* synthetic */ List<Placeable> $itemsPlaceables;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CenteredContentMeasurePolicy$measure$5(j0 j0Var, List<? extends Placeable> list) {
        super(1);
        this.$barHorizontalPadding = j0Var;
        this.$itemsPlaceables = list;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        int i10 = this.$barHorizontalPadding.f2477j;
        List<Placeable> list = this.$itemsPlaceables;
        int size = list.size();
        int i11 = 0;
        int width = i10;
        while (i11 < size) {
            Placeable placeable = list.get(i11);
            Placeable.PlacementScope placementScope2 = placementScope;
            Placeable.PlacementScope.placeRelative$default(placementScope2, placeable, width, 0, 0.0f, 4, null);
            width += placeable.getWidth();
            i11++;
            placementScope = placementScope2;
        }
    }
}
