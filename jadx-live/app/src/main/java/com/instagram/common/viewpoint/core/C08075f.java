package com.instagram.common.viewpoint.core;

import android.net.Uri;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
@MetaExoPlayerCustomization("Using fbDataSpecExtension instead of Object")
public final class C08075f {
    public static byte[] A0A;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public Uri A05;
    public ML A06;
    public String A07;
    public Map<String, String> A08;
    public byte[] A09;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0A = new byte[]{-35, -15, -18, -87, -2, -5, -14, -87, -10, -2, -4, -3, -87, -21, -18, -87, -4, -18, -3, -73};
    }

    public C08075f() {
        this.A01 = 1;
        this.A08 = Collections.emptyMap();
        this.A02 = -1L;
    }

    @MetaExoPlayerCustomization("Using fbDataSpecExtension instead of Object")
    public C08075f(C08105i c08105i) {
        this.A05 = c08105i.A06;
        this.A04 = c08105i.A05;
        this.A01 = c08105i.A01;
        this.A09 = c08105i.A0A;
        this.A08 = c08105i.A09;
        this.A03 = c08105i.A04;
        this.A02 = c08105i.A03;
        this.A07 = c08105i.A08;
        this.A00 = c08105i.A00;
        this.A06 = c08105i.A07;
    }

    public final C08075f A02(int i10) {
        this.A00 = i10;
        return this;
    }

    public final C08075f A03(long j10) {
        this.A02 = j10;
        return this;
    }

    public final C08075f A04(long j10) {
        this.A03 = j10;
        return this;
    }

    public final C08075f A05(long j10) {
        this.A04 = j10;
        return this;
    }

    public final C08075f A06(Uri uri) {
        this.A05 = uri;
        return this;
    }

    @MetaExoPlayerCustomization("Using fbDataSpecExtension instead of Object")
    public final C08075f A07(ML ml) {
        this.A06 = ml;
        return this;
    }

    public final C08075f A08(String str) {
        this.A07 = str;
        return this;
    }

    @MetaExoPlayerCustomization("D50990955; Ensure that fbDataSpecExtension is not null")
    public final C08105i A09() {
        ML ml;
        AbstractC07743y.A03(this.A05, A00(0, 20, 122));
        Uri uri = this.A05;
        long j10 = this.A04;
        int i10 = this.A01;
        byte[] bArr = this.A09;
        Map<String, String> map = this.A08;
        long j11 = this.A03;
        long j12 = this.A02;
        String str = this.A07;
        int i11 = this.A00;
        if (this.A06 != null) {
            ml = this.A06;
        } else {
            ml = new ML();
        }
        return new C08105i(uri, j10, i10, bArr, map, j11, j12, str, i11, ml);
    }
}
