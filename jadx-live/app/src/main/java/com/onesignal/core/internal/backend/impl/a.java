package com.onesignal.core.internal.backend.impl;

import d9.r0;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements d5.b {
    private final i5.c _http;

    /* JADX INFO: renamed from: com.onesignal.core.internal.backend.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0162a extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C0162a(i9.e<? super C0162a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.fetchParams(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends t implements s9.c {
        final /* synthetic */ l0 $influenceParams;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l0 l0Var, a aVar) {
            super(1);
            this.$influenceParams = l0Var;
            this.this$0 = aVar;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return r0.f1833a;
        }

        public final void invoke(JSONObject it) {
            s.g(it, "it");
            this.$influenceParams.f2480j = this.this$0.processOutcomeJson(it);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends t implements s9.c {
        final /* synthetic */ l0 $fcmParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(l0 l0Var) {
            super(1);
            this.$fcmParams = l0Var;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return r0.f1833a;
        }

        public final void invoke(JSONObject it) {
            s.g(it, "it");
            l0 l0Var = this.$fcmParams;
            String strSafeString = com.onesignal.common.e.safeString(it, "api_key");
            l0Var.f2480j = new d5.a(com.onesignal.common.e.safeString(it, "project_id"), com.onesignal.common.e.safeString(it, "app_id"), strSafeString);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends t implements s9.c {
        final /* synthetic */ l0 $isDirectEnabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(l0 l0Var) {
            super(1);
            this.$isDirectEnabled = l0Var;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return r0.f1833a;
        }

        public final void invoke(JSONObject it) {
            s.g(it, "it");
            this.$isDirectEnabled.f2480j = com.onesignal.common.e.safeBool(it, "enabled");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends t implements s9.c {
        final /* synthetic */ l0 $iamLimit;
        final /* synthetic */ l0 $indirectIAMAttributionWindow;
        final /* synthetic */ l0 $indirectNotificationAttributionWindow;
        final /* synthetic */ l0 $isIndirectEnabled;
        final /* synthetic */ l0 $notificationLimit;

        /* JADX INFO: renamed from: com.onesignal.core.internal.backend.impl.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class C0163a extends t implements s9.c {
            final /* synthetic */ l0 $indirectNotificationAttributionWindow;
            final /* synthetic */ l0 $notificationLimit;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0163a(l0 l0Var, l0 l0Var2) {
                super(1);
                this.$indirectNotificationAttributionWindow = l0Var;
                this.$notificationLimit = l0Var2;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return r0.f1833a;
            }

            public final void invoke(JSONObject it) {
                s.g(it, "it");
                this.$indirectNotificationAttributionWindow.f2480j = com.onesignal.common.e.safeInt(it, "minutes_since_displayed");
                this.$notificationLimit.f2480j = com.onesignal.common.e.safeInt(it, "limit");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class b extends t implements s9.c {
            final /* synthetic */ l0 $iamLimit;
            final /* synthetic */ l0 $indirectIAMAttributionWindow;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(l0 l0Var, l0 l0Var2) {
                super(1);
                this.$indirectIAMAttributionWindow = l0Var;
                this.$iamLimit = l0Var2;
            }

            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return r0.f1833a;
            }

            public final void invoke(JSONObject it) {
                s.g(it, "it");
                this.$indirectIAMAttributionWindow.f2480j = com.onesignal.common.e.safeInt(it, "minutes_since_displayed");
                this.$iamLimit.f2480j = com.onesignal.common.e.safeInt(it, "limit");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(l0 l0Var, l0 l0Var2, l0 l0Var3, l0 l0Var4, l0 l0Var5) {
            super(1);
            this.$isIndirectEnabled = l0Var;
            this.$indirectNotificationAttributionWindow = l0Var2;
            this.$notificationLimit = l0Var3;
            this.$indirectIAMAttributionWindow = l0Var4;
            this.$iamLimit = l0Var5;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
            invoke((JSONObject) obj);
            return r0.f1833a;
        }

        public final void invoke(JSONObject indirectJSON) throws JSONException {
            s.g(indirectJSON, "indirectJSON");
            this.$isIndirectEnabled.f2480j = com.onesignal.common.e.safeBool(indirectJSON, "enabled");
            com.onesignal.common.e.expandJSONObject(indirectJSON, "notification_attribution", new C0163a(this.$indirectNotificationAttributionWindow, this.$notificationLimit));
            com.onesignal.common.e.expandJSONObject(indirectJSON, "in_app_message_attribution", new b(this.$indirectIAMAttributionWindow, this.$iamLimit));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends t implements s9.c {
        final /* synthetic */ l0 $isUnattributedEnabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(l0 l0Var) {
            super(1);
            this.$isUnattributedEnabled = l0Var;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return r0.f1833a;
        }

        public final void invoke(JSONObject it) {
            s.g(it, "it");
            this.$isUnattributedEnabled.f2480j = com.onesignal.common.e.safeBool(it, "enabled");
        }
    }

    public a(i5.c _http) {
        s.g(_http, "_http");
        this._http = _http;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d5.c processOutcomeJson(JSONObject jSONObject) throws JSONException {
        l0 l0Var = new l0();
        l0 l0Var2 = new l0();
        l0 l0Var3 = new l0();
        l0 l0Var4 = new l0();
        l0 l0Var5 = new l0();
        l0 l0Var6 = new l0();
        l0 l0Var7 = new l0();
        com.onesignal.common.e.expandJSONObject(jSONObject, n7.e.DIRECT_TAG, new d(l0Var5));
        com.onesignal.common.e.expandJSONObject(jSONObject, "indirect", new e(l0Var6, l0Var, l0Var2, l0Var3, l0Var4));
        com.onesignal.common.e.expandJSONObject(jSONObject, "unattributed", new f(l0Var7));
        return new d5.c((Integer) l0Var.f2480j, (Integer) l0Var2.f2480j, (Integer) l0Var3.f2480j, (Integer) l0Var4.f2480j, (Boolean) l0Var5.f2480j, (Boolean) l0Var6.f2480j, (Boolean) l0Var7.f2480j);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // d5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchParams(java.lang.String r31, java.lang.String r32, i9.e<? super d5.d> r33) throws org.json.JSONException, x4.a {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.backend.impl.a.fetchParams(java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }
}
