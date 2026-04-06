package com.onesignal.user.internal.backend.impl;

import i9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements s7.d {
    private final i5.c _httpClient;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends k9.c {
        int label;
        /* synthetic */ Object result;

        public a(e<? super a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.createUser(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends k9.c {
        int label;
        /* synthetic */ Object result;

        public b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.getUser(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends k9.c {
        int label;
        /* synthetic */ Object result;

        public c(e<? super c> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.updateUser(null, null, null, null, false, null, this);
        }
    }

    public d(i5.c _httpClient) {
        s.g(_httpClient, "_httpClient");
        this._httpClient = _httpClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createUser(java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10, java.util.List<s7.h> r11, java.util.Map<java.lang.String, java.lang.String> r12, i9.e<? super s7.a> r13) throws org.json.JSONException, x4.a {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.onesignal.user.internal.backend.impl.d.a
            if (r0 == 0) goto L14
            r0 = r13
            com.onesignal.user.internal.backend.impl.d$a r0 = (com.onesignal.user.internal.backend.impl.d.a) r0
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
            com.onesignal.user.internal.backend.impl.d$a r0 = new com.onesignal.user.internal.backend.impl.d$a
            r0.<init>(r13)
            goto L12
        L1a:
            java.lang.Object r13 = r5.result
            j9.a r0 = j9.a.f2417j
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.bumptech.glide.d.p0(r13)
            goto L8e
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            com.bumptech.glide.d.p0(r13)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            boolean r13 = r10.isEmpty()
            if (r13 != 0) goto L4d
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            org.json.JSONObject r10 = com.onesignal.common.e.putMap(r13, r10)
            java.lang.String r13 = "identity"
            r3.put(r13, r10)
        L4d:
            boolean r10 = r11.isEmpty()
            if (r10 != 0) goto L5e
            com.onesignal.user.internal.backend.impl.b r10 = com.onesignal.user.internal.backend.impl.b.INSTANCE
            org.json.JSONArray r10 = r10.convertToJSON(r11)
            java.lang.String r11 = "subscriptions"
            r3.put(r11, r10)
        L5e:
            boolean r10 = r12.isEmpty()
            if (r10 != 0) goto L72
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            org.json.JSONObject r10 = com.onesignal.common.e.putMap(r10, r12)
            java.lang.String r11 = "properties"
            r3.put(r11, r10)
        L72:
            java.lang.String r10 = "refresh_device_metadata"
            r3.put(r10, r2)
            i5.c r1 = r8._httpClient
            java.lang.String r10 = "apps/"
            java.lang.String r11 = "/users"
            java.lang.String r9 = a5.a.k(r10, r9, r11)
            r5.label = r2
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            java.lang.Object r13 = i5.b.post$default(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L8e
            return r0
        L8e:
            i5.a r13 = (i5.a) r13
            boolean r9 = r13.isSuccess()
            if (r9 == 0) goto La9
            com.onesignal.user.internal.backend.impl.b r9 = com.onesignal.user.internal.backend.impl.b.INSTANCE
            org.json.JSONObject r10 = new org.json.JSONObject
            java.lang.String r11 = r13.getPayload()
            kotlin.jvm.internal.s.d(r11)
            r10.<init>(r11)
            s7.a r9 = r9.convertToCreateUserResponse(r10)
            return r9
        La9:
            x4.a r9 = new x4.a
            int r10 = r13.getStatusCode()
            java.lang.String r11 = r13.getPayload()
            java.lang.Integer r12 = r13.getRetryAfterSeconds()
            r9.<init>(r10, r11, r12)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.d.createUser(java.lang.String, java.util.Map, java.util.List, java.util.Map, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getUser(java.lang.String r8, java.lang.String r9, java.lang.String r10, i9.e<? super s7.a> r11) throws x4.a {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.onesignal.user.internal.backend.impl.d.b
            if (r0 == 0) goto L14
            r0 = r11
            com.onesignal.user.internal.backend.impl.d$b r0 = (com.onesignal.user.internal.backend.impl.d.b) r0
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
            com.onesignal.user.internal.backend.impl.d$b r0 = new com.onesignal.user.internal.backend.impl.d$b
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r4.result
            j9.a r0 = j9.a.f2417j
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.bumptech.glide.d.p0(r11)
            goto L61
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            com.bumptech.glide.d.p0(r11)
            i5.c r1 = r7._httpClient
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r3 = "apps/"
            r11.<init>(r3)
            r11.append(r8)
            java.lang.String r8 = "/users/by/"
            r11.append(r8)
            r11.append(r9)
            r8 = 47
            r11.append(r8)
            r11.append(r10)
            java.lang.String r8 = r11.toString()
            r4.label = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r8
            java.lang.Object r11 = i5.b.get$default(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto L61
            return r0
        L61:
            i5.a r11 = (i5.a) r11
            boolean r8 = r11.isSuccess()
            if (r8 == 0) goto L79
            com.onesignal.user.internal.backend.impl.b r8 = com.onesignal.user.internal.backend.impl.b.INSTANCE
            org.json.JSONObject r9 = new org.json.JSONObject
            java.lang.String r10 = r11.getPayload()
            r9.<init>(r10)
            s7.a r8 = r8.convertToCreateUserResponse(r9)
            return r8
        L79:
            x4.a r8 = new x4.a
            int r9 = r11.getStatusCode()
            java.lang.String r10 = r11.getPayload()
            java.lang.Integer r11 = r11.getRetryAfterSeconds()
            r8.<init>(r9, r10, r11)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.d.getUser(java.lang.String, java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // s7.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateUser(java.lang.String r5, java.lang.String r6, java.lang.String r7, s7.f r8, boolean r9, s7.e r10, i9.e<? super u4.b> r11) throws org.json.JSONException, x4.a {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.d.updateUser(java.lang.String, java.lang.String, java.lang.String, s7.f, boolean, s7.e, i9.e):java.lang.Object");
    }
}
