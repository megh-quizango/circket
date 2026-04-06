package androidx.compose.material3.carousel;

import androidx.compose.ui.unit.Density;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CarouselKt$HorizontalMultiBrowseCarousel$1$1 extends t implements e {
    final /* synthetic */ Density $density;
    final /* synthetic */ float $maxSmallItemWidth;
    final /* synthetic */ float $minSmallItemWidth;
    final /* synthetic */ float $preferredItemWidth;
    final /* synthetic */ CarouselState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselKt$HorizontalMultiBrowseCarousel$1$1(Density density, float f, CarouselState carouselState, float f8, float f10) {
        super(2);
        this.$density = density;
        this.$preferredItemWidth = f;
        this.$state = carouselState;
        this.$minSmallItemWidth = f8;
        this.$maxSmallItemWidth = f10;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
    }

    public final KeylineList invoke(float f, float f8) {
        Density density = this.$density;
        return KeylinesKt.multiBrowseKeylineList(density, f, density.mo374toPx0680j_4(this.$preferredItemWidth), f8, ((Number) this.$state.getItemCountState().getValue().invoke()).intValue(), density.mo374toPx0680j_4(this.$minSmallItemWidth), density.mo374toPx0680j_4(this.$maxSmallItemWidth));
    }
}
