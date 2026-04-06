package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class AndroidConfig implements ScrollConfig {
    public static final AndroidConfig INSTANCE = new AndroidConfig();

    private AndroidConfig() {
    }

    @Override // androidx.compose.foundation.gestures.ScrollConfig
    /* JADX INFO: renamed from: calculateMouseWheelScroll-8xgXZGE, reason: not valid java name */
    public long mo395calculateMouseWheelScroll8xgXZGE(Density density, PointerEvent pointerEvent, long j10) {
        List<PointerInputChange> changes = pointerEvent.getChanges();
        Offset offsetM3877boximpl = Offset.m3877boximpl(Offset.Companion.m3904getZeroF1C5BW0());
        int size = changes.size();
        for (int i10 = 0; i10 < size; i10++) {
            offsetM3877boximpl = Offset.m3877boximpl(Offset.m3893plusMKHz9U(offsetM3877boximpl.m3898unboximpl(), changes.get(i10).m5417getScrollDeltaF1C5BW0()));
        }
        return Offset.m3895timestuRUvjQ(offsetM3877boximpl.m3898unboximpl(), -density.mo374toPx0680j_4(Dp.m6839constructorimpl(64)));
    }
}
