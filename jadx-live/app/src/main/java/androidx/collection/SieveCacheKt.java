package androidx.collection;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SieveCacheKt {
    public static final long EmptyNode = 4611686018427387903L;
    private static final long[] EmptyNodes = new long[0];
    public static final long InvalidMapping = 9223372034707292159L;
    public static final int InvalidMappingLink = Integer.MAX_VALUE;
    private static final long MaxSize = 2147483646;
    public static final int NodeInvalidLink = Integer.MAX_VALUE;
    public static final long NodeLinkMask = 2147483647L;
    public static final long NodeLinksMask = 4611686018427387903L;
    public static final long NodeMetaAndNextMask = -4611686016279904257L;
    public static final long NodeMetaAndPreviousMask = -2147483648L;
    public static final long NodeMetaMask = -4611686018427387904L;
    public static final long NodeVisitedBit = 4611686018427387904L;

    public static final long clearVisitedBit(long j10) {
        return j10 & 4611686018427387903L;
    }

    public static final long createDstMapping(long j10, int i10) {
        return (j10 & (-4294967296L)) | ((long) i10);
    }

    public static final long createLinkToNext(int i10) {
        return (((long) i10) & NodeLinkMask) | 4611686016279904256L;
    }

    public static final long createLinks(long j10, int i10, int i11, long[] mapping) {
        s.g(mapping, "mapping");
        return (((j10 & NodeMetaMask) | ((long) (i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) (mapping[i10] & 4294967295L)))) << 31) | ((long) (i11 != Integer.MAX_VALUE ? (int) (mapping[i11] & 4294967295L) : Integer.MAX_VALUE));
    }

    public static final long createMapping(int i10, int i11) {
        return ((long) i11) | (((long) i10) << 32);
    }

    public static final long createSrcMapping(long j10, int i10) {
        return (j10 & 4294967295L) | (((long) i10) << 32);
    }

    public static final long eraseSrcMapping(long j10) {
        return (j10 & 4294967295L) | (-4294967296L);
    }

    public static final int getDst(long j10) {
        return (int) (j10 & 4294967295L);
    }

    public static final long[] getEmptyNodes() {
        return EmptyNodes;
    }

    public static final int getNextNode(long j10) {
        return (int) (j10 & NodeLinkMask);
    }

    public static /* synthetic */ void getNextNode$annotations(long j10) {
    }

    public static /* synthetic */ void getNodeInvalidLink$annotations() {
    }

    public static /* synthetic */ void getNodeLinkMask$annotations() {
    }

    public static final int getPreviousNode(long j10) {
        return (int) ((j10 >> 31) & NodeLinkMask);
    }

    public static /* synthetic */ void getPreviousNode$annotations(long j10) {
    }

    public static final int getSrc(long j10) {
        return (int) ((j10 >> 32) & 4294967295L);
    }

    public static final int getVisited(long j10) {
        return (int) ((j10 >> 62) & 1);
    }

    public static final long setLinkToNext(long j10, int i10) {
        return (j10 & NodeMetaAndPreviousMask) | (((long) i10) & NodeLinkMask);
    }

    public static final long setLinkToPrevious(long j10, int i10) {
        return (j10 & NodeMetaAndNextMask) | ((((long) i10) & NodeLinkMask) << 31);
    }

    public static final long createLinks(long j10, int i10, int i11, int[] mapping) {
        s.g(mapping, "mapping");
        return (((j10 & NodeMetaMask) | ((long) (i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : mapping[i10]))) << 31) | ((long) (i11 != Integer.MAX_VALUE ? mapping[i11] : Integer.MAX_VALUE));
    }
}
