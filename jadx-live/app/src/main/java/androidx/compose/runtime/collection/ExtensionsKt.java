package androidx.compose.runtime.collection;

import androidx.collection.MutableObjectList;
import androidx.collection.ObjectList;
import e9.h0;
import g9.a;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ExtensionsKt {
    public static final <T> boolean all(ObjectList<T> objectList, c cVar) {
        Object[] objArr = objectList.content;
        int i10 = objectList._size;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!((Boolean) cVar.invoke(objArr[i11])).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> ObjectList<T> fastFilter(ObjectList<T> objectList, c cVar) {
        Object[] objArr = objectList.content;
        int i10 = objectList._size;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!((Boolean) cVar.invoke(objArr[i12])).booleanValue()) {
                MutableObjectList mutableObjectList = new MutableObjectList(i11, 1, null);
                Object[] objArr2 = objectList.content;
                int i13 = objectList._size;
                while (i11 < i13) {
                    Object obj = objArr2[i11];
                    if (((Boolean) cVar.invoke(obj)).booleanValue()) {
                        mutableObjectList.add(obj);
                    }
                    i11++;
                }
                return mutableObjectList;
            }
        }
        return objectList;
    }

    public static final <T, R> ObjectList<R> fastMap(ObjectList<T> objectList, c cVar) {
        MutableObjectList mutableObjectList = new MutableObjectList(objectList.getSize());
        Object[] objArr = objectList.content;
        int i10 = objectList._size;
        for (int i11 = 0; i11 < i10; i11++) {
            mutableObjectList.add(cVar.invoke(objArr[i11]));
        }
        return mutableObjectList;
    }

    public static final <T, K extends Comparable<? super K>> boolean isSorted(ObjectList<T> objectList, c cVar) {
        if (objectList.getSize() <= 1) {
            return true;
        }
        Comparable comparable = (Comparable) cVar.invoke(objectList.get(0));
        if (comparable == null) {
            return false;
        }
        int size = objectList.getSize();
        int i10 = 1;
        while (i10 < size) {
            Comparable comparable2 = (Comparable) cVar.invoke(objectList.get(i10));
            if (comparable2 == null || comparable.compareTo(comparable2) > 0) {
                return false;
            }
            i10++;
            comparable = comparable2;
        }
        return true;
    }

    public static final <T> T removeLast(MutableObjectList<T> mutableObjectList) {
        if (mutableObjectList.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        int size = mutableObjectList.getSize() - 1;
        T t2 = mutableObjectList.get(size);
        mutableObjectList.removeAt(size);
        return t2;
    }

    public static final <T, K extends Comparable<? super K>> void sortBy(MutableObjectList<T> mutableObjectList, final c cVar) {
        List<T> listAsMutableList = mutableObjectList.asMutableList();
        if (listAsMutableList.size() > 1) {
            h0.p(listAsMutableList, new Comparator() { // from class: androidx.compose.runtime.collection.ExtensionsKt$sortBy$$inlined$sortBy$1
                @Override // java.util.Comparator
                public final int compare(T t2, T t10) {
                    c cVar2 = cVar;
                    return a.a((Comparable) cVar2.invoke(t2), (Comparable) cVar2.invoke(t10));
                }
            });
        }
    }

    public static final <T, K extends Comparable<? super K>> ObjectList<T> sortedBy(ObjectList<T> objectList, c cVar) {
        if (isSorted(objectList, cVar)) {
            return objectList;
        }
        MutableObjectList mutableObjectList = toMutableObjectList(objectList);
        sortBy(mutableObjectList, cVar);
        return mutableObjectList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> MutableObjectList<T> toMutableObjectList(ObjectList<T> objectList) {
        MutableObjectList<T> mutableObjectList = (MutableObjectList<T>) new MutableObjectList(objectList.getSize());
        Object[] objArr = objectList.content;
        int i10 = objectList._size;
        for (int i11 = 0; i11 < i10; i11++) {
            mutableObjectList.add(objArr[i11]);
        }
        return mutableObjectList;
    }
}
