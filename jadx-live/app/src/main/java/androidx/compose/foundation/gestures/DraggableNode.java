package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Velocity;
import com.bumptech.glide.d;
import d9.r0;
import ea.f0;
import j9.a;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class DraggableNode extends DragGestureNode {
    public static final int $stable = 8;
    private f onDragStarted;
    private f onDragStopped;
    private Orientation orientation;
    private boolean reverseDirection;
    private boolean startDragImmediately;
    private DraggableState state;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DraggableNode$drag$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.DraggableNode$drag$2", f = "Draggable.kt", l = {305}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ s9.e $forEachDelta;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DraggableNode this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.DraggableNode$drag$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements c {
            final /* synthetic */ DragScope $$this$drag;
            final /* synthetic */ DraggableNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(DragScope dragScope, DraggableNode draggableNode) {
                super(1);
                this.$$this$drag = dragScope;
                this.this$0 = draggableNode;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((DragEvent.DragDelta) obj);
                return r0.f1833a;
            }

            public final void invoke(DragEvent.DragDelta dragDelta) {
                this.$$this$drag.dragBy(DraggableKt.m457toFloat3MmeM6k(this.this$0.m464reverseIfNeededMKHz9U(dragDelta.m407getDeltaF1C5BW0()), this.this$0.orientation));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(s9.e eVar, DraggableNode draggableNode, i9.e<? super AnonymousClass2> eVar2) {
            super(2, eVar2);
            this.$forEachDelta = eVar;
            this.this$0 = draggableNode;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$forEachDelta, this.this$0, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(DragScope dragScope, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(dragScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                DragScope dragScope = (DragScope) this.L$0;
                s9.e eVar = this.$forEachDelta;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(dragScope, this.this$0);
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

    public DraggableNode(DraggableState draggableState, c cVar, Orientation orientation, boolean z10, MutableInteractionSource mutableInteractionSource, boolean z11, f fVar, f fVar2, boolean z12) {
        super(cVar, z10, mutableInteractionSource, orientation);
        this.state = draggableState;
        this.orientation = orientation;
        this.startDragImmediately = z11;
        this.onDragStarted = fVar;
        this.onDragStopped = fVar2;
        this.reverseDirection = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-AH228Gc, reason: not valid java name */
    public final long m463reverseIfNeededAH228Gc(long j10) {
        return Velocity.m7083timesadjELrA(j10, this.reverseDirection ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m464reverseIfNeededMKHz9U(long j10) {
        return Offset.m3895timestuRUvjQ(j10, this.reverseDirection ? -1.0f : 1.0f);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(s9.e eVar, i9.e<? super r0> eVar2) {
        Object objDrag = this.state.drag(MutatePriority.UserInput, new AnonymousClass2(eVar, this, null), eVar2);
        return objDrag == a.f2417j ? objDrag : r0.f1833a;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public void mo391onDragStartedk4lQ0M(long j10) {
        if (!isAttached() || s.b(this.onDragStarted, DraggableKt.NoOpOnDragStarted)) {
            return;
        }
        f0.J(getCoroutineScope(), null, new DraggableNode$onDragStarted$1(this, j10, null), 3);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public void mo392onDragStoppedTH1AsA0(long j10) {
        if (!isAttached() || s.b(this.onDragStopped, DraggableKt.NoOpOnDragStopped)) {
            return;
        }
        f0.J(getCoroutineScope(), null, new DraggableNode$onDragStopped$1(this, j10, null), 3);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
        return this.startDragImmediately;
    }

    public final void update(DraggableState draggableState, c cVar, Orientation orientation, boolean z10, MutableInteractionSource mutableInteractionSource, boolean z11, f fVar, f fVar2, boolean z12) {
        boolean z13;
        boolean z14 = true;
        if (s.b(this.state, draggableState)) {
            z13 = false;
        } else {
            this.state = draggableState;
            z13 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z13 = true;
        }
        if (this.reverseDirection != z12) {
            this.reverseDirection = z12;
        } else {
            z14 = z13;
        }
        this.onDragStarted = fVar;
        this.onDragStopped = fVar2;
        this.startDragImmediately = z11;
        update(cVar, z10, mutableInteractionSource, orientation, z14);
    }
}
