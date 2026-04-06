package androidx.compose.foundation.pager;

import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PagerState$targetPage$2 extends t implements a {
    final /* synthetic */ PagerState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerState$targetPage$2(PagerState pagerState) {
        super(0);
        this.this$0 = pagerState;
    }

    @Override // s9.a
    public final Integer invoke() {
        return Integer.valueOf(this.this$0.coerceInPageRange(!this.this$0.isScrollInProgress() ? this.this$0.getCurrentPage() : this.this$0.getProgrammaticScrollTargetPage() != -1 ? this.this$0.getProgrammaticScrollTargetPage() : Math.abs(this.this$0.getCurrentPageOffsetFraction()) >= Math.abs(this.this$0.getPositionThresholdFraction$foundation_release()) ? this.this$0.getLastScrolledForward() ? this.this$0.getFirstVisiblePage$foundation_release() + 1 : this.this$0.getFirstVisiblePage$foundation_release() : this.this$0.getCurrentPage()));
    }
}
