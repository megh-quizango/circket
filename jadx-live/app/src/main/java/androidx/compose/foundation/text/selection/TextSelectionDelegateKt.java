package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.unit.IntSize;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextSelectionDelegateKt {
    public static final float getHorizontalPosition(TextLayoutResult textLayoutResult, int i10, boolean z10, boolean z11) {
        return textLayoutResult.getHorizontalPosition(i10, textLayoutResult.getBidiRunDirection(((!z10 || z11) && (z10 || !z11)) ? Math.max(i10 + (-1), 0) : i10) == textLayoutResult.getParagraphDirection(i10));
    }

    public static final long getSelectionHandleCoordinates(TextLayoutResult textLayoutResult, int i10, boolean z10, boolean z11) {
        int lineForOffset = textLayoutResult.getLineForOffset(i10);
        return lineForOffset >= textLayoutResult.getLineCount() ? Offset.Companion.m3903getUnspecifiedF1C5BW0() : OffsetKt.Offset(h.b(getHorizontalPosition(textLayoutResult, i10, z10, z11), 0.0f, IntSize.m7010getWidthimpl(textLayoutResult.m6277getSizeYbymL2g())), h.b(textLayoutResult.getLineBottom(lineForOffset), 0.0f, IntSize.m7009getHeightimpl(textLayoutResult.m6277getSizeYbymL2g())));
    }
}
