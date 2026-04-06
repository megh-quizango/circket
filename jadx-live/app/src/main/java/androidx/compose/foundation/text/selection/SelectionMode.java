package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public enum SelectionMode {
    Vertical { // from class: androidx.compose.foundation.text.selection.SelectionMode.Vertical
        @Override // androidx.compose.foundation.text.selection.SelectionMode
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo1434compare3MmeM6k$foundation_release(long j10, Rect rect) {
            if (SelectionManagerKt.m1425containsInclusiveUv8p0NA(rect, j10)) {
                return 0;
            }
            if (Offset.m3889getYimpl(j10) < rect.getTop()) {
                return -1;
            }
            return (Offset.m3888getXimpl(j10) >= rect.getLeft() || Offset.m3889getYimpl(j10) >= rect.getBottom()) ? 1 : -1;
        }
    },
    Horizontal { // from class: androidx.compose.foundation.text.selection.SelectionMode.Horizontal
        @Override // androidx.compose.foundation.text.selection.SelectionMode
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo1434compare3MmeM6k$foundation_release(long j10, Rect rect) {
            if (SelectionManagerKt.m1425containsInclusiveUv8p0NA(rect, j10)) {
                return 0;
            }
            if (Offset.m3888getXimpl(j10) < rect.getLeft()) {
                return -1;
            }
            return (Offset.m3889getYimpl(j10) >= rect.getTop() || Offset.m3888getXimpl(j10) >= rect.getRight()) ? 1 : -1;
        }
    };

    /* synthetic */ SelectionMode(k kVar) {
        this();
    }

    /* JADX INFO: renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    private final boolean m1433containsInclusiveUv8p0NA(Rect rect, long j10) {
        float left = rect.getLeft();
        float right = rect.getRight();
        float fM3888getXimpl = Offset.m3888getXimpl(j10);
        if (left > fM3888getXimpl || fM3888getXimpl > right) {
            return false;
        }
        float top = rect.getTop();
        float bottom = rect.getBottom();
        float fM3889getYimpl = Offset.m3889getYimpl(j10);
        return top <= fM3889getYimpl && fM3889getYimpl <= bottom;
    }

    /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release, reason: not valid java name */
    public abstract int mo1434compare3MmeM6k$foundation_release(long j10, Rect rect);

    /* JADX INFO: renamed from: isSelected-2x9bVx0$foundation_release, reason: not valid java name */
    public final boolean m1435isSelected2x9bVx0$foundation_release(Rect rect, long j10, long j11) {
        if (m1433containsInclusiveUv8p0NA(rect, j10) || m1433containsInclusiveUv8p0NA(rect, j11)) {
            return true;
        }
        return (mo1434compare3MmeM6k$foundation_release(j10, rect) > 0) ^ (mo1434compare3MmeM6k$foundation_release(j11, rect) > 0);
    }
}
