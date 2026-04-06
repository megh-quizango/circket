package androidx.compose.material3.carousel;

import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CarouselKt$Carousel$2$1$1 extends t implements a {
    final /* synthetic */ CarouselPageSize $pageSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselKt$Carousel$2$1$1(CarouselPageSize carouselPageSize) {
        super(0);
        this.$pageSize = carouselPageSize;
    }

    @Override // s9.a
    public final Strategy invoke() {
        return this.$pageSize.getStrategy();
    }
}
