package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextLayoutResultProxyKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: coerceIn-3MmeM6k, reason: not valid java name */
    public static final long m1122coerceIn3MmeM6k(long j10, Rect rect) {
        return OffsetKt.Offset(Offset.m3888getXimpl(j10) < rect.getLeft() ? rect.getLeft() : Offset.m3888getXimpl(j10) > rect.getRight() ? rect.getRight() : Offset.m3888getXimpl(j10), Offset.m3889getYimpl(j10) < rect.getTop() ? rect.getTop() : Offset.m3889getYimpl(j10) > rect.getBottom() ? rect.getBottom() : Offset.m3889getYimpl(j10));
    }
}
