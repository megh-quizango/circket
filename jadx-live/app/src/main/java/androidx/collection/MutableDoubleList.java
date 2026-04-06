package androidx.collection;

import androidx.annotation.IntRange;
import androidx.collection.internal.RuntimeHelpersKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import e9.c;
import e9.g;
import e9.t;
import java.util.Arrays;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class MutableDoubleList extends DoubleList {
    public MutableDoubleList() {
        this(0, 1, null);
    }

    public static /* synthetic */ void trim$default(MutableDoubleList mutableDoubleList, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = mutableDoubleList._size;
        }
        mutableDoubleList.trim(i10);
    }

    public final boolean add(double d) {
        ensureCapacity(this._size + 1);
        double[] dArr = this.content;
        int i10 = this._size;
        dArr[i10] = d;
        this._size = i10 + 1;
        return true;
    }

    public final boolean addAll(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10, double[] elements) {
        s.g(elements, "elements");
        if (i10 < 0 || i10 > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        if (elements.length == 0) {
            return false;
        }
        ensureCapacity(this._size + elements.length);
        double[] dArr = this.content;
        int i11 = this._size;
        if (i10 != i11) {
            t.h(dArr, dArr, elements.length + i10, i10, i11);
        }
        t.h(elements, dArr, i10, 0, elements.length);
        this._size += elements.length;
        return true;
    }

    public final void clear() {
        this._size = 0;
    }

    public final void ensureCapacity(int i10) {
        double[] dArr = this.content;
        if (dArr.length < i10) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, Math.max(i10, (dArr.length * 3) / 2));
            s.f(dArrCopyOf, "copyOf(...)");
            this.content = dArrCopyOf;
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(double d) {
        remove(d);
    }

    public final void plusAssign(DoubleList elements) {
        s.g(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean remove(double d) {
        int iIndexOf = indexOf(d);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(double[] elements) {
        s.g(elements, "elements");
        int i10 = this._size;
        for (double d : elements) {
            remove(d);
        }
        return i10 != this._size;
    }

    public final double removeAt(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10) {
        if (i10 < 0 || i10 >= this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        double[] dArr = this.content;
        double d = dArr[i10];
        int i11 = this._size;
        if (i10 != i11 - 1) {
            t.h(dArr, dArr, i10, i10 + 1, i11);
        }
        this._size--;
        return d;
    }

    public final void removeRange(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10, @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this._size) || i11 < 0 || i11 > i12) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        if (i11 < i10) {
            RuntimeHelpersKt.throwIllegalArgumentException("The end index must be < start index");
        }
        if (i11 != i10) {
            int i13 = this._size;
            if (i11 < i13) {
                double[] dArr = this.content;
                t.h(dArr, dArr, i10, i11, i13);
            }
            this._size -= i11 - i10;
        }
    }

    public final boolean retainAll(double[] elements) {
        s.g(elements, "elements");
        int i10 = this._size;
        double[] dArr = this.content;
        int i11 = i10 - 1;
        while (true) {
            int i12 = 0;
            int i13 = -1;
            if (-1 >= i11) {
                break;
            }
            double d = dArr[i11];
            int length = elements.length;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (elements[i12] == d) {
                    i13 = i12;
                    break;
                }
                i12++;
            }
            if (i13 < 0) {
                removeAt(i11);
            }
            i11--;
        }
        return i10 != this._size;
    }

    public final double set(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10, double d) {
        if (i10 < 0 || i10 >= this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        double[] dArr = this.content;
        double d10 = dArr[i10];
        dArr[i10] = d;
        return d10;
    }

    public final void sort() {
        int i10 = this._size;
        if (i10 == 0) {
            return;
        }
        double[] dArr = this.content;
        s.g(dArr, "<this>");
        Arrays.sort(dArr, 0, i10);
    }

    public final void sortDescending() {
        int i10 = this._size;
        if (i10 == 0) {
            return;
        }
        double[] dArr = this.content;
        s.g(dArr, "<this>");
        Arrays.sort(dArr, 0, i10);
        c cVar = g.Companion;
        int length = dArr.length;
        cVar.getClass();
        c.d(0, i10, length);
        int i11 = i10 / 2;
        if (i11 == 0) {
            return;
        }
        int i12 = i10 - 1;
        for (int i13 = 0; i13 < i11; i13++) {
            double d = dArr[i13];
            dArr[i13] = dArr[i12];
            dArr[i12] = d;
            i12--;
        }
    }

    public final void trim(int i10) {
        int iMax = Math.max(i10, this._size);
        double[] dArr = this.content;
        if (dArr.length > iMax) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, iMax);
            s.f(dArrCopyOf, "copyOf(...)");
            this.content = dArrCopyOf;
        }
    }

    public MutableDoubleList(int i10) {
        super(i10, null);
    }

    public final void minusAssign(double[] elements) {
        s.g(elements, "elements");
        for (double d : elements) {
            remove(d);
        }
    }

    public final void plusAssign(double[] elements) {
        s.g(elements, "elements");
        addAll(this._size, elements);
    }

    public /* synthetic */ MutableDoubleList(int i10, int i11, k kVar) {
        this((i11 & 1) != 0 ? 16 : i10);
    }

    public final void plusAssign(double d) {
        add(d);
    }

    public final void add(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10, double d) {
        if (i10 < 0 || i10 > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        ensureCapacity(this._size + 1);
        double[] dArr = this.content;
        int i11 = this._size;
        if (i10 != i11) {
            t.h(dArr, dArr, i10 + 1, i10, i11);
        }
        dArr[i10] = d;
        this._size++;
    }

    public final void minusAssign(DoubleList elements) {
        s.g(elements, "elements");
        double[] dArr = elements.content;
        int i10 = elements._size;
        for (int i11 = 0; i11 < i10; i11++) {
            remove(dArr[i11]);
        }
    }

    public final boolean removeAll(DoubleList elements) {
        s.g(elements, "elements");
        int i10 = this._size;
        int i11 = elements._size - 1;
        if (i11 >= 0) {
            int i12 = 0;
            while (true) {
                remove(elements.get(i12));
                if (i12 == i11) {
                    break;
                }
                i12++;
            }
        }
        return i10 != this._size;
    }

    public final boolean retainAll(DoubleList elements) {
        s.g(elements, "elements");
        int i10 = this._size;
        double[] dArr = this.content;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!elements.contains(dArr[i11])) {
                removeAt(i11);
            }
        }
        return i10 != this._size;
    }

    public final boolean addAll(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10, DoubleList elements) {
        s.g(elements, "elements");
        if (i10 < 0 || i10 > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        int i11 = elements._size;
        if (i11 == 0) {
            return false;
        }
        ensureCapacity(this._size + i11);
        double[] dArr = this.content;
        int i12 = this._size;
        if (i10 != i12) {
            t.h(dArr, dArr, elements._size + i10, i10, i12);
        }
        t.h(elements.content, dArr, i10, 0, elements._size);
        this._size += elements._size;
        return true;
    }

    public final boolean addAll(DoubleList elements) {
        s.g(elements, "elements");
        return addAll(this._size, elements);
    }

    public final boolean addAll(double[] elements) {
        s.g(elements, "elements");
        return addAll(this._size, elements);
    }
}
