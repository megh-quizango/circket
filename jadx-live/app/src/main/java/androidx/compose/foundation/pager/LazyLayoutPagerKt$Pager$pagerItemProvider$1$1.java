package androidx.compose.foundation.pager;

import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutPagerKt$Pager$pagerItemProvider$1$1 extends t implements a {
    final /* synthetic */ PagerState $state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutPagerKt$Pager$pagerItemProvider$1$1(PagerState pagerState) {
        super(0);
        this.$state = pagerState;
    }

    @Override // s9.a
    public final Integer invoke() {
        return Integer.valueOf(this.$state.getPageCount());
    }
}
