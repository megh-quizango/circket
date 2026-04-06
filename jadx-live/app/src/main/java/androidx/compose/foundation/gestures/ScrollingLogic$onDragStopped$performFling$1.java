package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import d9.r0;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", f = "Scrollable.kt", l = {745, 748, 751}, m = "invokeSuspend")
public final class ScrollingLogic$onDragStopped$performFling$1 extends j implements s9.e {
    /* synthetic */ long J$0;
    long J$1;
    int label;
    final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$onDragStopped$performFling$1(ScrollingLogic scrollingLogic, i9.e<? super ScrollingLogic$onDragStopped$performFling$1> eVar) {
        super(2, eVar);
        this.this$0 = scrollingLogic;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new ScrollingLogic$onDragStopped$performFling$1(this.this$0, eVar);
        scrollingLogic$onDragStopped$performFling$1.J$0 = ((Velocity) obj).m7086unboximpl();
        return scrollingLogic$onDragStopped$performFling$1;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m512invokesFctU(((Velocity) obj).m7086unboximpl(), (i9.e) obj2);
    }

    /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
    public final Object m512invokesFctU(long j10, i9.e<? super Velocity> eVar) {
        return ((ScrollingLogic$onDragStopped$performFling$1) create(Velocity.m7068boximpl(j10), eVar)).invokeSuspend(r0.f1833a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
    
        if (r0 != r6) goto L23;
     */
    @Override // k9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            j9.a r6 = j9.a.f2417j
            int r0 = r13.label
            r1 = 3
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L33
            if (r0 == r3) goto L2c
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1b
            long r0 = r13.J$1
            long r2 = r13.J$0
            com.bumptech.glide.d.p0(r14)
            r7 = r2
            r3 = r0
            r0 = r14
            goto L86
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L23:
            long r2 = r13.J$1
            long r7 = r13.J$0
            com.bumptech.glide.d.p0(r14)
            r0 = r14
            goto L66
        L2c:
            long r3 = r13.J$0
            com.bumptech.glide.d.p0(r14)
            r0 = r14
            goto L4a
        L33:
            com.bumptech.glide.d.p0(r14)
            long r7 = r13.J$0
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r13.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = androidx.compose.foundation.gestures.ScrollingLogic.access$getNestedScrollDispatcher$p(r0)
            r13.J$0 = r7
            r13.label = r3
            java.lang.Object r0 = r0.m5289dispatchPreFlingQWom1Mo(r7, r13)
            if (r0 != r6) goto L49
            goto L85
        L49:
            r3 = r7
        L4a:
            androidx.compose.ui.unit.Velocity r0 = (androidx.compose.ui.unit.Velocity) r0
            long r7 = r0.m7086unboximpl()
            long r7 = androidx.compose.ui.unit.Velocity.m7080minusAH228Gc(r3, r7)
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r13.this$0
            r13.J$0 = r3
            r13.J$1 = r7
            r13.label = r2
            java.lang.Object r0 = r0.m505doFlingAnimationQWom1Mo(r7, r13)
            if (r0 != r6) goto L63
            goto L85
        L63:
            r11 = r7
            r7 = r3
            r2 = r11
        L66:
            androidx.compose.ui.unit.Velocity r0 = (androidx.compose.ui.unit.Velocity) r0
            long r9 = r0.m7086unboximpl()
            androidx.compose.foundation.gestures.ScrollingLogic r0 = r13.this$0
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = androidx.compose.foundation.gestures.ScrollingLogic.access$getNestedScrollDispatcher$p(r0)
            long r2 = androidx.compose.ui.unit.Velocity.m7080minusAH228Gc(r2, r9)
            r13.J$0 = r7
            r13.J$1 = r9
            r13.label = r1
            r5 = r13
            r1 = r2
            r3 = r9
            java.lang.Object r0 = r0.m5287dispatchPostFlingRZ2iAVY(r1, r3, r5)
            if (r0 != r6) goto L86
        L85:
            return r6
        L86:
            androidx.compose.ui.unit.Velocity r0 = (androidx.compose.ui.unit.Velocity) r0
            long r0 = r0.m7086unboximpl()
            long r0 = androidx.compose.ui.unit.Velocity.m7080minusAH228Gc(r3, r0)
            long r0 = androidx.compose.ui.unit.Velocity.m7080minusAH228Gc(r7, r0)
            androidx.compose.ui.unit.Velocity r0 = androidx.compose.ui.unit.Velocity.m7068boximpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
