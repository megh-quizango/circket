package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Stack<T> {
    private final ArrayList<T> backing;

    private /* synthetic */ Stack(ArrayList arrayList) {
        this.backing = arrayList;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Stack m3449boximpl(ArrayList arrayList) {
        return new Stack(arrayList);
    }

    /* JADX INFO: renamed from: clear-impl, reason: not valid java name */
    public static final void m3450clearimpl(ArrayList<T> arrayList) {
        arrayList.clear();
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> ArrayList<T> m3451constructorimpl(ArrayList<T> arrayList) {
        return arrayList;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ ArrayList m3452constructorimpl$default(ArrayList arrayList, int i10, kotlin.jvm.internal.k kVar) {
        if ((i10 & 1) != 0) {
            arrayList = new ArrayList();
        }
        return m3451constructorimpl(arrayList);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3453equalsimpl(ArrayList<T> arrayList, Object obj) {
        return (obj instanceof Stack) && s.b(arrayList, ((Stack) obj).m3465unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3454equalsimpl0(ArrayList<T> arrayList, ArrayList<T> arrayList2) {
        return s.b(arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: getSize-impl, reason: not valid java name */
    public static final int m3455getSizeimpl(ArrayList<T> arrayList) {
        return arrayList.size();
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3456hashCodeimpl(ArrayList<T> arrayList) {
        return arrayList.hashCode();
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static final boolean m3457isEmptyimpl(ArrayList<T> arrayList) {
        return arrayList.isEmpty();
    }

    /* JADX INFO: renamed from: isNotEmpty-impl, reason: not valid java name */
    public static final boolean m3458isNotEmptyimpl(ArrayList<T> arrayList) {
        return !m3457isEmptyimpl(arrayList);
    }

    /* JADX INFO: renamed from: peek-impl, reason: not valid java name */
    public static final T m3459peekimpl(ArrayList<T> arrayList) {
        return arrayList.get(m3455getSizeimpl(arrayList) - 1);
    }

    /* JADX INFO: renamed from: pop-impl, reason: not valid java name */
    public static final T m3461popimpl(ArrayList<T> arrayList) {
        return arrayList.remove(m3455getSizeimpl(arrayList) - 1);
    }

    /* JADX INFO: renamed from: push-impl, reason: not valid java name */
    public static final boolean m3462pushimpl(ArrayList<T> arrayList, T t2) {
        return arrayList.add(t2);
    }

    /* JADX INFO: renamed from: toArray-impl, reason: not valid java name */
    public static final T[] m3463toArrayimpl(ArrayList<T> arrayList) {
        int size = arrayList.size();
        T[] tArr = (T[]) new Object[size];
        for (int i10 = 0; i10 < size; i10++) {
            tArr[i10] = arrayList.get(i10);
        }
        return tArr;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3464toStringimpl(ArrayList<T> arrayList) {
        return "Stack(backing=" + arrayList + ')';
    }

    public boolean equals(Object obj) {
        return m3453equalsimpl(this.backing, obj);
    }

    public int hashCode() {
        return m3456hashCodeimpl(this.backing);
    }

    public String toString() {
        return m3464toStringimpl(this.backing);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ ArrayList m3465unboximpl() {
        return this.backing;
    }

    /* JADX INFO: renamed from: peek-impl, reason: not valid java name */
    public static final T m3460peekimpl(ArrayList<T> arrayList, int i10) {
        return arrayList.get(i10);
    }
}
