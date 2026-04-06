package androidx.compose.ui.draw;

import androidx.compose.runtime.internal.StabilityInferred;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class DrawResult {
    public static final int $stable = 8;
    private c block;

    public DrawResult(c cVar) {
        this.block = cVar;
    }

    public final c getBlock$ui_release() {
        return this.block;
    }

    public final void setBlock$ui_release(c cVar) {
        this.block = cVar;
    }
}
