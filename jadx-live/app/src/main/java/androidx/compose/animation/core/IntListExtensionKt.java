package androidx.compose.animation.core;

import androidx.collection.IntList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class IntListExtensionKt {
    public static final int binarySearch(IntList intList, int i10) {
        return binarySearch$default(intList, i10, 0, 0, 6, null);
    }

    public static /* synthetic */ int binarySearch$default(IntList intList, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = intList.getSize();
        }
        return binarySearch(intList, i10, i11, i12);
    }

    public static final int binarySearch(IntList intList, int i10, int i11) {
        return binarySearch$default(intList, i10, i11, 0, 4, null);
    }

    public static final int binarySearch(IntList intList, int i10, int i11, int i12) {
        if (!(i11 <= i12)) {
            PreconditionsKt.throwIllegalArgumentException("fromIndex(" + i11 + ") > toIndex(" + i12 + ')');
        }
        if (i11 >= 0) {
            if (i12 > intList.getSize()) {
                throw new IndexOutOfBoundsException(a5.a.h(i12, "Index out of range: "));
            }
            int i13 = i12 - 1;
            while (i11 <= i13) {
                int i14 = (i11 + i13) >>> 1;
                int i15 = intList.get(i14);
                if (i15 < i10) {
                    i11 = i14 + 1;
                } else {
                    if (i15 <= i10) {
                        return i14;
                    }
                    i13 = i14 - 1;
                }
            }
            return -(i11 + 1);
        }
        throw new IndexOutOfBoundsException(a5.a.h(i11, "Index out of range: "));
    }
}
