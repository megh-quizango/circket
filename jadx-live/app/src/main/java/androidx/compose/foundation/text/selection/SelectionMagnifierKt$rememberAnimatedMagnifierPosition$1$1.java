package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import ha.k;
import k9.e;
import k9.j;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", l = {86}, m = "invokeSuspend")
public final class SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1 extends j implements s9.e {
    final /* synthetic */ Animatable<Offset, AnimationVector2D> $animatable;
    final /* synthetic */ State<Offset> $targetValue$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.a {
        final /* synthetic */ State<Offset> $targetValue$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(State<Offset> state) {
            super(0);
            this.$targetValue$delegate = state;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            return Offset.m3877boximpl(m1391invokeF1C5BW0());
        }

        /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
        public final long m1391invokeF1C5BW0() {
            return SelectionMagnifierKt.rememberAnimatedMagnifierPosition$lambda$1(this.$targetValue$delegate);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1(State<Offset> state, Animatable<Offset, AnimationVector2D> animatable, i9.e<? super SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1> eVar) {
        super(2, eVar);
        this.$targetValue$delegate = state;
        this.$animatable = animatable;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1 selectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1 = new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1(this.$targetValue$delegate, this.$animatable, eVar);
        selectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1.L$0 = obj;
        return selectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1;
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            final c0 c0Var = (c0) this.L$0;
            ha.j jVarSnapshotFlow = SnapshotStateKt.snapshotFlow(new AnonymousClass1(this.$targetValue$delegate));
            final Animatable<Offset, AnimationVector2D> animatable = this.$animatable;
            k kVar = new k() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1.2

                /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
                @e(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", f = "SelectionMagnifier.kt", l = {100}, m = "invokeSuspend")
                public static final class AnonymousClass1 extends j implements s9.e {
                    final /* synthetic */ Animatable<Offset, AnimationVector2D> $animatable;
                    final /* synthetic */ long $targetValue;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(Animatable<Offset, AnimationVector2D> animatable, long j10, i9.e<? super AnonymousClass1> eVar) {
                        super(2, eVar);
                        this.$animatable = animatable;
                        this.$targetValue = j10;
                    }

                    @Override // k9.a
                    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                        return new AnonymousClass1(this.$animatable, this.$targetValue, eVar);
                    }

                    @Override // s9.e
                    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                        return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
                    }

                    @Override // k9.a
                    public final Object invokeSuspend(Object obj) {
                        j9.a aVar = j9.a.f2417j;
                        int i10 = this.label;
                        if (i10 == 0) {
                            d.p0(obj);
                            Animatable<Offset, AnimationVector2D> animatable = this.$animatable;
                            Offset offsetM3877boximpl = Offset.m3877boximpl(this.$targetValue);
                            SpringSpec<Offset> magnifierSpringSpec = SelectionMagnifierKt.getMagnifierSpringSpec();
                            this.label = 1;
                            if (Animatable.animateTo$default(animatable, offsetM3877boximpl, magnifierSpringSpec, null, null, this, 12, null) == aVar) {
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

                @Override // ha.k
                public /* bridge */ /* synthetic */ Object emit(Object obj2, i9.e eVar) {
                    return m1392emit3MmeM6k(((Offset) obj2).m3898unboximpl(), eVar);
                }

                /* JADX INFO: renamed from: emit-3MmeM6k, reason: not valid java name */
                public final Object m1392emit3MmeM6k(long j10, i9.e<? super r0> eVar) {
                    boolean zM3907isSpecifiedk4lQ0M = OffsetKt.m3907isSpecifiedk4lQ0M(animatable.getValue().m3898unboximpl());
                    r0 r0Var = r0.f1833a;
                    if (zM3907isSpecifiedk4lQ0M && OffsetKt.m3907isSpecifiedk4lQ0M(j10) && Offset.m3889getYimpl(animatable.getValue().m3898unboximpl()) != Offset.m3889getYimpl(j10)) {
                        f0.J(c0Var, null, new AnonymousClass1(animatable, j10, null), 3);
                        return r0Var;
                    }
                    Object objSnapTo = animatable.snapTo(Offset.m3877boximpl(j10), eVar);
                    return objSnapTo == j9.a.f2417j ? objSnapTo : r0Var;
                }
            };
            this.label = 1;
            if (jVarSnapshotFlow.collect(kVar, this) == aVar) {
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
