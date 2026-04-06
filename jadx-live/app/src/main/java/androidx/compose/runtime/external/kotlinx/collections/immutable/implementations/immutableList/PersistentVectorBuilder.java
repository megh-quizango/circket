package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.PreconditionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import androidx.compose.runtime.internal.StabilityInferred;
import e9.k;
import e9.t;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class PersistentVectorBuilder<E> extends k implements PersistentList.Builder<E> {
    public static final int $stable = 8;
    private MutabilityOwnership ownership = new MutabilityOwnership();
    private Object[] root;
    private int rootShift;
    private int size;
    private Object[] tail;
    private PersistentList<? extends E> vector;
    private Object[] vectorRoot;
    private Object[] vectorTail;

    public PersistentVectorBuilder(PersistentList<? extends E> persistentList, Object[] objArr, Object[] objArr2, int i10) {
        this.vector = persistentList;
        this.vectorRoot = objArr;
        this.vectorTail = objArr2;
        this.rootShift = i10;
        this.root = this.vectorRoot;
        this.tail = this.vectorTail;
        this.size = this.vector.size();
    }

    private final Object[] bufferFor(int i10) {
        if (rootSize() <= i10) {
            return this.tail;
        }
        Object[] objArr = this.root;
        s.d(objArr);
        for (int i11 = this.rootShift; i11 > 0; i11 -= 5) {
            Object[] objArr2 = objArr[UtilsKt.indexSegment(i10, i11)];
            s.e(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
        return objArr;
    }

    private final Object[] copyToBuffer(Object[] objArr, int i10, Iterator<? extends Object> it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
        return objArr;
    }

    private final Object[] insertIntoRoot(Object[] objArr, int i10, int i11, Object obj, ObjectRef objectRef) {
        Object obj2;
        int iIndexSegment = UtilsKt.indexSegment(i11, i10);
        if (i10 == 0) {
            objectRef.setValue(objArr[31]);
            Object[] objArrMakeMutable = makeMutable(objArr);
            t.k(objArr, iIndexSegment + 1, objArrMakeMutable, iIndexSegment, 31);
            objArrMakeMutable[iIndexSegment] = obj;
            return objArrMakeMutable;
        }
        Object[] objArrMakeMutable2 = makeMutable(objArr);
        int i12 = i10 - 5;
        Object obj3 = objArrMakeMutable2[iIndexSegment];
        s.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrMakeMutable2[iIndexSegment] = insertIntoRoot((Object[]) obj3, i12, i11, obj, objectRef);
        while (true) {
            iIndexSegment++;
            if (iIndexSegment >= 32 || (obj2 = objArrMakeMutable2[iIndexSegment]) == null) {
                break;
            }
            objArrMakeMutable2[iIndexSegment] = insertIntoRoot((Object[]) obj2, i12, 0, objectRef.getValue(), objectRef);
        }
        return objArrMakeMutable2;
    }

    private final void insertIntoTail(Object[] objArr, int i10, E e) {
        int iTailSize = tailSize();
        Object[] objArrMakeMutable = makeMutable(this.tail);
        if (iTailSize < 32) {
            t.k(this.tail, i10 + 1, objArrMakeMutable, i10, iTailSize);
            objArrMakeMutable[i10] = e;
            this.root = objArr;
            this.tail = objArrMakeMutable;
            this.size = size() + 1;
            return;
        }
        Object[] objArr2 = this.tail;
        Object obj = objArr2[31];
        t.k(objArr2, i10 + 1, objArrMakeMutable, i10, 31);
        objArrMakeMutable[i10] = e;
        pushFilledTail(objArr, objArrMakeMutable, mutableBufferWith(obj));
    }

    private final boolean isMutable(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.ownership;
    }

    private final ListIterator<Object[]> leafBufferIterator(int i10) {
        Object[] objArr = this.root;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iRootSize = rootSize() >> 5;
        ListImplementation.checkPositionIndex$runtime(i10, iRootSize);
        int i11 = this.rootShift;
        return i11 == 0 ? new SingleElementListIterator(objArr, i10) : new TrieIterator(objArr, i10, iRootSize, i11 / 5);
    }

    private final Object[] makeMutable(Object[] objArr) {
        if (objArr == null) {
            return mutableBuffer();
        }
        if (isMutable(objArr)) {
            return objArr;
        }
        Object[] objArrMutableBuffer = mutableBuffer();
        int length = objArr.length;
        t.o(objArr, objArrMutableBuffer, 0, 0, length > 32 ? 32 : length, 6);
        return objArrMutableBuffer;
    }

    private final Object[] makeMutableShiftingRight(Object[] objArr, int i10) {
        if (isMutable(objArr)) {
            t.k(objArr, i10, objArr, 0, 32 - i10);
            return objArr;
        }
        Object[] objArrMutableBuffer = mutableBuffer();
        t.k(objArr, i10, objArrMutableBuffer, 0, 32 - i10);
        return objArrMutableBuffer;
    }

    private final Object[] mutableBuffer() {
        Object[] objArr = new Object[33];
        objArr[32] = this.ownership;
        return objArr;
    }

    private final Object[] mutableBufferWith(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.ownership;
        return objArr;
    }

    private final Object[] nullifyAfter(Object[] objArr, int i10, int i11) {
        if (i11 < 0) {
            PreconditionsKt.throwIllegalArgumentException("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int iIndexSegment = UtilsKt.indexSegment(i10, i11);
        Object obj = objArr[iIndexSegment];
        s.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objNullifyAfter = nullifyAfter((Object[]) obj, i10, i11 - 5);
        if (iIndexSegment < 31) {
            int i12 = iIndexSegment + 1;
            if (objArr[i12] != null) {
                if (isMutable(objArr)) {
                    Arrays.fill(objArr, i12, 32, (Object) null);
                }
                Object[] objArrMutableBuffer = mutableBuffer();
                t.k(objArr, 0, objArrMutableBuffer, 0, i12);
                objArr = objArrMutableBuffer;
            }
        }
        if (objNullifyAfter == objArr[iIndexSegment]) {
            return objArr;
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArrMakeMutable[iIndexSegment] = objNullifyAfter;
        return objArrMakeMutable;
    }

    private final Object[] pullLastBuffer(Object[] objArr, int i10, int i11, ObjectRef objectRef) {
        Object[] objArrPullLastBuffer;
        int iIndexSegment = UtilsKt.indexSegment(i11 - 1, i10);
        if (i10 == 5) {
            objectRef.setValue(objArr[iIndexSegment]);
            objArrPullLastBuffer = null;
        } else {
            Object obj = objArr[iIndexSegment];
            s.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrPullLastBuffer = pullLastBuffer((Object[]) obj, i10 - 5, i11, objectRef);
        }
        if (objArrPullLastBuffer == null && iIndexSegment == 0) {
            return null;
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArrMakeMutable[iIndexSegment] = objArrPullLastBuffer;
        return objArrMakeMutable;
    }

    private final void pullLastBufferFromRoot(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.root = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.tail = objArr;
            this.size = i10;
            this.rootShift = i11;
            return;
        }
        ObjectRef objectRef = new ObjectRef(null);
        s.d(objArr);
        Object[] objArrPullLastBuffer = pullLastBuffer(objArr, i11, i10, objectRef);
        s.d(objArrPullLastBuffer);
        Object value = objectRef.getValue();
        s.e(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.tail = (Object[]) value;
        this.size = i10;
        if (objArrPullLastBuffer[1] == null) {
            this.root = (Object[]) objArrPullLastBuffer[0];
            this.rootShift = i11 - 5;
        } else {
            this.root = objArrPullLastBuffer;
            this.rootShift = i11;
        }
    }

    private final Object[] pushBuffers(Object[] objArr, int i10, int i11, Iterator<Object[]> it) {
        if (!it.hasNext()) {
            PreconditionsKt.throwIllegalArgumentException("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            PreconditionsKt.throwIllegalArgumentException("negative shift");
        }
        if (i11 == 0) {
            return it.next();
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        int iIndexSegment = UtilsKt.indexSegment(i10, i11);
        int i12 = i11 - 5;
        objArrMakeMutable[iIndexSegment] = pushBuffers((Object[]) objArrMakeMutable[iIndexSegment], i10, i12, it);
        while (true) {
            iIndexSegment++;
            if (iIndexSegment >= 32 || !it.hasNext()) {
                break;
            }
            objArrMakeMutable[iIndexSegment] = pushBuffers((Object[]) objArrMakeMutable[iIndexSegment], 0, i12, it);
        }
        return objArrMakeMutable;
    }

    private final Object[] pushBuffersIncreasingHeightIfNeeded(Object[] objArr, int i10, Object[][] objArr2) {
        e eVarL = s.l(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.rootShift;
        Object[] objArrPushBuffers = i11 < (1 << i12) ? pushBuffers(objArr, i10, i12, eVarL) : makeMutable(objArr);
        while (eVarL.hasNext()) {
            this.rootShift += 5;
            objArrPushBuffers = mutableBufferWith(objArrPushBuffers);
            int i13 = this.rootShift;
            pushBuffers(objArrPushBuffers, 1 << i13, i13, eVarL);
        }
        return objArrPushBuffers;
    }

    private final void pushFilledTail(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int size = size() >> 5;
        int i10 = this.rootShift;
        if (size > (1 << i10)) {
            this.root = pushTail(mutableBufferWith(objArr), objArr2, this.rootShift + 5);
            this.tail = objArr3;
            this.rootShift += 5;
            this.size = size() + 1;
            return;
        }
        if (objArr == null) {
            this.root = objArr2;
            this.tail = objArr3;
            this.size = size() + 1;
        } else {
            this.root = pushTail(objArr, objArr2, i10);
            this.tail = objArr3;
            this.size = size() + 1;
        }
    }

    private final Object[] pushTail(Object[] objArr, Object[] objArr2, int i10) {
        int iIndexSegment = UtilsKt.indexSegment(size() - 1, i10);
        Object[] objArrMakeMutable = makeMutable(objArr);
        if (i10 == 5) {
            objArrMakeMutable[iIndexSegment] = objArr2;
            return objArrMakeMutable;
        }
        objArrMakeMutable[iIndexSegment] = pushTail((Object[]) objArrMakeMutable[iIndexSegment], objArr2, i10 - 5);
        return objArrMakeMutable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int recyclableRemoveAll(c cVar, Object[] objArr, int i10, int i11, ObjectRef objectRef, List<Object[]> list, List<Object[]> list2) {
        if (isMutable(objArr)) {
            list.add(objArr);
        }
        Object value = objectRef.getValue();
        s.e(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) value;
        Object[] objArrRemove = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (!((Boolean) cVar.invoke(obj)).booleanValue()) {
                if (i11 == 32) {
                    objArrRemove = !list.isEmpty() ? list.remove(list.size() - 1) : mutableBuffer();
                    i11 = 0;
                }
                objArrRemove[i11] = obj;
                i11++;
            }
        }
        objectRef.setValue(objArrRemove);
        if (objArr2 != objectRef.getValue()) {
            list2.add(objArr2);
        }
        return i11;
    }

    private final int removeAllFromTail(c cVar, int i10, ObjectRef objectRef) {
        int iRemoveAll = removeAll(cVar, this.tail, i10, objectRef);
        if (iRemoveAll == i10) {
            CommonFunctionsKt.m3581assert(objectRef.getValue() == this.tail);
            return i10;
        }
        Object value = objectRef.getValue();
        s.e(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        Arrays.fill(objArr, iRemoveAll, i10, (Object) null);
        this.tail = objArr;
        this.size = size() - (i10 - iRemoveAll);
        return iRemoveAll;
    }

    private final Object[] removeFromRootAt(Object[] objArr, int i10, int i11, ObjectRef objectRef) {
        int iIndexSegment = UtilsKt.indexSegment(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[iIndexSegment];
            Object[] objArrMakeMutable = makeMutable(objArr);
            t.k(objArr, iIndexSegment, objArrMakeMutable, iIndexSegment + 1, 32);
            objArrMakeMutable[31] = objectRef.getValue();
            objectRef.setValue(obj);
            return objArrMakeMutable;
        }
        int iIndexSegment2 = objArr[31] == null ? UtilsKt.indexSegment(rootSize() - 1, i10) : 31;
        Object[] objArrMakeMutable2 = makeMutable(objArr);
        int i12 = i10 - 5;
        int i13 = iIndexSegment + 1;
        if (i13 <= iIndexSegment2) {
            while (true) {
                Object obj2 = objArrMakeMutable2[iIndexSegment2];
                s.e(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrMakeMutable2[iIndexSegment2] = removeFromRootAt((Object[]) obj2, i12, 0, objectRef);
                if (iIndexSegment2 == i13) {
                    break;
                }
                iIndexSegment2--;
            }
        }
        Object obj3 = objArrMakeMutable2[iIndexSegment];
        s.e(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrMakeMutable2[iIndexSegment] = removeFromRootAt((Object[]) obj3, i12, i11, objectRef);
        return objArrMakeMutable2;
    }

    private final Object removeFromTailAt(Object[] objArr, int i10, int i11, int i12) {
        int size = size() - i10;
        CommonFunctionsKt.m3581assert(i12 < size);
        if (size == 1) {
            Object obj = this.tail[0];
            pullLastBufferFromRoot(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.tail;
        Object obj2 = objArr2[i12];
        Object[] objArrMakeMutable = makeMutable(objArr2);
        t.k(objArr2, i12, objArrMakeMutable, i12 + 1, size);
        objArrMakeMutable[size - 1] = null;
        this.root = objArr;
        this.tail = objArrMakeMutable;
        this.size = (i10 + size) - 1;
        this.rootShift = i11;
        return obj2;
    }

    private final Object[] retainFirst(Object[] objArr, int i10) {
        if (!((i10 & 31) == 0)) {
            PreconditionsKt.throwIllegalArgumentException("invalid size");
        }
        if (i10 == 0) {
            this.rootShift = 0;
            return null;
        }
        int i11 = i10 - 1;
        while (true) {
            int i12 = this.rootShift;
            if ((i11 >> i12) != 0) {
                return nullifyAfter(objArr, i11, i12);
            }
            this.rootShift = i12 - 5;
            Object[] objArr2 = objArr[0];
            s.e(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr = objArr2;
        }
    }

    private final int rootSize() {
        if (size() <= 32) {
            return 0;
        }
        return UtilsKt.rootSize(size());
    }

    private final Object[] setInRoot(Object[] objArr, int i10, int i11, E e, ObjectRef objectRef) {
        int iIndexSegment = UtilsKt.indexSegment(i11, i10);
        Object[] objArrMakeMutable = makeMutable(objArr);
        if (i10 != 0) {
            Object obj = objArrMakeMutable[iIndexSegment];
            s.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrMakeMutable[iIndexSegment] = setInRoot((Object[]) obj, i10 - 5, i11, e, objectRef);
            return objArrMakeMutable;
        }
        if (objArrMakeMutable != objArr) {
            ((AbstractList) this).modCount++;
        }
        objectRef.setValue(objArrMakeMutable[iIndexSegment]);
        objArrMakeMutable[iIndexSegment] = e;
        return objArrMakeMutable;
    }

    private final Object[] shiftLeafBuffers(int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.root == null) {
            throw new IllegalStateException("root is null");
        }
        ListIterator<Object[]> listIteratorLeafBufferIterator = leafBufferIterator(rootSize() >> 5);
        while (listIteratorLeafBufferIterator.previousIndex() != i10) {
            Object[] objArrPrevious = listIteratorLeafBufferIterator.previous();
            t.k(objArrPrevious, 0, objArr2, 32 - i11, 32);
            objArr2 = makeMutableShiftingRight(objArrPrevious, i11);
            i12--;
            objArr[i12] = objArr2;
        }
        return listIteratorLeafBufferIterator.previous();
    }

    private final void splitToBuffers(Collection<? extends E> collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] objArrMutableBuffer;
        if (i12 < 1) {
            PreconditionsKt.throwIllegalArgumentException("requires at least one nullBuffer");
        }
        Object[] objArrMakeMutable = makeMutable(objArr);
        objArr2[0] = objArrMakeMutable;
        int i13 = i10 & 31;
        int size = ((collection.size() + i10) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            t.k(objArrMakeMutable, size + 1, objArr3, i13, i11);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                objArrMutableBuffer = objArrMakeMutable;
            } else {
                objArrMutableBuffer = mutableBuffer();
                i12--;
                objArr2[i12] = objArrMutableBuffer;
            }
            int i16 = i11 - i15;
            t.k(objArrMakeMutable, 0, objArr3, i16, i11);
            t.k(objArrMakeMutable, size + 1, objArrMutableBuffer, i13, i16);
            objArr3 = objArrMutableBuffer;
        }
        Iterator<? extends E> it = collection.iterator();
        copyToBuffer(objArrMakeMutable, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            objArr2[i17] = copyToBuffer(mutableBuffer(), 0, it);
        }
        copyToBuffer(objArr3, 0, it);
    }

    private final int tailSize(int i10) {
        return i10 <= 32 ? i10 : i10 - UtilsKt.rootSize(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        ((AbstractList) this).modCount++;
        int iTailSize = tailSize();
        if (iTailSize < 32) {
            Object[] objArrMakeMutable = makeMutable(this.tail);
            objArrMakeMutable[iTailSize] = e;
            this.tail = objArrMakeMutable;
            this.size = size() + 1;
        } else {
            pushFilledTail(this.root, this.tail, mutableBufferWith(e));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iTailSize = tailSize();
        Iterator<? extends E> it = collection.iterator();
        if (32 - iTailSize >= collection.size()) {
            this.tail = copyToBuffer(makeMutable(this.tail), iTailSize, it);
            this.size = collection.size() + size();
        } else {
            int size = ((collection.size() + iTailSize) - 1) / 32;
            Object[][] objArr = new Object[size][];
            objArr[0] = copyToBuffer(makeMutable(this.tail), iTailSize, it);
            for (int i10 = 1; i10 < size; i10++) {
                objArr[i10] = copyToBuffer(mutableBuffer(), 0, it);
            }
            this.root = pushBuffersIncreasingHeightIfNeeded(this.root, rootSize(), objArr);
            this.tail = copyToBuffer(mutableBuffer(), 0, it);
            this.size = collection.size() + size();
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        ListImplementation.checkElementIndex$runtime(i10, size());
        return (E) bufferFor(i10)[i10 & 31];
    }

    public final int getModCount$runtime() {
        return ((AbstractList) this).modCount;
    }

    public final Object[] getRoot$runtime() {
        return this.root;
    }

    public final int getRootShift$runtime() {
        return this.rootShift;
    }

    @Override // e9.k
    public int getSize() {
        return this.size;
    }

    public final Object[] getTail$runtime() {
        return this.tail;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<?> collection) {
        return removeAllWithPredicate(new androidx.compose.runtime.snapshots.c(collection, 4));
    }

    public final boolean removeAllWithPredicate(c cVar) {
        boolean zRemoveAll = removeAll(cVar);
        if (zRemoveAll) {
            ((AbstractList) this).modCount++;
        }
        return zRemoveAll;
    }

    @Override // e9.k
    public E removeAt(int i10) {
        ListImplementation.checkElementIndex$runtime(i10, size());
        ((AbstractList) this).modCount++;
        int iRootSize = rootSize();
        if (i10 >= iRootSize) {
            return (E) removeFromTailAt(this.root, iRootSize, this.rootShift, i10 - iRootSize);
        }
        ObjectRef objectRef = new ObjectRef(this.tail[0]);
        Object[] objArr = this.root;
        s.d(objArr);
        removeFromTailAt(removeFromRootAt(objArr, this.rootShift, i10, objectRef), iRootSize, this.rootShift, 0);
        return (E) objectRef.getValue();
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e) {
        ListImplementation.checkElementIndex$runtime(i10, size());
        if (rootSize() > i10) {
            ObjectRef objectRef = new ObjectRef(null);
            Object[] objArr = this.root;
            s.d(objArr);
            this.root = setInRoot(objArr, this.rootShift, i10, e, objectRef);
            return (E) objectRef.getValue();
        }
        Object[] objArrMakeMutable = makeMutable(this.tail);
        if (objArrMakeMutable != this.tail) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i10 & 31;
        E e10 = (E) objArrMakeMutable[i11];
        objArrMakeMutable[i11] = e;
        this.tail = objArrMakeMutable;
        return e10;
    }

    public final void setRootShift$runtime(int i10) {
        this.rootShift = i10;
    }

    private final boolean removeAll(c cVar) {
        Object[] objArrPushBuffers;
        int iTailSize = tailSize();
        ObjectRef objectRef = new ObjectRef(null);
        if (this.root == null) {
            return removeAllFromTail(cVar, iTailSize, objectRef) != iTailSize;
        }
        ListIterator<Object[]> listIteratorLeafBufferIterator = leafBufferIterator(0);
        int iRemoveAll = 32;
        while (iRemoveAll == 32 && listIteratorLeafBufferIterator.hasNext()) {
            iRemoveAll = removeAll(cVar, listIteratorLeafBufferIterator.next(), 32, objectRef);
        }
        if (iRemoveAll == 32) {
            CommonFunctionsKt.m3581assert(!listIteratorLeafBufferIterator.hasNext());
            int iRemoveAllFromTail = removeAllFromTail(cVar, iTailSize, objectRef);
            if (iRemoveAllFromTail == 0) {
                pullLastBufferFromRoot(this.root, size(), this.rootShift);
            }
            return iRemoveAllFromTail != iTailSize;
        }
        int iPreviousIndex = listIteratorLeafBufferIterator.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iRecyclableRemoveAll = iRemoveAll;
        while (listIteratorLeafBufferIterator.hasNext()) {
            iRecyclableRemoveAll = recyclableRemoveAll(cVar, listIteratorLeafBufferIterator.next(), 32, iRecyclableRemoveAll, objectRef, arrayList2, arrayList);
        }
        int iRecyclableRemoveAll2 = recyclableRemoveAll(cVar, this.tail, iTailSize, iRecyclableRemoveAll, objectRef, arrayList2, arrayList);
        Object value = objectRef.getValue();
        s.e(value, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) value;
        Arrays.fill(objArr, iRecyclableRemoveAll2, 32, (Object) null);
        if (arrayList.isEmpty()) {
            objArrPushBuffers = this.root;
            s.d(objArrPushBuffers);
        } else {
            objArrPushBuffers = pushBuffers(this.root, iPreviousIndex, this.rootShift, arrayList.iterator());
        }
        int size = iPreviousIndex + (arrayList.size() << 5);
        this.root = retainFirst(objArrPushBuffers, size);
        this.tail = objArr;
        this.size = size + iRecyclableRemoveAll2;
        return true;
    }

    private final int tailSize() {
        return tailSize(size());
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentCollection.Builder
    public PersistentList<E> build() {
        PersistentVector persistentVector;
        if (this.root == this.vectorRoot && this.tail == this.vectorTail) {
            persistentVector = this.vector;
        } else {
            this.ownership = new MutabilityOwnership();
            Object[] objArr = this.root;
            this.vectorRoot = objArr;
            Object[] objArr2 = this.tail;
            this.vectorTail = objArr2;
            if (objArr != null) {
                Object[] objArr3 = this.root;
                s.d(objArr3);
                persistentVector = new PersistentVector(objArr3, this.tail, size(), this.rootShift);
            } else if (objArr2.length == 0) {
                persistentVector = UtilsKt.persistentVectorOf();
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.tail, size());
                s.f(objArrCopyOf, "copyOf(...)");
                persistentVector = new SmallPersistentVector(objArrCopyOf);
            }
        }
        this.vector = persistentVector;
        return (PersistentList<E>) persistentVector;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i10) {
        ListImplementation.checkPositionIndex$runtime(i10, size());
        return new PersistentVectorMutableIterator(this, i10);
    }

    private final void insertIntoRoot(Collection<? extends E> collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        Object[] objArr3;
        if (this.root != null) {
            int i13 = i10 >> 5;
            Object[] objArrShiftLeafBuffers = shiftLeafBuffers(i13, i11, objArr, i12, objArr2);
            int iRootSize = i12 - (((rootSize() >> 5) - 1) - i13);
            if (iRootSize < i12) {
                Object[] objArr4 = objArr[iRootSize];
                s.d(objArr4);
                objArr3 = objArr4;
            } else {
                objArr3 = objArr2;
            }
            splitToBuffers(collection, i10, objArrShiftLeafBuffers, 32, objArr, iRootSize, objArr3);
            return;
        }
        throw new IllegalStateException("root is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e) {
        ListImplementation.checkPositionIndex$runtime(i10, size());
        if (i10 == size()) {
            add(e);
            return;
        }
        ((AbstractList) this).modCount++;
        int iRootSize = rootSize();
        if (i10 >= iRootSize) {
            insertIntoTail(this.root, i10 - iRootSize, e);
            return;
        }
        ObjectRef objectRef = new ObjectRef(null);
        Object[] objArr = this.root;
        s.d(objArr);
        insertIntoTail(insertIntoRoot(objArr, this.rootShift, i10, e, objectRef), 0, objectRef.getValue());
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends E> collection) {
        PersistentVectorBuilder<E> persistentVectorBuilder;
        Collection<? extends E> collection2;
        Object[] objArrMutableBuffer;
        ListImplementation.checkPositionIndex$runtime(i10, size());
        if (i10 == size()) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = ((collection.size() + (size() - i11)) - 1) / 32;
        if (size == 0) {
            CommonFunctionsKt.m3581assert(i10 >= rootSize());
            int i12 = i10 & 31;
            int size2 = ((collection.size() + i10) - 1) & 31;
            Object[] objArr = this.tail;
            Object[] objArrMakeMutable = makeMutable(objArr);
            t.k(objArr, size2 + 1, objArrMakeMutable, i12, tailSize());
            copyToBuffer(objArrMakeMutable, i12, collection.iterator());
            this.tail = objArrMakeMutable;
            this.size = collection.size() + size();
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iTailSize = tailSize();
        int iTailSize2 = tailSize(collection.size() + size());
        if (i10 >= rootSize()) {
            objArrMutableBuffer = mutableBuffer();
            persistentVectorBuilder = this;
            collection2 = collection;
            persistentVectorBuilder.splitToBuffers(collection2, i10, this.tail, iTailSize, objArr2, size, objArrMutableBuffer);
            objArr2 = objArr2;
        } else {
            persistentVectorBuilder = this;
            collection2 = collection;
            if (iTailSize2 > iTailSize) {
                int i13 = iTailSize2 - iTailSize;
                Object[] objArrMakeMutableShiftingRight = makeMutableShiftingRight(persistentVectorBuilder.tail, i13);
                persistentVectorBuilder.insertIntoRoot(collection2, i10, i13, objArr2, size, objArrMakeMutableShiftingRight);
                objArr2 = objArr2;
                objArrMutableBuffer = objArrMakeMutableShiftingRight;
            } else {
                Object[] objArr3 = persistentVectorBuilder.tail;
                objArrMutableBuffer = mutableBuffer();
                int i14 = iTailSize - iTailSize2;
                t.k(objArr3, 0, objArrMutableBuffer, i14, iTailSize);
                int i15 = 32 - i14;
                Object[] objArrMakeMutableShiftingRight2 = makeMutableShiftingRight(persistentVectorBuilder.tail, i15);
                int i16 = size - 1;
                objArr2[i16] = objArrMakeMutableShiftingRight2;
                persistentVectorBuilder.insertIntoRoot(collection2, i10, i15, objArr2, i16, objArrMakeMutableShiftingRight2);
                persistentVectorBuilder = persistentVectorBuilder;
                collection2 = collection2;
            }
        }
        persistentVectorBuilder.root = pushBuffersIncreasingHeightIfNeeded(persistentVectorBuilder.root, i11, objArr2);
        persistentVectorBuilder.tail = objArrMutableBuffer;
        persistentVectorBuilder.size = collection2.size() + size();
        return true;
    }

    private final int removeAll(c cVar, Object[] objArr, int i10, ObjectRef objectRef) {
        Object[] objArrMakeMutable = objArr;
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                if (!z10) {
                    objArrMakeMutable = makeMutable(objArr);
                    z10 = true;
                    i11 = i12;
                }
            } else if (z10) {
                objArrMakeMutable[i11] = obj;
                i11++;
            }
        }
        objectRef.setValue(objArrMakeMutable);
        return i11;
    }
}
