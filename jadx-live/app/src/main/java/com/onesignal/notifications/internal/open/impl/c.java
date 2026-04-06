package com.onesignal.notifications.internal.open.impl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.common.f;
import d9.r0;
import i9.e;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements f7.b {
    private final d7.b _lifecycleService;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public a(e<? super a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.handleProcessJsonOpenData(null, null, this);
        }
    }

    public c(d7.b _lifecycleService) {
        s.g(_lifecycleService, "_lifecycleService");
        this._lifecycleService = _lifecycleService;
    }

    private final JSONObject covertHMSOpenIntentToJson(Intent intent) {
        if (!z6.c.INSTANCE.isOneSignalIntent(intent)) {
            return null;
        }
        s.d(intent);
        Bundle extras = intent.getExtras();
        f fVar = f.INSTANCE;
        s.d(extras);
        JSONObject jSONObjectBundleAsJSONObject = fVar.bundleAsJSONObject(extras);
        reformatButtonClickAction(jSONObjectBundleAsJSONObject);
        return jSONObjectBundleAsJSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleProcessJsonOpenData(android.app.Activity r7, org.json.JSONObject r8, i9.e<? super d9.r0> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.onesignal.notifications.internal.open.impl.c.a
            if (r0 == 0) goto L13
            r0 = r9
            com.onesignal.notifications.internal.open.impl.c$a r0 = (com.onesignal.notifications.internal.open.impl.c.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.open.impl.c$a r0 = new com.onesignal.notifications.internal.open.impl.c$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            d9.r0 r3 = d9.r0.f1833a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L45
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            com.bumptech.glide.d.p0(r9)
            goto L7b
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$2
            r8 = r7
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            java.lang.Object r7 = r0.L$1
            android.app.Activity r7 = (android.app.Activity) r7
            java.lang.Object r2 = r0.L$0
            com.onesignal.notifications.internal.open.impl.c r2 = (com.onesignal.notifications.internal.open.impl.c) r2
            com.bumptech.glide.d.p0(r9)
            goto L5a
        L45:
            com.bumptech.glide.d.p0(r9)
            d7.b r9 = r6._lifecycleService
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r5
            java.lang.Object r9 = r9.canOpenNotification(r7, r8, r0)
            if (r9 != r1) goto L59
            goto L7a
        L59:
            r2 = r6
        L5a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L63
            return r3
        L63:
            d7.b r9 = r2._lifecycleService
            com.onesignal.common.f r2 = com.onesignal.common.f.INSTANCE
            org.json.JSONArray r8 = r2.wrapInJsonArray(r8)
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r4
            java.lang.Object r7 = r9.notificationOpened(r7, r8, r0)
            if (r7 != r1) goto L7b
        L7a:
            return r1
        L7b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.open.impl.c.handleProcessJsonOpenData(android.app.Activity, org.json.JSONObject, i9.e):java.lang.Object");
    }

    private final void reformatButtonClickAction(JSONObject jSONObject) {
        try {
            String str = (String) z6.e.INSTANCE.getCustomJSONObject(jSONObject).remove("actionId");
            if (str == null) {
                return;
            }
            jSONObject.put("actionId", str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // f7.b
    public Object handleHMSNotificationOpenIntent(Activity activity, Intent intent, e<? super r0> eVar) {
        JSONObject jSONObjectCovertHMSOpenIntentToJson;
        Object objHandleProcessJsonOpenData;
        r0 r0Var = r0.f1833a;
        return (intent == null || (jSONObjectCovertHMSOpenIntentToJson = covertHMSOpenIntentToJson(intent)) == null || (objHandleProcessJsonOpenData = handleProcessJsonOpenData(activity, jSONObjectCovertHMSOpenIntentToJson, eVar)) != j9.a.f2417j) ? r0Var : objHandleProcessJsonOpenData;
    }
}
