package androidx.compose.ui.input.indirect;

import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class AndroidIndirectTouchEvent implements PlatformIndirectTouchEvent {
    public static final int $stable = 8;
    private final MotionEvent nativeEvent;
    private final long position;
    private final int type;
    private final long uptimeMillis;

    public /* synthetic */ AndroidIndirectTouchEvent(long j10, long j11, int i10, MotionEvent motionEvent, k kVar) {
        this(j10, j11, i10, motionEvent);
    }

    public final MotionEvent getNativeEvent$ui_release() {
        return this.nativeEvent;
    }

    @Override // androidx.compose.ui.input.indirect.IndirectTouchEvent
    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public long mo4943getPositionF1C5BW0() {
        return this.position;
    }

    @Override // androidx.compose.ui.input.indirect.IndirectTouchEvent
    /* JADX INFO: renamed from: getType-LxEHWp8, reason: not valid java name */
    public int mo4944getTypeLxEHWp8() {
        return this.type;
    }

    @Override // androidx.compose.ui.input.indirect.IndirectTouchEvent
    public long getUptimeMillis() {
        return this.uptimeMillis;
    }

    private AndroidIndirectTouchEvent(long j10, long j11, int i10, MotionEvent motionEvent) {
        this.position = j10;
        this.uptimeMillis = j11;
        this.type = i10;
        this.nativeEvent = motionEvent;
    }
}
