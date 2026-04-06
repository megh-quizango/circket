package androidx.compose.animation;

import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import d9.o;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class EnterExitTransitionModifierNode extends LayoutModifierNodeWithPassThroughIntrinsics {
    private Alignment currentAlignment;
    private EnterTransition enter;
    private ExitTransition exit;
    private GraphicsLayerBlockForEnterExit graphicsLayerBlock;
    private s9.a isEnabled;
    private boolean lookaheadConstraintsAvailable;
    private Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> offsetAnimation;
    private Transition<EnterExitState>.DeferredAnimation<IntSize, AnimationVector2D> sizeAnimation;
    private Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> slideAnimation;
    private Transition<EnterExitState> transition;
    private long lookaheadSize = AnimationModifierKt.getInvalidSize();
    private long lookaheadConstraints = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null);
    private final c sizeTransitionSpec = new EnterExitTransitionModifierNode$sizeTransitionSpec$1(this);
    private final c slideSpec = new EnterExitTransitionModifierNode$slideSpec$1(this);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnterExitState.values().length];
            try {
                iArr[EnterExitState.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnterExitState.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnterExitState.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public EnterExitTransitionModifierNode(Transition<EnterExitState> transition, Transition<EnterExitState>.DeferredAnimation<IntSize, AnimationVector2D> deferredAnimation, Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation2, Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation3, EnterTransition enterTransition, ExitTransition exitTransition, s9.a aVar, GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit) {
        this.transition = transition;
        this.sizeAnimation = deferredAnimation;
        this.offsetAnimation = deferredAnimation2;
        this.slideAnimation = deferredAnimation3;
        this.enter = enterTransition;
        this.exit = exitTransition;
        this.isEnabled = aVar;
        this.graphicsLayerBlock = graphicsLayerBlockForEnterExit;
    }

    /* JADX INFO: renamed from: setLookaheadConstraints-BRTryo0, reason: not valid java name */
    private final void m81setLookaheadConstraintsBRTryo0(long j10) {
        this.lookaheadConstraintsAvailable = true;
        this.lookaheadConstraints = j10;
    }

    public final Alignment getAlignment() {
        Alignment alignment;
        Alignment alignment2;
        if (this.transition.getSegment().isTransitioningTo(EnterExitState.PreEnter, EnterExitState.Visible)) {
            ChangeSize changeSize = this.enter.getData$animation_release().getChangeSize();
            if (changeSize != null && (alignment2 = changeSize.getAlignment()) != null) {
                return alignment2;
            }
            ChangeSize changeSize2 = this.exit.getData$animation_release().getChangeSize();
            if (changeSize2 != null) {
                return changeSize2.getAlignment();
            }
            return null;
        }
        ChangeSize changeSize3 = this.exit.getData$animation_release().getChangeSize();
        if (changeSize3 != null && (alignment = changeSize3.getAlignment()) != null) {
            return alignment;
        }
        ChangeSize changeSize4 = this.enter.getData$animation_release().getChangeSize();
        if (changeSize4 != null) {
            return changeSize4.getAlignment();
        }
        return null;
    }

    public final Alignment getCurrentAlignment() {
        return this.currentAlignment;
    }

    public final EnterTransition getEnter() {
        return this.enter;
    }

    public final ExitTransition getExit() {
        return this.exit;
    }

    public final GraphicsLayerBlockForEnterExit getGraphicsLayerBlock() {
        return this.graphicsLayerBlock;
    }

    public final Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> getOffsetAnimation() {
        return this.offsetAnimation;
    }

    public final Transition<EnterExitState>.DeferredAnimation<IntSize, AnimationVector2D> getSizeAnimation() {
        return this.sizeAnimation;
    }

    public final c getSizeTransitionSpec() {
        return this.sizeTransitionSpec;
    }

    public final Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> getSlideAnimation() {
        return this.slideAnimation;
    }

    public final c getSlideSpec() {
        return this.slideSpec;
    }

    public final Transition<EnterExitState> getTransition() {
        return this.transition;
    }

    public final s9.a isEnabled() {
        return this.isEnabled;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        State<IntOffset> stateAnimate;
        State<IntOffset> stateAnimate2;
        if (this.transition.getCurrentState() == this.transition.getTargetState()) {
            this.currentAlignment = null;
        } else if (this.currentAlignment == null) {
            Alignment alignment = getAlignment();
            if (alignment == null) {
                alignment = Alignment.Companion.getTopStart();
            }
            this.currentAlignment = alignment;
        }
        if (measureScope.isLookingAhead()) {
            Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
            long jIntSize = IntSizeKt.IntSize(placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight());
            this.lookaheadSize = jIntSize;
            m81setLookaheadConstraintsBRTryo0(j10);
            return MeasureScope.layout$default(measureScope, IntSize.m7010getWidthimpl(jIntSize), IntSize.m7009getHeightimpl(jIntSize), null, new EnterExitTransitionModifierNode$measure$1(placeableMo5543measureBRTryo0), 4, null);
        }
        if (!((Boolean) this.isEnabled.invoke()).booleanValue()) {
            Placeable placeableMo5543measureBRTryo02 = measurable.mo5543measureBRTryo0(j10);
            return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo02.getWidth(), placeableMo5543measureBRTryo02.getHeight(), null, new EnterExitTransitionModifierNode$measure$3$1(placeableMo5543measureBRTryo02), 4, null);
        }
        c cVarInit = this.graphicsLayerBlock.init();
        Placeable placeableMo5543measureBRTryo03 = measurable.mo5543measureBRTryo0(j10);
        long jIntSize2 = IntSizeKt.IntSize(placeableMo5543measureBRTryo03.getWidth(), placeableMo5543measureBRTryo03.getHeight());
        long j11 = AnimationModifierKt.m60isValidozmzZPI(this.lookaheadSize) ? this.lookaheadSize : jIntSize2;
        Transition<EnterExitState>.DeferredAnimation<IntSize, AnimationVector2D> deferredAnimation = this.sizeAnimation;
        State<IntSize> stateAnimate3 = deferredAnimation != null ? deferredAnimation.animate(this.sizeTransitionSpec, new EnterExitTransitionModifierNode$measure$animSize$1(this, j11)) : null;
        if (stateAnimate3 != null) {
            jIntSize2 = stateAnimate3.getValue().m7014unboximpl();
        }
        long jM6806constrain4WqzIAM = ConstraintsKt.m6806constrain4WqzIAM(j10, jIntSize2);
        Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation2 = this.offsetAnimation;
        long jM6978getZeronOccac = (deferredAnimation2 == null || (stateAnimate2 = deferredAnimation2.animate(EnterExitTransitionModifierNode$measure$offsetDelta$1.INSTANCE, new EnterExitTransitionModifierNode$measure$offsetDelta$2(this, j11))) == null) ? IntOffset.Companion.m6978getZeronOccac() : stateAnimate2.getValue().m6976unboximpl();
        Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation3 = this.slideAnimation;
        long jM6978getZeronOccac2 = (deferredAnimation3 == null || (stateAnimate = deferredAnimation3.animate(this.slideSpec, new EnterExitTransitionModifierNode$measure$slideOffset$1(this, j11))) == null) ? IntOffset.Companion.m6978getZeronOccac() : stateAnimate.getValue().m6976unboximpl();
        Alignment alignment2 = this.currentAlignment;
        return MeasureScope.layout$default(measureScope, IntSize.m7010getWidthimpl(jM6806constrain4WqzIAM), IntSize.m7009getHeightimpl(jM6806constrain4WqzIAM), null, new EnterExitTransitionModifierNode$measure$2(placeableMo5543measureBRTryo03, IntOffset.m6971plusqkQi6aY(alignment2 != null ? alignment2.mo3605alignKFBX0sM(j11, jM6806constrain4WqzIAM, LayoutDirection.Ltr) : IntOffset.Companion.m6978getZeronOccac(), jM6978getZeronOccac2), jM6978getZeronOccac, cVarInit), 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        super.onAttach();
        this.lookaheadConstraintsAvailable = false;
        this.lookaheadSize = AnimationModifierKt.getInvalidSize();
    }

    public final void setCurrentAlignment(Alignment alignment) {
        this.currentAlignment = alignment;
    }

    public final void setEnabled(s9.a aVar) {
        this.isEnabled = aVar;
    }

    public final void setEnter(EnterTransition enterTransition) {
        this.enter = enterTransition;
    }

    public final void setExit(ExitTransition exitTransition) {
        this.exit = exitTransition;
    }

    public final void setGraphicsLayerBlock(GraphicsLayerBlockForEnterExit graphicsLayerBlockForEnterExit) {
        this.graphicsLayerBlock = graphicsLayerBlockForEnterExit;
    }

    public final void setOffsetAnimation(Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation) {
        this.offsetAnimation = deferredAnimation;
    }

    public final void setSizeAnimation(Transition<EnterExitState>.DeferredAnimation<IntSize, AnimationVector2D> deferredAnimation) {
        this.sizeAnimation = deferredAnimation;
    }

    public final void setSlideAnimation(Transition<EnterExitState>.DeferredAnimation<IntOffset, AnimationVector2D> deferredAnimation) {
        this.slideAnimation = deferredAnimation;
    }

    public final void setTransition(Transition<EnterExitState> transition) {
        this.transition = transition;
    }

    /* JADX INFO: renamed from: sizeByState-Uzc_VyU, reason: not valid java name */
    public final long m83sizeByStateUzc_VyU(EnterExitState enterExitState, long j10) {
        c size;
        c size2;
        int i10 = WhenMappings.$EnumSwitchMapping$0[enterExitState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                ChangeSize changeSize = this.enter.getData$animation_release().getChangeSize();
                if (changeSize != null && (size = changeSize.getSize()) != null) {
                    return ((IntSize) size.invoke(IntSize.m7002boximpl(j10))).m7014unboximpl();
                }
            } else {
                if (i10 != 3) {
                    throw new o();
                }
                ChangeSize changeSize2 = this.exit.getData$animation_release().getChangeSize();
                if (changeSize2 != null && (size2 = changeSize2.getSize()) != null) {
                    return ((IntSize) size2.invoke(IntSize.m7002boximpl(j10))).m7014unboximpl();
                }
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: slideTargetValueByState-oFUgxo0, reason: not valid java name */
    public final long m84slideTargetValueByStateoFUgxo0(EnterExitState enterExitState, long j10) {
        c slideOffset;
        c slideOffset2;
        Slide slide = this.enter.getData$animation_release().getSlide();
        long jM6978getZeronOccac = (slide == null || (slideOffset2 = slide.getSlideOffset()) == null) ? IntOffset.Companion.m6978getZeronOccac() : ((IntOffset) slideOffset2.invoke(IntSize.m7002boximpl(j10))).m6976unboximpl();
        Slide slide2 = this.exit.getData$animation_release().getSlide();
        long jM6978getZeronOccac2 = (slide2 == null || (slideOffset = slide2.getSlideOffset()) == null) ? IntOffset.Companion.m6978getZeronOccac() : ((IntOffset) slideOffset.invoke(IntSize.m7002boximpl(j10))).m6976unboximpl();
        int i10 = WhenMappings.$EnumSwitchMapping$0[enterExitState.ordinal()];
        if (i10 == 1) {
            return IntOffset.Companion.m6978getZeronOccac();
        }
        if (i10 == 2) {
            return jM6978getZeronOccac;
        }
        if (i10 == 3) {
            return jM6978getZeronOccac2;
        }
        throw new o();
    }

    /* JADX INFO: renamed from: targetOffsetByState-oFUgxo0, reason: not valid java name */
    public final long m85targetOffsetByStateoFUgxo0(EnterExitState enterExitState, long j10) {
        if (this.currentAlignment == null) {
            return IntOffset.Companion.m6978getZeronOccac();
        }
        if (getAlignment() == null) {
            return IntOffset.Companion.m6978getZeronOccac();
        }
        if (s.b(this.currentAlignment, getAlignment())) {
            return IntOffset.Companion.m6978getZeronOccac();
        }
        int i10 = WhenMappings.$EnumSwitchMapping$0[enterExitState.ordinal()];
        if (i10 == 1) {
            return IntOffset.Companion.m6978getZeronOccac();
        }
        if (i10 == 2) {
            return IntOffset.Companion.m6978getZeronOccac();
        }
        if (i10 != 3) {
            throw new o();
        }
        ChangeSize changeSize = this.exit.getData$animation_release().getChangeSize();
        if (changeSize == null) {
            return IntOffset.Companion.m6978getZeronOccac();
        }
        long jM7014unboximpl = ((IntSize) changeSize.getSize().invoke(IntSize.m7002boximpl(j10))).m7014unboximpl();
        Alignment alignment = getAlignment();
        s.d(alignment);
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        long jMo3605alignKFBX0sM = alignment.mo3605alignKFBX0sM(j10, jM7014unboximpl, layoutDirection);
        Alignment alignment2 = this.currentAlignment;
        s.d(alignment2);
        return IntOffset.m6970minusqkQi6aY(jMo3605alignKFBX0sM, alignment2.mo3605alignKFBX0sM(j10, jM7014unboximpl, layoutDirection));
    }
}
