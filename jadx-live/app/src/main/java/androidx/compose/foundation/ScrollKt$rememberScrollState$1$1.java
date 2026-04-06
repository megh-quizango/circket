package androidx.compose.foundation;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollKt$rememberScrollState$1$1 extends t implements s9.a {
    final /* synthetic */ int $initial;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollKt$rememberScrollState$1$1(int i10) {
        super(0);
        this.$initial = i10;
    }

    @Override // s9.a
    public final ScrollState invoke() {
        return new ScrollState(this.$initial);
    }
}
