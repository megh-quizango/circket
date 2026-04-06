package com.instagram.common.viewpoint.core;

import android.content.SharedPreferences;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C2078iB implements InterfaceC1286Om {
    public final SharedPreferences A00;

    public C2078iB(SharedPreferences sharedPreferences) {
        this.A00 = sharedPreferences;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1286Om
    public final C2079iC A6I() {
        return new C2079iC(this.A00.edit());
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1286Om
    public final long A8Q(String str, long j10) {
        return this.A00.getLong(str, j10);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1286Om
    public final String A9E(String str, String str2) {
        return this.A00.getString(str, str2);
    }
}
