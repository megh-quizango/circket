package androidx.compose.ui.platform;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class InfiniteAnimationPolicyKt {

    /* JADX INFO: renamed from: androidx.compose.ui.platform.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.ui.platform.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameNanos$2", f = "InfiniteAnimationPolicy.kt", l = {ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends k9.j implements s9.c {
        final /* synthetic */ s9.c $onFrame;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(s9.c cVar, i9.e<? super AnonymousClass2> eVar) {
            super(1, eVar);
            this.$onFrame = cVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return new AnonymousClass2(this.$onFrame, eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super R> eVar) {
            return ((AnonymousClass2) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
                return obj;
            }
            com.bumptech.glide.d.p0(obj);
            s9.c cVar = this.$onFrame;
            this.label = 1;
            Object objWithFrameNanos = MonotonicFrameClockKt.withFrameNanos(cVar, this);
            return objWithFrameNanos == aVar ? aVar : objWithFrameNanos;
        }
    }

    public static final <R> Object withInfiniteAnimationFrameNanos(s9.c cVar, i9.e<? super R> eVar) {
        InfiniteAnimationPolicy infiniteAnimationPolicy = (InfiniteAnimationPolicy) eVar.getContext().get(InfiniteAnimationPolicy.Key);
        return infiniteAnimationPolicy == null ? MonotonicFrameClockKt.withFrameNanos(cVar, eVar) : infiniteAnimationPolicy.onInfiniteOperation(new AnonymousClass2(cVar, null), eVar);
    }
}
