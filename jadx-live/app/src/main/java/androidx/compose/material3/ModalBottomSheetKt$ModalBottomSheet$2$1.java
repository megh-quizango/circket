package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import k9.e;
import k9.j;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ModalBottomSheetKt$ModalBottomSheet$2$1 extends t implements s9.a {
    final /* synthetic */ s9.a $onDismissRequest;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $predictiveBackProgress;
    final /* synthetic */ c0 $scope;
    final /* synthetic */ SheetState $sheetState;

    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$1", f = "ModalBottomSheet.kt", l = {161}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements s9.e {
        final /* synthetic */ Animatable<Float, AnimationVector1D> $predictiveBackProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Animatable<Float, AnimationVector1D> animatable, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$predictiveBackProgress = animatable;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass1(this.$predictiveBackProgress, eVar);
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
                Animatable<Float, AnimationVector1D> animatable = this.$predictiveBackProgress;
                Float f = new Float(0.0f);
                this.label = 1;
                if (Animatable.animateTo$default(animatable, f, null, null, null, this, 14, null) == aVar) {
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

    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$2", f = "ModalBottomSheet.kt", l = {162}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ SheetState $sheetState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SheetState sheetState, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$sheetState = sheetState;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass2(this.$sheetState, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                SheetState sheetState = this.$sheetState;
                this.label = 1;
                if (sheetState.partialExpand(this) == aVar) {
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

    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$3", f = "ModalBottomSheet.kt", l = {164}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends j implements s9.e {
        final /* synthetic */ SheetState $sheetState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(SheetState sheetState, i9.e<? super AnonymousClass3> eVar) {
            super(2, eVar);
            this.$sheetState = sheetState;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass3(this.$sheetState, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass3) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                SheetState sheetState = this.$sheetState;
                this.label = 1;
                if (sheetState.hide(this) == aVar) {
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

    /* JADX INFO: renamed from: androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$2$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass4 extends t implements s9.c {
        final /* synthetic */ s9.a $onDismissRequest;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(s9.a aVar) {
            super(1);
            this.$onDismissRequest = aVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return r0.f1833a;
        }

        public final void invoke(Throwable th) {
            this.$onDismissRequest.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$ModalBottomSheet$2$1(SheetState sheetState, c0 c0Var, Animatable<Float, AnimationVector1D> animatable, s9.a aVar) {
        super(0);
        this.$sheetState = sheetState;
        this.$scope = c0Var;
        this.$predictiveBackProgress = animatable;
        this.$onDismissRequest = aVar;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1998invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1998invoke() {
        if (this.$sheetState.getCurrentValue() != SheetValue.Expanded || !this.$sheetState.getHasPartiallyExpandedState()) {
            f0.J(this.$scope, null, new AnonymousClass3(this.$sheetState, null), 3).c(new AnonymousClass4(this.$onDismissRequest));
        } else {
            f0.J(this.$scope, null, new AnonymousClass1(this.$predictiveBackProgress, null), 3);
            f0.J(this.$scope, null, new AnonymousClass2(this.$sheetState, null), 3);
        }
    }
}
