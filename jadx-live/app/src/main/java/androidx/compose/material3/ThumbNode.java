package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.material3.tokens.SwitchTokens;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ea.f0;
import ha.k;
import k9.e;
import k9.j;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ThumbNode extends Modifier.Node implements LayoutModifierNode {
    private boolean checked;
    private float initialOffset = Float.NaN;
    private float initialSize = Float.NaN;
    private InteractionSource interactionSource;
    private boolean isPressed;
    private Animatable<Float, AnimationVector1D> offsetAnim;
    private Animatable<Float, AnimationVector1D> sizeAnim;

    /* JADX INFO: renamed from: androidx.compose.material3.ThumbNode$onAttach$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.compose.material3.ThumbNode$onAttach$1", f = "Switch.kt", l = {220}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements s9.e {
        int label;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return ThumbNode.this.new AnonymousClass1(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                final j0 j0Var = new j0();
                ha.j interactions = ThumbNode.this.getInteractionSource().getInteractions();
                final ThumbNode thumbNode = ThumbNode.this;
                k kVar = new k() { // from class: androidx.compose.material3.ThumbNode.onAttach.1.1
                    @Override // ha.k
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, i9.e eVar) {
                        return emit((Interaction) obj2, (i9.e<? super r0>) eVar);
                    }

                    public final Object emit(Interaction interaction, i9.e<? super r0> eVar) {
                        if (interaction instanceof PressInteraction.Press) {
                            j0Var.f2477j++;
                        } else if (interaction instanceof PressInteraction.Release) {
                            j0 j0Var2 = j0Var;
                            j0Var2.f2477j--;
                        } else if (interaction instanceof PressInteraction.Cancel) {
                            j0 j0Var3 = j0Var;
                            j0Var3.f2477j--;
                        }
                        boolean z10 = j0Var.f2477j > 0;
                        if (thumbNode.isPressed != z10) {
                            thumbNode.isPressed = z10;
                            LayoutModifierNodeKt.invalidateMeasurement(thumbNode);
                        }
                        return r0.f1833a;
                    }
                };
                this.label = 1;
                if (interactions.collect(kVar, this) == aVar) {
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

    public ThumbNode(InteractionSource interactionSource, boolean z10) {
        this.interactionSource = interactionSource;
        this.checked = z10;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final InteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        float fMo374toPx0680j_4 = measureScope.mo374toPx0680j_4(this.isPressed ? SwitchTokens.INSTANCE.m3289getPressedHandleWidthD9Ej5fM() : ((measurable.maxIntrinsicHeight(Constraints.m6792getMaxWidthimpl(j10)) != 0 && measurable.maxIntrinsicWidth(Constraints.m6791getMaxHeightimpl(j10)) != 0) || this.checked) ? SwitchKt.getThumbDiameter() : SwitchKt.getUncheckedThumbDiameter());
        Animatable<Float, AnimationVector1D> animatable = this.sizeAnim;
        int iFloatValue = (int) (animatable != null ? animatable.getValue().floatValue() : fMo374toPx0680j_4);
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(Constraints.Companion.m6802fixedJhjzzOo(iFloatValue, iFloatValue));
        float fMo374toPx0680j_42 = measureScope.mo374toPx0680j_4(Dp.m6839constructorimpl(Dp.m6839constructorimpl(SwitchKt.SwitchHeight - measureScope.mo370toDpu2uoSUM(fMo374toPx0680j_4)) / 2.0f));
        float fMo374toPx0680j_43 = measureScope.mo374toPx0680j_4(Dp.m6839constructorimpl(Dp.m6839constructorimpl(SwitchKt.SwitchWidth - SwitchKt.getThumbDiameter()) - SwitchKt.ThumbPadding));
        boolean z10 = this.isPressed;
        if (z10 && this.checked) {
            fMo374toPx0680j_42 = fMo374toPx0680j_43 - measureScope.mo374toPx0680j_4(SwitchTokens.INSTANCE.m3295getTrackOutlineWidthD9Ej5fM());
        } else if (z10 && !this.checked) {
            fMo374toPx0680j_42 = measureScope.mo374toPx0680j_4(SwitchTokens.INSTANCE.m3295getTrackOutlineWidthD9Ej5fM());
        } else if (this.checked) {
            fMo374toPx0680j_42 = fMo374toPx0680j_43;
        }
        Animatable<Float, AnimationVector1D> animatable2 = this.sizeAnim;
        if (!s.a(animatable2 != null ? animatable2.getTargetValue() : null, fMo374toPx0680j_4)) {
            f0.J(getCoroutineScope(), null, new ThumbNode$measure$1(this, fMo374toPx0680j_4, null), 3);
        }
        Animatable<Float, AnimationVector1D> animatable3 = this.offsetAnim;
        if (!s.a(animatable3 != null ? animatable3.getTargetValue() : null, fMo374toPx0680j_42)) {
            f0.J(getCoroutineScope(), null, new ThumbNode$measure$2(this, fMo374toPx0680j_42, null), 3);
        }
        if (Float.isNaN(this.initialSize) && Float.isNaN(this.initialOffset)) {
            this.initialSize = fMo374toPx0680j_4;
            this.initialOffset = fMo374toPx0680j_42;
        }
        return MeasureScope.layout$default(measureScope, iFloatValue, iFloatValue, null, new ThumbNode$measure$3(placeableMo5543measureBRTryo0, this, fMo374toPx0680j_42), 4, null);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
        f0.J(getCoroutineScope(), null, new AnonymousClass1(null), 3);
    }

    public final void setChecked(boolean z10) {
        this.checked = z10;
    }

    public final void setInteractionSource(InteractionSource interactionSource) {
        this.interactionSource = interactionSource;
    }

    public final void update() {
        if (this.sizeAnim == null && !Float.isNaN(this.initialSize)) {
            this.sizeAnim = AnimatableKt.Animatable$default(this.initialSize, 0.0f, 2, null);
        }
        if (this.offsetAnim != null || Float.isNaN(this.initialOffset)) {
            return;
        }
        this.offsetAnim = AnimatableKt.Animatable$default(this.initialOffset, 0.0f, 2, null);
    }
}
