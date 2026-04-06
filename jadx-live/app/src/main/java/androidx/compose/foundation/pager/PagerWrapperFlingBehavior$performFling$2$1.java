package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.ScrollScope;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PagerWrapperFlingBehavior$performFling$2$1 extends t implements c {
    final /* synthetic */ ScrollScope $scope;
    final /* synthetic */ PagerWrapperFlingBehavior this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerWrapperFlingBehavior$performFling$2$1(PagerWrapperFlingBehavior pagerWrapperFlingBehavior, ScrollScope scrollScope) {
        super(1);
        this.this$0 = pagerWrapperFlingBehavior;
        this.$scope = scrollScope;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return r0.f1833a;
    }

    public final void invoke(float f) {
        this.this$0.getPagerState().updateTargetPage(this.$scope, this.this$0.getPagerState().getCurrentPage() + u9.c.b(this.this$0.getPagerState().getPageSizeWithSpacing$foundation_release() != 0 ? f / this.this$0.getPagerState().getPageSizeWithSpacing$foundation_release() : 0.0f));
    }
}
