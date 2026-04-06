package androidx.compose.foundation.text;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import d9.q;
import d9.r0;
import java.util.List;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LinksTextMeasurePolicy$measure$1 extends t implements c {
    final /* synthetic */ List<Measurable> $measurables;
    final /* synthetic */ LinksTextMeasurePolicy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LinksTextMeasurePolicy$measure$1(List<? extends Measurable> list, LinksTextMeasurePolicy linksTextMeasurePolicy) {
        super(1);
        this.$measurables = list;
        this.this$0 = linksTextMeasurePolicy;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        List listMeasureWithTextRangeMeasureConstraints = BasicTextKt.measureWithTextRangeMeasureConstraints(this.$measurables, this.this$0.shouldMeasureLinks);
        if (listMeasureWithTextRangeMeasureConstraints != null) {
            int size = listMeasureWithTextRangeMeasureConstraints.size();
            for (int i10 = 0; i10 < size; i10++) {
                q qVar = (q) listMeasureWithTextRangeMeasureConstraints.get(i10);
                Placeable placeable = (Placeable) qVar.f1832j;
                s9.a aVar = (s9.a) qVar.k;
                Placeable.PlacementScope.m5611place70tqf50$default(placementScope, placeable, aVar != null ? ((IntOffset) aVar.invoke()).m6976unboximpl() : IntOffset.Companion.m6978getZeronOccac(), 0.0f, 2, null);
            }
        }
    }
}
