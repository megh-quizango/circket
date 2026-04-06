package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import ea.f0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class TabIndicatorOffsetNode extends Modifier.Node implements LayoutModifierNode {
    public static final int $stable = 8;
    private boolean followContentSize;
    private Dp initialOffset;
    private Dp initialWidth;
    private Animatable<Dp, AnimationVector1D> offsetAnimatable;
    private int selectedTabIndex;
    private State<? extends List<TabPosition>> tabPositionsState;
    private Animatable<Dp, AnimationVector1D> widthAnimatable;

    public TabIndicatorOffsetNode(State<? extends List<TabPosition>> state, int i10, boolean z10) {
        this.tabPositionsState = state;
        this.selectedTabIndex = i10;
        this.followContentSize = z10;
    }

    public final boolean getFollowContentSize() {
        return this.followContentSize;
    }

    public final int getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    public final State<List<TabPosition>> getTabPositionsState() {
        return this.tabPositionsState;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        if (this.tabPositionsState.getValue().isEmpty()) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, TabIndicatorOffsetNode$measure$1.INSTANCE, 4, null);
        }
        float fM2346getContentWidthD9Ej5fM = this.followContentSize ? this.tabPositionsState.getValue().get(this.selectedTabIndex).m2346getContentWidthD9Ej5fM() : this.tabPositionsState.getValue().get(this.selectedTabIndex).m2349getWidthD9Ej5fM();
        Dp dp = this.initialWidth;
        if (dp != null) {
            Animatable<Dp, AnimationVector1D> animatable = this.widthAnimatable;
            if (animatable == null) {
                animatable = new Animatable<>(dp, VectorConvertersKt.getVectorConverter(Dp.Companion), null, null, 12, null);
                this.widthAnimatable = animatable;
            }
            if (!Dp.m6844equalsimpl0(fM2346getContentWidthD9Ej5fM, animatable.getTargetValue().m6853unboximpl())) {
                f0.J(getCoroutineScope(), null, new TabIndicatorOffsetNode$measure$2(animatable, fM2346getContentWidthD9Ej5fM, null), 3);
            }
        } else {
            this.initialWidth = Dp.m6837boximpl(fM2346getContentWidthD9Ej5fM);
        }
        float fM2347getLeftD9Ej5fM = this.tabPositionsState.getValue().get(this.selectedTabIndex).m2347getLeftD9Ej5fM();
        Dp dp2 = this.initialOffset;
        if (dp2 != null) {
            Animatable<Dp, AnimationVector1D> animatable2 = this.offsetAnimatable;
            if (animatable2 == null) {
                Animatable<Dp, AnimationVector1D> animatable3 = new Animatable<>(dp2, VectorConvertersKt.getVectorConverter(Dp.Companion), null, null, 12, null);
                this.offsetAnimatable = animatable3;
                animatable2 = animatable3;
            }
            if (!Dp.m6844equalsimpl0(fM2347getLeftD9Ej5fM, animatable2.getTargetValue().m6853unboximpl())) {
                f0.J(getCoroutineScope(), null, new TabIndicatorOffsetNode$measure$3(animatable2, fM2347getLeftD9Ej5fM, null), 3);
            }
        } else {
            this.initialOffset = Dp.m6837boximpl(fM2347getLeftD9Ej5fM);
        }
        Animatable<Dp, AnimationVector1D> animatable4 = this.offsetAnimatable;
        if (animatable4 != null) {
            fM2347getLeftD9Ej5fM = animatable4.getValue().m6853unboximpl();
        }
        Animatable<Dp, AnimationVector1D> animatable5 = this.widthAnimatable;
        if (animatable5 != null) {
            fM2346getContentWidthD9Ej5fM = animatable5.getValue().m6853unboximpl();
        }
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(Constraints.m6782copyZbe2FdA$default(j10, measureScope.mo368roundToPx0680j_4(fM2346getContentWidthD9Ej5fM), measureScope.mo368roundToPx0680j_4(fM2346getContentWidthD9Ej5fM), 0, 0, 12, null));
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new TabIndicatorOffsetNode$measure$4(placeableMo5543measureBRTryo0, measureScope, fM2347getLeftD9Ej5fM), 4, null);
    }

    public final void setFollowContentSize(boolean z10) {
        this.followContentSize = z10;
    }

    public final void setSelectedTabIndex(int i10) {
        this.selectedTabIndex = i10;
    }

    public final void setTabPositionsState(State<? extends List<TabPosition>> state) {
        this.tabPositionsState = state;
    }
}
