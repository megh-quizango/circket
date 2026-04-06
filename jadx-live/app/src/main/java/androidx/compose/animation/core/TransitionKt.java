package androidx.compose.animation.core;

import androidx.annotation.RestrictTo;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.Transition.DeferredAnimation;
import androidx.compose.animation.core.Transition.TransitionAnimationState;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import d9.l;
import d9.m;
import d9.n;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.t;
import okhttp3.internal.ws.WebSocketProtocol;
import s9.c;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionKt {
    public static final int AnimationDebugDurationScale = 1;
    private static final float NoReset = -1.0f;
    private static final float ResetAnimationSnap = -3.0f;
    private static final float ResetAnimationSnapCurrent = -4.0f;
    private static final float ResetAnimationSnapTarget = -5.0f;
    private static final float ResetNoSnap = -2.0f;
    private static final c SeekableTransitionStateTotalDurationChanged = TransitionKt$SeekableTransitionStateTotalDurationChanged$1.INSTANCE;
    private static final l SeekableStateObserver$delegate = m.a(n.k, TransitionKt$SeekableStateObserver$2.INSTANCE);

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateDp$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements f {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(3);
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }

        @Composable
        public final SpringSpec<Dp> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(-575880366);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-575880366, i10, -1, "androidx.compose.animation.core.animateDp.<anonymous> (Transition.kt:1994)");
            }
            SpringSpec<Dp> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, Dp.m6837boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Dp.Companion)), 3, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateFloat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02871 extends t implements f {
        public static final C02871 INSTANCE = new C02871();

        public C02871() {
            super(3);
        }

        @Composable
        public final SpringSpec<Float> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(-522164544);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-522164544, i10, -1, "androidx.compose.animation.core.animateFloat.<anonymous> (Transition.kt:1964)");
            }
            SpringSpec<Float> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateInt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02881 extends t implements f {
        public static final C02881 INSTANCE = new C02881();

        public C02881() {
            super(3);
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }

        @Composable
        public final SpringSpec<Integer> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(-785273069);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-785273069, i10, -1, "androidx.compose.animation.core.animateInt.<anonymous> (Transition.kt:2118)");
            }
            SpringSpec<Integer> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, 1, 3, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateIntOffset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02891 extends t implements f {
        public static final C02891 INSTANCE = new C02891();

        public C02891() {
            super(3);
        }

        @Composable
        public final SpringSpec<IntOffset> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(-1953479610);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1953479610, i10, -1, "androidx.compose.animation.core.animateIntOffset.<anonymous> (Transition.kt:2088)");
            }
            SpringSpec<IntOffset> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, IntOffset.m6958boximpl(IntOffsetKt.IntOffset(1, 1)), 3, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateIntSize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02901 extends t implements f {
        public static final C02901 INSTANCE = new C02901();

        public C02901() {
            super(3);
        }

        @Composable
        public final SpringSpec<IntSize> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(967893300);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(967893300, i10, -1, "androidx.compose.animation.core.animateIntSize.<anonymous> (Transition.kt:2149)");
            }
            SpringSpec<IntSize> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, IntSize.m7002boximpl(IntSizeKt.IntSize(1, 1)), 3, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateOffset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02911 extends t implements f {
        public static final C02911 INSTANCE = new C02911();

        public C02911() {
            super(3);
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }

        @Composable
        public final SpringSpec<Offset> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(1623385561);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1623385561, i10, -1, "androidx.compose.animation.core.animateOffset.<anonymous> (Transition.kt:2025)");
            }
            SpringSpec<Offset> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, Offset.m3877boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Offset.Companion)), 3, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateRect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02921 extends t implements f {
        public static final C02921 INSTANCE = new C02921();

        public C02921() {
            super(3);
        }

        @Composable
        public final SpringSpec<Rect> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(691336298);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(691336298, i10, -1, "androidx.compose.animation.core.animateRect.<anonymous> (Transition.kt:2179)");
            }
            SpringSpec<Rect> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, VisibilityThresholdsKt.getVisibilityThreshold(Rect.Companion), 3, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateSize$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02931 extends t implements f {
        public static final C02931 INSTANCE = new C02931();

        public C02931() {
            super(3);
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }

        @Composable
        public final SpringSpec<Size> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(-1607152761);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1607152761, i10, -1, "androidx.compose.animation.core.animateSize.<anonymous> (Transition.kt:2056)");
            }
            SpringSpec<Size> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, Size.m3945boximpl(VisibilityThresholdsKt.getVisibilityThreshold(Size.Companion)), 3, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.TransitionKt$animateValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02941 extends t implements f {
        public static final C02941 INSTANCE = new C02941();

        public C02941() {
            super(3);
        }

        @Composable
        public final SpringSpec<T> invoke(Transition.Segment<S> segment, Composer composer, int i10) {
            composer.startReplaceGroup(-895531546);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-895531546, i10, -1, "androidx.compose.animation.core.animateValue.<anonymous> (Transition.kt:1880)");
            }
            SpringSpec<T> springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return springSpecSpring$default;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S> State<Dp> animateDp(Transition<S> transition, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            fVar = AnonymousClass1.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        int i15 = (i14 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i15)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i15)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i14 >> 3) & 112)), VectorConvertersKt.getVectorConverter(Dp.Companion), str2, composer, (i14 & 14) | ((i14 << 6) & 458752));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S> State<Float> animateFloat(Transition<S> transition, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            fVar = C02871.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        int i15 = (i14 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i15)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i15)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i14 >> 3) & 112)), VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.l.f2479a), str2, composer, (i14 & 14) | ((i14 << 6) & 458752));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S> State<Integer> animateInt(Transition<S> transition, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            fVar = C02881.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            str = "IntAnimation";
        }
        String str2 = str;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        int i15 = (i14 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i15)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i15)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i14 >> 3) & 112)), VectorConvertersKt.getVectorConverter(q.f2483a), str2, composer, (i14 & 14) | ((i14 << 6) & 458752));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S> State<IntOffset> animateIntOffset(Transition<S> transition, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            fVar = C02891.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            str = "IntOffsetAnimation";
        }
        String str2 = str;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        int i15 = (i14 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i15)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i15)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i14 >> 3) & 112)), VectorConvertersKt.getVectorConverter(IntOffset.Companion), str2, composer, (i14 & 14) | ((i14 << 6) & 458752));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S> State<IntSize> animateIntSize(Transition<S> transition, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            fVar = C02901.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            str = "IntSizeAnimation";
        }
        String str2 = str;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        int i15 = (i14 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i15)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i15)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i14 >> 3) & 112)), VectorConvertersKt.getVectorConverter(IntSize.Companion), str2, composer, (i14 & 14) | ((i14 << 6) & 458752));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S> State<Offset> animateOffset(Transition<S> transition, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            fVar = C02911.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            str = "OffsetAnimation";
        }
        String str2 = str;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        int i15 = (i14 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i15)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i15)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i14 >> 3) & 112)), VectorConvertersKt.getVectorConverter(Offset.Companion), str2, composer, (i14 & 14) | ((i14 << 6) & 458752));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S> State<Rect> animateRect(Transition<S> transition, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            fVar = C02921.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            str = "RectAnimation";
        }
        String str2 = str;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        int i15 = (i14 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i15)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i15)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i14 >> 3) & 112)), VectorConvertersKt.getVectorConverter(Rect.Companion), str2, composer, (i14 & 14) | ((i14 << 6) & 458752));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S> State<Size> animateSize(Transition<S> transition, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 1) != 0) {
            fVar = C02931.INSTANCE;
        }
        if ((i11 & 2) != 0) {
            str = "SizeAnimation";
        }
        String str2 = str;
        int i12 = i10 & 14;
        int i13 = i10 << 3;
        int i14 = i12 | (i13 & 896) | (i13 & 7168) | (i13 & 57344);
        int i15 = (i14 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i15)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i15)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i14 >> 3) & 112)), VectorConvertersKt.getVectorConverter(Size.Companion), str2, composer, (i14 & 14) | ((i14 << 6) & 458752));
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <S, T, V extends AnimationVector> State<T> animateValue(Transition<S> transition, TwoWayConverter<T, V> twoWayConverter, f fVar, String str, f fVar2, Composer composer, int i10, int i11) {
        if ((i11 & 2) != 0) {
            fVar = C02941.INSTANCE;
        }
        if ((i11 & 4) != 0) {
            str = "ValueAnimation";
        }
        int i12 = (i10 >> 9) & 112;
        return createTransitionAnimation(transition, fVar2.invoke(transition.getCurrentState(), composer, Integer.valueOf(i12)), fVar2.invoke(transition.getTargetState(), composer, Integer.valueOf(i12)), (FiniteAnimationSpec) fVar.invoke(transition.getSegment(), composer, Integer.valueOf((i10 >> 3) & 112)), twoWayConverter, str, composer, (i10 & 14) | (57344 & (i10 << 9)) | ((i10 << 6) & 458752));
    }

    @ExperimentalTransitionApi
    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final <S, T> Transition<T> createChildTransition(Transition<S> transition, String str, f fVar, Composer composer, int i10, int i11) {
        boolean z10 = true;
        if ((i11 & 1) != 0) {
            str = "ChildTransition";
        }
        String str2 = str;
        int i12 = i10 & 14;
        if (((i12 ^ 6) <= 4 || !composer.changed(transition)) && (i10 & 6) != 4) {
            z10 = false;
        }
        Object objRememberedValue = composer.rememberedValue();
        if (z10 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = transition.getCurrentState();
            composer.updateRememberedValue(objRememberedValue);
        }
        if (transition.isSeeking()) {
            objRememberedValue = transition.getCurrentState();
        }
        int i13 = (i10 >> 3) & 112;
        return createChildTransitionInternal(transition, fVar.invoke(objRememberedValue, composer, Integer.valueOf(i13)), fVar.invoke(transition.getTargetState(), composer, Integer.valueOf(i13)), str2, composer, i12 | ((i10 << 6) & 7168));
    }

    @Composable
    public static final <S, T> Transition<T> createChildTransitionInternal(Transition<S> transition, T t2, T t10, String str, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-198307638, i10, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1825)");
        }
        int i11 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i11 > 4 && composer.changed(transition)) || (i10 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z11 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new Transition(new MutableTransitionState(t2), transition, transition.getLabel() + " > " + str);
            composer.updateRememberedValue(objRememberedValue);
        }
        Transition<T> transition2 = (Transition) objRememberedValue;
        if ((i11 <= 4 || !composer.changed(transition)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zChanged = composer.changed(transition2) | z10;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new TransitionKt$createChildTransitionInternal$1$1(transition, transition2);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.DisposableEffect(transition2, (c) objRememberedValue2, composer, 0);
        if (transition.isSeeking()) {
            transition2.seek(t2, t10, transition.getLastSeekedTimeNanos$animation_core_release());
        } else {
            transition2.updateTarget$animation_core_release(t10);
            transition2.setSeeking$animation_core_release(false);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transition2;
    }

    @Composable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final <S, T, V extends AnimationVector> Transition<S>.DeferredAnimation<T, V> createDeferredAnimation(Transition<S> transition, TwoWayConverter<T, V> twoWayConverter, String str, Composer composer, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1714122528, i10, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1779)");
        }
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i12 > 4 && composer.changed(transition)) || (i10 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z11 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = transition.new DeferredAnimation(twoWayConverter, str);
            composer.updateRememberedValue(objRememberedValue);
        }
        Transition<S>.DeferredAnimation<T, V> deferredAnimation = (Transition.DeferredAnimation) objRememberedValue;
        if ((i12 <= 4 || !composer.changed(transition)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zChangedInstance = composer.changedInstance(deferredAnimation) | z10;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new TransitionKt$createDeferredAnimation$1$1(transition, deferredAnimation);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.DisposableEffect(deferredAnimation, (c) objRememberedValue2, composer, 0);
        if (transition.isSeeking()) {
            deferredAnimation.setupSeeking$animation_core_release();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return deferredAnimation;
    }

    @Composable
    public static final <S, T, V extends AnimationVector> State<T> createTransitionAnimation(Transition<S> transition, T t2, T t10, FiniteAnimationSpec<T> finiteAnimationSpec, TwoWayConverter<T, V> twoWayConverter, String str, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-304821198, i10, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1900)");
        }
        int i11 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i11 > 4 && composer.changed(transition)) || (i10 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z11 || objRememberedValue == Composer.Companion.getEmpty()) {
            Object transitionAnimationState = transition.new TransitionAnimationState(t2, AnimationStateKt.createZeroVectorFrom(twoWayConverter, t10), twoWayConverter, str);
            composer.updateRememberedValue(transitionAnimationState);
            objRememberedValue = transitionAnimationState;
        }
        Transition.TransitionAnimationState transitionAnimationState2 = (Transition.TransitionAnimationState) objRememberedValue;
        if (transition.isSeeking()) {
            transitionAnimationState2.updateInitialAndTargetValue$animation_core_release(t2, t10, finiteAnimationSpec);
        } else {
            transitionAnimationState2.updateTargetValue$animation_core_release(t10, finiteAnimationSpec);
        }
        if ((i11 <= 4 || !composer.changed(transition)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zChanged = composer.changed(transitionAnimationState2) | z10;
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new TransitionKt$createTransitionAnimation$1$1(transition, transitionAnimationState2);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.DisposableEffect(transitionAnimationState2, (c) objRememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transitionAnimationState2;
    }

    public static final SnapshotStateObserver getSeekableStateObserver() {
        return (SnapshotStateObserver) SeekableStateObserver$delegate.getValue();
    }

    @Composable
    public static final <T> Transition<T> rememberTransition(TransitionState<T> transitionState, String str, Composer composer, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1643203617, i10, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:820)");
        }
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i12 > 4 && composer.changed(transitionState)) || (i10 & 6) == 4;
        Object objRememberedValue = composer.rememberedValue();
        if (z11 || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new Transition((TransitionState) transitionState, str);
            composer.updateRememberedValue(objRememberedValue);
        }
        Transition<T> transition = (Transition) objRememberedValue;
        if (transitionState instanceof SeekableTransitionState) {
            composer.startReplaceGroup(1030413636);
            T currentState = transitionState.getCurrentState();
            T targetState = transitionState.getTargetState();
            if ((i12 <= 4 || !composer.changed(transitionState)) && (i10 & 6) != 4) {
                z10 = false;
            }
            Object objRememberedValue2 = composer.rememberedValue();
            if (z10 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new TransitionKt$rememberTransition$1$1(transitionState, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(currentState, targetState, (e) objRememberedValue2, composer, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1030875195);
            transition.animateTo$animation_core_release(transitionState.getTargetState(), composer, 0);
            composer.endReplaceGroup();
        }
        boolean zChanged = composer.changed(transition);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == Composer.Companion.getEmpty()) {
            objRememberedValue3 = new TransitionKt$rememberTransition$2$1(transition);
            composer.updateRememberedValue(objRememberedValue3);
        }
        EffectsKt.DisposableEffect(transition, (c) objRememberedValue3, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transition;
    }

    @Composable
    public static final <T> Transition<T> updateTransition(T t2, String str, Composer composer, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2029166765, i10, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:91)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new Transition(t2, str);
            composer.updateRememberedValue(objRememberedValue);
        }
        Transition<T> transition = (Transition) objRememberedValue;
        transition.animateTo$animation_core_release(t2, composer, (i10 & 8) | 48 | (i10 & 14));
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new TransitionKt$updateTransition$1$1(transition);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.DisposableEffect(transition, (c) objRememberedValue2, composer, 54);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transition;
    }

    @d9.e
    @Composable
    public static final <T> Transition<T> updateTransition(MutableTransitionState<T> mutableTransitionState, String str, Composer composer, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(882913843, i10, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:873)");
        }
        Transition<T> transitionRememberTransition = rememberTransition(mutableTransitionState, str, composer, i10 & WebSocketProtocol.PAYLOAD_SHORT, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return transitionRememberTransition;
    }
}
