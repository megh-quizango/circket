package com.instagram.common.viewpoint.core;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class AO implements C5Y {
    public InterfaceC08215t A02;
    public InterfaceC2221kj<String> A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public final C08165o A07 = new C08165o();
    public int A00 = 8000;
    public int A01 = 8000;

    public final AO A00(InterfaceC08215t interfaceC08215t) {
        this.A02 = interfaceC08215t;
        return this;
    }

    public final AO A01(String str) {
        this.A04 = str;
        return this;
    }

    @Override // com.instagram.common.viewpoint.core.C5Y
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final C07121k A5I() {
        C07121k c07121k = new C07121k(this.A04, this.A00, this.A01, this.A05, this.A07, this.A03, this.A06);
        if (this.A02 != null) {
            c07121k.A43(this.A02);
        }
        return c07121k;
    }
}
