package com.instagram.common.viewpoint.core;

import android.util.Pair;
import androidx.collection.SieveCacheKt;
import androidx.media3.extractor.WavUtil;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public abstract class LP {
    public static byte[] A00;
    public static String[] A01 = {"sX38XYxjSWs23SpIJtTv7zqsiULa6NDN", "GVdzvLjErUQlCiFlI6sj0UXKxa4oVMD1", "mIptDDVqgJzdzMBxnTdyNQyM9U5NEVN", "EbHk890dVqPqb4rol71PU8NjsI2mWG9N", "NaaYWHcYaAW6JEQtPhbZM5A", "ny7KRitGLB3lrMhzsw8kbWX2NySq0vmW", "JAavj5eiIDuEB7ikgcXMWWkFbaDdUxIE", "svQ0hoJoeE45w1Y6xC2"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static LN A02(InterfaceC2341ms interfaceC2341ms) throws IOException {
        byte[] bArr;
        C07974v c07974v = new C07974v(16);
        LO loA03 = A03(WavUtil.FMT_FOURCC, interfaceC2341ms, c07974v);
        AbstractC07743y.A08(loA03.A01 >= 16);
        interfaceC2341ms.AGt(c07974v.A0l(), 0, 16);
        c07974v.A0f(0);
        int iA0G = c07974v.A0G();
        int iA0G2 = c07974v.A0G();
        int iA0F = c07974v.A0F();
        int iA0F2 = c07974v.A0F();
        int iA0G3 = c07974v.A0G();
        int iA0G4 = c07974v.A0G();
        int i10 = ((int) loA03.A01) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            interfaceC2341ms.AGt(bArr, 0, i10);
        } else {
            bArr = C5C.A07;
        }
        interfaceC2341ms.AK3((int) (interfaceC2341ms.A8i() - interfaceC2341ms.A8n()));
        return new LN(iA0G, iA0G2, iA0F, iA0F2, iA0G3, iA0G4, bArr);
    }

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{59, 16, 13, 22, 19, 88, 17, 11, 88, 12, 23, 23, 88, 20, 25, 10, 31, 29, 88, 80, 6, 74, Utf8.REPLACEMENT_BYTE, 58, 83, 81, 88, 12, 23, 88, 11, 19, 17, 8, 67, 88, 17, 28, 66, 88, 45, 3, 10, 11, 22, 13, 10, 3, 68, 17, 10, 15, 10, 11, 19, 10, 68, 51, 37, 50, 68, 7, 12, 17, 10, 15, 94, 68, 105, 82, 79, 73, 76, 76, 83, 78, 72, 89, 88, 28, 90, 83, 78, 81, 28, 72, 69, 76, 89, 6, 28, 105, 95, 72, 118, 91, 95, 90, 91, 76, 108, 91, 95, 90, 91, 76};
    }

    static {
        A05();
    }

    public static long A00(InterfaceC2341ms interfaceC2341ms) throws IOException {
        C07974v c07974v = new C07974v(8);
        LO chunkHeader = LO.A00(interfaceC2341ms, c07974v);
        if (chunkHeader.A00 != 1685272116) {
            interfaceC2341ms.AIl();
            return -1L;
        }
        interfaceC2341ms.A47(8);
        c07974v.A0f(0);
        interfaceC2341ms.AGt(c07974v.A0l(), 0, 8);
        long sampleDataSize = c07974v.A0N();
        interfaceC2341ms.AK3(((int) chunkHeader.A01) + 8);
        return sampleDataSize;
    }

    public static Pair<Long, Long> A01(InterfaceC2341ms interfaceC2341ms) throws IOException {
        interfaceC2341ms.AIl();
        LO loA03 = A03(1684108385, interfaceC2341ms, new C07974v(8));
        interfaceC2341ms.AK3(8);
        return Pair.create(Long.valueOf(interfaceC2341ms.A8n()), Long.valueOf(loA03.A01));
    }

    public static LO A03(int i10, InterfaceC2341ms interfaceC2341ms, C07974v c07974v) throws IOException {
        LO loA00 = LO.A00(interfaceC2341ms, c07974v);
        while (loA00.A00 != i10) {
            AbstractC07824g.A07(A04(91, 15, 125), A04(40, 28, 39) + loA00.A00);
            long j10 = loA00.A01 + 8;
            if (j10 <= SieveCacheKt.NodeLinkMask) {
                interfaceC2341ms.AK3((int) j10);
                loA00 = LO.A00(interfaceC2341ms, c07974v);
            } else {
                throw C3K.A00(A04(0, 40, 59) + loA00.A00);
            }
        }
        return loA00;
    }

    public static boolean A06(InterfaceC2341ms interfaceC2341ms) throws IOException {
        C07974v c07974v = new C07974v(8);
        LO loA00 = LO.A00(interfaceC2341ms, c07974v);
        if (loA00.A00 != 1380533830) {
            int i10 = loA00.A00;
            if (A01[1].charAt(26) == 'h') {
                throw new RuntimeException();
            }
            A01[4] = "7d3HBnqB6pKujyEoyh9Hov6";
            if (i10 != 1380333108) {
                return false;
            }
        }
        interfaceC2341ms.AGt(c07974v.A0l(), 0, 4);
        c07974v.A0f(0);
        int iA0C = c07974v.A0C();
        if (iA0C != 1463899717) {
            AbstractC07824g.A05(A04(91, 15, 125), A04(68, 23, 127) + iA0C);
            return false;
        }
        return true;
    }
}
