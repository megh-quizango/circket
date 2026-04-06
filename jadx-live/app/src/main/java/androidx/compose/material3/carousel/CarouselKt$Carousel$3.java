package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CarouselKt$Carousel$3 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ g $content;
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ TargetedFlingBehavior $flingBehavior;
    final /* synthetic */ float $itemSpacing;
    final /* synthetic */ e $keylineList;
    final /* synthetic */ int $maxNonFocalVisibleItemCount;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ Orientation $orientation;
    final /* synthetic */ CarouselState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselKt$Carousel$3(CarouselState carouselState, Orientation orientation, e eVar, PaddingValues paddingValues, int i10, Modifier modifier, float f, TargetedFlingBehavior targetedFlingBehavior, g gVar, int i11, int i12) {
        super(2);
        this.$state = carouselState;
        this.$orientation = orientation;
        this.$keylineList = eVar;
        this.$contentPadding = paddingValues;
        this.$maxNonFocalVisibleItemCount = i10;
        this.$modifier = modifier;
        this.$itemSpacing = f;
        this.$flingBehavior = targetedFlingBehavior;
        this.$content = gVar;
        this.$$changed = i11;
        this.$$default = i12;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        CarouselKt.m2650CarouselV95POc(this.$state, this.$orientation, this.$keylineList, this.$contentPadding, this.$maxNonFocalVisibleItemCount, this.$modifier, this.$itemSpacing, this.$flingBehavior, this.$content, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
    }
}
