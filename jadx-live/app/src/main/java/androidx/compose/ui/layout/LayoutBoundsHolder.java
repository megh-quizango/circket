package androidx.compose.ui.layout;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.annotation.FrequentlyChangingValue;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.spatial.RelativeLayoutBounds;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class LayoutBoundsHolder {
    public static final int $stable = 0;
    private final MutableState bounds$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX WARN: Multi-variable type inference failed */
    @FrequentlyChangingValue
    public final RelativeLayoutBounds getBounds() {
        return (RelativeLayoutBounds) this.bounds$delegate.getValue();
    }

    public final void setBounds$ui_release(RelativeLayoutBounds relativeLayoutBounds) {
        this.bounds$delegate.setValue(relativeLayoutBounds);
    }
}
