package com.onesignal.inAppMessages.internal.backend.impl;

import java.util.List;
import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements v5.b {
    private final h5.c _deviceService;
    private final i5.c _httpClient;
    private final y5.a _hydrator;
    private int htmlNetworkRequestAttemptCount;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.backend.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0177a extends k9.c {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C0177a(i9.e<? super C0177a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.attemptFetchWithRetries(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public b(i9.e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.fetchInAppMessagesWithoutRywToken(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public c(i9.e<? super c> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.getIAMData(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public d(i9.e<? super d> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.getIAMPreviewData(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public e(i9.e<? super e> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.listInAppMessages(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public f(i9.e<? super f> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.sendIAMClick(null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class g extends JSONObject {
        public g(String str, a aVar, String str2, String str3, String str4, boolean z10) throws JSONException {
            put("app_id", str);
            put("device_type", aVar._deviceService.getDeviceType().getValue());
            put("player_id", str2);
            put("click_id", str3);
            put("variant_id", str4);
            if (z10) {
                put("first_click", true);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class h extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public h(i9.e<? super h> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.sendIAMImpression(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class i extends JSONObject {
        public i(String str, String str2, String str3, a aVar) throws JSONException {
            put("app_id", str);
            put("player_id", str2);
            put("variant_id", str3);
            put("device_type", aVar._deviceService.getDeviceType().getValue());
            put("first_impression", true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class j extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public j(i9.e<? super j> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.sendIAMPageImpression(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class k extends JSONObject {
        public k(String str, String str2, String str3, a aVar, String str4) throws JSONException {
            put("app_id", str);
            put("player_id", str2);
            put("variant_id", str3);
            put("device_type", aVar._deviceService.getDeviceType().getValue());
            put("page_id", str4);
        }
    }

    public a(i5.c _httpClient, h5.c _deviceService, y5.a _hydrator) {
        s.g(_httpClient, "_httpClient");
        s.g(_deviceService, "_deviceService");
        s.g(_hydrator, "_hydrator");
        this._httpClient = _httpClient;
        this._deviceService = _deviceService;
        this._hydrator = _hydrator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Path cross not found for [B:49:0x010a, B:52:0x0128], limit reached: 56 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0108 -> B:52:0x0128). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0125 -> B:52:0x0128). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object attemptFetchWithRetries(java.lang.String r22, u4.b r23, s9.a r24, i9.e<? super java.util.List<com.onesignal.inAppMessages.internal.a>> r25) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.attemptFetchWithRetries(java.lang.String, u4.b, s9.a, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchInAppMessagesWithoutRywToken(java.lang.String r12, s9.a r13, i9.e<? super java.util.List<com.onesignal.inAppMessages.internal.a>> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.onesignal.inAppMessages.internal.backend.impl.a.b
            if (r0 == 0) goto L13
            r0 = r14
            com.onesignal.inAppMessages.internal.backend.impl.a$b r0 = (com.onesignal.inAppMessages.internal.backend.impl.a.b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.backend.impl.a$b r0 = new com.onesignal.inAppMessages.internal.backend.impl.a$b
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r12 = r0.L$0
            com.onesignal.inAppMessages.internal.backend.impl.a r12 = (com.onesignal.inAppMessages.internal.backend.impl.a) r12
            com.bumptech.glide.d.p0(r14)
            goto L55
        L2b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L33:
            com.bumptech.glide.d.p0(r14)
            i5.c r14 = r11._httpClient
            com.onesignal.core.internal.http.impl.d r4 = new com.onesignal.core.internal.http.impl.d
            java.lang.Object r13 = r13.invoke()
            r8 = r13
            java.lang.Long r8 = (java.lang.Long) r8
            r9 = 7
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r0.L$0 = r11
            r0.label = r3
            java.lang.Object r14 = r14.get(r12, r4, r0)
            if (r14 != r1) goto L54
            return r1
        L54:
            r12 = r11
        L55:
            i5.a r14 = (i5.a) r14
            boolean r13 = r14.isSuccess()
            r0 = 0
            if (r13 == 0) goto L72
            java.lang.String r13 = r14.getPayload()
            if (r13 == 0) goto L6a
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>(r13)
            goto L6b
        L6a:
            r14 = r0
        L6b:
            if (r14 == 0) goto L72
            java.util.List r12 = r12.hydrateInAppMessages(r14)
            return r12
        L72:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.fetchInAppMessagesWithoutRywToken(java.lang.String, s9.a, i9.e):java.lang.Object");
    }

    private final String htmlPathForMessage(String str, String str2, String str3) {
        if (str2 != null) {
            StringBuilder sbP = androidx.compose.ui.graphics.vector.a.p("in_app_messages/", str, "/variants/", str2, "/html?app_id=");
            sbP.append(str3);
            return sbP.toString();
        }
        com.onesignal.debug.internal.logging.b.error$default("Unable to find a variant for in-app message " + str, null, 2, null);
        return null;
    }

    private final List<com.onesignal.inAppMessages.internal.a> hydrateInAppMessages(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("in_app_messages")) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("in_app_messages");
        y5.a aVar = this._hydrator;
        s.d(jSONArray);
        return aVar.hydrateIAMMessages(jSONArray);
    }

    private final void printHttpErrorForInAppMessageRequest(String str, int i10, String str2) {
        com.onesignal.debug.internal.logging.b.error$default("Encountered a " + i10 + " error while attempting in-app message " + str + " request: " + str2, null, 2, null);
    }

    private final void printHttpSuccessForInAppMessageRequest(String str, String str2) {
        com.onesignal.debug.internal.logging.b.debug$default("Successful post for in-app message " + str + " request: " + str2, null, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // v5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getIAMData(java.lang.String r11, java.lang.String r12, java.lang.String r13, i9.e<? super v5.a> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.onesignal.inAppMessages.internal.backend.impl.a.c
            if (r0 == 0) goto L14
            r0 = r14
            com.onesignal.inAppMessages.internal.backend.impl.a$c r0 = (com.onesignal.inAppMessages.internal.backend.impl.a.c) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.onesignal.inAppMessages.internal.backend.impl.a$c r0 = new com.onesignal.inAppMessages.internal.backend.impl.a$c
            r0.<init>(r14)
            goto L12
        L1a:
            java.lang.Object r14 = r4.result
            j9.a r0 = j9.a.f2417j
            int r1 = r4.label
            r7 = 0
            r8 = 1
            r9 = 0
            if (r1 == 0) goto L37
            if (r1 != r8) goto L2f
            java.lang.Object r11 = r4.L$0
            com.onesignal.inAppMessages.internal.backend.impl.a r11 = (com.onesignal.inAppMessages.internal.backend.impl.a) r11
            com.bumptech.glide.d.p0(r14)
            goto L57
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            com.bumptech.glide.d.p0(r14)
            java.lang.String r2 = r10.htmlPathForMessage(r12, r13, r11)
            if (r2 != 0) goto L46
            v5.a r11 = new v5.a
            r11.<init>(r7, r9)
            return r11
        L46:
            i5.c r1 = r10._httpClient
            r4.L$0 = r10
            r4.label = r8
            r3 = 0
            r5 = 2
            r6 = 0
            java.lang.Object r14 = i5.b.get$default(r1, r2, r3, r4, r5, r6)
            if (r14 != r0) goto L56
            return r0
        L56:
            r11 = r10
        L57:
            i5.a r14 = (i5.a) r14
            boolean r12 = r14.isSuccess()
            if (r12 == 0) goto L79
            r11.htmlNetworkRequestAttemptCount = r9
            org.json.JSONObject r12 = new org.json.JSONObject
            java.lang.String r13 = r14.getPayload()
            kotlin.jvm.internal.s.d(r13)
            r12.<init>(r13)
            v5.a r13 = new v5.a
            y5.a r11 = r11._hydrator
            com.onesignal.inAppMessages.internal.d r11 = r11.hydrateIAMMessageContent(r12)
            r13.<init>(r11, r9)
            return r13
        L79:
            int r12 = r14.getStatusCode()
            java.lang.String r13 = r14.getPayload()
            java.lang.String r0 = "html"
            r11.printHttpErrorForInAppMessageRequest(r0, r12, r13)
            com.onesignal.common.g r12 = com.onesignal.common.g.INSTANCE
            int r13 = r14.getStatusCode()
            com.onesignal.common.g$a r13 = r12.getResponseStatusType(r13)
            com.onesignal.common.g$a r14 = com.onesignal.common.g.a.RETRYABLE
            if (r13 != r14) goto La8
            int r13 = r11.htmlNetworkRequestAttemptCount
            int r12 = r12.getMaxNetworkRequestAttemptCount()
            if (r13 < r12) goto L9d
            goto La8
        L9d:
            int r12 = r11.htmlNetworkRequestAttemptCount
            int r12 = r12 + r8
            r11.htmlNetworkRequestAttemptCount = r12
            v5.a r11 = new v5.a
            r11.<init>(r7, r8)
            return r11
        La8:
            r11.htmlNetworkRequestAttemptCount = r9
            v5.a r11 = new v5.a
            r11.<init>(r7, r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.getIAMData(java.lang.String, java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // v5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getIAMPreviewData(java.lang.String r8, java.lang.String r9, i9.e<? super com.onesignal.inAppMessages.internal.d> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.onesignal.inAppMessages.internal.backend.impl.a.d
            if (r0 == 0) goto L14
            r0 = r10
            com.onesignal.inAppMessages.internal.backend.impl.a$d r0 = (com.onesignal.inAppMessages.internal.backend.impl.a.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            com.onesignal.inAppMessages.internal.backend.impl.a$d r0 = new com.onesignal.inAppMessages.internal.backend.impl.a$d
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.result
            j9.a r0 = j9.a.f2417j
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r8 = r4.L$0
            com.onesignal.inAppMessages.internal.backend.impl.a r8 = (com.onesignal.inAppMessages.internal.backend.impl.a) r8
            com.bumptech.glide.d.p0(r10)
            goto L60
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            com.bumptech.glide.d.p0(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r1 = "in_app_messages/device_preview?preview_id="
            r10.<init>(r1)
            r10.append(r9)
            java.lang.String r9 = "&app_id="
            r10.append(r9)
            r10.append(r8)
            java.lang.String r8 = r10.toString()
            i5.c r1 = r7._httpClient
            r4.L$0 = r7
            r4.label = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r8
            java.lang.Object r10 = i5.b.get$default(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L5f
            return r0
        L5f:
            r8 = r7
        L60:
            i5.a r10 = (i5.a) r10
            boolean r9 = r10.isSuccess()
            if (r9 == 0) goto L7b
            org.json.JSONObject r9 = new org.json.JSONObject
            java.lang.String r10 = r10.getPayload()
            kotlin.jvm.internal.s.d(r10)
            r9.<init>(r10)
            y5.a r8 = r8._hydrator
            com.onesignal.inAppMessages.internal.d r8 = r8.hydrateIAMMessageContent(r9)
            return r8
        L7b:
            int r9 = r10.getStatusCode()
            java.lang.String r10 = r10.getPayload()
            java.lang.String r0 = "html"
            r8.printHttpErrorForInAppMessageRequest(r0, r9, r10)
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.getIAMPreviewData(java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // v5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object listInAppMessages(java.lang.String r8, java.lang.String r9, u4.b r10, s9.a r11, i9.e<? super java.util.List<com.onesignal.inAppMessages.internal.a>> r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.onesignal.inAppMessages.internal.backend.impl.a.e
            if (r0 == 0) goto L13
            r0 = r12
            com.onesignal.inAppMessages.internal.backend.impl.a$e r0 = (com.onesignal.inAppMessages.internal.backend.impl.a.e) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.backend.impl.a$e r0 = new com.onesignal.inAppMessages.internal.backend.impl.a$e
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            com.bumptech.glide.d.p0(r12)
            return r12
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            java.lang.Object r8 = r0.L$4
            r11 = r8
            s9.a r11 = (s9.a) r11
            java.lang.Object r8 = r0.L$3
            r10 = r8
            u4.b r10 = (u4.b) r10
            java.lang.Object r8 = r0.L$2
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r2 = r0.L$0
            com.onesignal.inAppMessages.internal.backend.impl.a r2 = (com.onesignal.inAppMessages.internal.backend.impl.a) r2
            com.bumptech.glide.d.p0(r12)
            goto L71
        L4d:
            com.bumptech.glide.d.p0(r12)
            java.lang.Long r12 = r10.getRywDelay()
            if (r12 == 0) goto L5b
            long r5 = r12.longValue()
            goto L5d
        L5b:
            r5 = 500(0x1f4, double:2.47E-321)
        L5d:
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.L$3 = r10
            r0.L$4 = r11
            r0.label = r4
            java.lang.Object r12 = ea.f0.o(r5, r0)
            if (r12 != r1) goto L70
            goto L8e
        L70:
            r2 = r7
        L71:
            java.lang.String r12 = "/subscriptions/"
            java.lang.String r4 = "/iams"
            java.lang.String r5 = "apps/"
            java.lang.String r8 = androidx.compose.ui.graphics.vector.a.l(r5, r8, r12, r9, r4)
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.L$2 = r9
            r0.L$3 = r9
            r0.L$4 = r9
            r0.label = r3
            java.lang.Object r8 = r2.attemptFetchWithRetries(r8, r10, r11, r0)
            if (r8 != r1) goto L8f
        L8e:
            return r1
        L8f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.listInAppMessages(java.lang.String, java.lang.String, u4.b, s9.a, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // v5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendIAMClick(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, boolean r16, i9.e<? super d9.r0> r17) throws x4.a {
        /*
            r10 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.onesignal.inAppMessages.internal.backend.impl.a.f
            if (r1 == 0) goto L16
            r1 = r0
            com.onesignal.inAppMessages.internal.backend.impl.a$f r1 = (com.onesignal.inAppMessages.internal.backend.impl.a.f) r1
            int r3 = r1.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r1.label = r3
        L14:
            r7 = r1
            goto L1c
        L16:
            com.onesignal.inAppMessages.internal.backend.impl.a$f r1 = new com.onesignal.inAppMessages.internal.backend.impl.a$f
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.result
            j9.a r8 = j9.a.f2417j
            int r1 = r7.label
            r9 = 1
            if (r1 == 0) goto L37
            if (r1 != r9) goto L2f
            java.lang.Object r1 = r7.L$0
            com.onesignal.inAppMessages.internal.backend.impl.a r1 = (com.onesignal.inAppMessages.internal.backend.impl.a) r1
            com.bumptech.glide.d.p0(r0)
            goto L68
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L37:
            com.bumptech.glide.d.p0(r0)
            com.onesignal.inAppMessages.internal.backend.impl.a$g r0 = new com.onesignal.inAppMessages.internal.backend.impl.a$g
            r2 = r10
            r1 = r11
            r3 = r12
            r5 = r13
            r4 = r15
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            i5.c r1 = r10._httpClient
            java.lang.String r3 = "in_app_messages/"
            java.lang.String r4 = "/click"
            java.lang.String r3 = a5.a.k(r3, r14, r4)
            r7.L$0 = r10
            r7.label = r9
            r4 = 0
            r5 = 4
            r6 = 0
            r13 = r0
            r11 = r1
            r12 = r3
            r14 = r4
            r16 = r5
            r17 = r6
            r15 = r7
            java.lang.Object r0 = i5.b.post$default(r11, r12, r13, r14, r15, r16, r17)
            if (r0 != r8) goto L67
            return r8
        L67:
            r1 = r10
        L68:
            i5.a r0 = (i5.a) r0
            boolean r3 = r0.isSuccess()
            java.lang.String r4 = "engagement"
            if (r3 == 0) goto L7f
            java.lang.String r0 = r0.getPayload()
            kotlin.jvm.internal.s.d(r0)
            r1.printHttpSuccessForInAppMessageRequest(r4, r0)
            d9.r0 r0 = d9.r0.f1833a
            return r0
        L7f:
            int r3 = r0.getStatusCode()
            java.lang.String r5 = r0.getPayload()
            r1.printHttpErrorForInAppMessageRequest(r4, r3, r5)
            x4.a r1 = new x4.a
            int r3 = r0.getStatusCode()
            java.lang.String r4 = r0.getPayload()
            java.lang.Integer r0 = r0.getRetryAfterSeconds()
            r1.<init>(r3, r4, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.sendIAMClick(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // v5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendIAMImpression(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, i9.e<? super d9.r0> r13) throws x4.a {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.onesignal.inAppMessages.internal.backend.impl.a.h
            if (r0 == 0) goto L14
            r0 = r13
            com.onesignal.inAppMessages.internal.backend.impl.a$h r0 = (com.onesignal.inAppMessages.internal.backend.impl.a.h) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            com.onesignal.inAppMessages.internal.backend.impl.a$h r0 = new com.onesignal.inAppMessages.internal.backend.impl.a$h
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r5.result
            j9.a r0 = j9.a.f2417j
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r9 = r5.L$0
            com.onesignal.inAppMessages.internal.backend.impl.a r9 = (com.onesignal.inAppMessages.internal.backend.impl.a) r9
            com.bumptech.glide.d.p0(r13)
            goto L57
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            com.bumptech.glide.d.p0(r13)
            com.onesignal.inAppMessages.internal.backend.impl.a$i r3 = new com.onesignal.inAppMessages.internal.backend.impl.a$i
            r3.<init>(r9, r10, r11, r8)
            i5.c r1 = r8._httpClient
            java.lang.String r9 = "in_app_messages/"
            java.lang.String r10 = "/impression"
            java.lang.String r9 = a5.a.k(r9, r12, r10)
            r5.L$0 = r8
            r5.label = r2
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            java.lang.Object r13 = i5.b.post$default(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L56
            return r0
        L56:
            r9 = r8
        L57:
            i5.a r13 = (i5.a) r13
            boolean r10 = r13.isSuccess()
            java.lang.String r11 = "impression"
            if (r10 == 0) goto L6e
            java.lang.String r10 = r13.getPayload()
            kotlin.jvm.internal.s.d(r10)
            r9.printHttpSuccessForInAppMessageRequest(r11, r10)
            d9.r0 r9 = d9.r0.f1833a
            return r9
        L6e:
            int r10 = r13.getStatusCode()
            java.lang.String r12 = r13.getPayload()
            r9.printHttpErrorForInAppMessageRequest(r11, r10, r12)
            x4.a r9 = new x4.a
            int r10 = r13.getStatusCode()
            java.lang.String r11 = r13.getPayload()
            java.lang.Integer r12 = r13.getRetryAfterSeconds()
            r9.<init>(r10, r11, r12)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.sendIAMImpression(java.lang.String, java.lang.String, java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // v5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendIAMPageImpression(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, i9.e<? super d9.r0> r16) throws x4.a {
        /*
            r10 = this;
            r0 = r16
            boolean r1 = r0 instanceof com.onesignal.inAppMessages.internal.backend.impl.a.j
            if (r1 == 0) goto L16
            r1 = r0
            com.onesignal.inAppMessages.internal.backend.impl.a$j r1 = (com.onesignal.inAppMessages.internal.backend.impl.a.j) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r2 & r3
            if (r5 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r6 = r1
            goto L1c
        L16:
            com.onesignal.inAppMessages.internal.backend.impl.a$j r1 = new com.onesignal.inAppMessages.internal.backend.impl.a$j
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r6.result
            j9.a r9 = j9.a.f2417j
            int r1 = r6.label
            r7 = 1
            if (r1 == 0) goto L39
            if (r1 != r7) goto L31
            java.lang.Object r1 = r6.L$0
            com.onesignal.inAppMessages.internal.backend.impl.a r1 = (com.onesignal.inAppMessages.internal.backend.impl.a) r1
            com.bumptech.glide.d.p0(r0)
            r4 = r1
            r1 = r0
            goto L60
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            com.bumptech.glide.d.p0(r0)
            com.onesignal.inAppMessages.internal.backend.impl.a$k r0 = new com.onesignal.inAppMessages.internal.backend.impl.a$k
            r4 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r4 = r0
            i5.c r2 = r10._httpClient
            java.lang.String r1 = "in_app_messages/"
            java.lang.String r3 = "/pageImpression"
            java.lang.String r3 = a5.a.k(r1, r14, r3)
            r6.L$0 = r10
            r6.label = r7
            r5 = 0
            r7 = 4
            r8 = 0
            java.lang.Object r1 = i5.b.post$default(r2, r3, r4, r5, r6, r7, r8)
            if (r1 != r9) goto L5f
            return r9
        L5f:
            r4 = r10
        L60:
            i5.a r1 = (i5.a) r1
            boolean r2 = r1.isSuccess()
            java.lang.String r3 = "page impression"
            if (r2 == 0) goto L77
            java.lang.String r1 = r1.getPayload()
            kotlin.jvm.internal.s.d(r1)
            r4.printHttpSuccessForInAppMessageRequest(r3, r1)
            d9.r0 r1 = d9.r0.f1833a
            return r1
        L77:
            int r2 = r1.getStatusCode()
            java.lang.String r5 = r1.getPayload()
            r4.printHttpErrorForInAppMessageRequest(r3, r2, r5)
            x4.a r2 = new x4.a
            int r3 = r1.getStatusCode()
            java.lang.String r4 = r1.getPayload()
            java.lang.Integer r1 = r1.getRetryAfterSeconds()
            r2.<init>(r3, r4, r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.sendIAMPageImpression(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }
}
