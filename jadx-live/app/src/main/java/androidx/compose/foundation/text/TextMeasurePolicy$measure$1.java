package androidx.compose.foundation.text;

import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import d9.q;
import d9.r0;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextMeasurePolicy$measure$1 extends t implements c {
    final /* synthetic */ List<q> $inlineContentToPlace;
    final /* synthetic */ List<q> $linksToPlace;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TextMeasurePolicy$measure$1(List<? extends q> list, List<? extends q> list2) {
        super(1);
        this.$inlineContentToPlace = list;
        this.$linksToPlace = list2;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        List<q> list = this.$inlineContentToPlace;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                q qVar = list.get(i10);
                Placeable.PlacementScope.m5611place70tqf50$default(placementScope, (Placeable) qVar.f1832j, ((IntOffset) qVar.k).m6976unboximpl(), 0.0f, 2, null);
            }
        }
        List<q> list2 = this.$linksToPlace;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                q qVar2 = list2.get(i11);
                Placeable placeable = (Placeable) qVar2.f1832j;
                s9.a aVar = (s9.a) qVar2.k;
                Placeable.PlacementScope.m5611place70tqf50$default(placementScope, placeable, aVar != null ? ((IntOffset) aVar.invoke()).m6976unboximpl() : IntOffset.Companion.m6978getZeronOccac(), 0.0f, 2, null);
            }
        }
    }
}
