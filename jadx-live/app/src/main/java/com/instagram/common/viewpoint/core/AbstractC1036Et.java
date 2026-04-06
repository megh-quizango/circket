package com.instagram.common.viewpoint.core;

import java.util.Arrays;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Et, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1036Et {
    public static String[] A00 = {"94gd2lHaz6driogpt3Nl1tWsjXgriMxS", "VA5F17cuoV6wg6So0a0DluDefxsQAbFW", "BZfou2TK48MMfd1yJcRZTZ4JcnnWlmHT", "ilV1kn3efEuJyycOIV0UyN70TAMLymqY", "v19hT7CAJaCb1rntEZC2LQpyBVrX3IkZ", "rkpPVUKbY", "FKwb9S", "XsKsPoEAnPyrLBiotdeURrQ5Q46xoiIz"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 17 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C2505pY A01(C1031Eo c1031Eo, List<? extends InterfaceC1033Eq>[] listArr) {
        C2K c2k = new C2K();
        int i10 = 0;
        loop0: while (true) {
            boolean z10 = false;
            if (i10 >= c1031Eo.A02()) {
                C2380nW c2380nWA06 = c1031Eo.A06();
                for (int i11 = 0; i11 < c2380nWA06.A01; i11++) {
                    C2513pg c2513pgA05 = c2380nWA06.A05(i11);
                    int[] iArr = new int[c2513pgA05.A01];
                    Arrays.fill(iArr, 0);
                    c2k.A04(new C2506pZ(c2513pgA05, false, iArr, new boolean[c2513pgA05.A01]));
                }
                return new C2505pY(c2k.A05());
            }
            C2380nW c2380nWA07 = c1031Eo.A07(i10);
            List<? extends InterfaceC1033Eq> list = listArr[i10];
            int i12 = 0;
            while (i12 < c2380nWA07.A01) {
                C2513pg c2513pgA052 = c2380nWA07.A05(i12);
                int iA05 = c1031Eo.A05(i10, i12, z10);
                String[] strArr = A00;
                if (strArr[7].charAt(11) != strArr[0].charAt(11)) {
                    break loop0;
                }
                String[] strArr2 = A00;
                strArr2[7] = "wVGS7RX5kLdrLFKtRIe7uQsNtd1z6IxW";
                strArr2[0] = "7aERijPLyLRrdgSw5lQfoyda5cW2h3c0";
                boolean z11 = iA05 != 0;
                int[] iArr2 = new int[c2513pgA052.A01];
                boolean[] zArr = new boolean[c2513pgA052.A01];
                for (int i13 = 0; i13 < c2513pgA052.A01; i13++) {
                    iArr2[i13] = c1031Eo.A04(i10, i12, i13);
                    boolean z12 = false;
                    if (A00[5].length() != 9) {
                        break loop0;
                    }
                    String[] strArr3 = A00;
                    strArr3[2] = "3DHxmUKuGZITV4091m9MLUNqu1ZkNm0q";
                    strArr3[3] = "2BQZhu0LL1SbQMNt9wHOkoks63NLimX3";
                    int i14 = 0;
                    while (true) {
                        if (i14 < list.size()) {
                            InterfaceC1033Eq interfaceC1033Eq = list.get(i14);
                            if (interfaceC1033Eq.A9L().equals(c2513pgA052) && interfaceC1033Eq.AA6(i13) != -1) {
                                z12 = true;
                                break;
                            }
                            i14++;
                        }
                    }
                    zArr[i13] = z12;
                }
                c2k.A04(new C2506pZ(c2513pgA052, z11, iArr2, zArr));
                i12++;
                z10 = false;
            }
            i10++;
        }
        throw new RuntimeException();
    }

    public static C2505pY A00(C1031Eo c1031Eo, InterfaceC1033Eq[] interfaceC1033EqArr) {
        List listA01;
        List[] listArr = new List[interfaceC1033EqArr.length];
        for (int i10 = 0; i10 < interfaceC1033EqArr.length; i10++) {
            InterfaceC1033Eq interfaceC1033Eq = interfaceC1033EqArr[i10];
            if (interfaceC1033Eq != null) {
                listA01 = BP.A04(interfaceC1033Eq);
            } else {
                listA01 = MetaExoPlayerCustomizedCollections.A01();
            }
            listArr[i10] = listA01;
        }
        return A01(c1031Eo, listArr);
    }
}
