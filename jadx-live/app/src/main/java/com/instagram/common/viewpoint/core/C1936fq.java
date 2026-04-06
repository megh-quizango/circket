package com.instagram.common.viewpoint.core;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public final class C1936fq {
    public float A00;
    public EnumC1214Lr A01;
    public Map<String, String> A02;

    public C1936fq(EnumC1214Lr enumC1214Lr) {
        this(enumC1214Lr, 0.0f);
    }

    public C1936fq(EnumC1214Lr enumC1214Lr, float f) {
        this(enumC1214Lr, f, null);
    }

    public C1936fq(@Nullable EnumC1214Lr enumC1214Lr, float f, Map<String, String> windowParams) {
        this.A01 = enumC1214Lr;
        this.A00 = f;
        if (windowParams != null) {
            this.A02 = windowParams;
        } else {
            this.A02 = new HashMap();
        }
    }

    public final float A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01.A03();
    }

    public final EnumC1214Lr A02() {
        return this.A01;
    }

    public final Map<String, String> A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A01 == EnumC1214Lr.A0I;
    }
}
