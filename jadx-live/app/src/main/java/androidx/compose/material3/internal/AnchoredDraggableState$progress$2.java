package androidx.compose.material3.internal;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$progress$2 extends t implements s9.a {
    final /* synthetic */ AnchoredDraggableState<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableState$progress$2(AnchoredDraggableState<T> anchoredDraggableState) {
        super(0);
        this.this$0 = anchoredDraggableState;
    }

    @Override // s9.a
    public final Float invoke() {
        float fPositionOf = this.this$0.getAnchors().positionOf(this.this$0.getCurrentValue());
        float fPositionOf2 = this.this$0.getAnchors().positionOf(this.this$0.getClosestValue$material3_release()) - fPositionOf;
        float fAbs = Math.abs(fPositionOf2);
        float f = 1.0f;
        if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
            float fRequireOffset = (this.this$0.requireOffset() - fPositionOf) / fPositionOf2;
            if (fRequireOffset < 1.0E-6f) {
                f = 0.0f;
            } else if (fRequireOffset <= 0.999999f) {
                f = fRequireOffset;
            }
        }
        return Float.valueOf(f);
    }
}
