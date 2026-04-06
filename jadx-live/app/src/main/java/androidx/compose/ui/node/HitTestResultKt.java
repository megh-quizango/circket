package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class HitTestResultKt {
    private static final long IS_IN_EXPANDED_BOUNDS = 2;
    private static final long IS_IN_LAYER = 1;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long DistanceAndFlags(float f, boolean z10, boolean z11) {
        return DistanceAndFlags.m5713constructorimpl((((z10 ? 1L : 0L) | (z11 ? IS_IN_EXPANDED_BOUNDS : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
    }

    public static /* synthetic */ long DistanceAndFlags$default(float f, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return DistanceAndFlags(f, z10, z11);
    }
}
