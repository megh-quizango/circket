package androidx.compose.foundation.lazy.grid;

import androidx.annotation.IntRange;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridSpanKt {
    public static final long GridItemSpan(@IntRange(from = 1) int i10) {
        if (i10 > 0) {
            return GridItemSpan.m813constructorimpl(i10);
        }
        throw new IllegalArgumentException("The span value should be higher than 0");
    }
}
