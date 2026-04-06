package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.annotation.RequiresApi;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(29)
final class MotionEventHelper {
    public static final MotionEventHelper INSTANCE = new MotionEventHelper();

    private MotionEventHelper() {
    }

    /* JADX INFO: renamed from: toRawOffset-dBAh8RU, reason: not valid java name */
    public final long m5346toRawOffsetdBAh8RU(MotionEvent motionEvent, int i10) {
        float rawX = motionEvent.getRawX(i10);
        return Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(motionEvent.getRawY(i10))) & 4294967295L) | (Float.floatToRawIntBits(rawX) << 32));
    }
}
