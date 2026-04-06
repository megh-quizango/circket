package androidx.compose.ui.text;

import androidx.compose.ui.text.style.TextOverflow;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class TextMeasurerKt {
    private static final int DefaultCacheSize = 8;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: isEllipsis-MW5-ApA, reason: not valid java name */
    public static final boolean m6284isEllipsisMW5ApA(int i10) {
        TextOverflow.Companion companion = TextOverflow.Companion;
        return TextOverflow.m6765equalsimpl0(i10, companion.m6775getEllipsisgIe3tQ8()) || TextOverflow.m6765equalsimpl0(i10, companion.m6777getStartEllipsisgIe3tQ8()) || TextOverflow.m6765equalsimpl0(i10, companion.m6776getMiddleEllipsisgIe3tQ8());
    }
}
