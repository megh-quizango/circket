package androidx.compose.foundation.layout;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLayoutKt$placeHelper$5 extends t implements c {
    final /* synthetic */ MutableVector<MeasureResult> $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowLayoutKt$placeHelper$5(MutableVector<MeasureResult> mutableVector) {
        super(1);
        this.$items = mutableVector;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        MutableVector<MeasureResult> mutableVector = this.$items;
        int size = mutableVector.getSize();
        if (size > 0) {
            MeasureResult[] content = mutableVector.getContent();
            int i10 = 0;
            do {
                content[i10].placeChildren();
                i10++;
            } while (i10 < size);
        }
    }
}
