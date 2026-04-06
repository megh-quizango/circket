package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements u5.b {
    private final a _message;
    private final c _result;

    public b(a msg, c actn) {
        s.g(msg, "msg");
        s.g(actn, "actn");
        this._message = msg;
        this._result = actn;
    }

    @Override // u5.b
    public u5.a getMessage() {
        return this._message;
    }

    @Override // u5.b
    public u5.d getResult() {
        return this._result;
    }

    public final JSONObject toJSONObject() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("message", this._message.toJSONObject()).put("action", this._result.toJSONObject());
        s.f(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
