package com.onesignal.user.internal;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends d implements c8.d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a8.d model) {
        super(model);
        s.g(model, "model");
    }

    @Override // c8.d
    public String getNumber() {
        return getModel().getAddress();
    }
}
