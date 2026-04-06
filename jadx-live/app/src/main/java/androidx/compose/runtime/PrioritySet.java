package androidx.compose.runtime;

import androidx.collection.MutableIntList;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PrioritySet {
    private final MutableIntList list;

    private /* synthetic */ PrioritySet(MutableIntList mutableIntList) {
        this.list = mutableIntList;
    }

    /* JADX INFO: renamed from: add-impl, reason: not valid java name */
    public static final void m3426addimpl(MutableIntList mutableIntList, int i10) {
        if (mutableIntList._size == 0 || !(mutableIntList.get(0) == i10 || mutableIntList.get(mutableIntList._size - 1) == i10)) {
            int i11 = mutableIntList._size;
            mutableIntList.add(i10);
            while (i11 > 0) {
                int i12 = ((i11 + 1) >>> 1) - 1;
                int i13 = mutableIntList.get(i12);
                if (i10 <= i13) {
                    break;
                }
                mutableIntList.set(i11, i13);
                i11 = i12;
            }
            mutableIntList.set(i11, i10);
        }
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ PrioritySet m3427boximpl(MutableIntList mutableIntList) {
        return new PrioritySet(mutableIntList);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static MutableIntList m3428constructorimpl(MutableIntList mutableIntList) {
        return mutableIntList;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ MutableIntList m3429constructorimpl$default(MutableIntList mutableIntList, int i10, kotlin.jvm.internal.k kVar) {
        int i11 = 1;
        if ((i10 & 1) != 0) {
            mutableIntList = new MutableIntList(0, i11, null);
        }
        return m3428constructorimpl(mutableIntList);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3430equalsimpl(MutableIntList mutableIntList, Object obj) {
        return (obj instanceof PrioritySet) && s.b(mutableIntList, ((PrioritySet) obj).m3439unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3431equalsimpl0(MutableIntList mutableIntList, MutableIntList mutableIntList2) {
        return s.b(mutableIntList, mutableIntList2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3432hashCodeimpl(MutableIntList mutableIntList) {
        return mutableIntList.hashCode();
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static final boolean m3433isEmptyimpl(MutableIntList mutableIntList) {
        return mutableIntList._size == 0;
    }

    /* JADX INFO: renamed from: isNotEmpty-impl, reason: not valid java name */
    public static final boolean m3434isNotEmptyimpl(MutableIntList mutableIntList) {
        return mutableIntList._size != 0;
    }

    /* JADX INFO: renamed from: peek-impl, reason: not valid java name */
    public static final int m3435peekimpl(MutableIntList mutableIntList) {
        return mutableIntList.first();
    }

    /* JADX INFO: renamed from: takeMax-impl, reason: not valid java name */
    public static final int m3436takeMaximpl(MutableIntList mutableIntList) {
        int i10;
        int i11 = mutableIntList._size;
        int i12 = mutableIntList.get(0);
        while (mutableIntList._size != 0 && mutableIntList.get(0) == i12) {
            mutableIntList.set(0, mutableIntList.last());
            mutableIntList.removeAt(mutableIntList._size - 1);
            int i13 = mutableIntList._size;
            int i14 = i13 >>> 1;
            int i15 = 0;
            while (i15 < i14) {
                int i16 = mutableIntList.get(i15);
                int i17 = (i15 + 1) * 2;
                int i18 = i17 - 1;
                int i19 = mutableIntList.get(i18);
                if (i17 >= i13 || (i10 = mutableIntList.get(i17)) <= i19) {
                    if (i19 > i16) {
                        mutableIntList.set(i15, i19);
                        mutableIntList.set(i18, i16);
                        i15 = i18;
                    }
                } else if (i10 > i16) {
                    mutableIntList.set(i15, i10);
                    mutableIntList.set(i17, i16);
                    i15 = i17;
                }
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3437toStringimpl(MutableIntList mutableIntList) {
        return "PrioritySet(list=" + mutableIntList + ')';
    }

    /* JADX INFO: renamed from: validateHeap-impl, reason: not valid java name */
    public static final void m3438validateHeapimpl(MutableIntList mutableIntList) {
        int i10 = mutableIntList._size;
        int i11 = i10 / 2;
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i12 + 1;
            int i14 = i13 * 2;
            boolean z10 = true;
            if (!(mutableIntList.get(i12) >= mutableIntList.get(i14 + (-1)))) {
                PreconditionsKt.throwIllegalStateException("Check failed.");
            }
            if (i14 < i10 && mutableIntList.get(i12) < mutableIntList.get(i14)) {
                z10 = false;
            }
            if (!z10) {
                PreconditionsKt.throwIllegalStateException("Check failed.");
            }
            i12 = i13;
        }
    }

    public boolean equals(Object obj) {
        return m3430equalsimpl(this.list, obj);
    }

    public int hashCode() {
        return m3432hashCodeimpl(this.list);
    }

    public String toString() {
        return m3437toStringimpl(this.list);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ MutableIntList m3439unboximpl() {
        return this.list;
    }
}
