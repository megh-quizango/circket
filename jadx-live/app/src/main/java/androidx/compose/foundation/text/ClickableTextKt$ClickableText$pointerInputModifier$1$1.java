package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.text.TextLayoutResult;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import k9.e;
import k9.j;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1", f = "ClickableText.kt", l = {184}, m = "invokeSuspend")
public final class ClickableTextKt$ClickableText$pointerInputModifier$1$1 extends j implements s9.e {
    final /* synthetic */ c0 $coroutineScope;
    final /* synthetic */ MutableState<TextLayoutResult> $layoutResult;
    final /* synthetic */ c $onClick;
    final /* synthetic */ c $onHover;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1", f = "ClickableText.kt", l = {175}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements s9.e {
        final /* synthetic */ PointerInputScope $$this$pointerInput;
        final /* synthetic */ MutableState<TextLayoutResult> $layoutResult;
        final /* synthetic */ c $onHover;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class C00441 extends t implements c {
            final /* synthetic */ MutableState<TextLayoutResult> $layoutResult;
            final /* synthetic */ c $onHover;
            final /* synthetic */ l0 $previousIndex;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00441(l0 l0Var, c cVar, MutableState<TextLayoutResult> mutableState) {
                super(1);
                this.$previousIndex = l0Var;
                this.$onHover = cVar;
                this.$layoutResult = mutableState;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m1001invokek4lQ0M(((Offset) obj).m3898unboximpl());
                return r0.f1833a;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m1001invokek4lQ0M(long j10) {
                Integer numClickableText_03UYbkw$getOffset = ClickableTextKt.ClickableText_03UYbkw$getOffset(this.$layoutResult, j10);
                if (s.b(this.$previousIndex.f2480j, numClickableText_03UYbkw$getOffset)) {
                    return;
                }
                this.$previousIndex.f2480j = numClickableText_03UYbkw$getOffset;
                this.$onHover.invoke(numClickableText_03UYbkw$getOffset);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PointerInputScope pointerInputScope, c cVar, MutableState<TextLayoutResult> mutableState, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$$this$pointerInput = pointerInputScope;
            this.$onHover = cVar;
            this.$layoutResult = mutableState;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass1(this.$$this$pointerInput, this.$onHover, this.$layoutResult, eVar);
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
                l0 l0Var = new l0();
                PointerInputScope pointerInputScope = this.$$this$pointerInput;
                PointerEventPass pointerEventPass = PointerEventPass.Main;
                C00441 c00441 = new C00441(l0Var, this.$onHover, this.$layoutResult);
                this.label = 1;
                if (PointerMoveDetectorKt.detectMoves(pointerInputScope, pointerEventPass, c00441, this) == aVar) {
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

    /* JADX INFO: renamed from: androidx.compose.foundation.text.ClickableTextKt$ClickableText$pointerInputModifier$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements c {
        final /* synthetic */ MutableState<TextLayoutResult> $layoutResult;
        final /* synthetic */ c $onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(c cVar, MutableState<TextLayoutResult> mutableState) {
            super(1);
            this.$onClick = cVar;
            this.$layoutResult = mutableState;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m1002invokek4lQ0M(((Offset) obj).m3898unboximpl());
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m1002invokek4lQ0M(long j10) {
            Integer numClickableText_03UYbkw$getOffset = ClickableTextKt.ClickableText_03UYbkw$getOffset(this.$layoutResult, j10);
            if (numClickableText_03UYbkw$getOffset != null) {
                this.$onClick.invoke(numClickableText_03UYbkw$getOffset);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickableTextKt$ClickableText$pointerInputModifier$1$1(c0 c0Var, c cVar, MutableState<TextLayoutResult> mutableState, c cVar2, i9.e<? super ClickableTextKt$ClickableText$pointerInputModifier$1$1> eVar) {
        super(2, eVar);
        this.$coroutineScope = c0Var;
        this.$onHover = cVar;
        this.$layoutResult = mutableState;
        this.$onClick = cVar2;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        ClickableTextKt$ClickableText$pointerInputModifier$1$1 clickableTextKt$ClickableText$pointerInputModifier$1$1 = new ClickableTextKt$ClickableText$pointerInputModifier$1$1(this.$coroutineScope, this.$onHover, this.$layoutResult, this.$onClick, eVar);
        clickableTextKt$ClickableText$pointerInputModifier$1$1.L$0 = obj;
        return clickableTextKt$ClickableText$pointerInputModifier$1$1;
    }

    @Override // s9.e
    public final Object invoke(PointerInputScope pointerInputScope, i9.e<? super r0> eVar) {
        return ((ClickableTextKt$ClickableText$pointerInputModifier$1$1) create(pointerInputScope, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            f0.J(this.$coroutineScope, null, new AnonymousClass1(pointerInputScope, this.$onHover, this.$layoutResult, null), 3);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onClick, this.$layoutResult);
            this.label = 1;
            if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, anonymousClass2, this, 7, null) == aVar) {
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
