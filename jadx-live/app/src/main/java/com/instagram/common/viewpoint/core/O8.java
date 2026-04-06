package com.instagram.common.viewpoint.core;

import org.json.JSONObject;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
public final class O8 {
    public final long A00;
    public final C1422Tx A01;
    public final String A02;
    public final JSONObject A03;

    public O8(JSONObject jSONObject, C1422Tx c1422Tx, String str, long j10) {
        this.A03 = jSONObject;
        this.A01 = c1422Tx;
        this.A02 = str;
        this.A00 = j10;
    }

    public final long A00() {
        return this.A00;
    }

    public final C1422Tx A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }

    public final JSONObject A03() {
        return this.A03;
    }
}
