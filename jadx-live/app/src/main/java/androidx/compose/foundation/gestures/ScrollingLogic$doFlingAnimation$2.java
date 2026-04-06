package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import com.bumptech.glide.d;
import d9.r0;
import j9.a;
import k9.e;
import k9.j;
import kotlin.jvm.internal.k0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", l = {782}, m = "invokeSuspend")
public final class ScrollingLogic$doFlingAnimation$2 extends j implements s9.e {
    final /* synthetic */ long $available;
    final /* synthetic */ k0 $result;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2(ScrollingLogic scrollingLogic, k0 k0Var, long j10, i9.e<? super ScrollingLogic$doFlingAnimation$2> eVar) {
        super(2, eVar);
        this.this$0 = scrollingLogic;
        this.$result = k0Var;
        this.$available = j10;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.this$0, this.$result, this.$available, eVar);
        scrollingLogic$doFlingAnimation$2.L$0 = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    @Override // s9.e
    public final Object invoke(NestedScrollScope nestedScrollScope, i9.e<? super r0> eVar) {
        return ((ScrollingLogic$doFlingAnimation$2) create(nestedScrollScope, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        ScrollingLogic scrollingLogic;
        k0 k0Var;
        ScrollingLogic scrollingLogic2;
        long j10;
        a aVar = a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            final NestedScrollScope nestedScrollScope = (NestedScrollScope) this.L$0;
            final ScrollingLogic scrollingLogic3 = this.this$0;
            ScrollScope scrollScope = new ScrollScope() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$reverseScope$1
                @Override // androidx.compose.foundation.gestures.ScrollScope
                public float scrollBy(float f) {
                    ScrollingLogic scrollingLogic4 = scrollingLogic3;
                    return scrollingLogic4.reverseIfNeeded(scrollingLogic4.m510toFloatk4lQ0M(nestedScrollScope.mo466scrollByWithOverscrollOzD1aCk(scrollingLogic4.m508reverseIfNeededMKHz9U(scrollingLogic4.m511toOffsettuRUvjQ(f)), NestedScrollSource.Companion.m5305getSideEffectWNlRxjI())));
                }
            };
            scrollingLogic = this.this$0;
            k0 k0Var2 = this.$result;
            long j11 = this.$available;
            FlingBehavior flingBehavior = scrollingLogic.flingBehavior;
            long j12 = k0Var2.f2478j;
            float fReverseIfNeeded = scrollingLogic.reverseIfNeeded(scrollingLogic.m503toFloatTH1AsA0(j11));
            this.L$0 = scrollingLogic;
            this.L$1 = scrollingLogic;
            this.L$2 = k0Var2;
            this.J$0 = j12;
            this.label = 1;
            Object objPerformFling = flingBehavior.performFling(scrollScope, fReverseIfNeeded, this);
            if (objPerformFling == aVar) {
                return aVar;
            }
            k0Var = k0Var2;
            obj = objPerformFling;
            scrollingLogic2 = scrollingLogic;
            j10 = j12;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = this.J$0;
            k0Var = (k0) this.L$2;
            scrollingLogic = (ScrollingLogic) this.L$1;
            scrollingLogic2 = (ScrollingLogic) this.L$0;
            d.p0(obj);
        }
        k0Var.f2478j = scrollingLogic.m504updateQWom1Mo(j10, scrollingLogic2.reverseIfNeeded(((Number) obj).floatValue()));
        return r0.f1833a;
    }
}
