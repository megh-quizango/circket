package androidx.compose.ui.input.indirect;

import android.view.MotionEvent;
import androidx.compose.ui.ExperimentalIndirectTouchTypeApi;
import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidIndirectTouchEvent_androidKt {
    @ExperimentalIndirectTouchTypeApi
    public static final IndirectTouchEvent IndirectTouchEvent(MotionEvent motionEvent) {
        float x3 = motionEvent.getX();
        return new AndroidIndirectTouchEvent(Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (Float.floatToRawIntBits(x3) << 32)), motionEvent.getEventTime(), convertActionToIndirectTouchEventType(motionEvent.getActionMasked()), motionEvent, null);
    }

    public static final int convertActionToIndirectTouchEventType(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? IndirectTouchEventType.Companion.m4955getUnknownLxEHWp8() : IndirectTouchEventType.Companion.m4952getMoveLxEHWp8() : IndirectTouchEventType.Companion.m4954getReleaseLxEHWp8() : IndirectTouchEventType.Companion.m4953getPressLxEHWp8();
    }

    public static final MotionEvent getNativeEvent(IndirectTouchEvent indirectTouchEvent) {
        s.e(indirectTouchEvent, "null cannot be cast to non-null type androidx.compose.ui.input.indirect.AndroidIndirectTouchEvent");
        return ((AndroidIndirectTouchEvent) indirectTouchEvent).getNativeEvent$ui_release();
    }

    @ExperimentalIndirectTouchTypeApi
    public static /* synthetic */ void getNativeEvent$annotations(IndirectTouchEvent indirectTouchEvent) {
    }
}
