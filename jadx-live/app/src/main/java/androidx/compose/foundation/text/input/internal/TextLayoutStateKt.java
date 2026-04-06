package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextLayoutStateKt {
    /* JADX INFO: renamed from: coerceIn-3MmeM6k, reason: not valid java name */
    public static final long m1248coerceIn3MmeM6k(long j10, Rect rect) {
        return OffsetKt.Offset(Offset.m3888getXimpl(j10) < rect.getLeft() ? rect.getLeft() : Offset.m3888getXimpl(j10) > rect.getRight() ? rect.getRight() : Offset.m3888getXimpl(j10), Offset.m3889getYimpl(j10) < rect.getTop() ? rect.getTop() : Offset.m3889getYimpl(j10) > rect.getBottom() ? rect.getBottom() : Offset.m3889getYimpl(j10));
    }

    /* JADX INFO: renamed from: fromDecorationToTextLayout-Uv8p0NA, reason: not valid java name */
    public static final long m1249fromDecorationToTextLayoutUv8p0NA(TextLayoutState textLayoutState, long j10) {
        Offset offsetM3877boximpl;
        LayoutCoordinates textLayoutNodeCoordinates = textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            LayoutCoordinates decoratorNodeCoordinates = textLayoutState.getDecoratorNodeCoordinates();
            if (decoratorNodeCoordinates != null) {
                offsetM3877boximpl = Offset.m3877boximpl((textLayoutNodeCoordinates.isAttached() && decoratorNodeCoordinates.isAttached()) ? textLayoutNodeCoordinates.mo5552localPositionOfR5De75A(decoratorNodeCoordinates, j10) : j10);
            } else {
                offsetM3877boximpl = null;
            }
            if (offsetM3877boximpl != null) {
                return offsetM3877boximpl.m3898unboximpl();
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: fromTextLayoutToCore-Uv8p0NA, reason: not valid java name */
    public static final long m1250fromTextLayoutToCoreUv8p0NA(TextLayoutState textLayoutState, long j10) {
        LayoutCoordinates textLayoutNodeCoordinates = textLayoutState.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            Offset offsetM3877boximpl = null;
            if (!textLayoutNodeCoordinates.isAttached()) {
                textLayoutNodeCoordinates = null;
            }
            if (textLayoutNodeCoordinates != null) {
                LayoutCoordinates coreNodeCoordinates = textLayoutState.getCoreNodeCoordinates();
                if (coreNodeCoordinates != null) {
                    if (!coreNodeCoordinates.isAttached()) {
                        coreNodeCoordinates = null;
                    }
                    if (coreNodeCoordinates != null) {
                        offsetM3877boximpl = Offset.m3877boximpl(coreNodeCoordinates.mo5552localPositionOfR5De75A(textLayoutNodeCoordinates, j10));
                    }
                }
                if (offsetM3877boximpl != null) {
                    return offsetM3877boximpl.m3898unboximpl();
                }
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: fromWindowToDecoration-Uv8p0NA, reason: not valid java name */
    public static final long m1251fromWindowToDecorationUv8p0NA(TextLayoutState textLayoutState, long j10) {
        LayoutCoordinates decoratorNodeCoordinates = textLayoutState.getDecoratorNodeCoordinates();
        return (decoratorNodeCoordinates == null || !decoratorNodeCoordinates.isAttached()) ? j10 : decoratorNodeCoordinates.mo5560windowToLocalMKHz9U(j10);
    }
}
