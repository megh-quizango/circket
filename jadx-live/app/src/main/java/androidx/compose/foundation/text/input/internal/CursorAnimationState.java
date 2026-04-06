package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import d9.r0;
import ea.a2;
import ea.c0;
import ea.f0;
import ea.i1;
import java.util.concurrent.atomic.AtomicReference;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class CursorAnimationState {
    public static final int $stable = 8;
    private AtomicReference<i1> animationJob = new AtomicReference<>(null);
    private final MutableFloatState cursorAlpha$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", f = "CursorAnimationState.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @k9.e(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", f = "CursorAnimationState.kt", l = {69, 77, 79}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends j implements s9.e {
            final /* synthetic */ i1 $oldJob;
            int label;
            final /* synthetic */ CursorAnimationState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(i1 i1Var, CursorAnimationState cursorAnimationState, i9.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.$oldJob = i1Var;
                this.this$0 = cursorAnimationState;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass1(this.$oldJob, this.this$0, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            /* JADX WARN: Path cross not found for [B:18:0x002f, B:21:0x0038], limit reached: 27 */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0048 A[Catch: all -> 0x0016, TRY_LEAVE, TryCatch #0 {all -> 0x0016, blocks: (B:7:0x0012, B:21:0x0038, B:24:0x0048, B:13:0x0020), top: B:29:0x000a }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0053 -> B:21:0x0038). Please report as a decompilation issue!!! */
            @Override // k9.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    r8 = this;
                    j9.a r0 = j9.a.f2417j
                    int r1 = r8.label
                    r2 = 0
                    r3 = 500(0x1f4, double:2.47E-321)
                    r5 = 3
                    r6 = 2
                    r7 = 1
                    if (r1 == 0) goto L28
                    if (r1 == r7) goto L24
                    if (r1 == r6) goto L20
                    if (r1 != r5) goto L18
                    com.bumptech.glide.d.p0(r9)     // Catch: java.lang.Throwable -> L16
                    goto L38
                L16:
                    r9 = move-exception
                    goto L56
                L18:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L20:
                    com.bumptech.glide.d.p0(r9)     // Catch: java.lang.Throwable -> L16
                    goto L48
                L24:
                    com.bumptech.glide.d.p0(r9)
                    goto L38
                L28:
                    com.bumptech.glide.d.p0(r9)
                    ea.i1 r9 = r8.$oldJob
                    if (r9 == 0) goto L38
                    r8.label = r7
                    java.lang.Object r9 = ea.f0.l(r9, r8)
                    if (r9 != r0) goto L38
                    goto L55
                L38:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r9 = r8.this$0     // Catch: java.lang.Throwable -> L16
                    r1 = 1065353216(0x3f800000, float:1.0)
                    androidx.compose.foundation.text.input.internal.CursorAnimationState.access$setCursorAlpha(r9, r1)     // Catch: java.lang.Throwable -> L16
                    r8.label = r6     // Catch: java.lang.Throwable -> L16
                    java.lang.Object r9 = ea.f0.o(r3, r8)     // Catch: java.lang.Throwable -> L16
                    if (r9 != r0) goto L48
                    goto L55
                L48:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r9 = r8.this$0     // Catch: java.lang.Throwable -> L16
                    androidx.compose.foundation.text.input.internal.CursorAnimationState.access$setCursorAlpha(r9, r2)     // Catch: java.lang.Throwable -> L16
                    r8.label = r5     // Catch: java.lang.Throwable -> L16
                    java.lang.Object r9 = ea.f0.o(r3, r8)     // Catch: java.lang.Throwable -> L16
                    if (r9 != r0) goto L38
                L55:
                    return r0
                L56:
                    androidx.compose.foundation.text.input.internal.CursorAnimationState r0 = r8.this$0
                    androidx.compose.foundation.text.input.internal.CursorAnimationState.access$setCursorAlpha(r0, r2)
                    throw r9
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.CursorAnimationState.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public AnonymousClass2(i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = CursorAnimationState.this.new AnonymousClass2(eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super Boolean> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
            c0 c0Var = (c0) this.L$0;
            i1 i1Var = (i1) CursorAnimationState.this.animationJob.getAndSet(null);
            AtomicReference atomicReference = CursorAnimationState.this.animationJob;
            a2 a2VarJ = f0.J(c0Var, null, new AnonymousClass1(i1Var, CursorAnimationState.this, null), 3);
            while (true) {
                if (atomicReference.compareAndSet(null, a2VarJ)) {
                    z10 = true;
                    break;
                }
                if (atomicReference.get() != null) {
                    z10 = false;
                    break;
                }
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCursorAlpha(float f) {
        this.cursorAlpha$delegate.setFloatValue(f);
    }

    public final void cancelAndHide() {
        i1 andSet = this.animationJob.getAndSet(null);
        if (andSet != null) {
            andSet.cancel(null);
        }
    }

    public final float getCursorAlpha() {
        return this.cursorAlpha$delegate.getFloatValue();
    }

    public final Object snapToVisibleAndAnimate(i9.e<? super r0> eVar) throws Throwable {
        Object objB = com.bumptech.glide.d.B(new AnonymousClass2(null), eVar);
        return objB == j9.a.f2417j ? objB : r0.f1833a;
    }
}
