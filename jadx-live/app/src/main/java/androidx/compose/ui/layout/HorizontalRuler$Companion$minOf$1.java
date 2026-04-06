package androidx.compose.ui.layout;

import androidx.compose.ui.layout.Placeable;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class HorizontalRuler$Companion$minOf$1 extends t implements e {
    final /* synthetic */ HorizontalRuler[] $rulers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalRuler$Companion$minOf$1(HorizontalRuler[] horizontalRulerArr) {
        super(2);
        this.$rulers = horizontalRulerArr;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((Placeable.PlacementScope) obj, ((Number) obj2).floatValue());
    }

    public final Float invoke(Placeable.PlacementScope placementScope, float f) {
        return Float.valueOf(RulerKt.mergeRulerValues(placementScope, false, this.$rulers, f));
    }
}
