package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyListState$Companion$saver$4 extends t implements c {
    final /* synthetic */ LazyListPrefetchStrategy $prefetchStrategy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyListState$Companion$saver$4(LazyListPrefetchStrategy lazyListPrefetchStrategy) {
        super(1);
        this.$prefetchStrategy = lazyListPrefetchStrategy;
    }

    @Override // s9.c
    public final LazyListState invoke(List<Integer> list) {
        return new LazyListState(list.get(0).intValue(), list.get(1).intValue(), this.$prefetchStrategy);
    }
}
