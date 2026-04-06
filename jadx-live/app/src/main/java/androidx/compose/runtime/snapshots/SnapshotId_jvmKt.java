package androidx.compose.runtime.snapshots;

import e9.t;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotId_jvmKt {
    public static final long SnapshotIdInvalidValue = -1;
    public static final long SnapshotIdMax = Long.MAX_VALUE;
    public static final int SnapshotIdSize = 64;
    public static final long SnapshotIdZero = 0;

    public static final int binarySearch(long[] jArr, long j10) {
        int length = jArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            long j11 = jArr[i11];
            if (j10 > j11) {
                i10 = i11 + 1;
            } else {
                if (j10 >= j11) {
                    return i11;
                }
                length = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int compareTo(long j10, long j11) {
        return s.j(j10, j11);
    }

    public static final void copyInto(long[] jArr, long[] jArr2) {
        t.j(jArr, jArr2, 0, 0, jArr.length);
    }

    public static final long div(long j10, int i10) {
        return j10 / ((long) i10);
    }

    public static final long first(long[] jArr) {
        return jArr[0];
    }

    public static final void forEach(long[] jArr, s9.c cVar) {
        for (long j10 : jArr) {
            cVar.invoke(Long.valueOf(j10));
        }
    }

    public static final long get(long[] jArr, int i10) {
        return jArr[i10];
    }

    public static final int getSize(long[] jArr) {
        return jArr.length;
    }

    public static final long minus(long j10, int i10) {
        return j10 - ((long) i10);
    }

    public static final long plus(long j10, int i10) {
        return j10 + ((long) i10);
    }

    public static final void set(long[] jArr, int i10, long j10) {
        jArr[i10] = j10;
    }

    public static final long[] snapshotIdArrayOf(long j10) {
        return new long[]{j10};
    }

    public static final long[] snapshotIdArrayWithCapacity(int i10) {
        return new long[i10];
    }

    public static final long times(long j10, int i10) {
        return j10 * ((long) i10);
    }

    public static final int toInt(long j10) {
        return (int) j10;
    }

    public static final long toLong(long j10) {
        return j10;
    }

    public static final long toSnapshotId(int i10) {
        return i10;
    }

    public static final long[] withIdInsertedAt(long[] jArr, int i10, long j10) {
        int length = jArr.length;
        long[] jArr2 = new long[length + 1];
        t.j(jArr, jArr2, 0, 0, i10);
        t.j(jArr, jArr2, i10 + 1, i10, length);
        jArr2[i10] = j10;
        return jArr2;
    }

    public static final long[] withIdRemovedAt(long[] jArr, int i10) {
        int length = jArr.length;
        int i11 = length - 1;
        if (i11 == 0) {
            return null;
        }
        long[] jArr2 = new long[i11];
        if (i10 > 0) {
            t.j(jArr, jArr2, 0, 0, i10);
        }
        if (i10 < i11) {
            t.j(jArr, jArr2, i10, i10 + 1, length);
        }
        return jArr2;
    }

    public static final int compareTo(long j10, int i10) {
        return s.j(j10, i10);
    }

    public static final long minus(long j10, long j11) {
        return j10 - j11;
    }

    public static final long toSnapshotId(long j10) {
        return j10;
    }
}
