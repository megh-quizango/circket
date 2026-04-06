package androidx.compose.foundation.pager;

import androidx.compose.runtime.State;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$intervalContentState$1 extends t implements a {
    final /* synthetic */ State<g> $latestContent;
    final /* synthetic */ State<c> $latestKey;
    final /* synthetic */ a $pageCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyLayoutPagerKt$rememberPagerItemProviderLambda$1$intervalContentState$1(State<? extends g> state, State<? extends c> state2, a aVar) {
        super(0);
        this.$latestContent = state;
        this.$latestKey = state2;
        this.$pageCount = aVar;
    }

    @Override // s9.a
    public final PagerLayoutIntervalContent invoke() {
        return new PagerLayoutIntervalContent(this.$latestContent.getValue(), this.$latestKey.getValue(), ((Number) this.$pageCount.invoke()).intValue());
    }
}
