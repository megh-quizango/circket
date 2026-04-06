package com.instagram.common.viewpoint.core;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdErrorType;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1462Vm {
    public final AdErrorType A00;
    public final String A01;

    public C1462Vm(int i10, String str) {
        this(AdErrorType.adErrorTypeFromCode(i10), str);
    }

    public C1462Vm(AdErrorType adErrorType, String str) {
        str = TextUtils.isEmpty(str) ? adErrorType.getDefaultErrorMessage() : str;
        this.A00 = adErrorType;
        this.A01 = str;
    }

    public static C1462Vm A00(AdErrorType adErrorType) {
        return new C1462Vm(adErrorType, (String) null);
    }

    public static C1462Vm A01(AdErrorType adErrorType, String str) {
        return new C1462Vm(adErrorType, str);
    }

    public static C1462Vm A02(C1463Vn c1463Vn) {
        return new C1462Vm(c1463Vn.A00(), c1463Vn.A01());
    }

    public final AdErrorType A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A01;
    }
}
