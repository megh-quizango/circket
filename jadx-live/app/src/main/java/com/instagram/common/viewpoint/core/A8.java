package com.instagram.common.viewpoint.core;

import android.os.Looper;
import android.util.SparseArray;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class A8 implements InterfaceC2454oj {
    public static String[] A09 = {"4o0rkz4sfHeK33SO99B05QXsoRhyQzGZ", "K0gAeF3eD9ckm8sSKGrLnlGwgDvg6cGZ", "7dDhReETm", "uWDgAo3QhNS2SDAVWxvGGUxEzkeXCi8E", "iTLUe92lN", "exEbYNMUNVYj7aZkfWzuIWQ7Xih8easj", "xOp2qsvLijFTZdD02NXuZsLwHYitQrqs", "G4m8GVqXoTOlF678hGe6mWsbCNLG0"};
    public InterfaceC07533b A00;
    public C4X A01;
    public C07794d<AnonymousClass88> A02;
    public boolean A03;
    public final AnonymousClass45 A07;
    public final C2517pl A05 = new C2517pl();
    public final C2515pj A06 = new C2515pj();
    public final C8A A08 = new C8A(this.A05);
    public final SparseArray<AnonymousClass86> A04 = new SparseArray<>();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 31 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:645)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.facebook.ads.redexgen.X.86] */
    @RequiresNonNull({"player"})
    private final AnonymousClass86 A03(final Timeline timeline, final int i10, C2398no c2398no) {
        final C2398no c2398no2 = c2398no;
        if (timeline.A0N()) {
            c2398no2 = null;
        }
        final long jA6J = this.A07.A6J();
        boolean z10 = timeline.equals(this.A00.A7g()) && i10 == this.A00.A7b();
        if (c2398no2 != null && c2398no2.A00()) {
            if (z10 && this.A00.A7Y() == c2398no2.A00 && this.A00.A7Z() == c2398no2.A01) {
                jA04 = this.A00.A7e();
            }
        } else if (z10) {
            jA04 = this.A00.A7T();
            String[] strArr = A09;
            if (strArr[3].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A09[6] = "ZwCTxmE9kC93SnFyqUzyIs0NB6ZXsqqf";
        } else {
            jA04 = timeline.A0N() ? 0L : timeline.A0K(i10, this.A06).A04();
            String[] strArr2 = A09;
            if (strArr2[3].length() == strArr2[1].length()) {
                A09[6] = "IrjjFtfbEX9d6APA3g1gQ2wngpNkMZh7";
            }
        }
        final C2398no c2398noA06 = this.A08.A06();
        final Timeline timelineA7g = this.A00.A7g();
        final int iA7b = this.A00.A7b();
        final long jA7e = this.A00.A7e();
        final long jA9J = this.A00.A9J();
        return new Object(jA6J, timeline, i10, c2398no2, jA04, timelineA7g, iA7b, c2398noA06, jA7e, jA9J) { // from class: com.facebook.ads.redexgen.X.86
            public final int A00;
            public final int A01;
            public final long A02;
            public final long A03;
            public final long A04;
            public final long A05;
            public final Timeline A06;
            public final Timeline A07;
            public final C2398no A08;
            public final C2398no A09;

            {
                this.A04 = jA6J;
                this.A07 = timeline;
                this.A01 = i10;
                this.A09 = c2398no2;
                this.A03 = jA04;
                this.A06 = timelineA7g;
                this.A00 = iA7b;
                this.A08 = c2398noA06;
                this.A02 = jA7e;
                this.A05 = jA9J;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || getClass() != obj.getClass()) {
                    return false;
                }
                AnonymousClass86 anonymousClass86 = (AnonymousClass86) obj;
                if (this.A04 == anonymousClass86.A04 && this.A01 == anonymousClass86.A01 && this.A03 == anonymousClass86.A03 && this.A00 == anonymousClass86.A00 && this.A02 == anonymousClass86.A02 && this.A05 == anonymousClass86.A05 && CB.A01(this.A07, anonymousClass86.A07) && CB.A01(this.A09, anonymousClass86.A09) && CB.A01(this.A06, anonymousClass86.A06) && CB.A01(this.A08, anonymousClass86.A08)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return CB.A00(Long.valueOf(this.A04), this.A07, Integer.valueOf(this.A01), this.A09, Long.valueOf(this.A03), this.A06, Integer.valueOf(this.A00), this.A08, Long.valueOf(this.A02), Long.valueOf(this.A05));
            }
        };
    }

    public A8(AnonymousClass45 anonymousClass45) {
        this.A07 = (AnonymousClass45) AbstractC07743y.A01(anonymousClass45);
        this.A02 = new C07794d<>(C5C.A0d(), anonymousClass45, new InterfaceC07774b() { // from class: com.facebook.ads.redexgen.X.og
        });
    }

    private final AnonymousClass86 A00() {
        return A04(this.A08.A06());
    }

    private AnonymousClass86 A01(int i10, C2398no c2398no) {
        AbstractC07743y.A01(this.A00);
        boolean z10 = true;
        if (c2398no != null) {
            if (this.A08.A05(c2398no) == null) {
                z10 = false;
            }
            if (z10) {
                return A04(c2398no);
            }
            return A03(Timeline.A02, i10, c2398no);
        }
        Timeline timelineA7g = this.A00.A7g();
        if (i10 >= timelineA7g.A07()) {
            z10 = false;
        }
        if (!z10) {
            timelineA7g = Timeline.A02;
        }
        return A03(timelineA7g, i10, null);
    }

    private AnonymousClass86 A02(C2531pz c2531pz) {
        if (c2531pz instanceof AD) {
            AD ad = (AD) c2531pz;
            if (ad.A05 != null) {
                return A04(new C2398no(ad.A05));
            }
        }
        return A00();
    }

    private AnonymousClass86 A04(C2398no c2398no) {
        Timeline timelineA05;
        AbstractC07743y.A01(this.A00);
        if (c2398no == null) {
            timelineA05 = null;
        } else {
            timelineA05 = this.A08.A05(c2398no);
        }
        if (c2398no == null || timelineA05 == null) {
            int windowIndex = this.A00.A7b();
            Timeline knownTimeline = this.A00.A7g();
            if (!(windowIndex < knownTimeline.A07())) {
                knownTimeline = Timeline.A02;
            }
            return A03(knownTimeline, windowIndex, null);
        }
        return A03(timelineA05, timelineA05.A0J(c2398no.A04, this.A05).A00, c2398no);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4a != com.facebook.ads.androidx.media3.common.util.ListenerSet$Event<com.facebook.ads.androidx.media3.exoplayer.analytics.AnalyticsListener> */
    private final void A05(AnonymousClass86 anonymousClass86, int i10, InterfaceC07764a<AnonymousClass88> interfaceC07764a) {
        this.A04.put(i10, anonymousClass86);
        this.A02.A0A(i10, interfaceC07764a);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2454oj
    public final void ACe() {
        if (!this.A03) {
            final AnonymousClass86 anonymousClass86A00 = A00();
            this.A03 = true;
            A05(anonymousClass86A00, -1, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oe
            });
        }
    }

    @Override // com.instagram.common.viewpoint.core.C3U
    public final void ADZ(final C2498pR c2498pR) {
        final AnonymousClass86 anonymousClass86A00 = A00();
        A05(anonymousClass86A00, 27, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oc
        });
    }

    @Override // com.instagram.common.viewpoint.core.C3U
    public final void ADa(final List<C2500pT> list) {
        final AnonymousClass86 anonymousClass86A00 = A00();
        A05(anonymousClass86A00, 27, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oR
        });
    }

    @Override // com.instagram.common.viewpoint.core.D9
    public final void ADk(int i10, C2398no c2398no, final C0983Cs c0983Cs) {
        final AnonymousClass86 anonymousClass86A01 = A01(i10, c2398no);
        A05(anonymousClass86A01, 1004, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oh
        });
    }

    @Override // com.instagram.common.viewpoint.core.D9
    public final void AEb(int i10, C2398no c2398no, final Cq cq, final C0983Cs c0983Cs) {
        final AnonymousClass86 anonymousClass86A01 = A01(i10, c2398no);
        A05(anonymousClass86A01, 1002, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.od
        });
    }

    @Override // com.instagram.common.viewpoint.core.D9
    public final void AEd(@MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) int i10, @MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) C2398no c2398no, final Cq cq, final C0983Cs c0983Cs, Object obj, Object obj2) {
        final AnonymousClass86 anonymousClass86A01 = A01(i10, c2398no);
        A05(anonymousClass86A01, 1001, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oT
        });
    }

    @Override // com.instagram.common.viewpoint.core.D9
    public final void AEg(int i10, C2398no c2398no, final Cq cq, final C0983Cs c0983Cs, final IOException iOException, final boolean z10) {
        final AnonymousClass86 anonymousClass86A01 = A01(i10, c2398no);
        A05(anonymousClass86A01, 1003, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oi
        });
    }

    @Override // com.instagram.common.viewpoint.core.C3U
    public final void AFI(final C2529px c2529px) {
        final AnonymousClass86 anonymousClass86A00 = A00();
        A05(anonymousClass86A00, 12, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.ob
        });
    }

    @Override // com.instagram.common.viewpoint.core.C3U
    public final void AFK(final C2531pz c2531pz) {
        final AnonymousClass86 anonymousClass86A02 = A02(c2531pz);
        A05(anonymousClass86A02, 10, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.of
        });
    }

    @Override // com.instagram.common.viewpoint.core.C3U
    public final void AFM(final boolean z10, final int i10) {
        final AnonymousClass86 anonymousClass86A00 = A00();
        A05(anonymousClass86A00, -1, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oa
        });
    }

    @Override // com.instagram.common.viewpoint.core.C3U
    public final void AFt() {
        final AnonymousClass86 anonymousClass86A00 = A00();
        A05(anonymousClass86A00, -1, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oS
        });
    }

    @Override // com.instagram.common.viewpoint.core.C3U
    public final void AGA(Timeline timeline, final int i10) {
        this.A08.A07((InterfaceC07533b) AbstractC07743y.A01(this.A00));
        final AnonymousClass86 anonymousClass86A00 = A00();
        A05(anonymousClass86A00, 0, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oY
        });
    }

    @Override // com.instagram.common.viewpoint.core.C3U
    public final void AGE(final C2505pY c2505pY) {
        final AnonymousClass86 anonymousClass86A00 = A00();
        A05(anonymousClass86A00, 2, new InterfaceC07764a() { // from class: com.facebook.ads.redexgen.X.oW
        });
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2454oj
    public final void AJf(final InterfaceC07533b interfaceC07533b, Looper looper) {
        AbstractC07743y.A08(this.A00 == null || this.A08.A03.isEmpty());
        this.A00 = (InterfaceC07533b) AbstractC07743y.A01(interfaceC07533b);
        this.A01 = this.A07.A5P(looper, null);
        this.A02 = this.A02.A07(looper, new InterfaceC07774b() { // from class: com.facebook.ads.redexgen.X.oZ
        });
    }
}
