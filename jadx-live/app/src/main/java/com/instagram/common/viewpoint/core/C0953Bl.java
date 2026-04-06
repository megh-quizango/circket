package com.instagram.common.viewpoint.core;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C0953Bl<K, V> extends C2391nh<K, V>.Itr<Map.Entry<K, V>> {
    public final /* synthetic */ C2391nh A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0953Bl(final C2391nh this$0) {
        super(this$0, null);
        this.A00 = this$0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Map.Entry<K, V> A03(int entry) {
        return new C0950Bi(this.A00, entry);
    }
}
