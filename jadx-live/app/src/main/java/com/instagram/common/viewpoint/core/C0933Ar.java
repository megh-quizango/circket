package com.instagram.common.viewpoint.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets.dex */
public class C0933Ar implements InterfaceC2606rY {
    public final List<InterfaceC2607rZ> A00 = new ArrayList();

    @Override // com.instagram.common.viewpoint.core.InterfaceC2606rY
    public final InterfaceC2607rZ A6i(int i10) {
        this.A00.get(i10);
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC2607rZ> iterator() {
        return this.A00.iterator();
    }

    @Override // com.instagram.common.viewpoint.core.InterfaceC2606rY
    public final int size() {
        return this.A00.size();
    }
}
