package com.onesignal.notifications.internal;

import kotlin.jvm.internal.s;
import o6.i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements o6.g {
    private final c _notification;
    private final e _result;

    public d(c _notification, e _result) {
        s.g(_notification, "_notification");
        s.g(_result, "_result");
        this._notification = _notification;
        this._result = _result;
    }

    @Override // o6.g
    public o6.f getNotification() {
        return this._notification;
    }

    @Override // o6.g
    public i getResult() {
        return this._result;
    }

    public final JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("notification", this._notification.toJSONObject()).put("action", this._result.toJSONObject());
        s.f(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
