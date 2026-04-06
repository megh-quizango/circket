package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.util.MathHelpersKt;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public final class DrawerPredictiveBackState {
    public static final int $stable = 0;
    private final MutableState swipeEdgeMatchesDrawer$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.TRUE, null, 2, null);
    private final MutableFloatState scaleXDistance$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
    private final MutableFloatState scaleYDistance$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);

    public final void clear() {
        setSwipeEdgeMatchesDrawer(true);
        setScaleXDistance(0.0f);
        setScaleYDistance(0.0f);
    }

    public final float getScaleXDistance() {
        return this.scaleXDistance$delegate.getFloatValue();
    }

    public final float getScaleYDistance() {
        return this.scaleYDistance$delegate.getFloatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getSwipeEdgeMatchesDrawer() {
        return ((Boolean) this.swipeEdgeMatchesDrawer$delegate.getValue()).booleanValue();
    }

    public final void setScaleXDistance(float f) {
        this.scaleXDistance$delegate.setFloatValue(f);
    }

    public final void setScaleYDistance(float f) {
        this.scaleYDistance$delegate.setFloatValue(f);
    }

    public final void setSwipeEdgeMatchesDrawer(boolean z10) {
        this.swipeEdgeMatchesDrawer$delegate.setValue(Boolean.valueOf(z10));
    }

    public final void update(float f, boolean z10, boolean z11, float f8, float f10, float f11) {
        setSwipeEdgeMatchesDrawer(z10 != z11);
        if (!getSwipeEdgeMatchesDrawer()) {
            f8 = f10;
        }
        setScaleXDistance(MathHelpersKt.lerp(0.0f, f8, f));
        setScaleYDistance(MathHelpersKt.lerp(0.0f, f11, f));
    }
}
