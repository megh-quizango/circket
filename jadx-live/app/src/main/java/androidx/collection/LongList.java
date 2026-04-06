package androidx.collection;

import a5.a;
import androidx.annotation.IntRange;
import androidx.collection.internal.RuntimeHelpersKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import s9.c;
import s9.e;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public abstract class LongList {
    public int _size;
    public long[] content;

    public /* synthetic */ LongList(int i10, k kVar) {
        this(i10);
    }

    public static /* synthetic */ int binarySearch$default(LongList longList, int i10, int i11, int i12, int i13, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: binarySearch");
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = longList._size;
        }
        return longList.binarySearch(i10, i11, i12);
    }

    public static /* synthetic */ void getContent$annotations() {
    }

    public static /* synthetic */ void get_size$annotations() {
    }

    public static /* synthetic */ String joinToString$default(LongList longList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence5 = charSequence4;
        CharSequence charSequence6 = charSequence3;
        return longList.joinToString(charSequence, charSequence2, charSequence6, i10, charSequence5);
    }

    public final boolean any() {
        return this._size != 0;
    }

    public final int binarySearch(int i10) {
        return binarySearch$default(this, i10, 0, 0, 6, null);
    }

    public final boolean contains(long j10) {
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (jArr[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    public final boolean containsAll(LongList elements) {
        s.g(elements, "elements");
        f fVarH = h.h(0, elements._size);
        int i10 = fVarH.f4030j;
        int i11 = fVarH.k;
        if (i10 > i11) {
            return true;
        }
        while (contains(elements.get(i10))) {
            if (i10 == i11) {
                return true;
            }
            i10++;
        }
        return false;
    }

    public final int count() {
        return this._size;
    }

    public final long elementAt(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10) {
        if (i10 < 0 || i10 >= this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        return this.content[i10];
    }

    public final long elementAtOrElse(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10, c defaultValue) {
        s.g(defaultValue, "defaultValue");
        return (i10 < 0 || i10 >= this._size) ? ((Number) defaultValue.invoke(Integer.valueOf(i10))).longValue() : this.content[i10];
    }

    public boolean equals(Object obj) {
        if (obj instanceof LongList) {
            LongList longList = (LongList) obj;
            int i10 = longList._size;
            int i11 = this._size;
            if (i10 == i11) {
                long[] jArr = this.content;
                long[] jArr2 = longList.content;
                f fVarH = h.h(0, i11);
                int i12 = fVarH.f4030j;
                int i13 = fVarH.k;
                if (i12 > i13) {
                    return true;
                }
                while (jArr[i12] == jArr2[i12]) {
                    if (i12 == i13) {
                        return true;
                    }
                    i12++;
                }
                return false;
            }
        }
        return false;
    }

    public final long first() {
        if (this._size == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("LongList is empty.");
        }
        return this.content[0];
    }

    public final <R> R fold(R r10, e operation) {
        s.g(operation, "operation");
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            r10 = (R) operation.invoke(r10, Long.valueOf(jArr[i11]));
        }
        return r10;
    }

    public final <R> R foldIndexed(R r10, s9.f operation) {
        s.g(operation, "operation");
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            R r11 = r10;
            r10 = (R) operation.invoke(Integer.valueOf(i11), r11, Long.valueOf(jArr[i11]));
        }
        return r10;
    }

    public final <R> R foldRight(R r10, e operation) {
        s.g(operation, "operation");
        long[] jArr = this.content;
        int i10 = this._size;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = (R) operation.invoke(Long.valueOf(jArr[i10]), r10);
        }
    }

    public final <R> R foldRightIndexed(R r10, s9.f operation) {
        s.g(operation, "operation");
        long[] jArr = this.content;
        int i10 = this._size;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return r10;
            }
            r10 = (R) operation.invoke(Integer.valueOf(i10), Long.valueOf(jArr[i10]), r10);
        }
    }

    public final void forEach(c block) {
        s.g(block, "block");
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(Long.valueOf(jArr[i11]));
        }
    }

    public final void forEachIndexed(e block) {
        s.g(block, "block");
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            block.invoke(Integer.valueOf(i11), Long.valueOf(jArr[i11]));
        }
    }

    public final void forEachReversed(c block) {
        s.g(block, "block");
        long[] jArr = this.content;
        int i10 = this._size;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(Long.valueOf(jArr[i10]));
            }
        }
    }

    public final void forEachReversedIndexed(e block) {
        s.g(block, "block");
        long[] jArr = this.content;
        int i10 = this._size;
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            } else {
                block.invoke(Integer.valueOf(i10), Long.valueOf(jArr[i10]));
            }
        }
    }

    public final long get(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) int i10) {
        if (i10 < 0 || i10 >= this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
        }
        return this.content[i10];
    }

    public final f getIndices() {
        return h.h(0, this._size);
    }

    @IntRange(from = -1)
    public final int getLastIndex() {
        return this._size - 1;
    }

    @IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG)
    public final int getSize() {
        return this._size;
    }

    public int hashCode() {
        long[] jArr = this.content;
        int i10 = this._size;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Long.hashCode(jArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final int indexOf(long j10) {
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (j10 == jArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public final int indexOfFirst(c predicate) {
        s.g(predicate, "predicate");
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (((Boolean) predicate.invoke(Long.valueOf(jArr[i11]))).booleanValue()) {
                return i11;
            }
        }
        return -1;
    }

    public final int indexOfLast(c predicate) {
        s.g(predicate, "predicate");
        long[] jArr = this.content;
        int i10 = this._size;
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (!((Boolean) predicate.invoke(Long.valueOf(jArr[i10]))).booleanValue());
        return i10;
    }

    public final boolean isEmpty() {
        return this._size == 0;
    }

    public final boolean isNotEmpty() {
        return this._size != 0;
    }

    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, 31, null);
    }

    public final long last() {
        if (this._size == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("LongList is empty.");
        }
        return this.content[this._size - 1];
    }

    public final int lastIndexOf(long j10) {
        long[] jArr = this.content;
        int i10 = this._size;
        do {
            i10--;
            if (-1 >= i10) {
                return -1;
            }
        } while (jArr[i10] != j10);
        return i10;
    }

    public final boolean none() {
        return this._size == 0;
    }

    public final boolean reversedAny(c predicate) {
        s.g(predicate, "predicate");
        long[] jArr = this.content;
        for (int i10 = this._size - 1; -1 < i10; i10--) {
            if (((Boolean) predicate.invoke(Long.valueOf(jArr[i10]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, 25, null);
    }

    private LongList(int i10) {
        this.content = i10 == 0 ? LongSetKt.getEmptyLongArray() : new long[i10];
    }

    public final boolean any(c predicate) {
        s.g(predicate, "predicate");
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (((Boolean) predicate.invoke(Long.valueOf(jArr[i11]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final int binarySearch(int i10, int i11) {
        return binarySearch$default(this, i10, i11, 0, 4, null);
    }

    public final int count(c predicate) {
        s.g(predicate, "predicate");
        long[] jArr = this.content;
        int i10 = this._size;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (((Boolean) predicate.invoke(Long.valueOf(jArr[i12]))).booleanValue()) {
                i11++;
            }
        }
        return i11;
    }

    public final String joinToString(CharSequence separator) {
        s.g(separator, "separator");
        return joinToString$default(this, separator, null, null, 0, null, 30, null);
    }

    public final int binarySearch(int i10, int i11, int i12) {
        if (i11 < 0 || i11 >= i12 || i12 > this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("");
        }
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            long j10 = this.content[i14];
            long j11 = i10;
            if (j10 < j11) {
                i11 = i14 + 1;
            } else {
                if (j10 <= j11) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }

    public final String joinToString(CharSequence separator, CharSequence prefix) {
        s.g(separator, "separator");
        s.g(prefix, "prefix");
        return joinToString$default(this, separator, prefix, null, 0, null, 28, null);
    }

    public final long first(c predicate) {
        s.g(predicate, "predicate");
        long[] jArr = this.content;
        int i10 = this._size;
        for (int i11 = 0; i11 < i10; i11++) {
            long j10 = jArr[i11];
            if (((Boolean) predicate.invoke(Long.valueOf(j10))).booleanValue()) {
                return j10;
            }
        }
        throw new NoSuchElementException("LongList contains no element matching the predicate.");
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence postfix) {
        s.g(separator, "separator");
        s.g(prefix, "prefix");
        s.g(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, 0, null, 24, null);
    }

    public static /* synthetic */ String joinToString$default(LongList longList, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence charSequence, c cVar, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                separator = ", ";
            }
            if ((i11 & 2) != 0) {
                prefix = "";
            }
            if ((i11 & 4) != 0) {
                postfix = "";
            }
            if ((i11 & 8) != 0) {
                i10 = -1;
            }
            if ((i11 & 16) != 0) {
                charSequence = "...";
            }
            s.g(separator, "separator");
            s.g(prefix, "prefix");
            s.g(postfix, "postfix");
            StringBuilder sbR = a.r(charSequence, "truncated", cVar, "transform", prefix);
            long[] jArr = longList.content;
            int i12 = longList._size;
            int i13 = 0;
            while (true) {
                if (i13 < i12) {
                    long j10 = jArr[i13];
                    if (i13 == i10) {
                        sbR.append(charSequence);
                        break;
                    }
                    if (i13 != 0) {
                        sbR.append(separator);
                    }
                    sbR.append((CharSequence) cVar.invoke(Long.valueOf(j10)));
                    i13++;
                } else {
                    sbR.append(postfix);
                    break;
                }
            }
            String string = sbR.toString();
            s.f(string, "toString(...)");
            return string;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence postfix, int i10) {
        s.g(separator, "separator");
        s.g(prefix, "prefix");
        s.g(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, i10, null, 16, null);
    }

    public final long last(c predicate) {
        long j10;
        s.g(predicate, "predicate");
        long[] jArr = this.content;
        int i10 = this._size;
        do {
            i10--;
            if (-1 < i10) {
                j10 = jArr[i10];
            } else {
                throw new NoSuchElementException("LongList contains no element matching the predicate.");
            }
        } while (!((Boolean) predicate.invoke(Long.valueOf(j10))).booleanValue());
        return j10;
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence charSequence, int i10, CharSequence charSequence2) {
        s.g(separator, "separator");
        s.g(prefix, "prefix");
        StringBuilder sbQ = a.q(charSequence, "postfix", charSequence2, "truncated", prefix);
        long[] jArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        while (true) {
            if (i12 < i11) {
                long j10 = jArr[i12];
                if (i12 == i10) {
                    sbQ.append(charSequence2);
                    break;
                }
                if (i12 != 0) {
                    sbQ.append(separator);
                }
                sbQ.append(j10);
                i12++;
            } else {
                sbQ.append(charSequence);
                break;
            }
        }
        String string = sbQ.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence charSequence, c cVar) {
        s.g(separator, "separator");
        s.g(prefix, "prefix");
        s.g(postfix, "postfix");
        StringBuilder sbR = a.r(charSequence, "truncated", cVar, "transform", prefix);
        long[] jArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        while (true) {
            if (i12 < i11) {
                long j10 = jArr[i12];
                if (i12 == i10) {
                    sbR.append(charSequence);
                    break;
                }
                if (i12 != 0) {
                    sbR.append(separator);
                }
                sbR.append((CharSequence) cVar.invoke(Long.valueOf(j10)));
                i12++;
            } else {
                sbR.append(postfix);
                break;
            }
        }
        String string = sbR.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence charSequence, int i10, c cVar) {
        s.g(separator, "separator");
        s.g(prefix, "prefix");
        StringBuilder sbR = a.r(charSequence, "postfix", cVar, "transform", prefix);
        long[] jArr = this.content;
        int i11 = this._size;
        int i12 = 0;
        while (true) {
            if (i12 < i11) {
                long j10 = jArr[i12];
                if (i12 == i10) {
                    sbR.append((CharSequence) "...");
                    break;
                }
                if (i12 != 0) {
                    sbR.append(separator);
                }
                sbR.append((CharSequence) cVar.invoke(Long.valueOf(j10)));
                i12++;
            } else {
                sbR.append(charSequence);
                break;
            }
        }
        String string = sbR.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence charSequence, c cVar) {
        s.g(separator, "separator");
        s.g(prefix, "prefix");
        StringBuilder sbR = a.r(charSequence, "postfix", cVar, "transform", prefix);
        long[] jArr = this.content;
        int i10 = this._size;
        int i11 = 0;
        while (true) {
            if (i11 < i10) {
                long j10 = jArr[i11];
                if (i11 == -1) {
                    sbR.append((CharSequence) "...");
                    break;
                }
                if (i11 != 0) {
                    sbR.append(separator);
                }
                sbR.append((CharSequence) cVar.invoke(Long.valueOf(j10)));
                i11++;
            } else {
                sbR.append(charSequence);
                break;
            }
        }
        String string = sbR.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public final String joinToString(CharSequence separator, CharSequence charSequence, c cVar) {
        s.g(separator, "separator");
        StringBuilder sbR = a.r(charSequence, "prefix", cVar, "transform", charSequence);
        long[] jArr = this.content;
        int i10 = this._size;
        int i11 = 0;
        while (true) {
            if (i11 < i10) {
                long j10 = jArr[i11];
                if (i11 == -1) {
                    sbR.append((CharSequence) "...");
                    break;
                }
                if (i11 != 0) {
                    sbR.append(separator);
                }
                sbR.append((CharSequence) cVar.invoke(Long.valueOf(j10)));
                i11++;
            } else {
                sbR.append((CharSequence) "");
                break;
            }
        }
        String string = sbR.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public final String joinToString(CharSequence separator, c transform) {
        s.g(separator, "separator");
        s.g(transform, "transform");
        StringBuilder sb = new StringBuilder("");
        long[] jArr = this.content;
        int i10 = this._size;
        int i11 = 0;
        while (true) {
            if (i11 < i10) {
                long j10 = jArr[i11];
                if (i11 == -1) {
                    sb.append((CharSequence) "...");
                    break;
                }
                if (i11 != 0) {
                    sb.append(separator);
                }
                sb.append((CharSequence) transform.invoke(Long.valueOf(j10)));
                i11++;
            } else {
                sb.append((CharSequence) "");
                break;
            }
        }
        String string = sb.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public final String joinToString(c transform) {
        s.g(transform, "transform");
        StringBuilder sb = new StringBuilder("");
        long[] jArr = this.content;
        int i10 = this._size;
        int i11 = 0;
        while (true) {
            if (i11 < i10) {
                long j10 = jArr[i11];
                if (i11 == -1) {
                    sb.append((CharSequence) "...");
                    break;
                }
                if (i11 != 0) {
                    sb.append((CharSequence) ", ");
                }
                sb.append((CharSequence) transform.invoke(Long.valueOf(j10)));
                i11++;
            } else {
                sb.append((CharSequence) "");
                break;
            }
        }
        String string = sb.toString();
        s.f(string, "toString(...)");
        return string;
    }
}
