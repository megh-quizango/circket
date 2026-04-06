package com.onesignal.user.internal;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements c8.e {
    private final a8.d model;

    public d(a8.d model) {
        s.g(model, "model");
        this.model = model;
    }

    @Override // c8.e
    public String getId() {
        return com.onesignal.common.d.INSTANCE.isLocalId(this.model.getId()) ? "" : this.model.getId();
    }

    public final a8.d getModel() {
        return this.model;
    }
}
