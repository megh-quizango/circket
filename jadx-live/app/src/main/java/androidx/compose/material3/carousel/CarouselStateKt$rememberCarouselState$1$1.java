package androidx.compose.material3.carousel;

import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CarouselStateKt$rememberCarouselState$1$1 extends t implements a {
    final /* synthetic */ int $initialItem;
    final /* synthetic */ a $itemCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselStateKt$rememberCarouselState$1$1(int i10, a aVar) {
        super(0);
        this.$initialItem = i10;
        this.$itemCount = aVar;
    }

    @Override // s9.a
    public final CarouselState invoke() {
        return new CarouselState(this.$initialItem, 0.0f, this.$itemCount);
    }
}
