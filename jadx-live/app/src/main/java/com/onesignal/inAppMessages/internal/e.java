package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class e implements u5.i, u5.h, u5.f, u5.e {
    private final u5.a message;

    public e(u5.a message) {
        s.g(message, "message");
        this.message = message;
    }

    @Override // u5.i, u5.h, u5.f, u5.e
    public u5.a getMessage() {
        return this.message;
    }
}
