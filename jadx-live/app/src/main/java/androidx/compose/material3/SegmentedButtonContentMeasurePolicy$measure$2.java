package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import java.util.List;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentedButtonContentMeasurePolicy$measure$2 extends t implements s9.c {
    final /* synthetic */ List<Placeable> $contentPlaceables;
    final /* synthetic */ int $height;
    final /* synthetic */ List<Placeable> $iconPlaceables;
    final /* synthetic */ int $offsetX;
    final /* synthetic */ MeasureScope $this_measure;
    final /* synthetic */ SegmentedButtonContentMeasurePolicy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SegmentedButtonContentMeasurePolicy$measure$2(List<? extends Placeable> list, MeasureScope measureScope, SegmentedButtonContentMeasurePolicy segmentedButtonContentMeasurePolicy, int i10, List<? extends Placeable> list2, int i11) {
        super(1);
        this.$iconPlaceables = list;
        this.$this_measure = measureScope;
        this.this$0 = segmentedButtonContentMeasurePolicy;
        this.$offsetX = i10;
        this.$contentPlaceables = list2;
        this.$height = i11;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        List<Placeable> list = this.$iconPlaceables;
        int i10 = this.$height;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Placeable placeable = list.get(i11);
            Placeable.PlacementScope.place$default(placementScope, placeable, 0, androidx.compose.foundation.b.h(placeable, i10, 2), 0.0f, 4, null);
        }
        int iMo368roundToPx0680j_4 = this.$this_measure.mo368roundToPx0680j_4(SegmentedButtonKt.IconSpacing) + this.$this_measure.mo368roundToPx0680j_4(SegmentedButtonDefaults.INSTANCE.m2213getIconSizeD9Ej5fM());
        Animatable<Integer, AnimationVector1D> animatable = this.this$0.getAnimatable();
        int iIntValue = iMo368roundToPx0680j_4 + (animatable != null ? animatable.getValue().intValue() : this.$offsetX);
        List<Placeable> list2 = this.$contentPlaceables;
        int i12 = this.$height;
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            Placeable placeable2 = list2.get(i13);
            Placeable.PlacementScope.place$default(placementScope, placeable2, iIntValue, androidx.compose.foundation.b.h(placeable2, i12, 2), 0.0f, 4, null);
        }
    }
}
