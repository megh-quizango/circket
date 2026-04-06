package androidx.compose.runtime.collection;

import androidx.compose.foundation.b;
import java.util.List;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class MutableVectorKt {
    public static final <T> MutableVector<T> MutableVector(int i10) {
        s.n();
        throw null;
    }

    public static MutableVector MutableVector$default(int i10, int i11, Object obj) {
        s.n();
        throw null;
    }

    public static final void checkIndex(List<?> list, int i10) {
        int size = list.size();
        if (i10 < 0 || i10 >= size) {
            throwListIndexOutOfBoundsException(i10, size);
        }
    }

    public static final void checkSubIndex(List<?> list, int i10, int i11) {
        if (i10 > i11) {
            throwReversedIndicesException(i10, i11);
        }
        if (i10 < 0) {
            throwNegativeIndexException(i10);
        }
        if (i11 > list.size()) {
            throwOutOfRangeException(i11, list.size());
        }
    }

    public static final <T> MutableVector<T> mutableVectorOf() {
        s.n();
        throw null;
    }

    private static final void throwListIndexOutOfBoundsException(int i10, int i11) {
        throw new IndexOutOfBoundsException(b.o(i10, i11, "Index ", " is out of bounds. The list has ", " elements."));
    }

    private static final void throwNegativeIndexException(int i10) {
        throw new IndexOutOfBoundsException(b.p(i10, "fromIndex (", ") is less than 0."));
    }

    private static final void throwOutOfRangeException(int i10, int i11) {
        throw new IndexOutOfBoundsException("toIndex (" + i10 + ") is more than than the list size (" + i11 + ')');
    }

    private static final void throwReversedIndicesException(int i10, int i11) {
        throw new IllegalArgumentException(b.o(i10, i11, "Indices are out of order. fromIndex (", ") is greater than toIndex (", ")."));
    }

    public static final <T> MutableVector<T> MutableVector(int i10, c cVar) {
        s.n();
        throw null;
    }

    public static final /* synthetic */ <T> MutableVector<T> mutableVectorOf(T... tArr) {
        return new MutableVector<>(tArr, tArr.length);
    }
}
