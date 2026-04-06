package androidx.compose.ui.semantics;

import androidx.compose.ui.geometry.Rect;
import d9.q;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class TopBottomBoundsComparator implements Comparator<q> {
    public static final TopBottomBoundsComparator INSTANCE = new TopBottomBoundsComparator();

    private TopBottomBoundsComparator() {
    }

    @Override // java.util.Comparator
    public int compare(q qVar, q qVar2) {
        int iCompare = Float.compare(((Rect) qVar.f1832j).getTop(), ((Rect) qVar2.f1832j).getTop());
        return iCompare != 0 ? iCompare : Float.compare(((Rect) qVar.f1832j).getBottom(), ((Rect) qVar2.f1832j).getBottom());
    }
}
