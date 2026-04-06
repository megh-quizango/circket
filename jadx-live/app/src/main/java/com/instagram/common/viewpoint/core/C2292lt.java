package com.instagram.common.viewpoint.core;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2292lt extends AbstractC1146Jb {
    public static byte[] A05;
    public static String[] A06 = {"uV3egKqPt", "vbtXlOI", "gip2ILD7nBGTUOP5yb7zSULibNYEk", "ypzju5tbq0Qdtgd67o3qNaulkzBfCJSX", "gCa1Tkio4U0hXnRqOcWVPONwWAtrpMS5", CmcdData.OBJECT_TYPE_MANIFEST, "OXoEHzgO5FTzqO33f", "i"};
    public int A00;
    public C1101Hh A01;
    public C1103Hj A02;
    public C1147Jc A03;
    public boolean A04;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final C1147Jc A02(C07974v c07974v) throws IOException {
        if (this.A02 == null) {
            this.A02 = AbstractC1104Hk.A06(c07974v);
            return null;
        }
        if (this.A01 == null) {
            this.A01 = AbstractC1104Hk.A04(c07974v);
            return null;
        }
        C1103Hj c1103Hj = this.A02;
        C1101Hh c1101Hh = this.A01;
        byte[] bArr = new byte[c07974v.A0A()];
        System.arraycopy(c07974v.A0l(), 0, bArr, 0, c07974v.A0A());
        return new C1147Jc(c1103Hj, c1101Hh, bArr, AbstractC1104Hk.A0D(c07974v, c1103Hj.A05), AbstractC1104Hk.A00(r6.length - 1));
    }

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 29);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{-108, -88, -105, -100, -94, 98, -87, -94, -91, -107, -100, -90};
    }

    static {
        A04();
    }

    public static int A00(byte b, int i10, int i11) {
        return (b >> i11) & (255 >>> (8 - i10));
    }

    public static int A01(byte b, C1147Jc c1147Jc) {
        if (!c1147Jc.A04[A00(b, c1147Jc.A00, 1)].A03) {
            int modeNumber = c1147Jc.A02.A03;
            return modeNumber;
        }
        int modeNumber2 = c1147Jc.A02.A04;
        return modeNumber2;
    }

    public static void A05(C07974v c07974v, long j10) {
        if (c07974v.A08() < c07974v.A0A() + 4) {
            c07974v.A0i(Arrays.copyOf(c07974v.A0l(), c07974v.A0A() + 4));
        } else {
            c07974v.A0e(c07974v.A0A() + 4);
        }
        byte[] bArrA0l = c07974v.A0l();
        bArrA0l[c07974v.A0A() - 4] = (byte) (j10 & 255);
        bArrA0l[c07974v.A0A() - 3] = (byte) ((j10 >>> 8) & 255);
        bArrA0l[c07974v.A0A() - 2] = (byte) ((j10 >>> 16) & 255);
        bArrA0l[c07974v.A0A() - 1] = (byte) (255 & (j10 >>> 24));
    }

    public static boolean A06(C07974v c07974v) {
        try {
            return AbstractC1104Hk.A0C(1, c07974v, true);
        } catch (C3K unused) {
            return false;
        }
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1146Jb
    public final long A09(C07974v c07974v) {
        int i10 = 0;
        if ((c07974v.A0l()[0] & 1) == 1) {
            return -1L;
        }
        byte b = c07974v.A0l()[0];
        if (A06[4].charAt(1) != 'C') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[0] = "17tCp0Qcd";
        strArr[6] = "uqZ30DdcDRhFwj0kQ";
        int samplesInPacket = A01(b, (C1147Jc) AbstractC07743y.A02(this.A03));
        if (this.A04) {
            int packetBlockSize = this.A00;
            i10 = (packetBlockSize + samplesInPacket) / 4;
        }
        A05(c07974v, i10);
        this.A04 = true;
        this.A00 = samplesInPacket;
        return i10;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1146Jb
    public final void A0A(long j10) {
        super.A0A(j10);
        this.A04 = j10 != 0;
        this.A00 = this.A02 != null ? this.A02.A03 : 0;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1146Jb
    public final void A0B(boolean z10) {
        super.A0B(z10);
        if (z10) {
            this.A03 = null;
            this.A02 = null;
            this.A01 = null;
        }
        this.A00 = 0;
        this.A04 = false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1146Jb
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    public final boolean A0C(C07974v c07974v, long j10, C1145Ja c1145Ja) throws IOException {
        if (this.A03 != null) {
            AbstractC07743y.A01(c1145Ja.A00);
            return false;
        }
        this.A03 = A02(c07974v);
        if (this.A03 == null) {
            return true;
        }
        C1147Jc c1147Jc = this.A03;
        C1103Hj c1103Hj = c1147Jc.A02;
        ArrayList<byte[]> codecInitializationData = new ArrayList<>();
        codecInitializationData.add(c1103Hj.A09);
        codecInitializationData.add(c1147Jc.A03);
        c1145Ja.A00 = new C07412p().A11(A03(0, 12, 22)).A0a(c1103Hj.A02).A0j(c1103Hj.A00).A0b(c1103Hj.A05).A0m(c1103Hj.A06).A12(codecInitializationData).A0v(AbstractC1104Hk.A02(MetaExoPlayerCustomizedCollections.A02(c1147Jc.A01.A02))).A14();
        return true;
    }
}
