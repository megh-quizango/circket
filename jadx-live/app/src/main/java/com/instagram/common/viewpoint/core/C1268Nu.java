package com.instagram.common.viewpoint.core;

import android.content.Intent;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1268Nu {
    public static byte[] A05;
    public static String[] A06 = {"SwW", "nKJOmWTx3LjNZvOp7YbBROgXIyGkfXUh", "cNvS8LZQYgXEdOP85dYAvAy4C3J", "ICxq6EmLG0dgZi7UJ5PBV2wBsvrmCfpb", "tKedy3gZYTLe", "bmz0vq", "hvIAQTYE0cdtFIL2", "tj9oqRvQS19ndgZTuA"};
    public C1396Sx A00;
    public EnumC1651bD A01 = EnumC1651bD.A05;
    public ArrayList<C1774dC> A02 = new ArrayList<>();
    public final NQ A03;
    public final InterfaceC1267Nt A04;

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A05 = new byte[]{-35, 23, 35, 28, 27, -66, -29, -23, -38, -25, -29, -42, -31, -107, -70, -25, -25, -28, -25, -107, -89, -91, -91, -85, -107, -20, -34, -23, -35, -28, -22, -23, -107, -42, -107, -21, -42, -31, -34, -39, -107, -74, -39, -66, -29, -37, -28, -93, 21, 24, 19, 24, 21, 40, 21, 19, 22, 41, 34, 24, 32, 25, -29, -14, -21, -36, -31, -38, -30, -25, -40, -23, -38, -21, -38, -26, -20, 18, 23, 16, 24, 29, 20, 19, -16, 19, -13, 16, 35, 16, -15, 36, 29, 19, 27, 20, Utf8.REPLACEMENT_BYTE, 68, 74, 59, 72, 73, 74, Utf8.REPLACEMENT_BYTE, 74, Utf8.REPLACEMENT_BYTE, 55, 66};
    }

    static {
        A06();
    }

    public C1268Nu(C1990gi c1990gi, O8 o82, InterfaceC1267Nt interfaceC1267Nt, String str) {
        JSONObject dataObject = o82.A03();
        this.A03 = A01(c1990gi, o82, str, dataObject);
        this.A04 = interfaceC1267Nt;
    }

    private AdError A00(C1990gi c1990gi, AbstractC2155jd abstractC2155jd) {
        if (abstractC2155jd == null || abstractC2155jd.A2G().isEmpty()) {
            c1990gi.A08().ABC(A04(62, 3, 33), AbstractC1402Td.A0Z, new C1403Te(A04(5, 43, 20)));
            return AdError.internalError(2006);
        }
        return null;
    }

    public static NQ A01(C1990gi c1990gi, O8 o82, String str, JSONObject jSONObject) {
        NQ nqA00 = null;
        if (jSONObject.has(A04(65, 12, 24))) {
            try {
                nqA00 = C2149jT.A01(jSONObject, c1990gi, true);
                nqA00.A1Q(true);
                nqA00.A1N(A04(96, 12, 117));
            } catch (JSONException unused) {
            }
        }
        if (nqA00 == null) {
            nqA00 = C08677n.A00(jSONObject, c1990gi);
        }
        nqA00.A1M(str);
        C1422Tx c1422TxA01 = o82.A01();
        if (c1422TxA01 != null) {
            nqA00.A1I(c1422TxA01.A06());
        }
        return nqA00;
    }

    private C1396Sx A03(C1990gi c1990gi) {
        return this.A00 != null ? this.A00 : new C1396Sx(c1990gi);
    }

    /* JADX WARN: Failed to check method usage
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.MethodNode.getTopParentClass()" because "m" is null
    	at jadx.core.codegen.ClassGen.lambda$skipMethod$4(ClassGen.java:366)
    	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:178)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1625)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
    	at java.base/java.util.stream.ReduceOps$ReduceOp.evaluateSequential(ReduceOps.java:921)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.base/java.util.stream.ReferencePipeline.collect(ReferencePipeline.java:682)
    	at jadx.core.codegen.ClassGen.skipMethod(ClassGen.java:367)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:329)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
     */
    public static /* synthetic */ ArrayList A05(C1268Nu c1268Nu) {
        return c1268Nu.A02;
    }

    private void A08(C1990gi c1990gi, C08677n c08677n) {
        C1262No playableData = c08677n.A29().A0H().A07();
        A0B(playableData != null ? playableData.A0H() : EnumC1651bD.A05);
        C2135jC c2135jC = new C2135jC(this);
        C1396Sx c1396Sx = new C1396Sx(c1990gi);
        boolean z10 = C1440Up.A2H(c1990gi) && SN.A0A(c08677n.A1H());
        if (z10) {
            SN unifiedAssetsLoader = new SN(c1396Sx, c08677n.A1H(), c08677n.A10(), c08677n.A1D(), z10, new C2134jB(this));
            c1396Sx.A0e(new VI(c08677n.A2E(), c1990gi.A0A()));
            unifiedAssetsLoader.A0B();
            return;
        }
        O5.A02(c1990gi, c08677n, true, c2135jC);
    }

    private void A09(C1990gi c1990gi, EnumSet<CacheFlag> enumSet, AbstractC2155jd abstractC2155jd, int i10, InterfaceC1267Nt interfaceC1267Nt) {
        boolean isDSL = abstractC2155jd.A1g();
        C1396Sx c1396SxA03 = A03(c1990gi);
        c1396SxA03.A0e(new VI(abstractC2155jd.A2E(), c1990gi.A0A()));
        boolean z10 = C1440Up.A2H(c1990gi) && SN.A0A(abstractC2155jd.A1H());
        if (z10) {
            new SN(c1396SxA03, abstractC2155jd.A1H(), abstractC2155jd.A10(), abstractC2155jd.A1D(), z10, new C2138jF(this, c1990gi, isDSL, abstractC2155jd, interfaceC1267Nt)).A0B();
            return;
        }
        String strA04 = A04(96, 12, 117);
        if (isDSL) {
            C1392St c1392St = new C1392St(abstractC2155jd.A0x(), abstractC2155jd.A1D(), strA04);
            c1392St.A04 = true;
            c1392St.A03 = A04(0, 5, 78);
            c1396SxA03.A0Y(c1392St);
        }
        c1396SxA03.A0d(new C1394Sv(abstractC2155jd.A2C().A01(), C1827e4.A04, C1827e4.A04, abstractC2155jd.A1D(), A04(96, 12, 117)));
        boolean isUnifiedAssetsLoaderEnabled = enumSet.contains(CacheFlag.VIDEO);
        int i11 = 0;
        boolean zA30 = C1440Up.A30(c1990gi, C1917fX.A03());
        for (NR nr : abstractC2155jd.A2G()) {
            C1394Sv c1394Sv = new C1394Sv(nr.A0H().A08(), O1.A00(nr.A0H()), O1.A01(nr.A0H()), abstractC2155jd.A1D(), A04(96, 12, 117));
            if (i11 == 0) {
                c1396SxA03.A0c(c1394Sv);
            } else {
                c1396SxA03.A0d(c1394Sv);
            }
            Iterator<String> it = nr.A0K().A02().iterator();
            while (it.hasNext()) {
                c1396SxA03.A0d(new C1394Sv(it.next(), -1, -1, abstractC2155jd.A1D(), A04(96, 12, 117)));
            }
            if (isUnifiedAssetsLoaderEnabled && !TextUtils.isEmpty(nr.A0H().A09())) {
                C1392St c1392St2 = new C1392St(nr.A0H().A09(), abstractC2155jd.A1D(), A04(96, 12, 117), nr.A0H().A06());
                c1392St2.A04 = false;
                if (i11 == 0) {
                    if (isDSL && !zA30) {
                        c1396SxA03.A0Y(c1392St2);
                    } else {
                        c1396SxA03.A0b(c1392St2);
                    }
                } else if (isDSL && !zA30) {
                    c1396SxA03.A0Z(c1392St2);
                } else {
                    c1396SxA03.A0a(c1392St2);
                }
            }
            i11++;
        }
        if (abstractC2155jd.A1W() && !TextUtils.isEmpty(abstractC2155jd.A11())) {
            c1396SxA03.A0d(new C1394Sv(abstractC2155jd.A11(), C1304Pe.A0A, C1304Pe.A0A, abstractC2155jd.A1D(), A04(96, 12, 117)));
        }
        O0.A00(abstractC2155jd, c1396SxA03, strA04);
        c1396SxA03.A0X(new C2136jD(this, c1990gi, isDSL, abstractC2155jd, interfaceC1267Nt), new C1389Sq(abstractC2155jd.A1D(), strA04, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A(C1990gi c1990gi, EnumSet<CacheFlag> enumSet, C2149jT c2149jT, AbstractC2155jd abstractC2155jd, int i10, InterfaceC1267Nt interfaceC1267Nt) {
        A09(c1990gi, enumSet, abstractC2155jd, i10, new C2140jH(this, c1990gi, abstractC2155jd, c2149jT, i10, interfaceC1267Nt, enumSet));
    }

    private void A0B(EnumC1651bD enumC1651bD) {
        this.A01 = enumC1651bD;
    }

    private boolean A0C(C1990gi c1990gi, AbstractC2155jd abstractC2155jd) {
        AdError adErrorA00 = A00(c1990gi, abstractC2155jd);
        if (adErrorA00 != null) {
            this.A04.ACo(adErrorA00);
            return true;
        }
        return false;
    }

    public final NQ A0D() {
        return this.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r3 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        return com.instagram.common.viewpoint.core.WK.A0C;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.instagram.common.viewpoint.core.WK A0E() {
        /*
            r5 = this;
            com.facebook.ads.redexgen.X.NQ r0 = r5.A03
            boolean r0 = r0.A1b()
            if (r0 == 0) goto Lb
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A04
            return r0
        Lb:
            com.facebook.ads.redexgen.X.NQ r4 = r5.A03
            com.facebook.ads.redexgen.X.jd r4 = (com.instagram.common.viewpoint.core.AbstractC2155jd) r4
            boolean r0 = r4.A1g()
            if (r0 == 0) goto L18
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A06
            return r0
        L18:
            java.util.List r0 = r4.A2G()
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L26
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0A
            return r0
        L26:
            com.facebook.ads.redexgen.X.NR r0 = r4.A29()
            com.facebook.ads.redexgen.X.NU r0 = r0.A0H()
            com.facebook.ads.redexgen.X.No r3 = r0.A07()
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.C1268Nu.A06
            r0 = 4
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 14
            if (r1 == r0) goto L9f
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C1268Nu.A06
            java.lang.String r1 = "HO5lN2vl3hawZ3xdOTbB4PXxItmZOFKM"
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "QabHGQsenJFHZf5mHftqzVXi6FXcwsQx"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto L7a
            boolean r0 = r4.A1n()
            if (r0 != 0) goto L71
            boolean r3 = r4.A1u()
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.C1268Nu.A06
            r0 = 0
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 2
            if (r1 == r0) goto L74
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C1268Nu.A06
            java.lang.String r1 = "iV2CDA2M2IfUZLXvhnmiNr1pV0Sur2CQ"
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "GDT4frbvCKvkZrCQcOaJTMqN9T6RIdn0"
            r0 = 3
            r2[r0] = r1
            if (r3 == 0) goto L77
        L71:
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0E
            return r0
        L74:
            if (r3 == 0) goto L77
            goto L71
        L77:
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0C
            return r0
        L7a:
            boolean r3 = r5.A0L(r4)
            java.lang.String[] r1 = com.instagram.common.viewpoint.core.C1268Nu.A06
            r0 = 0
            r0 = r1[r0]
            int r1 = r0.length()
            r0 = 2
            if (r1 == r0) goto L99
            java.lang.String[] r2 = com.instagram.common.viewpoint.core.C1268Nu.A06
            java.lang.String r1 = "iDu"
            r0 = 0
            r2[r0] = r1
            if (r3 == 0) goto L96
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0D
            return r0
        L96:
            com.facebook.ads.redexgen.X.WK r0 = com.instagram.common.viewpoint.core.WK.A0B
            return r0
        L99:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L9f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.instagram.common.viewpoint.core.C1268Nu.A0E():com.facebook.ads.redexgen.X.WK");
    }

    public final EnumC1651bD A0F() {
        return this.A01;
    }

    public final String A0G() {
        if (this.A03.A1b()) {
            return ((C2149jT) this.A03).A2A();
        }
        return ((AbstractC2155jd) this.A03).A2E();
    }

    public final void A0H() {
        this.A04.AKX();
    }

    public final void A0I(Intent intent, RewardData rewardData, String str) {
        this.A03.A1K(rewardData);
        this.A03.A1O(str);
        if (A0D().A1b()) {
            intent.putExtra(A04(77, 19, 78), this.A03);
        }
        intent.putExtra(A04(48, 14, 83), this.A03);
    }

    public final void A0J(C1990gi c1990gi, EnumSet<CacheFlag> enumSet) {
        if (A0E() == WK.A04) {
            C2149jT c2149jT = (C2149jT) this.A03;
            AbstractC2155jd abstractC2155jdA26 = c2149jT.A26();
            if (A0C(c1990gi, abstractC2155jdA26) || abstractC2155jdA26 == null) {
                return;
            }
            this.A04.AHY();
            A0A(c1990gi, enumSet, c2149jT, abstractC2155jdA26, 0, this.A04);
            return;
        }
        AbstractC2155jd abstractC2155jd = (AbstractC2155jd) this.A03;
        if (A06[5].length() == 0) {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[1] = "h3j4XQE4N9RDZ4AU6tvjsFYKX3e30HKG";
        strArr[3] = "lDhcJ7lgFtqhZjTb781X3zaoWDc2BWUc";
        if (A0C(c1990gi, abstractC2155jd)) {
            return;
        }
        this.A04.AHY();
        if (A0E() == WK.A0C) {
            C08677n c08677n = (C08677n) this.A03;
            String[] strArr2 = A06;
            if (strArr2[2].length() != strArr2[6].length()) {
                A06[7] = "0uVLF1bkkTEn2WeYm46QMmOd1A6";
                A08(c1990gi, c08677n);
                return;
            } else {
                A08(c1990gi, c08677n);
                return;
            }
        }
        A09(c1990gi, enumSet, (C08677n) this.A03, -1, this.A04);
    }

    public final boolean A0K() {
        return this.A03.A1U();
    }

    public final boolean A0L(AbstractC2155jd abstractC2155jd) {
        return !TextUtils.isEmpty(abstractC2155jd.A29().A0H().A09());
    }
}
