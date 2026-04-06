package androidx.compose.ui.spatial;

import androidx.collection.SieveCacheKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.InlineClassHelperKt;
import androidx.media3.extractor.ts.PsExtractor;
import java.util.Arrays;
import kotlin.jvm.internal.s;
import s9.c;
import s9.e;
import s9.f;
import s9.g;
import s9.h;
import s9.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class RectList {
    public static final int $stable = 8;
    public int itemsSize;
    public long[] items = new long[PsExtractor.AUDIO_STREAM];
    public long[] stack = new long[PsExtractor.AUDIO_STREAM];

    private final int allocateItemsIndex() {
        long[] jArr = this.items;
        int i10 = this.itemsSize;
        int i11 = i10 + 3;
        this.itemsSize = i11;
        int length = jArr.length;
        if (length <= i11) {
            resizeStorage(length, i10, jArr);
        }
        return i10;
    }

    public static /* synthetic */ void insert$default(RectList rectList, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11, int i16, Object obj) {
        boolean z12;
        RectList rectList2;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22 = (i16 & 32) != 0 ? -1 : i15;
        boolean z13 = (i16 & 64) != 0 ? false : z10;
        if ((i16 & 128) != 0) {
            z12 = false;
            i17 = i10;
            i18 = i11;
            i19 = i12;
            i20 = i13;
            i21 = i14;
            rectList2 = rectList;
        } else {
            z12 = z11;
            rectList2 = rectList;
            i17 = i10;
            i18 = i11;
            i19 = i12;
            i20 = i13;
            i21 = i14;
        }
        rectList2.insert(i17, i18, i19, i20, i21, i22, z13, z12);
    }

    private final void resizeStorage(int i10, int i11, long[] jArr) {
        int iMax = Math.max(i10 * 2, i11 + 3);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
        s.f(jArrCopyOf, "copyOf(...)");
        this.items = jArrCopyOf;
        long[] jArrCopyOf2 = Arrays.copyOf(this.stack, iMax);
        s.f(jArrCopyOf2, "copyOf(...)");
        this.stack = jArrCopyOf2;
    }

    public final void clearUpdated() {
        long[] jArr = this.items;
        int i10 = this.itemsSize;
        for (int i11 = 0; i11 < jArr.length - 2 && i11 < i10; i11 += 3) {
            int i12 = i11 + 2;
            jArr[i12] = jArr[i12] & (-2305843009213693953L);
        }
    }

    public final boolean contains(int i10) {
        int i11 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & RectListKt.Lower26Bits) == i11) {
                return true;
            }
        }
        return false;
    }

    public final String debugString() {
        StringBuilder sb = new StringBuilder();
        long[] jArr = this.items;
        int i10 = this.itemsSize;
        for (int i11 = 0; i11 < jArr.length - 2 && i11 < i10; i11 += 3) {
            long j10 = jArr[i11];
            long j11 = jArr[i11 + 1];
            long j12 = jArr[i11 + 2];
            sb.append("id=" + (((int) j12) & RectListKt.Lower26Bits) + ", rect=[" + ((int) (j10 >> 32)) + ',' + ((int) j10) + ',' + ((int) (j11 >> 32)) + ',' + ((int) j11) + "], parent=" + (((int) (j12 >> 26)) & RectListKt.Lower26Bits));
            sb.append('\n');
        }
        String string = sb.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public final void defragment() {
        long[] jArr = this.items;
        int i10 = this.itemsSize;
        long[] jArr2 = this.stack;
        int i11 = 0;
        for (int i12 = 0; i12 < jArr.length - 2 && i11 < jArr2.length - 2 && i12 < i10; i12 += 3) {
            int i13 = i12 + 2;
            if (jArr[i13] != RectListKt.TombStone) {
                jArr2[i11] = jArr[i12];
                jArr2[i11 + 1] = jArr[i12 + 1];
                jArr2[i11 + 2] = jArr[i13];
                i11 += 3;
            }
        }
        this.itemsSize = i11;
        this.items = jArr2;
        this.stack = jArr;
    }

    public final void findKNearestNeighbors(int i10, int i11, int i12, int i13, int i14, int i15, i iVar) {
        int i16;
        int[] iArrNeighborsScoredByDistance$ui_release = neighborsScoredByDistance$ui_release(i10, i12, i13, i14, i15);
        long[] jArr = this.items;
        int i17 = 1;
        int i18 = 0;
        int i19 = 0;
        while (i18 <= i11) {
            int iMin = Integer.MAX_VALUE;
            int i20 = 0;
            while (i20 < iArrNeighborsScoredByDistance$ui_release.length) {
                int i21 = iArrNeighborsScoredByDistance$ui_release[i20];
                if (i21 > i17) {
                    iMin = Math.min(iMin, i21);
                }
                if (i21 == i17) {
                    int i22 = i20 * 3;
                    long j10 = jArr[i22];
                    long j11 = jArr[i22 + 1];
                    i16 = i17;
                    iVar.invoke(Integer.valueOf(i21), Integer.valueOf(((int) jArr[i22 + 2]) & RectListKt.Lower26Bits), Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) j10), Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11));
                    i19++;
                    if (i19 == i11) {
                        return;
                    }
                } else {
                    i16 = i17;
                }
                i20++;
                i17 = i16;
            }
            i18++;
            i17 = iMin;
        }
    }

    public final int findNearestNeighbor(int i10, int i11, int i12, int i13, int i14) {
        long[] jArr = this.items;
        int i15 = this.itemsSize;
        int i16 = Integer.MAX_VALUE;
        int i17 = -1;
        for (int i18 = 0; i18 < jArr.length - 2 && i18 < i15; i18 += 3) {
            long j10 = jArr[i18];
            int i19 = i18 + 1;
            long j11 = jArr[i19];
            int iDistanceScore = RectListKt.distanceScore(i10, i11, i12, i13, i14, (int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11);
            boolean z10 = (iDistanceScore < i16) & (iDistanceScore > 0);
            if (z10) {
                i16 = iDistanceScore;
            }
            if (z10) {
                i17 = i19;
            }
        }
        if (i17 < 0 || i17 >= jArr.length) {
            return -1;
        }
        return ((int) jArr[i17]) & RectListKt.Lower26Bits;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void forEachGesturableIntersection(int r17, int r18, int r19, int r20, s9.c r21) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            long r1 = (long) r1
            r3 = 32
            long r1 = r1 << r3
            r4 = r18
            long r4 = (long) r4
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            long r1 = r1 | r4
            r4 = r19
            long r4 = (long) r4
            long r3 = r4 << r3
            r5 = r20
            long r8 = (long) r5
            long r5 = r8 & r6
            long r3 = r3 | r5
            long[] r5 = r0.items
            int r6 = r0.itemsSize
            r7 = 0
        L22:
            int r8 = r5.length
            int r8 = r8 + (-2)
            if (r7 >= r8) goto L67
            if (r7 >= r6) goto L67
            int r8 = r7 + 2
            r8 = r5[r8]
            r10 = 63
            long r10 = r8 >> r10
            int r10 = (int) r10
            r10 = r10 & 1
            if (r10 == 0) goto L62
            r10 = r5[r7]
            int r12 = r7 + 1
            r12 = r5[r12]
            long r10 = r3 - r10
            r14 = 4294967297(0x100000001, double:2.1219957915E-314)
            long r10 = r10 - r14
            long r12 = r12 - r1
            long r12 = r12 - r14
            long r10 = r10 | r12
            r12 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r10 = r10 & r12
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 != 0) goto L62
            int r8 = (int) r8
            r9 = 67108863(0x3ffffff, float:1.5046327E-36)
            r8 = r8 & r9
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9 = r21
            r9.invoke(r8)
            goto L64
        L62:
            r9 = r21
        L64:
            int r7 = r7 + 3
            goto L22
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.spatial.RectList.forEachGesturableIntersection(int, int, int, int, s9.c):void");
    }

    public final void forEachIntersectingRectWithValueAt(int i10, h hVar) {
        long[] jArr = this.items;
        int i11 = this.itemsSize;
        long j10 = jArr[i10];
        long j11 = jArr[i10 + 1];
        for (int i12 = 0; i12 < jArr.length - 2 && i12 < i11; i12 += 3) {
            if (i12 != i10) {
                long j12 = jArr[i12];
                long j13 = jArr[i12 + 1];
                if (((((j11 - j12) - InlineClassHelperKt.Uint64Low32) | ((j13 - j10) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                    hVar.invoke(Integer.valueOf((int) (j12 >> 32)), Integer.valueOf((int) j12), Integer.valueOf((int) (j13 >> 32)), Integer.valueOf((int) j13), Integer.valueOf(((int) jArr[i12 + 2]) & RectListKt.Lower26Bits));
                }
            }
        }
    }

    public final void forEachIntersection(int i10, int i11, int i12, int i13, c cVar) {
        long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
        long j11 = (((long) i12) << 32) | (((long) i13) & 4294967295L);
        long[] jArr = this.items;
        int i14 = this.itemsSize;
        for (int i15 = 0; i15 < jArr.length - 2 && i15 < i14; i15 += 3) {
            if (((((j11 - jArr[i15]) - InlineClassHelperKt.Uint64Low32) | ((jArr[i15 + 1] - j10) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                cVar.invoke(Integer.valueOf(((int) jArr[i15 + 2]) & RectListKt.Lower26Bits));
            }
        }
    }

    public final void forEachRect(h hVar) {
        long[] jArr = this.items;
        int i10 = this.itemsSize;
        for (int i11 = 0; i11 < jArr.length - 2 && i11 < i10; i11 += 3) {
            long j10 = jArr[i11];
            long j11 = jArr[i11 + 1];
            hVar.invoke(Integer.valueOf(((int) jArr[i11 + 2]) & RectListKt.Lower26Bits), Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) j10), Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11));
        }
    }

    public final void forEachUpdatedRect(f fVar) {
        long[] jArr = this.items;
        int i10 = this.itemsSize;
        for (int i11 = 0; i11 < jArr.length - 2 && i11 < i10; i11 += 3) {
            long j10 = jArr[i11 + 2];
            if ((((int) (j10 >> 61)) & 1) != 0) {
                fVar.invoke(Integer.valueOf(((int) j10) & RectListKt.Lower26Bits), Long.valueOf(jArr[i11]), Long.valueOf(jArr[i11 + 1]));
            }
        }
    }

    public final int getSize() {
        return this.itemsSize / 3;
    }

    public final int indexOf(int i10) {
        int i11 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & RectListKt.Lower26Bits) == i11) {
                return i13;
            }
        }
        return -1;
    }

    public final void insert(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11) {
        long[] jArr = this.items;
        int i16 = this.itemsSize;
        int i17 = i16 + 3;
        this.itemsSize = i17;
        int length = jArr.length;
        if (length <= i17) {
            resizeStorage(length, i16, jArr);
        }
        long[] jArr2 = this.items;
        jArr2[i16] = (((long) i11) << 32) | (((long) i12) & 4294967295L);
        jArr2[i16 + 1] = (((long) i13) << 32) | (((long) i14) & 4294967295L);
        long j10 = ((z11 ? 1L : 0L) << 63) | ((z10 ? 1L : 0L) << 62) | (((long) 1) << 61) | (((long) 0) << 52);
        int i18 = i15 & RectListKt.Lower26Bits;
        jArr2[i16 + 2] = j10 | (((long) i18) << 26) | ((long) (i10 & RectListKt.Lower26Bits));
        if (i15 < 0) {
            return;
        }
        for (int i19 = i16 - 3; i19 >= 0; i19 -= 3) {
            int i20 = i19 + 2;
            long j11 = jArr2[i20];
            if ((((int) j11) & RectListKt.Lower26Bits) == i18) {
                jArr2[i20] = (j11 & RectListKt.EverythingButLastChildOffset) | (((long) ((i16 - i19) & 511)) << 52);
                return;
            }
        }
    }

    public final void markUpdated(int i10) {
        int i11 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j10 = jArr[i14];
            if ((((int) j10) & RectListKt.Lower26Bits) == i11) {
                jArr[i14] = 2305843009213693952L | j10;
                return;
            }
        }
    }

    public final long metaFor(int i10) {
        int i11 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            long j10 = jArr[i13 + 2];
            if ((((int) j10) & RectListKt.Lower26Bits) == i11) {
                return j10;
            }
        }
        return RectListKt.TombStone;
    }

    public final boolean move(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i16 = this.itemsSize;
        for (int i17 = 0; i17 < jArr.length - 2 && i17 < i16; i17 += 3) {
            int i18 = i17 + 2;
            long j10 = jArr[i18];
            if ((((int) j10) & RectListKt.Lower26Bits) == i15) {
                long j11 = jArr[i17];
                jArr[i17] = (((long) i12) & 4294967295L) | (((long) i11) << 32);
                int i19 = i17;
                jArr[i17 + 1] = (((long) i14) & 4294967295L) | (((long) i13) << 32);
                jArr[i18] = 2305843009213693952L | j10;
                int i20 = i11 - ((int) (j11 >> 32));
                int i21 = i12 - ((int) j11);
                if ((i20 != 0) | (i21 != 0)) {
                    updateSubhierarchy((RectListKt.EverythingButParentId & j10) | (((long) ((i19 + 3) & RectListKt.Lower26Bits)) << 26), i20, i21);
                }
                return true;
            }
        }
        return false;
    }

    public final int[] neighborsScoredByDistance$ui_release(int i10, int i11, int i12, int i13, int i14) {
        long[] jArr = this.items;
        int i15 = this.itemsSize / 3;
        int[] iArr = new int[i15];
        for (int i16 = 0; i16 < i15; i16++) {
            int i17 = i16 * 3;
            if (i17 < 0 || i17 >= jArr.length - 1) {
                break;
            }
            long j10 = jArr[i17];
            long j11 = jArr[i17 + 1];
            iArr[i16] = RectListKt.distanceScore(i10, i11, i12, i13, i14, (int) (j10 >> 32), (int) j10, (int) (j11 >> 32), (int) j11);
        }
        return iArr;
    }

    public final boolean remove(int i10) {
        int i11 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            if ((((int) jArr[i14]) & RectListKt.Lower26Bits) == i11) {
                jArr[i13] = -1;
                jArr[i13 + 1] = -1;
                jArr[i14] = 2305843009213693951L;
                return true;
            }
        }
        return false;
    }

    public final boolean update(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i16 = this.itemsSize;
        for (int i17 = 0; i17 < jArr.length - 2 && i17 < i16; i17 += 3) {
            int i18 = i17 + 2;
            long j10 = jArr[i18];
            if ((((int) j10) & RectListKt.Lower26Bits) == i15) {
                jArr[i17] = (((long) i11) << 32) | (((long) i12) & 4294967295L);
                jArr[i17 + 1] = (((long) i13) << 32) | (((long) i14) & 4294967295L);
                jArr[i18] = 2305843009213693952L | j10;
                return true;
            }
        }
        return false;
    }

    public final boolean updateFlagsFor(int i10, boolean z10, boolean z11) {
        int i11 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            int i14 = i13 + 2;
            long j10 = jArr[i14];
            if ((((int) j10) & RectListKt.Lower26Bits) == i11) {
                jArr[i14] = ((z10 ? 1L : 0L) * SieveCacheKt.NodeVisitedBit) | (4611686018427387903L & j10) | ((z11 ? 1L : 0L) * Long.MIN_VALUE);
                return true;
            }
        }
        return false;
    }

    public final void updateSubhierarchy(int i10, int i11, int i12) {
        updateSubhierarchy((((long) (this.itemsSize & 511)) << 52) | (((long) 0) << 26) | ((long) (i10 & RectListKt.Lower26Bits)), i11, i12);
    }

    public final boolean withRect(int i10, g gVar) {
        int i11 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & RectListKt.Lower26Bits) == i11) {
                long j10 = jArr[i13];
                long j11 = jArr[i13 + 1];
                gVar.invoke(Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) j10), Integer.valueOf((int) (j11 >> 32)), Integer.valueOf((int) j11));
                return true;
            }
        }
        return false;
    }

    public final boolean withTopLeftBottomRight(int i10, e eVar) {
        int i11 = i10 & RectListKt.Lower26Bits;
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if ((((int) jArr[i13 + 2]) & RectListKt.Lower26Bits) == i11) {
                eVar.invoke(Long.valueOf(jArr[i13]), Long.valueOf(jArr[i13 + 1]));
                return true;
            }
        }
        return false;
    }

    private final void updateSubhierarchy(long j10, int i10, int i11) {
        int i12;
        char c;
        char c10;
        long[] jArr = this.items;
        long[] jArr2 = this.stack;
        int size = getSize();
        jArr2[0] = j10;
        int i13 = 1;
        while (i13 > 0) {
            i13--;
            long j11 = jArr2[i13];
            int i14 = RectListKt.Lower26Bits;
            int i15 = ((int) j11) & RectListKt.Lower26Bits;
            char c11 = 26;
            int i16 = ((int) (j11 >> 26)) & RectListKt.Lower26Bits;
            char c12 = '4';
            char c13 = 511;
            int i17 = ((int) (j11 >> 52)) & 511;
            int i18 = i17 == 511 ? size : i17 + i16;
            if (i16 < 0) {
                return;
            }
            while (i16 < jArr.length - 2 && i16 < i18) {
                int i19 = i16 + 2;
                long j12 = jArr[i19];
                int i20 = i14;
                char c14 = c11;
                if ((((int) (j12 >> c14)) & i20) == i15) {
                    long j13 = jArr[i16];
                    int i21 = i16 + 1;
                    c = c12;
                    long j14 = jArr[i21];
                    i12 = i15;
                    jArr[i16] = (((long) (((int) j13) + i11)) & 4294967295L) | (((long) (((int) (j13 >> 32)) + i10)) << 32);
                    jArr[i21] = (((long) (((int) j14) + i11)) & 4294967295L) | (((long) (((int) (j14 >> 32)) + i10)) << 32);
                    jArr[i19] = 2305843009213693952L | j12;
                    c10 = 511;
                    if ((((int) (j12 >> c)) & 511) > 0) {
                        jArr2[i13] = (((long) ((i16 + 3) & i20)) << c14) | (RectListKt.EverythingButParentId & j12);
                        i13++;
                    }
                } else {
                    i12 = i15;
                    c = c12;
                    c10 = c13;
                }
                i16 += 3;
                i14 = i20;
                c11 = c14;
                c13 = c10;
                c12 = c;
                i15 = i12;
            }
        }
    }

    public final void forEachIntersection(int i10, int i11, c cVar) {
        long j10 = (((long) i11) & 4294967295L) | (((long) i10) << 32);
        long[] jArr = this.items;
        int i12 = this.itemsSize;
        for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
            if (((((j10 - jArr[i13]) - InlineClassHelperKt.Uint64Low32) | ((jArr[i13 + 1] - j10) - InlineClassHelperKt.Uint64Low32)) & (-9223372034707292160L)) == 0) {
                cVar.invoke(Integer.valueOf(((int) jArr[i13 + 2]) & RectListKt.Lower26Bits));
            }
        }
    }
}
