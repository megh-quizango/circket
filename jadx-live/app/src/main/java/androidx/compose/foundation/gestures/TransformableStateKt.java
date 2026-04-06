package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.media3.extractor.ts.TsExtractor;
import com.bumptech.glide.d;
import d9.r0;
import j9.a;
import k9.e;
import k9.j;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.k0;
import kotlin.jvm.internal.t;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TransformableStateKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2", f = "TransformableState.kt", l = {158}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ AnimationSpec<Float> $animationSpec;
        final /* synthetic */ float $degrees;
        final /* synthetic */ i0 $previous;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$animateRotateBy$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements c {
            final /* synthetic */ TransformScope $$this$transform;
            final /* synthetic */ i0 $previous;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(i0 i0Var, TransformScope transformScope) {
                super(1);
                this.$previous = i0Var;
                this.$$this$transform = transformScope;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AnimationScope<Float, AnimationVector1D>) obj);
                return r0.f1833a;
            }

            public final void invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                TransformScope.m521transformByd4ec7I$default(this.$$this$transform, 0.0f, 0L, animationScope.getValue().floatValue() - this.$previous.f2475j, 3, null);
                this.$previous.f2475j = animationScope.getValue().floatValue();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(i0 i0Var, float f, AnimationSpec<Float> animationSpec, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$previous = i0Var;
            this.$degrees = f;
            this.$animationSpec = animationSpec;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$previous, this.$degrees, this.$animationSpec, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(TransformScope transformScope, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(transformScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                TransformScope transformScope = (TransformScope) this.L$0;
                AnimationState animationStateAnimationState$default = AnimationStateKt.AnimationState$default(this.$previous.f2475j, 0.0f, 0L, 0L, false, 30, null);
                Float f = new Float(this.$degrees);
                AnimationSpec<Float> animationSpec = this.$animationSpec;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$previous, transformScope);
                this.label = 1;
                if (SuspendAnimationKt.animateTo$default(animationStateAnimationState$default, f, animationSpec, false, anonymousClass1, this, 4, null) == aVar) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3", f = "TransformableState.kt", l = {TsExtractor.TS_STREAM_TYPE_DTS}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends j implements s9.e {
        final /* synthetic */ AnimationSpec<Float> $animationSpec;
        final /* synthetic */ i0 $previous;
        final /* synthetic */ float $zoomFactor;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$animateZoomBy$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements c {
            final /* synthetic */ TransformScope $$this$transform;
            final /* synthetic */ i0 $previous;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(i0 i0Var, TransformScope transformScope) {
                super(1);
                this.$previous = i0Var;
                this.$$this$transform = transformScope;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AnimationScope<Float, AnimationVector1D>) obj);
                return r0.f1833a;
            }

            public final void invoke(AnimationScope<Float, AnimationVector1D> animationScope) {
                TransformScope.m521transformByd4ec7I$default(this.$$this$transform, this.$previous.f2475j == 0.0f ? 1.0f : animationScope.getValue().floatValue() / this.$previous.f2475j, 0L, 0.0f, 6, null);
                this.$previous.f2475j = animationScope.getValue().floatValue();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(i0 i0Var, float f, AnimationSpec<Float> animationSpec, i9.e<? super AnonymousClass3> eVar) {
            super(2, eVar);
            this.$previous = i0Var;
            this.$zoomFactor = f;
            this.$animationSpec = animationSpec;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$previous, this.$zoomFactor, this.$animationSpec, eVar);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // s9.e
        public final Object invoke(TransformScope transformScope, i9.e<? super r0> eVar) {
            return ((AnonymousClass3) create(transformScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                TransformScope transformScope = (TransformScope) this.L$0;
                AnimationState animationStateAnimationState$default = AnimationStateKt.AnimationState$default(this.$previous.f2475j, 0.0f, 0L, 0L, false, 30, null);
                Float f = new Float(this.$zoomFactor);
                AnimationSpec<Float> animationSpec = this.$animationSpec;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$previous, transformScope);
                this.label = 1;
                if (SuspendAnimationKt.animateTo$default(animationStateAnimationState$default, f, animationSpec, false, anonymousClass1, this, 4, null) == aVar) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.TransformableStateKt$rotateBy$2", f = "TransformableState.kt", l = {}, m = "invokeSuspend")
    public static final class C03432 extends j implements s9.e {
        final /* synthetic */ float $degrees;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03432(float f, i9.e<? super C03432> eVar) {
            super(2, eVar);
            this.$degrees = f;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C03432 c03432 = new C03432(this.$degrees, eVar);
            c03432.L$0 = obj;
            return c03432;
        }

        @Override // s9.e
        public final Object invoke(TransformScope transformScope, i9.e<? super r0> eVar) {
            return ((C03432) create(transformScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            ((TransformScope) this.L$0).mo406transformByd4ec7I(1.0f, Offset.Companion.m3904getZeroF1C5BW0(), this.$degrees);
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2", f = "TransformableState.kt", l = {}, m = "invokeSuspend")
    public static final class C03442 extends j implements s9.e {
        int label;

        public C03442(i9.e<? super C03442> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new C03442(eVar);
        }

        @Override // s9.e
        public final Object invoke(TransformScope transformScope, i9.e<? super r0> eVar) {
            return ((C03442) create(transformScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.TransformableStateKt$zoomBy$2", f = "TransformableState.kt", l = {}, m = "invokeSuspend")
    public static final class C03452 extends j implements s9.e {
        final /* synthetic */ float $zoomFactor;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03452(float f, i9.e<? super C03452> eVar) {
            super(2, eVar);
            this.$zoomFactor = f;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C03452 c03452 = new C03452(this.$zoomFactor, eVar);
            c03452.L$0 = obj;
            return c03452;
        }

        @Override // s9.e
        public final Object invoke(TransformScope transformScope, i9.e<? super r0> eVar) {
            return ((C03452) create(transformScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
            ((TransformScope) this.L$0).mo406transformByd4ec7I(this.$zoomFactor, Offset.Companion.m3904getZeroF1C5BW0(), 0.0f);
            return r0.f1833a;
        }
    }

    public static final TransformableState TransformableState(f fVar) {
        return new DefaultTransformableState(fVar);
    }

    /* JADX INFO: renamed from: animatePanBy-ubNVwUQ, reason: not valid java name */
    public static final Object m525animatePanByubNVwUQ(TransformableState transformableState, long j10, AnimationSpec<Offset> animationSpec, i9.e<? super r0> eVar) {
        k0 k0Var = new k0();
        k0Var.f2478j = Offset.Companion.m3904getZeroF1C5BW0();
        Object objTransform$default = TransformableState.transform$default(transformableState, null, new TransformableStateKt$animatePanBy$2(k0Var, j10, animationSpec, null), eVar, 1, null);
        return objTransform$default == a.f2417j ? objTransform$default : r0.f1833a;
    }

    /* JADX INFO: renamed from: animatePanBy-ubNVwUQ$default, reason: not valid java name */
    public static /* synthetic */ Object m526animatePanByubNVwUQ$default(TransformableState transformableState, long j10, AnimationSpec animationSpec, i9.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            animationSpec = new SpringSpec(0.0f, 200.0f, null, 5, null);
        }
        return m525animatePanByubNVwUQ(transformableState, j10, animationSpec, eVar);
    }

    public static final Object animateRotateBy(TransformableState transformableState, float f, AnimationSpec<Float> animationSpec, i9.e<? super r0> eVar) {
        Object objTransform$default = TransformableState.transform$default(transformableState, null, new AnonymousClass2(new i0(), f, animationSpec, null), eVar, 1, null);
        return objTransform$default == a.f2417j ? objTransform$default : r0.f1833a;
    }

    public static /* synthetic */ Object animateRotateBy$default(TransformableState transformableState, float f, AnimationSpec animationSpec, i9.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            animationSpec = new SpringSpec(0.0f, 200.0f, null, 5, null);
        }
        return animateRotateBy(transformableState, f, animationSpec, eVar);
    }

    public static final Object animateZoomBy(TransformableState transformableState, float f, AnimationSpec<Float> animationSpec, i9.e<? super r0> eVar) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("zoom value should be greater than 0");
        }
        i0 i0Var = new i0();
        i0Var.f2475j = 1.0f;
        Object objTransform$default = TransformableState.transform$default(transformableState, null, new AnonymousClass3(i0Var, f, animationSpec, null), eVar, 1, null);
        return objTransform$default == a.f2417j ? objTransform$default : r0.f1833a;
    }

    public static /* synthetic */ Object animateZoomBy$default(TransformableState transformableState, float f, AnimationSpec animationSpec, i9.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            animationSpec = new SpringSpec(0.0f, 200.0f, null, 5, null);
        }
        return animateZoomBy(transformableState, f, animationSpec, eVar);
    }

    /* JADX INFO: renamed from: panBy-d-4ec7I, reason: not valid java name */
    public static final Object m527panByd4ec7I(TransformableState transformableState, long j10, i9.e<? super r0> eVar) {
        Object objTransform$default = TransformableState.transform$default(transformableState, null, new TransformableStateKt$panBy$2(j10, null), eVar, 1, null);
        return objTransform$default == a.f2417j ? objTransform$default : r0.f1833a;
    }

    @Composable
    public static final TransformableState rememberTransformableState(f fVar, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1681419281, i10, -1, "androidx.compose.foundation.gestures.rememberTransformableState (TransformableState.kt:116)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(fVar, composer, i10 & 14);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = TransformableState(new TransformableStateKt$rememberTransformableState$1$1(stateRememberUpdatedState));
            composer.updateRememberedValue(objRememberedValue);
        }
        TransformableState transformableState = (TransformableState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transformableState;
    }

    public static final Object rotateBy(TransformableState transformableState, float f, i9.e<? super r0> eVar) {
        Object objTransform$default = TransformableState.transform$default(transformableState, null, new C03432(f, null), eVar, 1, null);
        return objTransform$default == a.f2417j ? objTransform$default : r0.f1833a;
    }

    public static final Object stopTransformation(TransformableState transformableState, MutatePriority mutatePriority, i9.e<? super r0> eVar) {
        Object objTransform = transformableState.transform(mutatePriority, new C03442(null), eVar);
        return objTransform == a.f2417j ? objTransform : r0.f1833a;
    }

    public static /* synthetic */ Object stopTransformation$default(TransformableState transformableState, MutatePriority mutatePriority, i9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mutatePriority = MutatePriority.Default;
        }
        return stopTransformation(transformableState, mutatePriority, eVar);
    }

    public static final Object zoomBy(TransformableState transformableState, float f, i9.e<? super r0> eVar) {
        Object objTransform$default = TransformableState.transform$default(transformableState, null, new C03452(f, null), eVar, 1, null);
        return objTransform$default == a.f2417j ? objTransform$default : r0.f1833a;
    }
}
