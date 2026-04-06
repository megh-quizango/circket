package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class DraggableAnchorsNode$measure$1 extends t implements c {
    final /* synthetic */ Placeable $placeable;
    final /* synthetic */ MeasureScope $this_measure;
    final /* synthetic */ DraggableAnchorsNode<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableAnchorsNode$measure$1(MeasureScope measureScope, DraggableAnchorsNode<T> draggableAnchorsNode, Placeable placeable) {
        super(1);
        this.$this_measure = measureScope;
        this.this$0 = draggableAnchorsNode;
        this.$placeable = placeable;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Placeable.PlacementScope) obj);
        return r0.f1833a;
    }

    public final void invoke(Placeable.PlacementScope placementScope) {
        float fPositionOf = this.$this_measure.isLookingAhead() ? this.this$0.getState().getAnchors().positionOf(this.this$0.getState().getTargetValue()) : this.this$0.getState().requireOffset();
        float f = this.this$0.getOrientation() == Orientation.Horizontal ? fPositionOf : 0.0f;
        if (this.this$0.getOrientation() != Orientation.Vertical) {
            fPositionOf = 0.0f;
        }
        Placeable.PlacementScope.place$default(placementScope, this.$placeable, u9.c.b(f), u9.c.b(fPositionOf), 0.0f, 4, null);
    }
}
