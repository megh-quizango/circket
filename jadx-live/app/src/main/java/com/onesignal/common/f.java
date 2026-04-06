package com.onesignal.common;

import android.os.Bundle;
import ba.y;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public static final String EXTERNAL_USER_ID = "external_user_id";
    public static final f INSTANCE = new f();

    private f() {
    }

    public final JSONObject bundleAsJSONObject(Bundle bundle) {
        s.g(bundle, "bundle");
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (JSONException e) {
                com.onesignal.debug.internal.logging.b.error("bundleAsJSONObject error for key: " + str, e);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        r4 = r4 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean compareJSONArrays(org.json.JSONArray r10, org.json.JSONArray r11) {
        /*
            r9 = this;
            java.lang.String r0 = "get(...)"
            r1 = 1
            if (r10 != 0) goto L8
            if (r11 != 0) goto L8
            return r1
        L8:
            r2 = 0
            if (r10 == 0) goto L50
            if (r11 != 0) goto Le
            goto L50
        Le:
            int r3 = r10.length()
            int r4 = r11.length()
            if (r3 == r4) goto L19
            return r2
        L19:
            int r3 = r10.length()     // Catch: org.json.JSONException -> L49
            r4 = r2
        L1e:
            if (r4 >= r3) goto L4c
            int r5 = r11.length()     // Catch: org.json.JSONException -> L49
            r6 = r2
        L25:
            if (r6 >= r5) goto L4b
            java.lang.Object r7 = r10.get(r4)     // Catch: org.json.JSONException -> L49
            kotlin.jvm.internal.s.f(r7, r0)     // Catch: org.json.JSONException -> L49
            java.lang.Object r7 = r9.normalizeType(r7)     // Catch: org.json.JSONException -> L49
            java.lang.Object r8 = r11.get(r6)     // Catch: org.json.JSONException -> L49
            kotlin.jvm.internal.s.f(r8, r0)     // Catch: org.json.JSONException -> L49
            java.lang.Object r8 = r9.normalizeType(r8)     // Catch: org.json.JSONException -> L49
            boolean r7 = kotlin.jvm.internal.s.b(r7, r8)     // Catch: org.json.JSONException -> L49
            if (r7 != 0) goto L46
            int r6 = r6 + 1
            goto L25
        L46:
            int r4 = r4 + 1
            goto L1e
        L49:
            r10 = move-exception
            goto L4d
        L4b:
            return r2
        L4c:
            return r1
        L4d:
            r10.printStackTrace()
        L50:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.common.f.compareJSONArrays(org.json.JSONArray, org.json.JSONArray):boolean");
    }

    public final Bundle jsonStringToBundle(String data) {
        s.g(data, "data");
        try {
            JSONObject jSONObject = new JSONObject(data);
            Bundle bundle = new Bundle();
            Iterator<String> itKeys = jSONObject.keys();
            s.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                s.e(next, "null cannot be cast to non-null type kotlin.String");
                String str = next;
                bundle.putString(str, jSONObject.getString(str));
            }
            return bundle;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Map<String, String> newStringMapFromJSONObject(JSONObject jsonObject) {
        s.g(jsonObject, "jsonObject");
        Iterator<String> itKeys = jsonObject.keys();
        s.f(itKeys, "keys(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object objOpt = jsonObject.opt(next);
                if ((objOpt instanceof JSONArray) || (objOpt instanceof JSONObject)) {
                    com.onesignal.debug.internal.logging.b.error$default("Omitting key '" + next + "'! sendTags DO NOT supported nested values!", null, 2, null);
                } else if (jsonObject.isNull(next) || "".equals(objOpt)) {
                    linkedHashMap.put(next, "");
                } else {
                    linkedHashMap.put(next, objOpt.toString());
                }
            } catch (Throwable unused) {
            }
        }
        return linkedHashMap;
    }

    public final Set<String> newStringSetFromJSONArray(JSONArray jsonArray) throws JSONException {
        s.g(jsonArray, "jsonArray");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = jsonArray.getString(i10);
            s.f(string, "getString(...)");
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    public final Object normalizeType(Object object) {
        s.g(object, "object");
        Class<?> cls = object.getClass();
        return cls.equals(Integer.TYPE) ? Long.valueOf(((Integer) object).intValue()) : cls.equals(Float.TYPE) ? Double.valueOf(((Float) object).floatValue()) : object;
    }

    public final String toUnescapedEUIDString(JSONObject json) {
        String strGroup;
        s.g(json, "json");
        String string = json.toString();
        s.f(string, "toString(...)");
        if (json.has(EXTERNAL_USER_ID)) {
            Matcher matcher = Pattern.compile("(?<=\"external_user_id\":\").*?(?=\")").matcher(string);
            if (matcher.find() && (strGroup = matcher.group(0)) != null) {
                String strReplaceAll = matcher.replaceAll(Matcher.quoteReplacement(y.q(strGroup, "\\/", "/")));
                s.f(strReplaceAll, "replaceAll(...)");
                return strReplaceAll;
            }
        }
        return string;
    }

    public final JSONArray wrapInJsonArray(JSONObject jSONObject) {
        JSONArray jSONArrayPut = new JSONArray().put(jSONObject);
        s.f(jSONArrayPut, "put(...)");
        return jSONArrayPut;
    }
}
