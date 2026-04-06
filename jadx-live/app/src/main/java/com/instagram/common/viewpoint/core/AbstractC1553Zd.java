package com.instagram.common.viewpoint.core;

import android.widget.FrameLayout;
import com.facebook.ads.AdClosedListener;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public abstract class AbstractC1553Zd extends FrameLayout {
    public static String[] A0E = {"5RNIIKEidNz4CxH4JgV5654XoKm2WCRJ", "1p9zA", "TyFhTVOKfwCiarLUW0", "qGg1KSsP6zNQFhXHIMmjZGXDOHal5qmq", "ysvkaelauuCqE6L7ICudiIGq1Ejo0wOd", "BlsqFJOSCgQfST", "dpiEaUs9Aor9er1WGZ", "tfv9H94"};
    public int A00;
    public AdClosedListener A01;
    public EnumC1282Oi A02;
    public C1283Oj A03;
    public C1284Ok A04;
    public InterfaceC1552Zc A05;
    public final C1280Og A06;
    public final C1990gi A07;
    public final VA A08;
    public final InterfaceC1531Yh A09;
    public final InterfaceC1532Yi A0A;
    public final String A0B;
    public final C1260Nm A0C;
    public final InterfaceC1555Zf A0D;

    public abstract void A0O();

    public abstract void A0P();

    public abstract void A0R(C1284Ok c1284Ok, EnumC1282Oi enumC1282Oi);

    public abstract boolean A0S();

    public AbstractC1553Zd(C1990gi c1990gi, VA va2, String str) {
        this(c1990gi, va2, str, null, null, null);
    }

    public AbstractC1553Zd(C1990gi c1990gi, VA va2, String str, C1260Nm c1260Nm, InterfaceC1532Yi interfaceC1532Yi, InterfaceC1531Yh interfaceC1531Yh) {
        super(c1990gi);
        this.A00 = 0;
        this.A02 = EnumC1282Oi.A05;
        this.A04 = null;
        this.A0D = new MF(this);
        this.A07 = c1990gi;
        this.A08 = va2;
        this.A0A = interfaceC1532Yi;
        this.A09 = interfaceC1531Yh;
        this.A0B = str;
        this.A0C = c1260Nm;
        this.A06 = AbstractC1281Oh.A00(this.A07.A02());
    }

    public static /* synthetic */ int A02(AbstractC1553Zd abstractC1553Zd) {
        int i10 = abstractC1553Zd.A00;
        abstractC1553Zd.A00 = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int A03(AbstractC1553Zd abstractC1553Zd) {
        int i10 = abstractC1553Zd.A00;
        abstractC1553Zd.A00 = i10 - 1;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E() {
        if (this.A03.A0A()) {
            this.A08.AB3(this.A0B, this.A03.A02());
            this.A03.A03();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F() {
        this.A04 = null;
        this.A03.A05();
        A0O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(C1284Ok c1284Ok) {
        this.A03.A08(this.A02);
        A0Q(c1284Ok, this.A02);
        N8.A01(this.A07).A0L();
        if (A0S()) {
            A0E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H(C1284Ok c1284Ok) {
        this.A04 = c1284Ok;
        this.A03.A09(this.A02, this.A00);
        A0R(c1284Ok, this.A02);
    }

    public final void A0M() {
        A0E();
    }

    public final void A0N() {
        this.A03 = new C1283Oj(new VI(this.A0B, this.A08));
        if (this.A0A != null) {
            InterfaceC1532Yi interfaceC1532Yi = this.A0A;
            if (A0E[0].charAt(22) == 'O') {
                throw new RuntimeException();
            }
            A0E[7] = "FLAi4P2";
            interfaceC1532Yi.AFA(true);
        }
        if (this.A05 != null) {
            this.A05.ACs();
        }
        A0F();
    }

    public void A0Q(C1284Ok c1284Ok, EnumC1282Oi enumC1282Oi) {
        if (this.A01 != null) {
            this.A07.A0F().ABV();
            this.A01.onAdClosed();
        }
    }

    public void setAdReportingCallbackListener(InterfaceC1552Zc interfaceC1552Zc) {
        this.A05 = interfaceC1552Zc;
    }

    public void setOnAdClosedListener(AdClosedListener adClosedListener) {
        this.A01 = adClosedListener;
    }
}
