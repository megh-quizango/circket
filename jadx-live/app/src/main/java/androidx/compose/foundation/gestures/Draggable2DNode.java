package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bumptech.glide.d;
import d9.r0;
import ea.f0;
import j9.a;
import k9.e;
import k9.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class Draggable2DNode extends DragGestureNode {
    public static final int $stable = 8;
    private c onDragStart;
    private f onDragStarted;
    private c onDragStop;
    private f onDragStopped;
    private boolean reverseDirection;
    private boolean startDragImmediately;
    private Draggable2DState state;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.Draggable2DNode$drag$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.Draggable2DNode$drag$2", f = "Draggable2D.kt", l = {TypedValues.CycleType.TYPE_PATH_ROTATE}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ s9.e $forEachDelta;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ Draggable2DNode this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.Draggable2DNode$drag$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements c {
            final /* synthetic */ Drag2DScope $$this$drag;
            final /* synthetic */ Draggable2DNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Drag2DScope drag2DScope, Draggable2DNode draggable2DNode) {
                super(1);
                this.$$this$drag = drag2DScope;
                this.this$0 = draggable2DNode;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((DragEvent.DragDelta) obj);
                return r0.f1833a;
            }

            public final void invoke(DragEvent.DragDelta dragDelta) {
                this.$$this$drag.mo405dragByk4lQ0M(this.this$0.m453reverseIfNeededMKHz9U(dragDelta.m407getDeltaF1C5BW0()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(s9.e eVar, Draggable2DNode draggable2DNode, i9.e<? super AnonymousClass2> eVar2) {
            super(2, eVar2);
            this.$forEachDelta = eVar;
            this.this$0 = draggable2DNode;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$forEachDelta, this.this$0, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(Drag2DScope drag2DScope, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(drag2DScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                Drag2DScope drag2DScope = (Drag2DScope) this.L$0;
                s9.e eVar = this.$forEachDelta;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(drag2DScope, this.this$0);
                this.label = 1;
                if (eVar.invoke(anonymousClass1, this) == aVar) {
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

    public /* synthetic */ Draggable2DNode(Draggable2DState draggable2DState, c cVar, boolean z10, MutableInteractionSource mutableInteractionSource, boolean z11, boolean z12, f fVar, c cVar2, f fVar2, c cVar3, int i10, k kVar) {
        this(draggable2DState, cVar, z10, mutableInteractionSource, z11, z12, (i10 & 64) != 0 ? Draggable2DKt.NoOpOnDragStarted : fVar, (i10 & 128) != 0 ? Draggable2DKt.NoOpOnDragStart : cVar2, (i10 & 256) != 0 ? Draggable2DKt.NoOpOnDragStopped : fVar2, (i10 & 512) != 0 ? Draggable2DKt.NoOpOnDragStop : cVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-AH228Gc, reason: not valid java name */
    public final long m452reverseIfNeededAH228Gc(long j10) {
        return Velocity.m7083timesadjELrA(j10, this.reverseDirection ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m453reverseIfNeededMKHz9U(long j10) {
        return Offset.m3895timestuRUvjQ(j10, this.reverseDirection ? -1.0f : 1.0f);
    }

    public static /* synthetic */ void update$default(Draggable2DNode draggable2DNode, Draggable2DState draggable2DState, c cVar, boolean z10, MutableInteractionSource mutableInteractionSource, boolean z11, boolean z12, f fVar, f fVar2, c cVar2, c cVar3, int i10, Object obj) {
        c cVar4;
        Draggable2DNode draggable2DNode2;
        Draggable2DState draggable2DState2;
        c cVar5;
        boolean z13;
        MutableInteractionSource mutableInteractionSource2;
        boolean z14;
        boolean z15;
        f fVar3 = (i10 & 64) != 0 ? draggable2DNode.onDragStarted : fVar;
        f fVar4 = (i10 & 128) != 0 ? draggable2DNode.onDragStopped : fVar2;
        c cVar6 = (i10 & 256) != 0 ? draggable2DNode.onDragStart : cVar2;
        if ((i10 & 512) != 0) {
            cVar4 = draggable2DNode.onDragStop;
            draggable2DNode2 = draggable2DNode;
            cVar5 = cVar;
            z13 = z10;
            mutableInteractionSource2 = mutableInteractionSource;
            z14 = z11;
            z15 = z12;
            draggable2DState2 = draggable2DState;
        } else {
            cVar4 = cVar3;
            draggable2DNode2 = draggable2DNode;
            draggable2DState2 = draggable2DState;
            cVar5 = cVar;
            z13 = z10;
            mutableInteractionSource2 = mutableInteractionSource;
            z14 = z11;
            z15 = z12;
        }
        draggable2DNode2.update(draggable2DState2, cVar5, z13, mutableInteractionSource2, z14, z15, fVar3, fVar4, cVar6, cVar4);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(s9.e eVar, i9.e<? super r0> eVar2) {
        Object objDrag = this.state.drag(MutatePriority.UserInput, new AnonymousClass2(eVar, this, null), eVar2);
        return objDrag == a.f2417j ? objDrag : r0.f1833a;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public void mo391onDragStartedk4lQ0M(long j10) {
        this.onDragStart.invoke(Offset.m3877boximpl(j10));
        if (!isAttached() || this.onDragStarted == Draggable2DKt.NoOpOnDragStarted) {
            return;
        }
        f0.J(getCoroutineScope(), null, new Draggable2DNode$onDragStarted$1(this, j10, null), 3);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public void mo392onDragStoppedTH1AsA0(long j10) {
        this.onDragStop.invoke(Velocity.m7068boximpl(j10));
        if (!isAttached() || this.onDragStopped == Draggable2DKt.NoOpOnDragStopped) {
            return;
        }
        f0.J(getCoroutineScope(), null, new Draggable2DNode$onDragStopped$1(this, j10, null), 3);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
        return this.startDragImmediately;
    }

    public final void update(Draggable2DState draggable2DState, c cVar, boolean z10, MutableInteractionSource mutableInteractionSource, boolean z11, boolean z12, f fVar, f fVar2, c cVar2, c cVar3) {
        boolean z13;
        boolean z14 = true;
        if (s.b(this.state, draggable2DState)) {
            z13 = false;
        } else {
            this.state = draggable2DState;
            z13 = true;
        }
        if (this.reverseDirection != z12) {
            this.reverseDirection = z12;
        } else {
            z14 = z13;
        }
        this.onDragStarted = fVar;
        this.onDragStopped = fVar2;
        this.onDragStart = cVar2;
        this.onDragStop = cVar3;
        this.startDragImmediately = z11;
        update(cVar, z10, mutableInteractionSource, null, z14);
    }

    public Draggable2DNode(Draggable2DState draggable2DState, c cVar, boolean z10, MutableInteractionSource mutableInteractionSource, boolean z11, boolean z12, f fVar, c cVar2, f fVar2, c cVar3) {
        super(cVar, z10, mutableInteractionSource, null);
        this.state = draggable2DState;
        this.startDragImmediately = z11;
        this.reverseDirection = z12;
        this.onDragStarted = fVar;
        this.onDragStart = cVar2;
        this.onDragStopped = fVar2;
        this.onDragStop = cVar3;
    }
}
