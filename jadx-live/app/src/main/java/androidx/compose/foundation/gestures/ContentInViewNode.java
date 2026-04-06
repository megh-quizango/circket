package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.relocation.BringIntoViewResponder;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.bumptech.glide.d;
import d9.o;
import d9.r0;
import d9.u;
import ea.b0;
import ea.c0;
import ea.d0;
import ea.f0;
import ea.i;
import ea.i1;
import ea.k;
import j9.f;
import java.util.concurrent.CancellationException;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ContentInViewNode extends Modifier.Node implements BringIntoViewResponder, LayoutAwareModifierNode, CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private BringIntoViewSpec bringIntoViewSpec;
    private LayoutCoordinates focusedChild;
    private Rect focusedChildBoundsFromPreviousRemeasure;
    private boolean isAnimationRunning;
    private Orientation orientation;
    private boolean reverseDirection;
    private final ScrollingLogic scrollingLogic;
    private final boolean shouldAutoInvalidate;
    private boolean trackingFocusedChild;
    private final BringIntoViewRequestPriorityQueue bringIntoViewRequests = new BringIntoViewRequestPriorityQueue();
    private long viewportSize = IntSize.Companion.m7015getZeroYbymL2g();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 0)
    public static final class Request {
        public static final int $stable = 8;
        private final i continuation;
        private final a currentBounds;

        public Request(a aVar, i iVar) {
            this.currentBounds = aVar;
            this.continuation = iVar;
        }

        public final i getContinuation() {
            return this.continuation;
        }

        public final a getCurrentBounds() {
            return this.currentBounds;
        }

        public String toString() {
            String strK;
            b0 b0Var = (b0) this.continuation.getContext().get(b0.k);
            String str = b0Var != null ? b0Var.f1930j : null;
            StringBuilder sb = new StringBuilder("Request@");
            int iHashCode = hashCode();
            ba.a.a(16);
            String string = Integer.toString(iHashCode, 16);
            s.f(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            if (str == null || (strK = a5.a.k("[", str, "](")) == null) {
                strK = "(";
            }
            sb.append(strK);
            sb.append("currentBounds()=");
            sb.append(this.currentBounds.invoke());
            sb.append(", continuation=");
            sb.append(this.continuation);
            sb.append(')');
            return sb.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Orientation.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", l = {196}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ UpdatableAnimationState $animationState;
        final /* synthetic */ BringIntoViewSpec $bringIntoViewSpec;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", l = {ComposerKt.providerKey}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends j implements s9.e {
            final /* synthetic */ i1 $animationJob;
            final /* synthetic */ UpdatableAnimationState $animationState;
            final /* synthetic */ BringIntoViewSpec $bringIntoViewSpec;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ContentInViewNode this$0;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C00211 extends t implements c {
                final /* synthetic */ NestedScrollScope $$this$scroll;
                final /* synthetic */ i1 $animationJob;
                final /* synthetic */ UpdatableAnimationState $animationState;
                final /* synthetic */ ContentInViewNode this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00211(ContentInViewNode contentInViewNode, UpdatableAnimationState updatableAnimationState, i1 i1Var, NestedScrollScope nestedScrollScope) {
                    super(1);
                    this.this$0 = contentInViewNode;
                    this.$animationState = updatableAnimationState;
                    this.$animationJob = i1Var;
                    this.$$this$scroll = nestedScrollScope;
                }

                @Override // s9.c
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).floatValue());
                    return r0.f1833a;
                }

                public final void invoke(float f) {
                    float f8 = this.this$0.reverseDirection ? 1.0f : -1.0f;
                    ScrollingLogic scrollingLogic = this.this$0.scrollingLogic;
                    float fM510toFloatk4lQ0M = scrollingLogic.m510toFloatk4lQ0M(scrollingLogic.m508reverseIfNeededMKHz9U(this.$$this$scroll.mo465scrollByOzD1aCk(scrollingLogic.m508reverseIfNeededMKHz9U(scrollingLogic.m511toOffsettuRUvjQ(f8 * f)), NestedScrollSource.Companion.m5306getUserInputWNlRxjI()))) * f8;
                    if (Math.abs(fM510toFloatk4lQ0M) < Math.abs(f)) {
                        this.$animationJob.cancel(f0.a("Scroll animation cancelled because scroll was not consumed (" + fM510toFloatk4lQ0M + " < " + f + ')', null));
                    }
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
            public static final class C00222 extends t implements a {
                final /* synthetic */ UpdatableAnimationState $animationState;
                final /* synthetic */ BringIntoViewSpec $bringIntoViewSpec;
                final /* synthetic */ ContentInViewNode this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00222(ContentInViewNode contentInViewNode, UpdatableAnimationState updatableAnimationState, BringIntoViewSpec bringIntoViewSpec) {
                    super(0);
                    this.this$0 = contentInViewNode;
                    this.$animationState = updatableAnimationState;
                    this.$bringIntoViewSpec = bringIntoViewSpec;
                }

                @Override // s9.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m403invoke();
                    return r0.f1833a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m403invoke() {
                    BringIntoViewRequestPriorityQueue bringIntoViewRequestPriorityQueue = this.this$0.bringIntoViewRequests;
                    ContentInViewNode contentInViewNode = this.this$0;
                    while (true) {
                        if (!bringIntoViewRequestPriorityQueue.requests.isNotEmpty()) {
                            break;
                        }
                        Rect rect = (Rect) ((Request) bringIntoViewRequestPriorityQueue.requests.last()).getCurrentBounds().invoke();
                        if (!(rect == null ? true : ContentInViewNode.m400isMaxVisibleO0kMr_c$default(contentInViewNode, rect, 0L, 1, null))) {
                            break;
                        }
                        i continuation = ((Request) bringIntoViewRequestPriorityQueue.requests.removeAt(bringIntoViewRequestPriorityQueue.requests.getSize() - 1)).getContinuation();
                        int i10 = u.f1836j;
                        continuation.resumeWith(r0.f1833a);
                    }
                    if (this.this$0.trackingFocusedChild) {
                        Rect focusedChildBounds = this.this$0.getFocusedChildBounds();
                        if (focusedChildBounds != null && ContentInViewNode.m400isMaxVisibleO0kMr_c$default(this.this$0, focusedChildBounds, 0L, 1, null)) {
                            this.this$0.trackingFocusedChild = false;
                        }
                    }
                    this.$animationState.setValue(this.this$0.calculateScrollDelta(this.$bringIntoViewSpec));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(UpdatableAnimationState updatableAnimationState, ContentInViewNode contentInViewNode, BringIntoViewSpec bringIntoViewSpec, i1 i1Var, i9.e<? super AnonymousClass1> eVar) {
                super(2, eVar);
                this.$animationState = updatableAnimationState;
                this.this$0 = contentInViewNode;
                this.$bringIntoViewSpec = bringIntoViewSpec;
                this.$animationJob = i1Var;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$animationState, this.this$0, this.$bringIntoViewSpec, this.$animationJob, eVar);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // s9.e
            public final Object invoke(NestedScrollScope nestedScrollScope, i9.e<? super r0> eVar) {
                return ((AnonymousClass1) create(nestedScrollScope, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    d.p0(obj);
                    NestedScrollScope nestedScrollScope = (NestedScrollScope) this.L$0;
                    this.$animationState.setValue(this.this$0.calculateScrollDelta(this.$bringIntoViewSpec));
                    UpdatableAnimationState updatableAnimationState = this.$animationState;
                    C00211 c00211 = new C00211(this.this$0, updatableAnimationState, this.$animationJob, nestedScrollScope);
                    C00222 c00222 = new C00222(this.this$0, this.$animationState, this.$bringIntoViewSpec);
                    this.label = 1;
                    if (updatableAnimationState.animateToZero(c00211, c00222, this) == aVar) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UpdatableAnimationState updatableAnimationState, BringIntoViewSpec bringIntoViewSpec, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.$animationState = updatableAnimationState;
            this.$bringIntoViewSpec = bringIntoViewSpec;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = ContentInViewNode.this.new AnonymousClass2(this.$animationState, this.$bringIntoViewSpec, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            CancellationException cancellationException = null;
            try {
                try {
                    if (i10 == 0) {
                        d.p0(obj);
                        i1 i1VarX = f0.x(((c0) this.L$0).getCoroutineContext());
                        ContentInViewNode.this.isAnimationRunning = true;
                        ScrollingLogic scrollingLogic = ContentInViewNode.this.scrollingLogic;
                        MutatePriority mutatePriority = MutatePriority.Default;
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$animationState, ContentInViewNode.this, this.$bringIntoViewSpec, i1VarX, null);
                        this.label = 1;
                        if (scrollingLogic.scroll(mutatePriority, anonymousClass1, this) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        d.p0(obj);
                    }
                    ContentInViewNode.this.bringIntoViewRequests.resumeAndRemoveAll();
                    ContentInViewNode.this.isAnimationRunning = false;
                    ContentInViewNode.this.bringIntoViewRequests.cancelAndRemoveAll(null);
                    ContentInViewNode.this.trackingFocusedChild = false;
                    return r0.f1833a;
                } catch (CancellationException e) {
                    cancellationException = e;
                    throw cancellationException;
                }
            } catch (Throwable th) {
                ContentInViewNode.this.isAnimationRunning = false;
                ContentInViewNode.this.bringIntoViewRequests.cancelAndRemoveAll(cancellationException);
                ContentInViewNode.this.trackingFocusedChild = false;
                throw th;
            }
        }
    }

    public ContentInViewNode(Orientation orientation, ScrollingLogic scrollingLogic, boolean z10, BringIntoViewSpec bringIntoViewSpec) {
        this.orientation = orientation;
        this.scrollingLogic = scrollingLogic;
        this.reverseDirection = z10;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float calculateScrollDelta(BringIntoViewSpec bringIntoViewSpec) {
        if (IntSize.m7008equalsimpl0(this.viewportSize, IntSize.Companion.m7015getZeroYbymL2g())) {
            return 0.0f;
        }
        Rect rectFindBringIntoViewRequest = findBringIntoViewRequest();
        if (rectFindBringIntoViewRequest == null) {
            rectFindBringIntoViewRequest = this.trackingFocusedChild ? getFocusedChildBounds() : null;
            if (rectFindBringIntoViewRequest == null) {
                return 0.0f;
            }
        }
        long jM7022toSizeozmzZPI = IntSizeKt.m7022toSizeozmzZPI(this.viewportSize);
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i10 == 1) {
            return bringIntoViewSpec.calculateScrollDistance(rectFindBringIntoViewRequest.getTop(), rectFindBringIntoViewRequest.getBottom() - rectFindBringIntoViewRequest.getTop(), Size.m3954getHeightimpl(jM7022toSizeozmzZPI));
        }
        if (i10 == 2) {
            return bringIntoViewSpec.calculateScrollDistance(rectFindBringIntoViewRequest.getLeft(), rectFindBringIntoViewRequest.getRight() - rectFindBringIntoViewRequest.getLeft(), Size.m3957getWidthimpl(jM7022toSizeozmzZPI));
        }
        throw new o();
    }

    /* JADX INFO: renamed from: compareTo-TemP2vQ, reason: not valid java name */
    private final int m396compareToTemP2vQ(long j10, long j11) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i10 == 1) {
            return s.i(IntSize.m7009getHeightimpl(j10), IntSize.m7009getHeightimpl(j11));
        }
        if (i10 == 2) {
            return s.i(IntSize.m7010getWidthimpl(j10), IntSize.m7010getWidthimpl(j11));
        }
        throw new o();
    }

    /* JADX INFO: renamed from: compareTo-iLBOSCw, reason: not valid java name */
    private final int m397compareToiLBOSCw(long j10, long j11) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i10 == 1) {
            return Float.compare(Size.m3954getHeightimpl(j10), Size.m3954getHeightimpl(j11));
        }
        if (i10 == 2) {
            return Float.compare(Size.m3957getWidthimpl(j10), Size.m3957getWidthimpl(j11));
        }
        throw new o();
    }

    /* JADX INFO: renamed from: computeDestination-O0kMr_c, reason: not valid java name */
    private final Rect m398computeDestinationO0kMr_c(Rect rect, long j10) {
        return rect.m3925translatek4lQ0M(Offset.m3897unaryMinusF1C5BW0(m401relocationOffsetBMxPBkI(rect, j10)));
    }

    private final Rect findBringIntoViewRequest() {
        MutableVector mutableVector = this.bringIntoViewRequests.requests;
        int size = mutableVector.getSize();
        Rect rect = null;
        if (size > 0) {
            int i10 = size - 1;
            Object[] content = mutableVector.getContent();
            do {
                Rect rect2 = (Rect) ((Request) content[i10]).getCurrentBounds().invoke();
                if (rect2 != null) {
                    if (m397compareToiLBOSCw(rect2.m3921getSizeNHjbRc(), IntSizeKt.m7022toSizeozmzZPI(this.viewportSize)) > 0) {
                        return rect == null ? rect2 : rect;
                    }
                    rect = rect2;
                }
                i10--;
            } while (i10 >= 0);
        }
        return rect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect getFocusedChildBounds() {
        if (!isAttached()) {
            return null;
        }
        LayoutCoordinates layoutCoordinatesRequireLayoutCoordinates = DelegatableNodeKt.requireLayoutCoordinates(this);
        LayoutCoordinates layoutCoordinates = this.focusedChild;
        if (layoutCoordinates != null) {
            if (!layoutCoordinates.isAttached()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates != null) {
                return layoutCoordinatesRequireLayoutCoordinates.localBoundingBoxOf(layoutCoordinates, false);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: isMaxVisible-O0kMr_c, reason: not valid java name */
    private final boolean m399isMaxVisibleO0kMr_c(Rect rect, long j10) {
        long jM401relocationOffsetBMxPBkI = m401relocationOffsetBMxPBkI(rect, j10);
        return Math.abs(Offset.m3888getXimpl(jM401relocationOffsetBMxPBkI)) <= 0.5f && Math.abs(Offset.m3889getYimpl(jM401relocationOffsetBMxPBkI)) <= 0.5f;
    }

    /* JADX INFO: renamed from: isMaxVisible-O0kMr_c$default, reason: not valid java name */
    public static /* synthetic */ boolean m400isMaxVisibleO0kMr_c$default(ContentInViewNode contentInViewNode, Rect rect, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = contentInViewNode.viewportSize;
        }
        return contentInViewNode.m399isMaxVisibleO0kMr_c(rect, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchAnimation() {
        BringIntoViewSpec bringIntoViewSpecRequireBringIntoViewSpec = requireBringIntoViewSpec();
        if (this.isAnimationRunning) {
            throw new IllegalStateException("launchAnimation called when previous animation was running");
        }
        UpdatableAnimationState updatableAnimationState = new UpdatableAnimationState(bringIntoViewSpecRequireBringIntoViewSpec.getScrollAnimationSpec());
        c0 coroutineScope = getCoroutineScope();
        d0 d0Var = d0.f1934j;
        f0.J(coroutineScope, null, new AnonymousClass2(updatableAnimationState, bringIntoViewSpecRequireBringIntoViewSpec, null), 1);
    }

    /* JADX INFO: renamed from: relocationOffset-BMxPBkI, reason: not valid java name */
    private final long m401relocationOffsetBMxPBkI(Rect rect, long j10) {
        long jM7022toSizeozmzZPI = IntSizeKt.m7022toSizeozmzZPI(j10);
        int i10 = WhenMappings.$EnumSwitchMapping$0[this.orientation.ordinal()];
        if (i10 == 1) {
            return OffsetKt.Offset(0.0f, requireBringIntoViewSpec().calculateScrollDistance(rect.getTop(), rect.getBottom() - rect.getTop(), Size.m3954getHeightimpl(jM7022toSizeozmzZPI)));
        }
        if (i10 == 2) {
            return OffsetKt.Offset(requireBringIntoViewSpec().calculateScrollDistance(rect.getLeft(), rect.getRight() - rect.getLeft(), Size.m3957getWidthimpl(jM7022toSizeozmzZPI)), 0.0f);
        }
        throw new o();
    }

    private final BringIntoViewSpec requireBringIntoViewSpec() {
        BringIntoViewSpec bringIntoViewSpec = this.bringIntoViewSpec;
        return bringIntoViewSpec == null ? (BringIntoViewSpec) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, BringIntoViewSpec_androidKt.getLocalBringIntoViewSpec()) : bringIntoViewSpec;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public Object bringChildIntoView(a aVar, i9.e<? super r0> eVar) {
        Rect rect = (Rect) aVar.invoke();
        if (rect != null && !m400isMaxVisibleO0kMr_c$default(this, rect, 0L, 1, null)) {
            k kVar = new k(f.b(eVar), 1);
            kVar.u();
            if (this.bringIntoViewRequests.enqueue(new Request(aVar, kVar)) && !this.isAnimationRunning) {
                launchAnimation();
            }
            Object objT = kVar.t();
            if (objT == j9.a.f2417j) {
                return objT;
            }
        }
        return r0.f1833a;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewResponder
    public Rect calculateRectForParent(Rect rect) {
        if (IntSize.m7008equalsimpl0(this.viewportSize, IntSize.Companion.m7015getZeroYbymL2g())) {
            throw new IllegalStateException("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return m398computeDestinationO0kMr_c(rect, this.viewportSize);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    /* JADX INFO: renamed from: getViewportSize-YbymL2g$foundation_release, reason: not valid java name */
    public final long m402getViewportSizeYbymL2g$foundation_release() {
        return this.viewportSize;
    }

    public final void onFocusBoundsChanged(LayoutCoordinates layoutCoordinates) {
        this.focusedChild = layoutCoordinates;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* JADX INFO: renamed from: onRemeasured-ozmzZPI */
    public void mo364onRemeasuredozmzZPI(long j10) {
        Rect focusedChildBounds;
        long j11 = this.viewportSize;
        this.viewportSize = j10;
        if (m396compareToTemP2vQ(j10, j11) < 0 && (focusedChildBounds = getFocusedChildBounds()) != null) {
            Rect rect = this.focusedChildBoundsFromPreviousRemeasure;
            if (rect == null) {
                rect = focusedChildBounds;
            }
            if (!this.isAnimationRunning && !this.trackingFocusedChild && m399isMaxVisibleO0kMr_c(rect, j11) && !m399isMaxVisibleO0kMr_c(focusedChildBounds, j10)) {
                this.trackingFocusedChild = true;
                launchAnimation();
            }
            this.focusedChildBoundsFromPreviousRemeasure = focusedChildBounds;
        }
    }

    public final void update(Orientation orientation, boolean z10, BringIntoViewSpec bringIntoViewSpec) {
        this.orientation = orientation;
        this.reverseDirection = z10;
        this.bringIntoViewSpec = bringIntoViewSpec;
    }
}
