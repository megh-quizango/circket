package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import j9.a;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1", f = "AnchoredDraggable.kt", l = {275, 277}, m = "invokeSuspend")
public final class AnchoredDraggableNode$onDragStopped$1 extends j implements s9.e {
    final /* synthetic */ long $velocity;
    Object L$0;
    int label;
    final /* synthetic */ AnchoredDraggableNode<T> this$0;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1", f = "AnchoredDraggable.kt", l = {280}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements s9.e {
        /* synthetic */ long J$0;
        Object L$0;
        int label;
        final /* synthetic */ AnchoredDraggableNode<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnchoredDraggableNode<T> anchoredDraggableNode, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.this$0 = anchoredDraggableNode;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, eVar);
            anonymousClass1.J$0 = ((Velocity) obj).m7086unboximpl();
            return anonymousClass1;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m394invokesFctU(((Velocity) obj).m7086unboximpl(), (i9.e) obj2);
        }

        /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
        public final Object m394invokesFctU(long j10, i9.e<? super Velocity> eVar) {
            return ((AnonymousClass1) create(Velocity.m7068boximpl(j10), eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            AnchoredDraggableNode anchoredDraggableNode;
            long j10;
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                long j11 = this.J$0;
                AnchoredDraggableNode anchoredDraggableNode2 = this.this$0;
                AnchoredDraggableState anchoredDraggableState = anchoredDraggableNode2.state;
                float fM387toFloatTH1AsA0 = this.this$0.m387toFloatTH1AsA0(j11);
                this.L$0 = anchoredDraggableNode2;
                this.J$0 = j11;
                this.label = 1;
                Object obj2 = anchoredDraggableState.settle(fM387toFloatTH1AsA0, this);
                if (obj2 == aVar) {
                    return aVar;
                }
                anchoredDraggableNode = anchoredDraggableNode2;
                obj = obj2;
                j10 = j11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.J$0;
                anchoredDraggableNode = (AnchoredDraggableNode) this.L$0;
                d.p0(obj);
            }
            long jM390toVelocityadjELrA = anchoredDraggableNode.m390toVelocityadjELrA(((Number) obj).floatValue());
            float fRequireOffset = ((AnchoredDraggableNode) this.this$0).state.requireOffset();
            float fMinAnchor = ((AnchoredDraggableNode) this.this$0).state.getAnchors().minAnchor();
            if (fRequireOffset >= ((AnchoredDraggableNode) this.this$0).state.getAnchors().maxAnchor() || fRequireOffset <= fMinAnchor) {
                j10 = jM390toVelocityadjELrA;
            }
            return Velocity.m7068boximpl(j10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableNode$onDragStopped$1(AnchoredDraggableNode<T> anchoredDraggableNode, long j10, i9.e<? super AnchoredDraggableNode$onDragStopped$1> eVar) {
        super(2, eVar);
        this.this$0 = anchoredDraggableNode;
        this.$velocity = j10;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new AnchoredDraggableNode$onDragStopped$1(this.this$0, this.$velocity, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((AnchoredDraggableNode$onDragStopped$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
    
        if (r8.mo213applyToFlingBMRW4eQ(r3, r1, r7) == r0) goto L19;
     */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            com.bumptech.glide.d.p0(r8)
            goto L76
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            java.lang.Object r0 = r7.L$0
            androidx.compose.foundation.gestures.AnchoredDraggableNode r0 = (androidx.compose.foundation.gestures.AnchoredDraggableNode) r0
            com.bumptech.glide.d.p0(r8)
            goto L4a
        L20:
            com.bumptech.glide.d.p0(r8)
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r8 = r7.this$0
            androidx.compose.foundation.OverscrollEffect r8 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getOverscrollEffect$p(r8)
            if (r8 != 0) goto L54
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r8 = r7.this$0
            androidx.compose.foundation.gestures.AnchoredDraggableState r1 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getState$p(r8)
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r2 = r7.this$0
            long r4 = r7.$velocity
            long r4 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m379access$reverseIfNeededAH228Gc(r2, r4)
            float r2 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m381access$toFloatTH1AsA0(r2, r4)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r1 = r1.settle(r2, r7)
            if (r1 != r0) goto L48
            goto L75
        L48:
            r0 = r8
            r8 = r1
        L4a:
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            androidx.compose.foundation.gestures.AnchoredDraggableNode.m384access$toVelocityadjELrA(r0, r8)
            goto L76
        L54:
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r8 = r7.this$0
            androidx.compose.foundation.OverscrollEffect r8 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getOverscrollEffect$p(r8)
            kotlin.jvm.internal.s.d(r8)
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r1 = r7.this$0
            long r3 = r7.$velocity
            long r3 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m379access$reverseIfNeededAH228Gc(r1, r3)
            androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1 r1 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1
            androidx.compose.foundation.gestures.AnchoredDraggableNode<T> r5 = r7.this$0
            r6 = 0
            r1.<init>(r5, r6)
            r7.label = r2
            java.lang.Object r8 = r8.mo213applyToFlingBMRW4eQ(r3, r1, r7)
            if (r8 != r0) goto L76
        L75:
            return r0
        L76:
            d9.r0 r8 = d9.r0.f1833a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
