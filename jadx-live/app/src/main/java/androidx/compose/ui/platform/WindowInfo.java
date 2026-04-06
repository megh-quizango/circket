package androidx.compose.ui.platform;

import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.IntSize;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public interface WindowInfo {
    /* JADX INFO: renamed from: getContainerSize-YbymL2g */
    default long mo6018getContainerSizeYbymL2g() {
        long j10 = Integer.MIN_VALUE;
        return IntSize.m7005constructorimpl((j10 & 4294967295L) | (j10 << 32));
    }

    /* JADX INFO: renamed from: getKeyboardModifiers-k7X9c1A */
    default int mo6019getKeyboardModifiersk7X9c1A() {
        return WindowInfoImpl.Companion.getGlobalKeyboardModifiers$ui_release().getValue().m5482unboximpl();
    }

    boolean isWindowFocused();
}
