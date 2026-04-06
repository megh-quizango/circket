package androidx.compose.ui.input.nestedscroll;

import ea.c0;
import kotlin.jvm.internal.t;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NestedScrollDispatcher$calculateNestedScrollScope$1 extends t implements a {
    final /* synthetic */ NestedScrollDispatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollDispatcher$calculateNestedScrollScope$1(NestedScrollDispatcher nestedScrollDispatcher) {
        super(0);
        this.this$0 = nestedScrollDispatcher;
    }

    @Override // s9.a
    public final c0 invoke() {
        return this.this$0.getScope$ui_release();
    }
}
