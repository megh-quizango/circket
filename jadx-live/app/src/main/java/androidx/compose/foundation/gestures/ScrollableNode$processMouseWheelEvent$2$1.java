package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import j9.a;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1", f = "Scrollable.kt", l = {549}, m = "invokeSuspend")
public final class ScrollableNode$processMouseWheelEvent$2$1 extends j implements s9.e {
    final /* synthetic */ long $scrollAmount;
    int label;
    final /* synthetic */ ScrollableNode this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1$1", f = "Scrollable.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements s9.e {
        final /* synthetic */ long $scrollAmount;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j10, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$scrollAmount = j10;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scrollAmount, eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // s9.e
        public final Object invoke(NestedScrollScope nestedScrollScope, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(nestedScrollScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            ((NestedScrollScope) this.L$0).mo465scrollByOzD1aCk(this.$scrollAmount, NestedScrollSource.Companion.m5306getUserInputWNlRxjI());
            return r0.f1833a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableNode$processMouseWheelEvent$2$1(ScrollableNode scrollableNode, long j10, i9.e<? super ScrollableNode$processMouseWheelEvent$2$1> eVar) {
        super(2, eVar);
        this.this$0 = scrollableNode;
        this.$scrollAmount = j10;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new ScrollableNode$processMouseWheelEvent$2$1(this.this$0, this.$scrollAmount, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((ScrollableNode$processMouseWheelEvent$2$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            ScrollingLogic scrollingLogic = this.this$0.scrollingLogic;
            MutatePriority mutatePriority = MutatePriority.UserInput;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$scrollAmount, null);
            this.label = 1;
            if (scrollingLogic.scroll(mutatePriority, anonymousClass1, this) == aVar) {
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
