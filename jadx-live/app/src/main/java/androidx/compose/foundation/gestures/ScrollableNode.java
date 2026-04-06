package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.animation.SplineBasedDecayKt;
import androidx.compose.foundation.FocusedBoundsObserverNode;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusTargetModifierNodeKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import j9.a;
import java.util.List;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ScrollableNode extends DragGestureNode implements ObserverModifierNode, CompositionLocalConsumerModifierNode, FocusPropertiesModifierNode, KeyInputModifierNode, SemanticsModifierNode {
    private final ContentInViewNode contentInViewNode;
    private final DefaultFlingBehavior defaultFlingBehavior;
    private FlingBehavior flingBehavior;
    private final ScrollableNestedScrollConnection nestedScrollConnection;
    private final NestedScrollDispatcher nestedScrollDispatcher;
    private OverscrollEffect overscrollEffect;
    private e scrollByAction;
    private e scrollByOffsetAction;
    private ScrollConfig scrollConfig;
    private final ScrollableContainerNode scrollableContainerNode;
    private final ScrollingLogic scrollingLogic;
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        public AnonymousClass1() {
            super(1);
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LayoutCoordinates) obj);
            return r0.f1833a;
        }

        public final void invoke(LayoutCoordinates layoutCoordinates) {
            ScrollableNode.this.contentInViewNode.onFocusBoundsChanged(layoutCoordinates);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C03361 extends t implements e {

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @k9.e(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", f = "Scrollable.kt", l = {522}, m = "invokeSuspend")
        public static final class C00251 extends j implements e {
            final /* synthetic */ float $x;
            final /* synthetic */ float $y;
            int label;
            final /* synthetic */ ScrollableNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00251(ScrollableNode scrollableNode, float f, float f8, i9.e<? super C00251> eVar) {
                super(2, eVar);
                this.this$0 = scrollableNode;
                this.$x = f;
                this.$y = f8;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new C00251(this.this$0, this.$x, this.$y, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((C00251) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                a aVar = a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    ScrollingLogic scrollingLogic = this.this$0.scrollingLogic;
                    long jOffset = OffsetKt.Offset(this.$x, this.$y);
                    this.label = 1;
                    if (ScrollableKt.m492semanticsScrollByd4ec7I(scrollingLogic, jOffset, this) == aVar) {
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

        public C03361() {
            super(2);
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
        }

        public final Boolean invoke(float f, float f8) {
            f0.J(ScrollableNode.this.getCoroutineScope(), null, new C00251(ScrollableNode.this, f, f8, null), 3);
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", l = {527}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements e {
        /* synthetic */ long J$0;
        int label;

        public AnonymousClass2(i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = ScrollableNode.this.new AnonymousClass2(eVar);
            anonymousClass2.J$0 = ((Offset) obj).m3898unboximpl();
            return anonymousClass2;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m496invoke3MmeM6k(((Offset) obj).m3898unboximpl(), (i9.e) obj2);
        }

        /* JADX INFO: renamed from: invoke-3MmeM6k, reason: not valid java name */
        public final Object m496invoke3MmeM6k(long j10, i9.e<? super Offset> eVar) {
            return ((AnonymousClass2) create(Offset.m3877boximpl(j10), eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
                return obj;
            }
            d.p0(obj);
            long j10 = this.J$0;
            ScrollingLogic scrollingLogic = ScrollableNode.this.scrollingLogic;
            this.label = 1;
            Object objM492semanticsScrollByd4ec7I = ScrollableKt.m492semanticsScrollByd4ec7I(scrollingLogic, j10, this);
            return objM492semanticsScrollByd4ec7I == aVar ? aVar : objM492semanticsScrollByd4ec7I;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ScrollableNode$updateDefaultFlingBehavior$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C03371 extends t implements s9.a {
        public C03371() {
            super(0);
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m497invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m497invoke() {
            ScrollableNode.this.defaultFlingBehavior.setFlingDecay(SplineBasedDecayKt.splineBasedDecay((Density) CompositionLocalConsumerModifierNodeKt.currentValueOf(ScrollableNode.this, CompositionLocalsKt.getLocalDensity())));
        }
    }

    public ScrollableNode(ScrollableState scrollableState, OverscrollEffect overscrollEffect, FlingBehavior flingBehavior, Orientation orientation, boolean z10, boolean z11, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec) {
        super(ScrollableKt.CanDragCalculation, z10, mutableInteractionSource, orientation);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
        this.nestedScrollDispatcher = nestedScrollDispatcher;
        this.scrollableContainerNode = (ScrollableContainerNode) delegate(new ScrollableContainerNode(z10));
        DefaultFlingBehavior defaultFlingBehavior = new DefaultFlingBehavior(SplineBasedDecayKt.splineBasedDecay(ScrollableKt.UnityDensity), null, 2, null);
        this.defaultFlingBehavior = defaultFlingBehavior;
        OverscrollEffect overscrollEffect2 = this.overscrollEffect;
        FlingBehavior flingBehavior2 = this.flingBehavior;
        ScrollingLogic scrollingLogic = new ScrollingLogic(scrollableState, overscrollEffect2, flingBehavior2 == null ? defaultFlingBehavior : flingBehavior2, orientation, z11, nestedScrollDispatcher);
        this.scrollingLogic = scrollingLogic;
        ScrollableNestedScrollConnection scrollableNestedScrollConnection = new ScrollableNestedScrollConnection(scrollingLogic, z10);
        this.nestedScrollConnection = scrollableNestedScrollConnection;
        ContentInViewNode contentInViewNode = (ContentInViewNode) delegate(new ContentInViewNode(orientation, scrollingLogic, z11, bringIntoViewSpec));
        this.contentInViewNode = contentInViewNode;
        delegate(NestedScrollNodeKt.nestedScrollModifierNode(scrollableNestedScrollConnection, nestedScrollDispatcher));
        delegate(FocusTargetModifierNodeKt.FocusTargetModifierNode());
        delegate(new BringIntoViewResponderNode(contentInViewNode));
        delegate(new FocusedBoundsObserverNode(new AnonymousClass1()));
    }

    private final void clearScrollSemanticsActions() {
        this.scrollByAction = null;
        this.scrollByOffsetAction = null;
    }

    /* JADX INFO: renamed from: processMouseWheelEvent-O0kMr_c, reason: not valid java name */
    private final void m495processMouseWheelEventO0kMr_c(PointerEvent pointerEvent, long j10) {
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (changes.get(i10).isConsumed()) {
                return;
            }
        }
        ScrollConfig scrollConfig = this.scrollConfig;
        s.d(scrollConfig);
        f0.J(getCoroutineScope(), null, new ScrollableNode$processMouseWheelEvent$2$1(this, scrollConfig.mo395calculateMouseWheelScroll8xgXZGE(DelegatableNodeKt.requireDensity(this), pointerEvent, j10), null), 3);
        List<PointerInputChange> changes2 = pointerEvent.getChanges();
        int size2 = changes2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            changes2.get(i11).consume();
        }
    }

    private final void setScrollSemanticsActions() {
        this.scrollByAction = new C03361();
        this.scrollByOffsetAction = new AnonymousClass2(null);
    }

    private final void updateDefaultFlingBehavior() {
        ObserverModifierNodeKt.observeReads(this, new C03371());
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public void applyFocusProperties(FocusProperties focusProperties) {
        focusProperties.setCanFocus(false);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        if (getEnabled() && (this.scrollByAction == null || this.scrollByOffsetAction == null)) {
            setScrollSemanticsActions();
        }
        e eVar = this.scrollByAction;
        if (eVar != null) {
            SemanticsPropertiesKt.scrollBy$default(semanticsPropertyReceiver, null, eVar, 1, null);
        }
        e eVar2 = this.scrollByOffsetAction;
        if (eVar2 != null) {
            SemanticsPropertiesKt.scrollByOffset(semanticsPropertyReceiver, eVar2);
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(e eVar, i9.e<? super r0> eVar2) {
        ScrollingLogic scrollingLogic = this.scrollingLogic;
        Object objScroll = scrollingLogic.scroll(MutatePriority.UserInput, new ScrollableNode$drag$2$1(eVar, scrollingLogic, null), eVar2);
        return objScroll == a.f2417j ? objScroll : r0.f1833a;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        updateDefaultFlingBehavior();
        this.scrollConfig = AndroidScrollable_androidKt.platformScrollConfig(this);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStarted-k-4lQ0M */
    public void mo391onDragStartedk4lQ0M(long j10) {
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* JADX INFO: renamed from: onDragStopped-TH1AsA0 */
    public void mo392onDragStoppedTH1AsA0(long j10) {
        f0.J(this.nestedScrollDispatcher.getCoroutineScope(), null, new ScrollableNode$onDragStopped$1(this, j10, null), 3);
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: onKeyEvent-ZmokQxo */
    public boolean mo204onKeyEventZmokQxo(KeyEvent keyEvent) {
        long jOffset;
        if (!getEnabled()) {
            return false;
        }
        long jM5269getKeyZmokQxo = KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent);
        Key.Companion companion = Key.Companion;
        if ((!Key.m4961equalsimpl0(jM5269getKeyZmokQxo, companion.m5149getPageDownEK5gGoQ()) && !Key.m4961equalsimpl0(KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent), companion.m5150getPageUpEK5gGoQ())) || !KeyEventType.m5262equalsimpl0(KeyEvent_androidKt.m5270getTypeZmokQxo(keyEvent), KeyEventType.Companion.m5266getKeyDownCS__XNY()) || KeyEvent_androidKt.m5273isCtrlPressedZmokQxo(keyEvent)) {
            return false;
        }
        if (this.scrollingLogic.isVertical()) {
            int iM7009getHeightimpl = IntSize.m7009getHeightimpl(this.contentInViewNode.m402getViewportSizeYbymL2g$foundation_release());
            jOffset = OffsetKt.Offset(0.0f, Key.m4961equalsimpl0(KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent), companion.m5150getPageUpEK5gGoQ()) ? iM7009getHeightimpl : -iM7009getHeightimpl);
        } else {
            int iM7010getWidthimpl = IntSize.m7010getWidthimpl(this.contentInViewNode.m402getViewportSizeYbymL2g$foundation_release());
            jOffset = OffsetKt.Offset(Key.m4961equalsimpl0(KeyEvent_androidKt.m5269getKeyZmokQxo(keyEvent), companion.m5150getPageUpEK5gGoQ()) ? iM7010getWidthimpl : -iM7010getWidthimpl, 0.0f);
        }
        f0.J(getCoroutineScope(), null, new ScrollableNode$onKeyEvent$1(this, jOffset, null), 3);
        return true;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
        updateDefaultFlingBehavior();
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.ui.node.PointerInputModifierNode
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo205onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j10) {
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            if (((Boolean) getCanDrag().invoke(changes.get(i10))).booleanValue()) {
                super.mo205onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j10);
                break;
            }
            i10++;
        }
        if (pointerEventPass == PointerEventPass.Main && PointerEventType.m5364equalsimpl0(pointerEvent.m5357getType7fucELk(), PointerEventType.Companion.m5373getScroll7fucELk())) {
            m495processMouseWheelEventO0kMr_c(pointerEvent, j10);
        }
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* JADX INFO: renamed from: onPreKeyEvent-ZmokQxo */
    public boolean mo206onPreKeyEventZmokQxo(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public boolean startDragImmediately() {
        return this.scrollingLogic.shouldScrollImmediately();
    }

    public final void update(ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z10, boolean z11, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec) {
        boolean z12;
        if (getEnabled() != z10) {
            this.nestedScrollConnection.setEnabled(z10);
            this.scrollableContainerNode.update(z10);
            z12 = true;
        } else {
            z12 = false;
        }
        boolean z13 = z12;
        boolean zUpdate = this.scrollingLogic.update(scrollableState, orientation, overscrollEffect, z11, flingBehavior == null ? this.defaultFlingBehavior : flingBehavior, this.nestedScrollDispatcher);
        this.contentInViewNode.update(orientation, z11, bringIntoViewSpec);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        update(ScrollableKt.CanDragCalculation, z10, mutableInteractionSource, this.scrollingLogic.isVertical() ? Orientation.Vertical : Orientation.Horizontal, zUpdate);
        if (z13) {
            clearScrollSemanticsActions();
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
    }
}
