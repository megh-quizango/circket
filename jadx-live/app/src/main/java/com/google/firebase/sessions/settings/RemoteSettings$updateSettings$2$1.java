package com.google.firebase.sessions.settings;

import android.util.Log;
import com.bumptech.glide.d;
import com.google.firebase.sessions.FirebaseSessions;
import d9.r0;
import j9.a;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;
import okhttp3.internal.ws.WebSocketProtocol;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", l = {WebSocketProtocol.PAYLOAD_SHORT}, m = "invokeSuspend")
public final class RemoteSettings$updateSettings$2$1 extends j implements s9.e {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RemoteSettings this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteSettings$updateSettings$2$1(RemoteSettings remoteSettings, i9.e<? super RemoteSettings$updateSettings$2$1> eVar) {
        super(2, eVar);
        this.this$0 = remoteSettings;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(this.this$0, eVar);
        remoteSettings$updateSettings$2$1.L$0 = obj;
        return remoteSettings$updateSettings$2$1;
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Boolean bool;
        Double d;
        Integer num;
        Integer num2;
        Double d10;
        Boolean bool2;
        a aVar = a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            JSONObject jSONObject = (JSONObject) this.L$0;
            Log.d(FirebaseSessions.TAG, "Fetched settings: " + jSONObject);
            Integer num3 = null;
            if (jSONObject.has("app_quality")) {
                Object obj2 = jSONObject.get("app_quality");
                s.e(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject2 = (JSONObject) obj2;
                try {
                    bool2 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                    try {
                        d10 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                        try {
                            num2 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                            try {
                                if (jSONObject2.has("cache_duration")) {
                                    num3 = (Integer) jSONObject2.get("cache_duration");
                                }
                            } catch (JSONException e) {
                                e = e;
                                new Integer(Log.e(FirebaseSessions.TAG, "Error parsing the configs remotely fetched: ", e));
                            }
                        } catch (JSONException e10) {
                            e = e10;
                            num2 = null;
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        num2 = null;
                        d10 = null;
                    }
                } catch (JSONException e12) {
                    e = e12;
                    num2 = null;
                    d10 = null;
                    bool2 = null;
                }
                num = num2;
                d = d10;
                bool = bool2;
            } else {
                bool = null;
                d = null;
                num = null;
            }
            SettingsCache settingsCache = this.this$0.settingsCache;
            SessionConfigs sessionConfigs = new SessionConfigs(bool, d, num, new Integer(num3 != null ? num3.intValue() : RemoteSettings.Companion.getDefaultCacheDuration()), new Long(this.this$0.timeProvider.currentTime().getSeconds()));
            this.label = 1;
            if (settingsCache.updateConfigs(sessionConfigs, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
        }
        return r0.f1833a;
    }

    @Override // s9.e
    public final Object invoke(JSONObject jSONObject, i9.e<? super r0> eVar) {
        return ((RemoteSettings$updateSettings$2$1) create(jSONObject, eVar)).invokeSuspend(r0.f1833a);
    }
}
