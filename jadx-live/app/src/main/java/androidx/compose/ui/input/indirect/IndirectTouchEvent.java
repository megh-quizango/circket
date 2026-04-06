package androidx.compose.ui.input.indirect;

import androidx.compose.ui.ExperimentalIndirectTouchTypeApi;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalIndirectTouchTypeApi
public interface IndirectTouchEvent {
    /* JADX INFO: renamed from: getPosition-F1C5BW0 */
    long mo4943getPositionF1C5BW0();

    /* JADX INFO: renamed from: getType-LxEHWp8 */
    int mo4944getTypeLxEHWp8();

    long getUptimeMillis();
}
