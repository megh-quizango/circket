package androidx.compose.animation;

import androidx.compose.ui.graphics.Color;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ColorVectorConverterKt {
    private static final c ColorToVector = ColorVectorConverterKt$ColorToVector$1.INSTANCE;

    public static final c getVectorConverter(Color.Companion companion) {
        return ColorToVector;
    }
}
