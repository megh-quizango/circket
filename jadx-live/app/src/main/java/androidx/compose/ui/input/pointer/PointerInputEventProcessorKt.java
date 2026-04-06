package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PointerInputEventProcessorKt {
    public static final int ProcessResult(boolean z10, boolean z11, boolean z12) {
        return ProcessResult.m5498constructorimpl((z10 ? 1 : 0) | ((z11 ? 1 : 0) << 1) | ((z12 ? 1 : 0) << 2));
    }

    private static final int toInt(boolean z10) {
        return z10 ? 1 : 0;
    }
}
