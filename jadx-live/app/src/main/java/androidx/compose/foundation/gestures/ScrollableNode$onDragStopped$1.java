package androidx.compose.foundation.gestures;

import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import j9.a;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", f = "Scrollable.kt", l = {358}, m = "invokeSuspend")
public final class ScrollableNode$onDragStopped$1 extends j implements s9.e {
    final /* synthetic */ long $velocity;
    int label;
    final /* synthetic */ ScrollableNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableNode$onDragStopped$1(ScrollableNode scrollableNode, long j10, i9.e<? super ScrollableNode$onDragStopped$1> eVar) {
        super(2, eVar);
        this.this$0 = scrollableNode;
        this.$velocity = j10;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new ScrollableNode$onDragStopped$1(this.this$0, this.$velocity, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((ScrollableNode$onDragStopped$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            ScrollingLogic scrollingLogic = this.this$0.scrollingLogic;
            long j10 = this.$velocity;
            this.label = 1;
            if (scrollingLogic.m506onDragStoppedsFctU(j10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
        }
        return r0.f1833a;
    }
}
