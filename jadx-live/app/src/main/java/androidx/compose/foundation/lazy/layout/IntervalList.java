package androidx.compose.foundation.lazy.layout;

import a5.a;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.runtime.internal.StabilityInferred;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalFoundationApi
public interface IntervalList<T> {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @StabilityInferred(parameters = 1)
    public static final class Interval<T> {
        public static final int $stable = 0;
        private final int size;
        private final int startIndex;
        private final T value;

        public Interval(int i10, int i11, T t2) {
            this.startIndex = i10;
            this.size = i11;
            this.value = t2;
            if (i10 < 0) {
                throw new IllegalArgumentException(a.h(i10, "startIndex should be >= 0, but was ").toString());
            }
            if (i11 <= 0) {
                throw new IllegalArgumentException(a.h(i11, "size should be >0, but was ").toString());
            }
        }

        public final int getSize() {
            return this.size;
        }

        public final int getStartIndex() {
            return this.startIndex;
        }

        public final T getValue() {
            return this.value;
        }
    }

    static /* synthetic */ void forEach$default(IntervalList intervalList, int i10, int i11, c cVar, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forEach");
        }
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = intervalList.getSize() - 1;
        }
        intervalList.forEach(i10, i11, cVar);
    }

    void forEach(int i10, int i11, c cVar);

    Interval<T> get(int i10);

    int getSize();
}
