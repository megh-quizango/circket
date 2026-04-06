package androidx.compose.foundation;

import kotlin.jvm.internal.t;
import s9.c;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollState$scrollableState$1 extends t implements c {
    final /* synthetic */ ScrollState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollState$scrollableState$1(ScrollState scrollState) {
        super(1);
        this.this$0 = scrollState;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }

    public final Float invoke(float f) {
        float value = this.this$0.accumulator + this.this$0.getValue() + f;
        float fB = h.b(value, 0.0f, this.this$0.getMaxValue());
        boolean z10 = value == fB;
        float value2 = fB - this.this$0.getValue();
        int iRound = Math.round(value2);
        ScrollState scrollState = this.this$0;
        scrollState.setValue(scrollState.getValue() + iRound);
        this.this$0.accumulator = value2 - iRound;
        if (!z10) {
            f = value2;
        }
        return Float.valueOf(f);
    }
}
