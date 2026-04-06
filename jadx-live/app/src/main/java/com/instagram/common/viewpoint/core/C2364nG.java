package com.instagram.common.viewpoint.core;

import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2364nG extends AbstractC1024Eh<C2364nG> implements Comparable<C2364nG> {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int A01(List<C2364nG> list, List<C2364nG> list2) {
        return list.get(0).compareTo(list2.get(0));
    }

    public C2364nG(int i10, C2513pg c2513pg, int i11, C09089i c09089i, int i12, String str) {
        List<String> listA03;
        super(i10, c2513pg, i11);
        int i13 = 0;
        this.A08 = C09079h.A0S(i12, false);
        int i14 = super.A02.A0H & (~((C2509pc) c09089i).A00);
        this.A06 = (i14 & 1) != 0;
        this.A07 = (i14 & 2) != 0;
        int i15 = Integer.MAX_VALUE;
        int bestLanguageScore = 0;
        if (c09089i.A0K.isEmpty()) {
            listA03 = MetaExoPlayerCustomizedCollections.A03("");
        } else {
            listA03 = c09089i.A0K;
        }
        int bestLanguageIndex = 0;
        while (true) {
            if (bestLanguageIndex >= listA03.size()) {
                break;
            }
            int iA02 = C09079h.A02(super.A02, listA03.get(bestLanguageIndex), c09089i.A0P);
            if (iA02 > 0) {
                i15 = bestLanguageIndex;
                bestLanguageScore = iA02;
                break;
            }
            bestLanguageIndex++;
        }
        this.A00 = i15;
        this.A01 = bestLanguageScore;
        this.A02 = C09079h.A00(super.A02.A0E, ((C2509pc) c09089i).A0C);
        this.A05 = (super.A02.A0E & 1088) != 0;
        this.A03 = C09079h.A02(super.A02, str, C09079h.A0K(str) == null);
        boolean z10 = this.A01 > 0 || (c09089i.A0K.isEmpty() && this.A02 > 0) || this.A06 || (this.A07 && this.A03 > 0);
        if (C09079h.A0S(i12, c09089i.A0B) && z10) {
            i13 = 1;
        }
        this.A04 = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2364nG c2364nG) {
        AbstractC2402ns abstractC2402nsA06 = AbstractC2402ns.A01().A09(this.A08, c2364nG.A08).A08(Integer.valueOf(this.A00), Integer.valueOf(c2364nG.A00), AbstractC2552qK.A03().A06()).A06(this.A01, c2364nG.A01).A06(this.A02, c2364nG.A02).A09(this.A06, c2364nG.A06).A08(Boolean.valueOf(this.A07), Boolean.valueOf(c2364nG.A07), this.A01 == 0 ? AbstractC2552qK.A03() : AbstractC2552qK.A03().A06()).A06(this.A03, c2364nG.A03);
        if (this.A02 == 0) {
            abstractC2402nsA06 = abstractC2402nsA06.A0A(this.A05, c2364nG.A05);
        }
        return abstractC2402nsA06.A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2K != com.google.common.collect.ImmutableList$Builder<com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TextTrackInfo> */
    public static BP<C2364nG> A02(int i10, C2513pg c2513pg, C09089i c09089i, int[] iArr, String str) {
        C2K c2kA01 = BP.A01();
        for (int i11 = 0; i11 < c2513pg.A01; i11++) {
            c2kA01.A04(new C2364nG(i10, c2513pg, i11, c09089i, iArr[i11], str));
        }
        return c2kA01.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.instagram.common.viewpoint.core.AbstractC1024Eh
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final boolean A09(C2364nG c2364nG) {
        return false;
    }

    @Override // com.instagram.common.viewpoint.core.AbstractC1024Eh
    public final int A08() {
        return this.A04;
    }
}
