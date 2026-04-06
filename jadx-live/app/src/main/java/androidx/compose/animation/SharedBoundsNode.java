package androidx.compose.animation;

import androidx.compose.animation.SharedTransitionScope;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.ApproachMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNode;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import d9.q;
import d9.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class SharedBoundsNode extends Modifier.Node implements ApproachLayoutModifierNode, DrawModifierNode, ModifierLocalModifierNode {
    public static final int $stable = 8;
    private GraphicsLayer layer;
    private final ModifierLocalMap providedValues;
    private SharedElementInternalState state;

    /* JADX INFO: renamed from: androidx.compose.animation.SharedBoundsNode$draw$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ ContentDrawScope $this_draw;
        final /* synthetic */ SharedBoundsNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ContentDrawScope contentDrawScope, SharedBoundsNode sharedBoundsNode) {
            super(1);
            this.$this_draw = contentDrawScope;
            this.this$0 = sharedBoundsNode;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((DrawScope) obj);
            return r0.f1833a;
        }

        public final void invoke(DrawScope drawScope) {
            this.$this_draw.drawContent();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.SharedBoundsNode$onAttach$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02671 extends t implements s9.a {
        public C02671() {
            super(0);
        }

        @Override // s9.a
        public final LayoutCoordinates invoke() {
            return SharedBoundsNode.this.requireLookaheadLayoutCoordinates();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.SharedBoundsNode$onDetach$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02681 extends t implements s9.a {
        public static final C02681 INSTANCE = new C02681();

        public C02681() {
            super(0);
        }

        @Override // s9.a
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.SharedBoundsNode$place$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C02691 extends t implements c {
        final /* synthetic */ Placeable $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02691(Placeable placeable) {
            super(1);
            this.$placeable = placeable;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            long jM3923getTopLeftF1C5BW0;
            LayoutCoordinates coordinates;
            if (!SharedBoundsNode.this.getSharedElement().getFoundMatch()) {
                LayoutCoordinates coordinates2 = placementScope.getCoordinates();
                if (coordinates2 != null) {
                    SharedBoundsNode.this.updateCurrentBounds(coordinates2);
                }
                Placeable.PlacementScope.place$default(placementScope, this.$placeable, 0, 0, 0.0f, 4, null);
                return;
            }
            if (SharedBoundsNode.this.getSharedElement().getTargetBounds() != null) {
                BoundsAnimation boundsAnimation = SharedBoundsNode.this.getBoundsAnimation();
                Rect currentBounds = SharedBoundsNode.this.getSharedElement().getCurrentBounds();
                s.d(currentBounds);
                Rect targetBounds = SharedBoundsNode.this.getSharedElement().getTargetBounds();
                s.d(targetBounds);
                boundsAnimation.animate(currentBounds, targetBounds);
            }
            Rect value = SharedBoundsNode.this.getBoundsAnimation().getValue();
            LayoutCoordinates coordinates3 = placementScope.getCoordinates();
            Offset offsetM3877boximpl = coordinates3 != null ? Offset.m3877boximpl(SharedBoundsNode.this.getRootCoords().mo5552localPositionOfR5De75A(coordinates3, Offset.Companion.m3904getZeroF1C5BW0())) : null;
            if (value != null) {
                if (SharedBoundsNode.this.getBoundsAnimation().getTarget()) {
                    SharedBoundsNode.this.getSharedElement().setCurrentBounds(value);
                }
                jM3923getTopLeftF1C5BW0 = value.m3923getTopLeftF1C5BW0();
            } else {
                if (SharedBoundsNode.this.getBoundsAnimation().getTarget() && (coordinates = placementScope.getCoordinates()) != null) {
                    SharedBoundsNode.this.updateCurrentBounds(coordinates);
                }
                Rect currentBounds2 = SharedBoundsNode.this.getSharedElement().getCurrentBounds();
                s.d(currentBounds2);
                jM3923getTopLeftF1C5BW0 = currentBounds2.m3923getTopLeftF1C5BW0();
            }
            long jM3892minusMKHz9U = offsetM3877boximpl != null ? Offset.m3892minusMKHz9U(jM3923getTopLeftF1C5BW0, offsetM3877boximpl.m3898unboximpl()) : Offset.Companion.m3904getZeroF1C5BW0();
            Placeable.PlacementScope.place$default(placementScope, this.$placeable, Math.round(Offset.m3888getXimpl(jM3892minusMKHz9U)), Math.round(Offset.m3889getYimpl(jM3892minusMKHz9U)), 0.0f, 4, null);
        }
    }

    public SharedBoundsNode(SharedElementInternalState sharedElementInternalState) {
        this.state = sharedElementInternalState;
        this.layer = sharedElementInternalState.getLayer();
        this.providedValues = ModifierLocalModifierNodeKt.modifierLocalMapOf(new q(SharedContentNodeKt.getModifierLocalSharedElementInternalState(), sharedElementInternalState));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BoundsAnimation getBoundsAnimation() {
        return this.state.getBoundsAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutCoordinates getRootCoords() {
        return getSharedElement().getScope().getRoot$animation_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutCoordinates getRootLookaheadCoords() {
        return getSharedElement().getScope().getLookaheadRoot$animation_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedElement getSharedElement() {
        return this.state.getSharedElement();
    }

    private final MeasureResult place(MeasureScope measureScope, Placeable placeable) {
        long jMo100calculateSizeJyjRU_E = this.state.getPlaceHolderSize().mo100calculateSizeJyjRU_E(requireLookaheadLayoutCoordinates().mo5551getSizeYbymL2g(), IntSizeKt.IntSize(placeable.getWidth(), placeable.getHeight()));
        return MeasureScope.layout$default(measureScope, IntSize.m7010getWidthimpl(jMo100calculateSizeJyjRU_E), IntSize.m7009getHeightimpl(jMo100calculateSizeJyjRU_E), null, new C02691(placeable), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutCoordinates requireLookaheadLayoutCoordinates() {
        return this.state.getSharedElement().getScope().toLookaheadCoordinates(DelegatableNodeKt.requireLayoutCoordinates(this));
    }

    private final void setLayer(GraphicsLayer graphicsLayer) {
        if (graphicsLayer == null) {
            GraphicsLayer graphicsLayer2 = this.layer;
            if (graphicsLayer2 != null) {
                DelegatableNodeKt.requireGraphicsContext(this).releaseGraphicsLayer(graphicsLayer2);
            }
        } else {
            this.state.setLayer(graphicsLayer);
        }
        this.layer = graphicsLayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCurrentBounds(LayoutCoordinates layoutCoordinates) {
        getSharedElement().setCurrentBounds(RectKt.m3928Recttz77jQw(getRootCoords().mo5552localPositionOfR5De75A(layoutCoordinates, Offset.Companion.m3904getZeroF1C5BW0()), SizeKt.Size(IntSize.m7010getWidthimpl(layoutCoordinates.mo5551getSizeYbymL2g()), IntSize.m7009getHeightimpl(layoutCoordinates.mo5551getSizeYbymL2g()))));
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: approachMeasure-3p2s80s, reason: not valid java name */
    public MeasureResult mo94approachMeasure3p2s80s(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j10) {
        if (getSharedElement().getFoundMatch()) {
            Rect value = getBoundsAnimation().getValue();
            if (value == null) {
                value = getSharedElement().getCurrentBounds();
            }
            if (value != null) {
                long jM7018roundToIntSizeuvyYCjk = IntSizeKt.m7018roundToIntSizeuvyYCjk(value.m3921getSizeNHjbRc());
                int iM7010getWidthimpl = IntSize.m7010getWidthimpl(jM7018roundToIntSizeuvyYCjk);
                int iM7009getHeightimpl = IntSize.m7009getHeightimpl(jM7018roundToIntSizeuvyYCjk);
                if (iM7010getWidthimpl == Integer.MAX_VALUE || iM7009getHeightimpl == Integer.MAX_VALUE) {
                    throw new IllegalArgumentException(("Error: Infinite width/height is invalid. animated bounds: " + getBoundsAnimation().getValue() + ", current bounds: " + getSharedElement().getCurrentBounds()).toString());
                }
                Constraints.Companion companion = Constraints.Companion;
                if (iM7010getWidthimpl < 0) {
                    iM7010getWidthimpl = 0;
                }
                if (iM7009getHeightimpl < 0) {
                    iM7009getHeightimpl = 0;
                }
                j10 = companion.m6802fixedJhjzzOo(iM7010getWidthimpl, iM7009getHeightimpl);
            }
        }
        return place(approachMeasureScope, measurable.mo5543measureBRTryo0(j10));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        SharedElementInternalState sharedElementInternalState = this.state;
        SharedTransitionScope.OverlayClip overlayClip = sharedElementInternalState.getOverlayClip();
        SharedTransitionScope.SharedContentState userState = this.state.getUserState();
        Rect currentBounds = getSharedElement().getCurrentBounds();
        s.d(currentBounds);
        sharedElementInternalState.setClipPathInOverlay$animation_release(overlayClip.getClipPath(userState, currentBounds, contentDrawScope.getLayoutDirection(), DelegatableNodeKt.requireDensity(this)));
        GraphicsLayer layer = this.state.getLayer();
        if (layer != null) {
            DrawScope.m4698recordJVtK1S4$default(contentDrawScope, layer, 0L, new AnonymousClass1(contentDrawScope, this), 1, null);
            if (this.state.getShouldRenderInPlace()) {
                GraphicsLayerKt.drawLayer(contentDrawScope, layer);
                return;
            }
            return;
        }
        throw new IllegalArgumentException(("Error: Layer is null when accessed for shared bounds/element : " + getSharedElement().getKey() + ",target: " + this.state.getBoundsAnimation().getTarget() + ", is attached: " + isAttached()).toString());
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public ModifierLocalMap getProvidedValues() {
        return this.providedValues;
    }

    public final SharedElementInternalState getState() {
        return this.state;
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* JADX INFO: renamed from: isMeasurementApproachInProgress-ozmzZPI, reason: not valid java name */
    public boolean mo95isMeasurementApproachInProgressozmzZPI(long j10) {
        return getSharedElement().getFoundMatch() && this.state.getSharedElement().getScope().isTransitionActive();
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode, androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new SharedBoundsNode$measure$1(placeableMo5543measureBRTryo0, this, SizeKt.Size(placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight())), 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        super.onAttach();
        provide(SharedContentNodeKt.getModifierLocalSharedElementInternalState(), this.state);
        this.state.setParentState((SharedElementInternalState) getCurrent(SharedContentNodeKt.getModifierLocalSharedElementInternalState()));
        setLayer(DelegatableNodeKt.requireGraphicsContext(this).createGraphicsLayer());
        this.state.setLookaheadCoords(new C02671());
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
        super.onDetach();
        setLayer(null);
        this.state.setParentState(null);
        this.state.setLookaheadCoords(C02681.INSTANCE);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onReset() {
        super.onReset();
        GraphicsLayer graphicsLayer = this.layer;
        if (graphicsLayer != null) {
            DelegatableNodeKt.requireGraphicsContext(this).releaseGraphicsLayer(graphicsLayer);
        }
        setLayer(DelegatableNodeKt.requireGraphicsContext(this).createGraphicsLayer());
    }

    public final void setState$animation_release(SharedElementInternalState sharedElementInternalState) {
        if (s.b(sharedElementInternalState, this.state)) {
            return;
        }
        this.state = sharedElementInternalState;
        if (isAttached()) {
            provide(SharedContentNodeKt.getModifierLocalSharedElementInternalState(), sharedElementInternalState);
            this.state.setParentState((SharedElementInternalState) getCurrent(SharedContentNodeKt.getModifierLocalSharedElementInternalState()));
            this.state.setLayer(this.layer);
            this.state.setLookaheadCoords(new SharedBoundsNode$state$1(this));
        }
    }
}
