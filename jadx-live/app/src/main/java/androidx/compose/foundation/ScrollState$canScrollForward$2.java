package androidx.compose.foundation;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollState$canScrollForward$2 extends t implements s9.a {
    final /* synthetic */ ScrollState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollState$canScrollForward$2(ScrollState scrollState) {
        super(0);
        this.this$0 = scrollState;
    }

    @Override // s9.a
    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.getValue() < this.this$0.getMaxValue());
    }
}
