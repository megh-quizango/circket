package androidx.compose.material3.carousel;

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
public final class CarouselKt$HorizontalMultiBrowseCarousel$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ g $content;
    final /* synthetic */ PaddingValues $contentPadding;
    final /* synthetic */ TargetedFlingBehavior $flingBehavior;
    final /* synthetic */ float $itemSpacing;
    final /* synthetic */ float $maxSmallItemWidth;
    final /* synthetic */ float $minSmallItemWidth;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ float $preferredItemWidth;
    final /* synthetic */ CarouselState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselKt$HorizontalMultiBrowseCarousel$2(CarouselState carouselState, float f, Modifier modifier, float f8, TargetedFlingBehavior targetedFlingBehavior, float f10, float f11, PaddingValues paddingValues, g gVar, int i10, int i11) {
        super(2);
        this.$state = carouselState;
        this.$preferredItemWidth = f;
        this.$modifier = modifier;
        this.$itemSpacing = f8;
        this.$flingBehavior = targetedFlingBehavior;
        this.$minSmallItemWidth = f10;
        this.$maxSmallItemWidth = f11;
        this.$contentPadding = paddingValues;
        this.$content = gVar;
        this.$$changed = i10;
        this.$$default = i11;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        CarouselKt.m2651HorizontalMultiBrowseCarouselzCIJ0Nk(this.$state, this.$preferredItemWidth, this.$modifier, this.$itemSpacing, this.$flingBehavior, this.$minSmallItemWidth, this.$maxSmallItemWidth, this.$contentPadding, this.$content, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
    }
}
