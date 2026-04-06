package com.onesignal.user.internal.backend.impl;

import com.onesignal.common.e;
import e9.q0;
import e9.z0;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s7.f;
import s7.g;
import s7.h;
import s7.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final b INSTANCE = new b();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends t implements s9.c {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        @Override // s9.c
        public final h invoke(JSONObject it) throws JSONException {
            s.g(it, "it");
            j.a aVar = j.Companion;
            String string = it.getString("type");
            s.f(string, "getString(...)");
            j jVarFromString = aVar.fromString(string);
            if (jVarFromString != null) {
                return new h(it.getString("id"), jVarFromString, e.safeString(it, "token"), e.safeBool(it, "enabled"), e.safeInt(it, "notification_types"), e.safeString(it, "sdk"), e.safeString(it, "device_model"), e.safeString(it, "device_os"), e.safeBool(it, "rooted"), e.safeInt(it, "net_type"), e.safeString(it, "carrier"), e.safeString(it, "app_version"));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.backend.impl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0220b extends t implements s9.c {
        public static final C0220b INSTANCE = new C0220b();

        public C0220b() {
            super(1);
        }

        @Override // s9.c
        public final JSONObject invoke(g it) {
            s.g(it, "it");
            return new JSONObject().put("sku", it.getSku()).put("iso", it.getIso()).put("amount", it.getAmount().toString());
        }
    }

    private b() {
    }

    public final s7.a convertToCreateUserResponse(JSONObject jsonObject) {
        Map linkedHashMap;
        LinkedHashMap linkedHashMap2;
        JSONObject jSONObjectSafeJSONObject;
        Map<String, Object> map;
        Map<String, Object> map2;
        s.g(jsonObject, "jsonObject");
        JSONObject jSONObjectSafeJSONObject2 = e.safeJSONObject(jsonObject, "identity");
        if (jSONObjectSafeJSONObject2 == null || (map2 = e.toMap(jSONObjectSafeJSONObject2)) == null) {
            linkedHashMap = q0.f1917j;
        } else {
            linkedHashMap = new LinkedHashMap(z0.a(map2.size()));
            Iterator<T> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        JSONObject jSONObjectSafeJSONObject3 = e.safeJSONObject(jsonObject, "properties");
        if (jSONObjectSafeJSONObject3 == null || (jSONObjectSafeJSONObject = e.safeJSONObject(jSONObjectSafeJSONObject3, "tags")) == null || (map = e.toMap(jSONObjectSafeJSONObject)) == null) {
            linkedHashMap2 = null;
        } else {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(z0.a(map.size()));
            Iterator<T> it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                linkedHashMap3.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            linkedHashMap2 = linkedHashMap3;
        }
        return new s7.a(linkedHashMap, new f(linkedHashMap2, jSONObjectSafeJSONObject3 != null ? e.safeString(jSONObjectSafeJSONObject3, "language") : null, jSONObjectSafeJSONObject3 != null ? e.safeString(jSONObjectSafeJSONObject3, "timezone_id") : null, jSONObjectSafeJSONObject3 != null ? e.safeString(jSONObjectSafeJSONObject3, "country") : null, jSONObjectSafeJSONObject3 != null ? e.safeDouble(jSONObjectSafeJSONObject3, "lat") : null, jSONObjectSafeJSONObject3 != null ? e.safeDouble(jSONObjectSafeJSONObject3, "long") : null), e.expandJSONArray(jsonObject, "subscriptions", a.INSTANCE));
    }

    public final JSONObject convertToJSON(f properties) {
        s.g(properties, "properties");
        return e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putMap(new JSONObject(), "tags", properties.getTags()), "language", properties.getLanguage()), "timezone_id", properties.getTimezoneId()), "lat", properties.getLatitude()), "long", properties.getLongitude()), "country", properties.getCountry());
    }

    public final JSONObject convertToJSON(s7.e propertiesDeltas) throws JSONException {
        s.g(propertiesDeltas, "propertiesDeltas");
        JSONObject jSONObjectPutSafe = e.putSafe(e.putSafe(new JSONObject(), "session_time", propertiesDeltas.getSessionTime()), "session_count", propertiesDeltas.getSessionCount());
        BigDecimal amountSpent = propertiesDeltas.getAmountSpent();
        return e.putJSONArray(e.putSafe(jSONObjectPutSafe, "amount_spent", amountSpent != null ? amountSpent.toString() : null), "purchases", propertiesDeltas.getPurchases(), C0220b.INSTANCE);
    }

    public final JSONArray convertToJSON(List<h> subscriptions) {
        s.g(subscriptions, "subscriptions");
        JSONArray jSONArray = new JSONArray();
        Iterator<h> it = subscriptions.iterator();
        while (it.hasNext()) {
            jSONArray.put(convertToJSON(it.next()));
        }
        return jSONArray;
    }

    public final JSONObject convertToJSON(h subscription) throws JSONException {
        s.g(subscription, "subscription");
        JSONObject jSONObjectPutSafe = e.putSafe(new JSONObject(), "id", subscription.getId());
        j type = subscription.getType();
        return e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putSafe(e.putSafe(jSONObjectPutSafe, "type", type != null ? type.getValue() : null), "token", subscription.getToken()), "enabled", subscription.getEnabled()), "notification_types", subscription.getNotificationTypes()), "sdk", subscription.getSdk()), "device_model", subscription.getDeviceModel()), "device_os", subscription.getDeviceOS()), "rooted", subscription.getRooted()), "net_type", subscription.getNetType()), "carrier", subscription.getCarrier()), "app_version", subscription.getAppVersion());
    }
}
