package com.onesignal.core.internal.device.impl;

import d9.l;
import d9.m;
import h5.d;
import i9.e;
import java.util.UUID;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements d {
    private final o5.b _prefs;
    private final l currentId$delegate;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements s9.a {
        public a() {
            super(0);
        }

        @Override // s9.a
        public final UUID invoke() {
            String string$default = o5.a.getString$default(b.this._prefs, "OneSignal", "PREFS_OS_INSTALL_ID", null, 4, null);
            if (string$default != null) {
                return UUID.fromString(string$default);
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            b.this._prefs.saveString("OneSignal", "PREFS_OS_INSTALL_ID", uuidRandomUUID.toString());
            return uuidRandomUUID;
        }
    }

    public b(o5.b _prefs) {
        s.g(_prefs, "_prefs");
        this._prefs = _prefs;
        this.currentId$delegate = m.b(new a());
    }

    private final UUID getCurrentId() {
        Object value = this.currentId$delegate.getValue();
        s.f(value, "getValue(...)");
        return (UUID) value;
    }

    @Override // h5.d
    public Object getId(e<? super UUID> eVar) {
        return getCurrentId();
    }
}
