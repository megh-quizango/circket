package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import k9.e;
import k9.i;
import k9.j;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PointerMoveDetectorKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2", f = "PointerMoveDetector.kt", l = {41}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ c $onMove;
        final /* synthetic */ PointerEventPass $pointerEventPass;
        final /* synthetic */ PointerInputScope $this_detectMoves;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1", f = "PointerMoveDetector.kt", l = {44}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements s9.e {
            final /* synthetic */ i9.j $currentContext;
            final /* synthetic */ c $onMove;
            final /* synthetic */ PointerEventPass $pointerEventPass;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(i9.j jVar, PointerEventPass pointerEventPass, c cVar, i9.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.$currentContext = jVar;
                this.$pointerEventPass = pointerEventPass;
                this.$onMove = cVar;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentContext, this.$pointerEventPass, this.$onMove, eVar);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // s9.e
            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, i9.e<? super r0> eVar) {
                return ((AnonymousClass1) create(awaitPointerEventScope, eVar)).invokeSuspend(r0.f1833a);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003e -> B:14:0x0041). Please report as a decompilation issue!!! */
            @Override // k9.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    j9.a r0 = j9.a.f2417j
                    int r1 = r7.label
                    r2 = 1
                    if (r1 == 0) goto L1d
                    if (r1 != r2) goto L15
                    java.lang.Object r1 = r7.L$1
                    kotlin.jvm.internal.l0 r1 = (kotlin.jvm.internal.l0) r1
                    java.lang.Object r3 = r7.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r3 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r3
                    com.bumptech.glide.d.p0(r8)
                    goto L41
                L15:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r0)
                    throw r8
                L1d:
                    com.bumptech.glide.d.p0(r8)
                    java.lang.Object r8 = r7.L$0
                    androidx.compose.ui.input.pointer.AwaitPointerEventScope r8 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r8
                    kotlin.jvm.internal.l0 r1 = new kotlin.jvm.internal.l0
                    r1.<init>()
                    r3 = r8
                L2a:
                    i9.j r8 = r7.$currentContext
                    boolean r8 = ea.f0.H(r8)
                    if (r8 == 0) goto La1
                    androidx.compose.ui.input.pointer.PointerEventPass r8 = r7.$pointerEventPass
                    r7.L$0 = r3
                    r7.L$1 = r1
                    r7.label = r2
                    java.lang.Object r8 = r3.awaitPointerEvent(r8, r7)
                    if (r8 != r0) goto L41
                    return r0
                L41:
                    androidx.compose.ui.input.pointer.PointerEvent r8 = (androidx.compose.ui.input.pointer.PointerEvent) r8
                    int r4 = r8.m5357getType7fucELk()
                    androidx.compose.ui.input.pointer.PointerEventType$Companion r5 = androidx.compose.ui.input.pointer.PointerEventType.Companion
                    int r6 = r5.m5370getMove7fucELk()
                    boolean r6 = androidx.compose.ui.input.pointer.PointerEventType.m5364equalsimpl0(r4, r6)
                    if (r6 == 0) goto L55
                    r6 = r2
                    goto L5d
                L55:
                    int r6 = r5.m5368getEnter7fucELk()
                    boolean r6 = androidx.compose.ui.input.pointer.PointerEventType.m5364equalsimpl0(r4, r6)
                L5d:
                    if (r6 == 0) goto L61
                    r4 = r2
                    goto L69
                L61:
                    int r5 = r5.m5369getExit7fucELk()
                    boolean r4 = androidx.compose.ui.input.pointer.PointerEventType.m5364equalsimpl0(r4, r5)
                L69:
                    if (r4 == 0) goto L2a
                    java.util.List r8 = r8.getChanges()
                    java.lang.Object r8 = e9.m0.B(r8)
                    androidx.compose.ui.input.pointer.PointerInputChange r8 = (androidx.compose.ui.input.pointer.PointerInputChange) r8
                    long r4 = r8.m5415getPositionF1C5BW0()
                    androidx.compose.ui.geometry.Offset r8 = androidx.compose.ui.geometry.Offset.m3877boximpl(r4)
                    long r4 = r8.m3898unboximpl()
                    java.lang.Object r6 = r1.f2480j
                    boolean r4 = androidx.compose.ui.geometry.Offset.m3884equalsimpl(r4, r6)
                    if (r4 != 0) goto L8a
                    goto L8b
                L8a:
                    r8 = 0
                L8b:
                    if (r8 == 0) goto L2a
                    s9.c r4 = r7.$onMove
                    long r5 = r8.m3898unboximpl()
                    androidx.compose.ui.geometry.Offset r8 = androidx.compose.ui.geometry.Offset.m3877boximpl(r5)
                    r1.f2480j = r8
                    androidx.compose.ui.geometry.Offset r8 = androidx.compose.ui.geometry.Offset.m3877boximpl(r5)
                    r4.invoke(r8)
                    goto L2a
                La1:
                    d9.r0 r8 = d9.r0.f1833a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.PointerMoveDetectorKt.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, c cVar, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$this_detectMoves = pointerInputScope;
            this.$pointerEventPass = pointerEventPass;
            this.$onMove = cVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass2(this.$this_detectMoves, this.$pointerEventPass, this.$onMove, eVar);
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
                i9.j context = getContext();
                PointerInputScope pointerInputScope = this.$this_detectMoves;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(context, this.$pointerEventPass, this.$onMove, null);
                this.label = 1;
                if (pointerInputScope.awaitPointerEventScope(anonymousClass1, this) == aVar) {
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

    public static final Object detectMoves(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, c cVar, i9.e<? super r0> eVar) throws Throwable {
        Object objB = d.B(new AnonymousClass2(pointerInputScope, pointerEventPass, cVar, null), eVar);
        return objB == j9.a.f2417j ? objB : r0.f1833a;
    }

    public static /* synthetic */ Object detectMoves$default(PointerInputScope pointerInputScope, PointerEventPass pointerEventPass, c cVar, i9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pointerEventPass = PointerEventPass.Initial;
        }
        return detectMoves(pointerInputScope, pointerEventPass, cVar, eVar);
    }
}
