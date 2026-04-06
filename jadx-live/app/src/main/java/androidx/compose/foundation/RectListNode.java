package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class RectListNode extends Modifier.Node implements GlobalPositionAwareModifierNode {
    public static final int $stable = 8;
    private Rect androidRect;
    private c rect;

    public RectListNode(c cVar) {
        this.rect = cVar;
    }

    private final Rect calcBounds(LayoutCoordinates layoutCoordinates, androidx.compose.ui.geometry.Rect rect) {
        LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates);
        long jMo5552localPositionOfR5De75A = layoutCoordinatesFindRootCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates, rect.m3923getTopLeftF1C5BW0());
        long jMo5552localPositionOfR5De75A2 = layoutCoordinatesFindRootCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates, rect.m3924getTopRightF1C5BW0());
        long jMo5552localPositionOfR5De75A3 = layoutCoordinatesFindRootCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates, rect.m3916getBottomLeftF1C5BW0());
        long jMo5552localPositionOfR5De75A4 = layoutCoordinatesFindRootCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates, rect.m3917getBottomRightF1C5BW0());
        float fM3888getXimpl = Offset.m3888getXimpl(jMo5552localPositionOfR5De75A);
        float[] fArr = {Offset.m3888getXimpl(jMo5552localPositionOfR5De75A2), Offset.m3888getXimpl(jMo5552localPositionOfR5De75A3), Offset.m3888getXimpl(jMo5552localPositionOfR5De75A4)};
        for (int i10 = 0; i10 < 3; i10++) {
            fM3888getXimpl = Math.min(fM3888getXimpl, fArr[i10]);
        }
        float fM3889getYimpl = Offset.m3889getYimpl(jMo5552localPositionOfR5De75A);
        float[] fArr2 = {Offset.m3889getYimpl(jMo5552localPositionOfR5De75A2), Offset.m3889getYimpl(jMo5552localPositionOfR5De75A3), Offset.m3889getYimpl(jMo5552localPositionOfR5De75A4)};
        for (int i11 = 0; i11 < 3; i11++) {
            fM3889getYimpl = Math.min(fM3889getYimpl, fArr2[i11]);
        }
        float fM3888getXimpl2 = Offset.m3888getXimpl(jMo5552localPositionOfR5De75A);
        float[] fArr3 = {Offset.m3888getXimpl(jMo5552localPositionOfR5De75A2), Offset.m3888getXimpl(jMo5552localPositionOfR5De75A3), Offset.m3888getXimpl(jMo5552localPositionOfR5De75A4)};
        for (int i12 = 0; i12 < 3; i12++) {
            fM3888getXimpl2 = Math.max(fM3888getXimpl2, fArr3[i12]);
        }
        float fM3889getYimpl2 = Offset.m3889getYimpl(jMo5552localPositionOfR5De75A);
        float[] fArr4 = {Offset.m3889getYimpl(jMo5552localPositionOfR5De75A2), Offset.m3889getYimpl(jMo5552localPositionOfR5De75A3), Offset.m3889getYimpl(jMo5552localPositionOfR5De75A4)};
        for (int i13 = 0; i13 < 3; i13++) {
            fM3889getYimpl2 = Math.max(fM3889getYimpl2, fArr4[i13]);
        }
        return new Rect(u9.c.b(fM3888getXimpl), u9.c.b(fM3889getYimpl), u9.c.b(fM3888getXimpl2), u9.c.b(fM3889getYimpl2));
    }

    private final void replaceRect(Rect rect) {
        MutableVector<Rect> mutableVectorCurrentRects = currentRects();
        Rect rect2 = this.androidRect;
        if (rect2 != null) {
            mutableVectorCurrentRects.remove(rect2);
        }
        if (rect != null && !rect.isEmpty()) {
            mutableVectorCurrentRects.add(rect);
        }
        updateRects(mutableVectorCurrentRects);
        this.androidRect = rect;
    }

    public abstract MutableVector<Rect> currentRects();

    public c getRect() {
        return this.rect;
    }

    public final View getView() {
        return DelegatableNode_androidKt.requireView(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
        super.onDetach();
        replaceRect(null);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(LayoutCoordinates layoutCoordinates) {
        Rect rectCalcBounds;
        if (getRect() == null) {
            androidx.compose.ui.geometry.Rect rectBoundsInRoot = LayoutCoordinatesKt.boundsInRoot(layoutCoordinates);
            rectCalcBounds = new Rect(u9.c.b(rectBoundsInRoot.getLeft()), u9.c.b(rectBoundsInRoot.getTop()), u9.c.b(rectBoundsInRoot.getRight()), u9.c.b(rectBoundsInRoot.getBottom()));
        } else {
            c rect = getRect();
            s.d(rect);
            rectCalcBounds = calcBounds(layoutCoordinates, (androidx.compose.ui.geometry.Rect) rect.invoke(layoutCoordinates));
        }
        replaceRect(rectCalcBounds);
    }

    public void setRect(c cVar) {
        this.rect = cVar;
    }

    public abstract void updateRects(MutableVector<Rect> mutableVector);
}
