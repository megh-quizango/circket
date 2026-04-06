package androidx.compose.ui.input.nestedscroll;

import k9.c;
import k9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", f = "NestedScrollNode.kt", l = {122, 127}, m = "onPostFling-RZ2iAVY")
public final class NestedScrollNode$onPostFling$1 extends c {
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NestedScrollNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollNode$onPostFling$1(NestedScrollNode nestedScrollNode, i9.e<? super NestedScrollNode$onPostFling$1> eVar) {
        super(eVar);
        this.this$0 = nestedScrollNode;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo493onPostFlingRZ2iAVY(0L, 0L, this);
    }
}
