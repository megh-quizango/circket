package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.t;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PagerDefaults$flingBehavior$2$snapLayoutInfoProvider$1 extends t implements f {
    final /* synthetic */ LayoutDirection $layoutDirection;
    final /* synthetic */ float $snapPositionalThreshold;
    final /* synthetic */ PagerState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerDefaults$flingBehavior$2$snapLayoutInfoProvider$1(PagerState pagerState, LayoutDirection layoutDirection, float f) {
        super(3);
        this.$state = pagerState;
        this.$layoutDirection = layoutDirection;
        this.$snapPositionalThreshold = f;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue(), ((Number) obj3).floatValue());
    }

    public final Float invoke(float f, float f8, float f10) {
        return Float.valueOf(PagerSnapLayoutInfoProviderKt.calculateFinalSnappingBound(this.$state, this.$layoutDirection, this.$snapPositionalThreshold, f, f8, f10));
    }
}
