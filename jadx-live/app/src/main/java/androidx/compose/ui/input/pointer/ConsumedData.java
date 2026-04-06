package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.internal.StabilityInferred;
import d9.e;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@e
public final class ConsumedData {
    public static final int $stable = 8;
    private PointerInputChange change;
    private boolean downChange;
    private boolean positionChange;

    /* JADX WARN: Illegal instructions before constructor call */
    public ConsumedData() {
        boolean z10 = false;
        this(z10, z10, 3, null);
    }

    @e
    public static /* synthetic */ void getDownChange$annotations() {
    }

    @e
    public static /* synthetic */ void getPositionChange$annotations() {
    }

    public final boolean getDownChange() {
        PointerInputChange consumedDelegate$ui_release;
        PointerInputChange pointerInputChange = this.change;
        if (pointerInputChange != null && (consumedDelegate$ui_release = pointerInputChange.getConsumedDelegate$ui_release()) != null) {
            return consumedDelegate$ui_release.getDownChange$ui_release();
        }
        PointerInputChange pointerInputChange2 = this.change;
        return pointerInputChange2 != null ? pointerInputChange2.getDownChange$ui_release() : this.downChange;
    }

    public final boolean getPositionChange() {
        PointerInputChange consumedDelegate$ui_release;
        PointerInputChange pointerInputChange = this.change;
        if (pointerInputChange != null && (consumedDelegate$ui_release = pointerInputChange.getConsumedDelegate$ui_release()) != null) {
            return consumedDelegate$ui_release.getPositionChange$ui_release();
        }
        PointerInputChange pointerInputChange2 = this.change;
        return pointerInputChange2 != null ? pointerInputChange2.getPositionChange$ui_release() : this.positionChange;
    }

    public final void setDownChange(boolean z10) {
        PointerInputChange consumedDelegate$ui_release;
        PointerInputChange pointerInputChange = this.change;
        if (pointerInputChange != null && (consumedDelegate$ui_release = pointerInputChange.getConsumedDelegate$ui_release()) != null) {
            consumedDelegate$ui_release.setDownChange$ui_release(z10);
        }
        PointerInputChange pointerInputChange2 = this.change;
        if (pointerInputChange2 != null) {
            pointerInputChange2.setDownChange$ui_release(z10);
        }
        this.downChange = z10;
    }

    public final void setPositionChange(boolean z10) {
        PointerInputChange consumedDelegate$ui_release;
        PointerInputChange pointerInputChange = this.change;
        if (pointerInputChange != null && (consumedDelegate$ui_release = pointerInputChange.getConsumedDelegate$ui_release()) != null) {
            consumedDelegate$ui_release.setPositionChange$ui_release(z10);
        }
        PointerInputChange pointerInputChange2 = this.change;
        if (pointerInputChange2 != null) {
            pointerInputChange2.setPositionChange$ui_release(z10);
        }
        this.positionChange = z10;
    }

    public ConsumedData(boolean z10, boolean z11) {
        this.positionChange = z10;
        this.downChange = z11;
    }

    public /* synthetic */ ConsumedData(boolean z10, boolean z11, int i10, k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }

    public ConsumedData(PointerInputChange pointerInputChange) {
        this(pointerInputChange.getPositionChange$ui_release(), pointerInputChange.getDownChange$ui_release());
        this.change = pointerInputChange;
    }
}
