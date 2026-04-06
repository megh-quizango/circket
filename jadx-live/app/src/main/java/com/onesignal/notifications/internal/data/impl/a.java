package com.onesignal.notifications.internal.data.impl;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements a7.a {
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final q5.a _time;

    public a(com.onesignal.core.internal.config.b _configModelStore, q5.a _time) {
        s.g(_configModelStore, "_configModelStore");
        s.g(_time, "_time");
        this._configModelStore = _configModelStore;
        this._time = _time;
    }

    @Override // a7.a
    public StringBuilder recentUninteractedWithNotificationsWhere() {
        long currentTimeMillis = this._time.getCurrentTimeMillis() / 1000;
        StringBuilder sb = new StringBuilder("created_time > " + (currentTimeMillis - 604800) + " AND dismissed = 0 AND opened = 0 AND is_summary = 0");
        if (((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getRestoreTTLFilter()) {
            sb.append(" AND expire_time > " + currentTimeMillis);
        }
        return sb;
    }
}
