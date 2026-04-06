package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import e9.t;
import java.util.Arrays;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TrieNodeKt {
    public static final int ENTRY_SIZE = 2;
    public static final int LOG_MAX_BRANCHING_FACTOR = 5;
    public static final int MAX_BRANCHING_FACTOR = 32;
    public static final int MAX_BRANCHING_FACTOR_MINUS_ONE = 31;
    public static final int MAX_SHIFT = 30;

    public static final int indexSegment(int i10, int i11) {
        return (i10 >> i11) & 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> Object[] insertEntryAtIndex(Object[] objArr, int i10, K k, V v10) {
        Object[] objArr2 = new Object[objArr.length + 2];
        t.o(objArr, objArr2, 0, 0, i10, 6);
        t.k(objArr, i10 + 2, objArr2, i10, objArr.length);
        objArr2[i10] = k;
        objArr2[i10 + 1] = v10;
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] removeEntryAtIndex(Object[] objArr, int i10) {
        Object[] objArr2 = new Object[objArr.length - 2];
        t.o(objArr, objArr2, 0, 0, i10, 6);
        t.k(objArr, i10, objArr2, i10 + 2, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] removeNodeAtIndex(Object[] objArr, int i10) {
        Object[] objArr2 = new Object[objArr.length - 1];
        t.o(objArr, objArr2, 0, 0, i10, 6);
        t.k(objArr, i10, objArr2, i10 + 1, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object[] replaceEntryWithNode(Object[] objArr, int i10, int i11, TrieNode<?, ?> trieNode) {
        Object[] objArr2 = new Object[objArr.length - 1];
        t.o(objArr, objArr2, 0, 0, i10, 6);
        t.k(objArr, i10, objArr2, i10 + 2, i11);
        objArr2[i11 - 2] = trieNode;
        t.k(objArr, i11 - 1, objArr2, i11, objArr.length);
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <K, V> Object[] replaceNodeWithEntry(Object[] objArr, int i10, int i11, K k, V v10) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        s.f(objArrCopyOf, "copyOf(...)");
        t.k(objArrCopyOf, i10 + 2, objArrCopyOf, i10 + 1, objArr.length);
        t.k(objArrCopyOf, i11 + 2, objArrCopyOf, i11, i10);
        objArrCopyOf[i11] = k;
        objArrCopyOf[i11 + 1] = v10;
        return objArrCopyOf;
    }
}
