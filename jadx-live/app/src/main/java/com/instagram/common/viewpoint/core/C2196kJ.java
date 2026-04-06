package com.instagram.common.viewpoint.core;

import java.util.Collection;
import org.json.JSONObject;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C2196kJ implements InterfaceC1245Mw {
    public final /* synthetic */ C1990gi A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ JSONObject A02;

    public C2196kJ(JSONObject jSONObject, C1990gi c1990gi, String str) {
        this.A02 = jSONObject;
        this.A00 = c1990gi;
        this.A01 = str;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1245Mw
    public final String A7O() {
        return this.A01;
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1245Mw
    public final Collection<String> A7p() {
        return AbstractC1246Mx.A03(this.A00, this.A02);
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC1245Mw
    public final EnumC1244Mv A8K() {
        return AbstractC1246Mx.A00(this.A02);
    }
}
