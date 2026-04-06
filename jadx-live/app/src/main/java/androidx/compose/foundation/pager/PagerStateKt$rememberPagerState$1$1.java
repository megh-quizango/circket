package androidx.compose.foundation.pager;

import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PagerStateKt$rememberPagerState$1$1 extends t implements a {
    final /* synthetic */ int $initialPage;
    final /* synthetic */ float $initialPageOffsetFraction;
    final /* synthetic */ a $pageCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerStateKt$rememberPagerState$1$1(int i10, float f, a aVar) {
        super(0);
        this.$initialPage = i10;
        this.$initialPageOffsetFraction = f;
        this.$pageCount = aVar;
    }

    @Override // s9.a
    public final DefaultPagerState invoke() {
        return new DefaultPagerState(this.$initialPage, this.$initialPageOffsetFraction, this.$pageCount);
    }
}
