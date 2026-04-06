package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.draganddrop.DragAndDropModifierNode;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.bumptech.glide.d;
import d9.r0;
import j9.a;
import k9.j;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@ExperimentalFoundationApi
public final class DragAndDropSourceNode extends DelegatingNode implements LayoutAwareModifierNode {
    public static final int $stable = 8;
    private e dragAndDropSourceHandler;
    private c drawDragDecoration;
    private long size = IntSize.Companion.m7015getZeroYbymL2g();

    /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1", f = "DragAndDropSource.kt", l = {113}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements e {
        final /* synthetic */ DragAndDropModifierNode $dragAndDropModifierNode;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.DragAndDropSourceNode$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class C00171 implements DragAndDropSourceScope, PointerInputScope {
            private final /* synthetic */ PointerInputScope $$delegate_0;
            final /* synthetic */ DragAndDropModifierNode $dragAndDropModifierNode;
            final /* synthetic */ DragAndDropSourceNode this$0;

            public C00171(PointerInputScope pointerInputScope, DragAndDropModifierNode dragAndDropModifierNode, DragAndDropSourceNode dragAndDropSourceNode) {
                this.$dragAndDropModifierNode = dragAndDropModifierNode;
                this.this$0 = dragAndDropSourceNode;
                this.$$delegate_0 = pointerInputScope;
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public <R> Object awaitPointerEventScope(e eVar, i9.e<? super R> eVar2) {
                return this.$$delegate_0.awaitPointerEventScope(eVar, eVar2);
            }

            @Override // androidx.compose.ui.unit.Density
            public float getDensity() {
                return this.$$delegate_0.getDensity();
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
            public long mo365getExtendedTouchPaddingNHjbRc() {
                return this.$$delegate_0.mo365getExtendedTouchPaddingNHjbRc();
            }

            @Override // androidx.compose.ui.unit.FontScaling
            public float getFontScale() {
                return this.$$delegate_0.getFontScale();
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public boolean getInterceptOutOfBoundsChildEvents() {
                return this.$$delegate_0.getInterceptOutOfBoundsChildEvents();
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
            public long mo366getSizeYbymL2g() {
                return this.$$delegate_0.mo366getSizeYbymL2g();
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public ViewConfiguration getViewConfiguration() {
                return this.$$delegate_0.getViewConfiguration();
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
            public int mo367roundToPxR2X_6o(long j10) {
                return this.$$delegate_0.mo367roundToPxR2X_6o(j10);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
            public int mo368roundToPx0680j_4(float f) {
                return this.$$delegate_0.mo368roundToPx0680j_4(f);
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputScope
            public void setInterceptOutOfBoundsChildEvents(boolean z10) {
                this.$$delegate_0.setInterceptOutOfBoundsChildEvents(z10);
            }

            @Override // androidx.compose.foundation.draganddrop.DragAndDropSourceScope
            public void startTransfer(DragAndDropTransferData dragAndDropTransferData) {
                this.$dragAndDropModifierNode.mo3637drag12SF9DM(dragAndDropTransferData, IntSizeKt.m7022toSizeozmzZPI(mo366getSizeYbymL2g()), this.this$0.getDrawDragDecoration());
            }

            @Override // androidx.compose.ui.unit.FontScaling
            @Stable
            /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
            public float mo369toDpGaN1DYA(long j10) {
                return this.$$delegate_0.mo369toDpGaN1DYA(j10);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
            public float mo370toDpu2uoSUM(float f) {
                return this.$$delegate_0.mo370toDpu2uoSUM(f);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
            public long mo372toDpSizekrfVVM(long j10) {
                return this.$$delegate_0.mo372toDpSizekrfVVM(j10);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
            public float mo373toPxR2X_6o(long j10) {
                return this.$$delegate_0.mo373toPxR2X_6o(j10);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
            public float mo374toPx0680j_4(float f) {
                return this.$$delegate_0.mo374toPx0680j_4(f);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            public Rect toRect(DpRect dpRect) {
                return this.$$delegate_0.toRect(dpRect);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
            public long mo375toSizeXkaWNTQ(long j10) {
                return this.$$delegate_0.mo375toSizeXkaWNTQ(j10);
            }

            @Override // androidx.compose.ui.unit.FontScaling
            @Stable
            /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
            public long mo376toSp0xMU5do(float f) {
                return this.$$delegate_0.mo376toSp0xMU5do(f);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
            public long mo377toSpkPz2Gy4(float f) {
                return this.$$delegate_0.mo377toSpkPz2Gy4(f);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
            public float mo371toDpu2uoSUM(int i10) {
                return this.$$delegate_0.mo371toDpu2uoSUM(i10);
            }

            @Override // androidx.compose.ui.unit.Density
            @Stable
            /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
            public long mo378toSpkPz2Gy4(int i10) {
                return this.$$delegate_0.mo378toSpkPz2Gy4(i10);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DragAndDropModifierNode dragAndDropModifierNode, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$dragAndDropModifierNode = dragAndDropModifierNode;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = DragAndDropSourceNode.this.new AnonymousClass1(this.$dragAndDropModifierNode, eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // s9.e
        public final Object invoke(PointerInputScope pointerInputScope, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(pointerInputScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
                e dragAndDropSourceHandler = DragAndDropSourceNode.this.getDragAndDropSourceHandler();
                C00171 c00171 = new C00171(pointerInputScope, this.$dragAndDropModifierNode, DragAndDropSourceNode.this);
                this.label = 1;
                if (dragAndDropSourceHandler.invoke(c00171, this) == aVar) {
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

    public DragAndDropSourceNode(c cVar, e eVar) {
        this.drawDragDecoration = cVar;
        this.dragAndDropSourceHandler = eVar;
        delegate(SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(new AnonymousClass1((DragAndDropModifierNode) delegate(DragAndDropNodeKt.DragAndDropModifierNode()), null)));
    }

    public final e getDragAndDropSourceHandler() {
        return this.dragAndDropSourceHandler;
    }

    public final c getDrawDragDecoration() {
        return this.drawDragDecoration;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI, reason: not valid java name */
    public void mo364onRemeasuredozmzZPI(long j10) {
        this.size = j10;
    }

    public final void setDragAndDropSourceHandler(e eVar) {
        this.dragAndDropSourceHandler = eVar;
    }

    public final void setDrawDragDecoration(c cVar) {
        this.drawDragDecoration = cVar;
    }
}
