package com.instagram.common.viewpoint.core;

import java.io.Serializable;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Of, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1279Of implements Serializable {
    public C1278Oe A00;
    public C1278Oe A01;

    public C1279Of() {
        this(0.5d, 0.5d);
    }

    public C1279Of(double d) {
        this(d, 0.5d);
    }

    public C1279Of(double d, double d10) {
        this.A00 = new C1278Oe(d);
        this.A01 = new C1278Oe(d10);
        A02();
    }

    public final C1278Oe A00() {
        return this.A00;
    }

    public final C1278Oe A01() {
        return this.A01;
    }

    public final void A02() {
        this.A00.A07();
        this.A01.A07();
    }

    public final void A03() {
        this.A00.A08();
        this.A01.A08();
    }

    public final void A04(double d, double d10) {
        this.A00.A09(d, d10);
    }

    public final void A05(double d, double d10) {
        this.A01.A09(d, d10);
    }
}
