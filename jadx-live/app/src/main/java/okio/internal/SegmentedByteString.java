package okio.internal;

import e9.t;
import kotlin.jvm.internal.s;
import okio.Buffer;
import okio.ByteString;
import okio.C2625SegmentedByteString;
import okio.Segment;
import s9.f;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i10, int i11, int i12) {
        s.g(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    public static final void commonCopyInto(C2625SegmentedByteString c2625SegmentedByteString, int i10, byte[] target, int i11, int i12) {
        s.g(c2625SegmentedByteString, "<this>");
        s.g(target, "target");
        long j10 = i12;
        okio.SegmentedByteString.checkOffsetAndCount(c2625SegmentedByteString.size(), i10, j10);
        okio.SegmentedByteString.checkOffsetAndCount(target.length, i11, j10);
        int i13 = i12 + i10;
        int iSegment = segment(c2625SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c2625SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c2625SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            int i17 = (i10 - i14) + i16;
            t.e(i11, i17, i17 + iMin, c2625SegmentedByteString.getSegments$okio()[iSegment], target);
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(C2625SegmentedByteString c2625SegmentedByteString, Object obj) {
        s.g(c2625SegmentedByteString, "<this>");
        if (obj == c2625SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c2625SegmentedByteString.size() && c2625SegmentedByteString.rangeEquals(0, byteString, 0, c2625SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C2625SegmentedByteString c2625SegmentedByteString) {
        s.g(c2625SegmentedByteString, "<this>");
        return c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(C2625SegmentedByteString c2625SegmentedByteString) {
        s.g(c2625SegmentedByteString, "<this>");
        int hashCode$okio = c2625SegmentedByteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int length = c2625SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = c2625SegmentedByteString.getDirectory$okio()[length + i10];
            int i14 = c2625SegmentedByteString.getDirectory$okio()[i10];
            byte[] bArr = c2625SegmentedByteString.getSegments$okio()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        c2625SegmentedByteString.setHashCode$okio(i11);
        return i11;
    }

    public static final byte commonInternalGet(C2625SegmentedByteString c2625SegmentedByteString, int i10) {
        s.g(c2625SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length - 1], i10, 1L);
        int iSegment = segment(c2625SegmentedByteString, i10);
        return c2625SegmentedByteString.getSegments$okio()[iSegment][(i10 - (iSegment == 0 ? 0 : c2625SegmentedByteString.getDirectory$okio()[iSegment - 1])) + c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length + iSegment]];
    }

    public static final boolean commonRangeEquals(C2625SegmentedByteString c2625SegmentedByteString, int i10, ByteString other, int i11, int i12) {
        s.g(c2625SegmentedByteString, "<this>");
        s.g(other, "other");
        if (i10 < 0 || i10 > c2625SegmentedByteString.size() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iSegment = segment(c2625SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c2625SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c2625SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!other.rangeEquals(i11, c2625SegmentedByteString.getSegments$okio()[iSegment], (i10 - i14) + i16, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C2625SegmentedByteString c2625SegmentedByteString, int i10, int i11) {
        s.g(c2625SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c2625SegmentedByteString, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "beginIndex=", " < 0").toString());
        }
        if (iResolveDefaultParameter > c2625SegmentedByteString.size()) {
            StringBuilder sbP = a5.a.p(iResolveDefaultParameter, "endIndex=", " > length(");
            sbP.append(c2625SegmentedByteString.size());
            sbP.append(')');
            throw new IllegalArgumentException(sbP.toString().toString());
        }
        int i12 = iResolveDefaultParameter - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.r("endIndex=", iResolveDefaultParameter, " < beginIndex=", i10).toString());
        }
        if (i10 == 0 && iResolveDefaultParameter == c2625SegmentedByteString.size()) {
            return c2625SegmentedByteString;
        }
        if (i10 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c2625SegmentedByteString, i10);
        int iSegment2 = segment(c2625SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) t.q(iSegment, iSegment2 + 1, c2625SegmentedByteString.getSegments$okio());
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i13 = iSegment;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(c2625SegmentedByteString.getDirectory$okio()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length + i13];
                if (i13 == iSegment2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iSegment != 0 ? c2625SegmentedByteString.getDirectory$okio()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i10 - i16) + iArr[length];
        return new C2625SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C2625SegmentedByteString c2625SegmentedByteString) {
        s.g(c2625SegmentedByteString, "<this>");
        byte[] bArr = new byte[c2625SegmentedByteString.size()];
        int length = c2625SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = c2625SegmentedByteString.getDirectory$okio()[length + i10];
            int i14 = c2625SegmentedByteString.getDirectory$okio()[i10];
            int i15 = i14 - i11;
            t.e(i12, i13, i13 + i15, c2625SegmentedByteString.getSegments$okio()[i10], bArr);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    public static final void commonWrite(C2625SegmentedByteString c2625SegmentedByteString, Buffer buffer, int i10, int i11) {
        s.g(c2625SegmentedByteString, "<this>");
        s.g(buffer, "buffer");
        int i12 = i10 + i11;
        int iSegment = segment(c2625SegmentedByteString, i10);
        while (i10 < i12) {
            int i13 = iSegment == 0 ? 0 : c2625SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i14 = c2625SegmentedByteString.getDirectory$okio()[iSegment] - i13;
            int i15 = c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = (i10 - i13) + i15;
            Segment segment = new Segment(c2625SegmentedByteString.getSegments$okio()[iSegment], i16, i16 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                s.d(segment2);
                Segment segment3 = segment2.prev;
                s.d(segment3);
                segment3.push(segment);
            }
            i10 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i11));
    }

    public static final void forEachSegment(C2625SegmentedByteString c2625SegmentedByteString, f action) {
        s.g(c2625SegmentedByteString, "<this>");
        s.g(action, "action");
        int length = c2625SegmentedByteString.getSegments$okio().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = c2625SegmentedByteString.getDirectory$okio()[length + i10];
            int i13 = c2625SegmentedByteString.getDirectory$okio()[i10];
            action.invoke(c2625SegmentedByteString.getSegments$okio()[i10], Integer.valueOf(i12), Integer.valueOf(i13 - i11));
            i10++;
            i11 = i13;
        }
    }

    public static final int segment(C2625SegmentedByteString c2625SegmentedByteString, int i10) {
        s.g(c2625SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c2625SegmentedByteString.getDirectory$okio(), i10 + 1, 0, c2625SegmentedByteString.getSegments$okio().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    private static final void forEachSegment(C2625SegmentedByteString c2625SegmentedByteString, int i10, int i11, f fVar) {
        int iSegment = segment(c2625SegmentedByteString, i10);
        while (i10 < i11) {
            int i12 = iSegment == 0 ? 0 : c2625SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i13 = c2625SegmentedByteString.getDirectory$okio()[iSegment] - i12;
            int i14 = c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i11, i13 + i12) - i10;
            fVar.invoke(c2625SegmentedByteString.getSegments$okio()[iSegment], Integer.valueOf((i10 - i12) + i14), Integer.valueOf(iMin));
            i10 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonRangeEquals(C2625SegmentedByteString c2625SegmentedByteString, int i10, byte[] other, int i11, int i12) {
        s.g(c2625SegmentedByteString, "<this>");
        s.g(other, "other");
        if (i10 < 0 || i10 > c2625SegmentedByteString.size() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iSegment = segment(c2625SegmentedByteString, i10);
        while (i10 < i13) {
            int i14 = iSegment == 0 ? 0 : c2625SegmentedByteString.getDirectory$okio()[iSegment - 1];
            int i15 = c2625SegmentedByteString.getDirectory$okio()[iSegment] - i14;
            int i16 = c2625SegmentedByteString.getDirectory$okio()[c2625SegmentedByteString.getSegments$okio().length + iSegment];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!okio.SegmentedByteString.arrayRangeEquals(c2625SegmentedByteString.getSegments$okio()[iSegment], (i10 - i14) + i16, other, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iSegment++;
        }
        return true;
    }
}
