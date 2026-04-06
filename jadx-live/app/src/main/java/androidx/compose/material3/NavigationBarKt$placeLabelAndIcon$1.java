package androidx.compose.material3;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationBarKt$placeLabelAndIcon$1 extends t implements s9.c {
    final /* synthetic */ boolean $alwaysShowLabel;
    final /* synthetic */ float $animationProgress;
    final /* synthetic */ int $containerWidth;
    final /* synthetic */ Placeable $iconPlaceable;
    final /* synthetic */ int $iconX;
    final /* synthetic */ Placeable $indicatorPlaceable;
    final /* synthetic */ Placeable $indicatorRipplePlaceable;
    final /* synthetic */ Placeable $labelPlaceable;
    final /* synthetic */ int $labelX;
    final /* synthetic */ float $labelY;
    final /* synthetic */ float $offset;
    final /* synthetic */ int $rippleX;
    final /* synthetic */ float $rippleY;
    final /* synthetic */ float $selectedIconY;
    final /* synthetic */ MeasureScope $this_placeLabelAndIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationBarKt$placeLabelAndIcon$1(Placeable placeable, boolean z10, float f, Placeable placeable2, int i10, float f8, float f10, Placeable placeable3, int i11, float f11, Placeable placeable4, int i12, float f12, int i13, MeasureScope measureScope) {
        super(1);
        this.$indicatorPlaceable = placeable;
        this.$alwaysShowLabel = z10;
        this.$animationProgress = f;
        this.$labelPlaceable = placeable2;
        this.$labelX = i10;
        this.$labelY = f8;
        this.$offset = f10;
        this.$iconPlaceable = placeable3;
        this.$iconX = i11;
        this.$selectedIconY = f11;
        this.$indicatorRipplePlaceable = placeable4;
        this.$rippleX = i12;
        this.$rippleY = f12;
        this.$containerWidth = i13;
        this.$this_placeLabelAndIcon = measureScope;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        Placeable.PlacementScope placementScope2;
        Placeable placeable = this.$indicatorPlaceable;
        if (placeable != null) {
            int i10 = this.$containerWidth;
            float f = this.$selectedIconY;
            MeasureScope measureScope = this.$this_placeLabelAndIcon;
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, androidx.compose.foundation.b.D(placeable, i10, 2), u9.c.b((f - measureScope.mo368roundToPx0680j_4(NavigationBarKt.getIndicatorVerticalPadding())) + this.$offset), 0.0f, 4, null);
            placementScope2 = placementScope;
        } else {
            placementScope2 = placementScope;
        }
        if (this.$alwaysShowLabel || this.$animationProgress != 0.0f) {
            Placeable.PlacementScope.placeRelative$default(placementScope2, this.$labelPlaceable, this.$labelX, u9.c.b(this.$labelY + this.$offset), 0.0f, 4, null);
        }
        Placeable.PlacementScope.placeRelative$default(placementScope2, this.$iconPlaceable, this.$iconX, u9.c.b(this.$selectedIconY + this.$offset), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(placementScope2, this.$indicatorRipplePlaceable, this.$rippleX, u9.c.b(this.$rippleY + this.$offset), 0.0f, 4, null);
    }
}
