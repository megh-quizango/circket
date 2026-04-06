package androidx.compose.foundation.gestures;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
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
final class AnchoredDraggableNode<T> extends DragGestureNode {
    private Orientation orientation;
    private OverscrollEffect overscrollEffect;
    private Boolean reverseDirection;
    private boolean startDragImmediately;
    private AnchoredDraggableState<T> state;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2", f = "AnchoredDraggable.kt", l = {251}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements f {
        final /* synthetic */ s9.e $forEachDelta;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AnchoredDraggableNode<T> this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class AnonymousClass1 extends t implements c {
            final /* synthetic */ AnchoredDragScope $$this$anchoredDrag;
            final /* synthetic */ AnchoredDraggableNode<T> this$0;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C00191 extends t implements c {
                final /* synthetic */ AnchoredDragScope $$this$anchoredDrag;
                final /* synthetic */ AnchoredDraggableNode<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00191(AnchoredDraggableNode<T> anchoredDraggableNode, AnchoredDragScope anchoredDragScope) {
                    super(1);
                    this.this$0 = anchoredDraggableNode;
                    this.$$this$anchoredDrag = anchoredDragScope;
                }

                @Override // s9.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return Offset.m3877boximpl(m393invokeMKHz9U(((Offset) obj).m3898unboximpl()));
                }

                /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
                public final long m393invokeMKHz9U(long j10) {
                    float fNewOffsetForDelta$foundation_release = ((AnchoredDraggableNode) this.this$0).state.newOffsetForDelta$foundation_release(this.this$0.m388toFloatk4lQ0M(j10));
                    AnchoredDraggableNode<T> anchoredDraggableNode = this.this$0;
                    long jM389toOffsettuRUvjQ = anchoredDraggableNode.m389toOffsettuRUvjQ(fNewOffsetForDelta$foundation_release - ((AnchoredDraggableNode) anchoredDraggableNode).state.requireOffset());
                    AnchoredDragScope.dragTo$default(this.$$this$anchoredDrag, fNewOffsetForDelta$foundation_release, 0.0f, 2, null);
                    return jM389toOffsettuRUvjQ;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AnchoredDraggableNode<T> anchoredDraggableNode, AnchoredDragScope anchoredDragScope) {
                super(1);
                this.this$0 = anchoredDraggableNode;
                this.$$this$anchoredDrag = anchoredDragScope;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((DragEvent.DragDelta) obj);
                return r0.f1833a;
            }

            public final void invoke(DragEvent.DragDelta dragDelta) {
                if (((AnchoredDraggableNode) this.this$0).overscrollEffect != null) {
                    OverscrollEffect overscrollEffect = ((AnchoredDraggableNode) this.this$0).overscrollEffect;
                    s.d(overscrollEffect);
                    overscrollEffect.mo214applyToScrollRhakbz0(this.this$0.m386reverseIfNeededMKHz9U(dragDelta.m407getDeltaF1C5BW0()), NestedScrollSource.Companion.m5306getUserInputWNlRxjI(), new C00191(this.this$0, this.$$this$anchoredDrag));
                } else {
                    AnchoredDragScope anchoredDragScope = this.$$this$anchoredDrag;
                    AnchoredDraggableState anchoredDraggableState = ((AnchoredDraggableNode) this.this$0).state;
                    AnchoredDraggableNode<T> anchoredDraggableNode = this.this$0;
                    AnchoredDragScope.dragTo$default(anchoredDragScope, anchoredDraggableState.newOffsetForDelta$foundation_release(anchoredDraggableNode.m388toFloatk4lQ0M(anchoredDraggableNode.m386reverseIfNeededMKHz9U(dragDelta.m407getDeltaF1C5BW0()))), 0.0f, 2, null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(s9.e eVar, AnchoredDraggableNode<T> anchoredDraggableNode, i9.e<? super AnonymousClass2> eVar2) {
            super(3, eVar2);
            this.$forEachDelta = eVar;
            this.this$0 = anchoredDraggableNode;
        }

        @Override // s9.f
        public final Object invoke(AnchoredDragScope anchoredDragScope, DraggableAnchors<T> draggableAnchors, i9.e<? super r0> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$forEachDelta, this.this$0, eVar);
            anonymousClass2.L$0 = anchoredDragScope;
            return anonymousClass2.invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.L$0;
                s9.e eVar = this.$forEachDelta;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, anchoredDragScope);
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

    public AnchoredDraggableNode(AnchoredDraggableState<T> anchoredDraggableState, Orientation orientation, boolean z10, Boolean bool, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, boolean z11) {
        super(AnchoredDraggableKt.AlwaysDrag, z10, mutableInteractionSource, orientation);
        this.state = anchoredDraggableState;
        this.orientation = orientation;
        this.reverseDirection = bool;
        this.overscrollEffect = overscrollEffect;
        this.startDragImmediately = z11;
    }

    private final boolean isReverseDirection() {
        Boolean bool = this.reverseDirection;
        if (bool == null) {
            return DelegatableNodeKt.requireLayoutDirection(this) == LayoutDirection.Rtl && this.orientation == Orientation.Horizontal;
        }
        s.d(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-AH228Gc, reason: not valid java name */
    public final long m385reverseIfNeededAH228Gc(long j10) {
        return Velocity.m7083timesadjELrA(j10, isReverseDirection() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m386reverseIfNeededMKHz9U(long j10) {
        return Offset.m3895timestuRUvjQ(j10, isReverseDirection() ? -1.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toFloat-TH1AsA0, reason: not valid java name */
    public final float m387toFloatTH1AsA0(long j10) {
        return this.orientation == Orientation.Vertical ? Velocity.m7078getYimpl(j10) : Velocity.m7077getXimpl(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m388toFloatk4lQ0M(long j10) {
        return this.orientation == Orientation.Vertical ? Offset.m3889getYimpl(j10) : Offset.m3888getXimpl(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m389toOffsettuRUvjQ(float f) {
        Orientation orientation = this.orientation;
        float f8 = orientation == Orientation.Horizontal ? f : 0.0f;
        if (orientation != Orientation.Vertical) {
            f = 0.0f;
        }
        return OffsetKt.Offset(f8, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: toVelocity-adjELrA, reason: not valid java name */
    public final long m390toVelocityadjELrA(float f) {
        Orientation orientation = this.orientation;
        float f8 = orientation == Orientation.Horizontal ? f : 0.0f;
        if (orientation != Orientation.Vertical) {
            f = 0.0f;
        }
        return VelocityKt.Velocity(f8, f);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(s9.e eVar, i9.e<? super r0> eVar2) {
        Object objAnchoredDrag$default = AnchoredDraggableState.anchoredDrag$default(this.state, null, new AnonymousClass2(eVar, this, null), eVar2, 1, null);
        return objAnchoredDrag$default == a.f2417j ? objAnchoredDrag$default : r0.f1833a;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M, reason: not valid java name */
    public void mo391onDragStartedk4lQ0M(long j10) {
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0, reason: not valid java name */
    public void mo392onDragStoppedTH1AsA0(long j10) {
        if (isAttached()) {
            f0.J(getCoroutineScope(), null, new AnchoredDraggableNode$onDragStopped$1(this, j10, null), 3);
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
        return this.startDragImmediately;
    }

    public final void update(AnchoredDraggableState<T> anchoredDraggableState, Orientation orientation, boolean z10, Boolean bool, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, boolean z11) {
        boolean z12;
        boolean z13 = true;
        if (s.b(this.state, anchoredDraggableState)) {
            z12 = false;
        } else {
            this.state = anchoredDraggableState;
            z12 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z12 = true;
        }
        if (s.b(this.reverseDirection, bool)) {
            z13 = z12;
        } else {
            this.reverseDirection = bool;
        }
        this.startDragImmediately = z11;
        this.overscrollEffect = overscrollEffect;
        DragGestureNode.update$default(this, null, z10, mutableInteractionSource, orientation, z13, 1, null);
    }
}
