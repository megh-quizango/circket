package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import com.bumptech.glide.d;
import d9.r0;
import j9.a;
import k9.e;
import k9.j;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", l = {967}, m = "invokeSuspend")
public final class ScrollableKt$semanticsScrollBy$2 extends j implements s9.e {
    final /* synthetic */ long $offset;
    final /* synthetic */ i0 $previousValue;
    final /* synthetic */ ScrollingLogic $this_semanticsScrollBy;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.e {
        final /* synthetic */ NestedScrollScope $$this$scroll;
        final /* synthetic */ i0 $previousValue;
        final /* synthetic */ ScrollingLogic $this_semanticsScrollBy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i0 i0Var, ScrollingLogic scrollingLogic, NestedScrollScope nestedScrollScope) {
            super(2);
            this.$previousValue = i0Var;
            this.$this_semanticsScrollBy = scrollingLogic;
            this.$$this$scroll = nestedScrollScope;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
            return r0.f1833a;
        }

        public final void invoke(float f, float f8) {
            float f10 = f - this.$previousValue.f2475j;
            ScrollingLogic scrollingLogic = this.$this_semanticsScrollBy;
            this.$previousValue.f2475j += scrollingLogic.reverseIfNeeded(scrollingLogic.m510toFloatk4lQ0M(this.$$this$scroll.mo465scrollByOzD1aCk(scrollingLogic.m511toOffsettuRUvjQ(scrollingLogic.reverseIfNeeded(f10)), NestedScrollSource.Companion.m5306getUserInputWNlRxjI())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollableKt$semanticsScrollBy$2(ScrollingLogic scrollingLogic, long j10, i0 i0Var, i9.e<? super ScrollableKt$semanticsScrollBy$2> eVar) {
        super(2, eVar);
        this.$this_semanticsScrollBy = scrollingLogic;
        this.$offset = j10;
        this.$previousValue = i0Var;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        ScrollableKt$semanticsScrollBy$2 scrollableKt$semanticsScrollBy$2 = new ScrollableKt$semanticsScrollBy$2(this.$this_semanticsScrollBy, this.$offset, this.$previousValue, eVar);
        scrollableKt$semanticsScrollBy$2.L$0 = obj;
        return scrollableKt$semanticsScrollBy$2;
    }

    @Override // s9.e
    public final Object invoke(NestedScrollScope nestedScrollScope, i9.e<? super r0> eVar) {
        return ((ScrollableKt$semanticsScrollBy$2) create(nestedScrollScope, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            NestedScrollScope nestedScrollScope = (NestedScrollScope) this.L$0;
            float fM510toFloatk4lQ0M = this.$this_semanticsScrollBy.m510toFloatk4lQ0M(this.$offset);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$previousValue, this.$this_semanticsScrollBy, nestedScrollScope);
            this.label = 1;
            if (SuspendAnimationKt.animate$default(0.0f, fM510toFloatk4lQ0M, 0.0f, null, anonymousClass1, this, 12, null) == aVar) {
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
