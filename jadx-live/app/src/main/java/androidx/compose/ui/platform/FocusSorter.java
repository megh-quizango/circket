package androidx.compose.ui.platform;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import e9.t;
import java.util.Arrays;
import java.util.Comparator;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class FocusSorter {
    private static int lastPoolIndex;
    private static final Comparator<View> sidesComparator;
    private static final Comparator<View> topsComparator;
    public static final FocusSorter INSTANCE = new FocusSorter();
    private static final MutableObjectList<Rect> rectPool = new MutableObjectList<>(0, 1, null);
    private static int rtlMult = 1;
    private static final MutableScatterMap<View, Rect> rectByView = ScatterMapKt.mutableScatterMapOf();

    static {
        final int i10 = 0;
        topsComparator = new Comparator() { // from class: androidx.compose.ui.platform.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                View view = (View) obj;
                View view2 = (View) obj2;
                switch (i10) {
                    case 0:
                        return FocusSorter.topsComparator$lambda$0(view, view2);
                    default:
                        return FocusSorter.sidesComparator$lambda$1(view, view2);
                }
            }
        };
        final int i11 = 1;
        sidesComparator = new Comparator() { // from class: androidx.compose.ui.platform.l
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                View view = (View) obj;
                View view2 = (View) obj2;
                switch (i11) {
                    case 0:
                        return FocusSorter.topsComparator$lambda$0(view, view2);
                    default:
                        return FocusSorter.sidesComparator$lambda$1(view, view2);
                }
            }
        };
    }

    private FocusSorter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sidesComparator$lambda$1(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        MutableScatterMap<View, Rect> mutableScatterMap = rectByView;
        Rect rect = mutableScatterMap.get(view);
        s.d(rect);
        Rect rect2 = rect;
        Rect rect3 = mutableScatterMap.get(view2);
        s.d(rect3);
        Rect rect4 = rect3;
        int i10 = rect2.left - rect4.left;
        return i10 == 0 ? (rect2.right - rect4.right) * rtlMult : i10 * rtlMult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int topsComparator$lambda$0(View view, View view2) {
        if (view == view2) {
            return 0;
        }
        MutableScatterMap<View, Rect> mutableScatterMap = rectByView;
        Rect rect = mutableScatterMap.get(view);
        s.d(rect);
        Rect rect2 = rect;
        Rect rect3 = mutableScatterMap.get(view2);
        s.d(rect3);
        Rect rect4 = rect3;
        int i10 = rect2.top - rect4.top;
        return i10 == 0 ? rect2.bottom - rect4.bottom : i10;
    }

    public final int getLastPoolIndex() {
        return lastPoolIndex;
    }

    public final MutableScatterMap<View, Rect> getRectByView() {
        return rectByView;
    }

    public final MutableObjectList<Rect> getRectPool() {
        return rectPool;
    }

    public final int getRtlMult() {
        return rtlMult;
    }

    public final Comparator<View> getSidesComparator() {
        return sidesComparator;
    }

    public final Comparator<View> getTopsComparator() {
        return topsComparator;
    }

    public final void setLastPoolIndex(int i10) {
        lastPoolIndex = i10;
    }

    public final void setRtlMult(int i10) {
        rtlMult = i10;
    }

    public final void sort(View[] viewArr, ViewGroup viewGroup, boolean z10) {
        int length = viewArr.length;
        if (length < 2) {
            return;
        }
        int size = length - rectPool.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            rectPool.add(new Rect());
        }
        for (View view : viewArr) {
            MutableObjectList<Rect> mutableObjectList = rectPool;
            int i11 = lastPoolIndex;
            lastPoolIndex = i11 + 1;
            Rect rect = mutableObjectList.get(i11);
            view.getDrawingRect(rect);
            viewGroup.offsetDescendantRectToMyCoords(view, rect);
            rectByView.set(view, rect);
        }
        t.v(viewArr, topsComparator);
        Rect rect2 = rectByView.get(viewArr[0]);
        s.d(rect2);
        int iMax = rect2.bottom;
        rtlMult = z10 ? -1 : 1;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            Rect rect3 = rectByView.get(viewArr[i13]);
            s.d(rect3);
            Rect rect4 = rect3;
            if (rect4.top >= iMax) {
                if (i13 - i12 > 1) {
                    Comparator<View> comparator = sidesComparator;
                    s.g(comparator, "comparator");
                    Arrays.sort(viewArr, i12, i13, comparator);
                }
                iMax = rect4.bottom;
                i12 = i13;
            } else {
                iMax = Math.max(iMax, rect4.bottom);
            }
        }
        if (length - i12 > 1) {
            Comparator<View> comparator2 = sidesComparator;
            s.g(comparator2, "comparator");
            Arrays.sort(viewArr, i12, length, comparator2);
        }
        lastPoolIndex = 0;
        rectByView.clear();
    }
}
