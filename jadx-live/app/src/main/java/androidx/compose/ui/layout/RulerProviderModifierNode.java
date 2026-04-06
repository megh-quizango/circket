package androidx.compose.ui.layout;

import android.graphics.Rect;
import androidx.collection.MutableObjectList;
import androidx.collection.ScatterMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.TraversableNode;
import java.util.List;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class RulerProviderModifierNode extends Modifier.Node implements LayoutModifierNode, TraversableNode {
    private InsetsListener insetsListener;
    private int previousGeneration = -1;
    private final c rulerLambda;

    public RulerProviderModifierNode(InsetsListener insetsListener) {
        this.insetsListener = insetsListener;
        this.rulerLambda = new RulerProviderModifierNode$rulerLambda$1(this, insetsListener);
    }

    public final MutableObjectList<MutableState<Rect>> getCutoutRects() {
        return this.insetsListener.getDisplayCutouts();
    }

    public final List<RectRulers> getCutoutRulers() {
        return this.insetsListener.getDisplayCutoutRulers();
    }

    public final MutableIntState getGeneration() {
        return this.insetsListener.getGeneration();
    }

    public final InsetsListener getInsetsListener() {
        return this.insetsListener;
    }

    public final ScatterMap<Object, WindowWindowInsetsAnimationValues> getInsetsValues() {
        return this.insetsListener.getInsetsValues();
    }

    public final int getPreviousGeneration() {
        return this.previousGeneration;
    }

    public final c getRulerLambda() {
        return this.rulerLambda;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public Object getTraverseKey() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo82measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(j10);
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, this.rulerLambda, new RulerProviderModifierNode$measure$1(placeableMo5543measureBRTryo0), 4, null);
    }

    public final void setInsetsListener(InsetsListener insetsListener) {
        if (this.insetsListener != insetsListener) {
            this.insetsListener = insetsListener;
            LayoutModifierNodeKt.requestRemeasure(this);
        }
    }

    public final void setPreviousGeneration(int i10) {
        this.previousGeneration = i10;
    }
}
