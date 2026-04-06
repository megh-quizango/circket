package com.instagram.common.viewpoint.core;

import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C07502y {
    public final Uri A00;
    public final List<Integer> A01;

    @Deprecated
    public final List<Integer> A02;
    public final Map<String, String> A03;

    @Deprecated
    public final Map<String, String> A04;
    public final UUID A05;

    @Deprecated
    public final UUID A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final byte[] A0A;

    public C07502y(C07492x c07492x) {
        byte[] bArrCopyOf;
        AbstractC07743y.A08((c07492x.A04 && c07492x.A00 == null) ? false : true);
        this.A05 = (UUID) AbstractC07743y.A01(c07492x.A03);
        this.A06 = this.A05;
        this.A00 = c07492x.A00;
        this.A04 = c07492x.A02;
        this.A03 = c07492x.A02;
        this.A08 = c07492x.A05;
        this.A07 = c07492x.A04;
        this.A09 = c07492x.A06;
        this.A02 = c07492x.A01;
        this.A01 = c07492x.A01;
        if (c07492x.A07 != null) {
            bArrCopyOf = Arrays.copyOf(c07492x.A07, c07492x.A07.length);
        } else {
            bArrCopyOf = null;
        }
        this.A0A = bArrCopyOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07502y)) {
            return false;
        }
        C07502y c07502y = (C07502y) obj;
        if (this.A05.equals(c07502y.A05) && C5C.A1E(this.A00, c07502y.A00) && C5C.A1E(this.A03, c07502y.A03) && this.A08 == c07502y.A08 && this.A07 == c07502y.A07 && this.A09 == c07502y.A09 && this.A01.equals(c07502y.A01) && Arrays.equals(this.A0A, c07502y.A0A)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((((((((((this.A05.hashCode() * 31) + (this.A00 != null ? this.A00.hashCode() : 0)) * 31) + this.A03.hashCode()) * 31) + (this.A08 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A09 ? 1 : 0)) * 31) + this.A01.hashCode()) * 31) + Arrays.hashCode(this.A0A);
    }
}
