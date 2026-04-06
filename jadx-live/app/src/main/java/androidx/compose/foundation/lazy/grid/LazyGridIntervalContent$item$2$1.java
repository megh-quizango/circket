package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.internal.t;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridIntervalContent$item$2$1 extends t implements e {
    final /* synthetic */ c $span;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyGridIntervalContent$item$2$1(c cVar) {
        super(2);
        this.$span = cVar;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return GridItemSpan.m812boximpl(m828invoke_orMbw((LazyGridItemSpanScope) obj, ((Number) obj2).intValue()));
    }

    /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
    public final long m828invoke_orMbw(LazyGridItemSpanScope lazyGridItemSpanScope, int i10) {
        return ((GridItemSpan) this.$span.invoke(lazyGridItemSpanScope)).m819unboximpl();
    }
}
