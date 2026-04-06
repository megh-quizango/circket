package androidx.compose.ui.layout;

import androidx.core.graphics.Insets;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ValueInsets_androidKt {
    private static final long ZeroValueInsets = ValueInsets.m5655constructorimpl(0);
    private static final long UnsetValueInsets = ValueInsets.m5655constructorimpl(-1);

    public static final long ValueInsets(Insets insets) {
        return ValueInsets.m5655constructorimpl((((long) insets.left) << 48) | (((long) insets.top) << 32) | (((long) insets.right) << 16) | ((long) insets.bottom));
    }

    public static final long getUnsetValueInsets() {
        return UnsetValueInsets;
    }

    public static final long getZeroValueInsets() {
        return ZeroValueInsets;
    }

    public static final long ValueInsets(int i10, int i11, int i12, int i13) {
        return ValueInsets.m5655constructorimpl((((long) i11) << 32) | (((long) i10) << 48) | (((long) i12) << 16) | ((long) i13));
    }
}
