package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.State;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutKt$LazyLayout$3$itemContentFactory$1$1 extends t implements a {
    final /* synthetic */ State<a> $currentItemProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyLayoutKt$LazyLayout$3$itemContentFactory$1$1(State<? extends a> state) {
        super(0);
        this.$currentItemProvider = state;
    }

    @Override // s9.a
    public final LazyLayoutItemProvider invoke() {
        return (LazyLayoutItemProvider) this.$currentItemProvider.getValue().invoke();
    }
}
