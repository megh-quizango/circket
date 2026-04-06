package com.onesignal.user.internal.backend.impl;

import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements s7.c {
    private final i5.c _httpClient;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends k9.c {
        int label;
        /* synthetic */ Object result;

        public a(i9.e<? super a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.createSubscription(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends k9.c {
        int label;
        /* synthetic */ Object result;

        public b(i9.e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.deleteSubscription(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.backend.impl.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0221c extends k9.c {
        int label;
        /* synthetic */ Object result;

        public C0221c(i9.e<? super C0221c> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.getIdentityFromSubscription(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends k9.c {
        int label;
        /* synthetic */ Object result;

        public d(i9.e<? super d> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.transferSubscription(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends k9.c {
        int label;
        /* synthetic */ Object result;

        public e(i9.e<? super e> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.updateSubscription(null, null, null, this);
        }
    }

    public c(i5.c _httpClient) {
        s.g(_httpClient, "_httpClient");
        this._httpClient = _httpClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createSubscription(java.lang.String r10, java.lang.String r11, java.lang.String r12, s7.h r13, i9.e<? super d9.q> r14) throws org.json.JSONException, x4.a {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.c.createSubscription(java.lang.String, java.lang.String, java.lang.String, s7.h, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteSubscription(java.lang.String r8, java.lang.String r9, i9.e<? super d9.r0> r10) throws x4.a {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.onesignal.user.internal.backend.impl.c.b
            if (r0 == 0) goto L14
            r0 = r10
            com.onesignal.user.internal.backend.impl.c$b r0 = (com.onesignal.user.internal.backend.impl.c.b) r0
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
            com.onesignal.user.internal.backend.impl.c$b r0 = new com.onesignal.user.internal.backend.impl.c$b
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.result
            j9.a r0 = j9.a.f2417j
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.bumptech.glide.d.p0(r10)
            goto L59
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            com.bumptech.glide.d.p0(r10)
            i5.c r1 = r7._httpClient
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r3 = "apps/"
            r10.<init>(r3)
            r10.append(r8)
            java.lang.String r8 = "/subscriptions/"
            r10.append(r8)
            r10.append(r9)
            java.lang.String r8 = r10.toString()
            r4.label = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r8
            java.lang.Object r10 = i5.b.delete$default(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L59
            return r0
        L59:
            i5.a r10 = (i5.a) r10
            boolean r8 = r10.isSuccess()
            if (r8 == 0) goto L64
            d9.r0 r8 = d9.r0.f1833a
            return r8
        L64:
            x4.a r8 = new x4.a
            int r9 = r10.getStatusCode()
            java.lang.String r0 = r10.getPayload()
            java.lang.Integer r10 = r10.getRetryAfterSeconds()
            r8.<init>(r9, r0, r10)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.c.deleteSubscription(java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getIdentityFromSubscription(java.lang.String r8, java.lang.String r9, i9.e<? super java.util.Map<java.lang.String, java.lang.String>> r10) throws x4.a {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.onesignal.user.internal.backend.impl.c.C0221c
            if (r0 == 0) goto L14
            r0 = r10
            com.onesignal.user.internal.backend.impl.c$c r0 = (com.onesignal.user.internal.backend.impl.c.C0221c) r0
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
            com.onesignal.user.internal.backend.impl.c$c r0 = new com.onesignal.user.internal.backend.impl.c$c
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r4.result
            j9.a r0 = j9.a.f2417j
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.bumptech.glide.d.p0(r10)
            goto L4d
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            com.bumptech.glide.d.p0(r10)
            i5.c r1 = r7._httpClient
            java.lang.String r10 = "/subscriptions/"
            java.lang.String r3 = "/user/identity"
            java.lang.String r5 = "apps/"
            java.lang.String r8 = androidx.compose.ui.graphics.vector.a.l(r5, r8, r10, r9, r3)
            r4.label = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r8
            java.lang.Object r10 = i5.b.get$default(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L4d
            return r0
        L4d:
            i5.a r10 = (i5.a) r10
            boolean r8 = r10.isSuccess()
            if (r8 == 0) goto La6
            org.json.JSONObject r8 = new org.json.JSONObject
            java.lang.String r9 = r10.getPayload()
            kotlin.jvm.internal.s.d(r9)
            r8.<init>(r9)
            java.lang.String r9 = "identity"
            org.json.JSONObject r8 = com.onesignal.common.e.safeJSONObject(r8, r9)
            if (r8 == 0) goto La3
            java.util.Map r8 = com.onesignal.common.e.toMap(r8)
            if (r8 == 0) goto La3
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            int r10 = r8.size()
            int r10 = e9.z0.a(r10)
            r9.<init>(r10)
            java.util.Set r8 = r8.entrySet()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
        L86:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto La2
            java.lang.Object r10 = r8.next()
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.Object r0 = r10.getKey()
            java.lang.Object r10 = r10.getValue()
            java.lang.String r10 = java.lang.String.valueOf(r10)
            r9.put(r0, r10)
            goto L86
        La2:
            return r9
        La3:
            e9.q0 r8 = e9.q0.f1917j
            return r8
        La6:
            x4.a r8 = new x4.a
            int r9 = r10.getStatusCode()
            java.lang.String r0 = r10.getPayload()
            java.lang.Integer r10 = r10.getRetryAfterSeconds()
            r8.<init>(r9, r0, r10)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.c.getIdentityFromSubscription(java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object transferSubscription(java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, i9.e<? super d9.r0> r13) throws org.json.JSONException, x4.a {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.onesignal.user.internal.backend.impl.c.d
            if (r0 == 0) goto L14
            r0 = r13
            com.onesignal.user.internal.backend.impl.c$d r0 = (com.onesignal.user.internal.backend.impl.c.d) r0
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
            com.onesignal.user.internal.backend.impl.c$d r0 = new com.onesignal.user.internal.backend.impl.c$d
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
            goto L64
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            com.bumptech.glide.d.p0(r13)
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            org.json.JSONObject r11 = r1.put(r11, r12)
            java.lang.String r12 = "identity"
            org.json.JSONObject r3 = r13.put(r12, r11)
            i5.c r1 = r8._httpClient
            java.lang.String r11 = "/subscriptions/"
            java.lang.String r12 = "/owner"
            java.lang.String r13 = "apps/"
            java.lang.String r9 = androidx.compose.ui.graphics.vector.a.l(r13, r9, r11, r10, r12)
            kotlin.jvm.internal.s.d(r3)
            r5.label = r2
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            java.lang.Object r13 = i5.b.patch$default(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L64
            return r0
        L64:
            i5.a r13 = (i5.a) r13
            boolean r9 = r13.isSuccess()
            if (r9 == 0) goto L6f
            d9.r0 r9 = d9.r0.f1833a
            return r9
        L6f:
            x4.a r9 = new x4.a
            int r10 = r13.getStatusCode()
            java.lang.String r11 = r13.getPayload()
            java.lang.Integer r12 = r13.getRetryAfterSeconds()
            r9.<init>(r10, r11, r12)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.c.transferSubscription(java.lang.String, java.lang.String, java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateSubscription(java.lang.String r9, java.lang.String r10, s7.h r11, i9.e<? super u4.b> r12) throws org.json.JSONException, x4.a {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.onesignal.user.internal.backend.impl.c.e
            if (r0 == 0) goto L14
            r0 = r12
            com.onesignal.user.internal.backend.impl.c$e r0 = (com.onesignal.user.internal.backend.impl.c.e) r0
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
            com.onesignal.user.internal.backend.impl.c$e r0 = new com.onesignal.user.internal.backend.impl.c$e
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r5.result
            j9.a r0 = j9.a.f2417j
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.bumptech.glide.d.p0(r12)
            goto L6d
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            com.bumptech.glide.d.p0(r12)
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            com.onesignal.user.internal.backend.impl.b r1 = com.onesignal.user.internal.backend.impl.b.INSTANCE
            org.json.JSONObject r11 = r1.convertToJSON(r11)
            java.lang.String r1 = "subscription"
            org.json.JSONObject r3 = r12.put(r1, r11)
            i5.c r1 = r8._httpClient
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "apps/"
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r9 = "/subscriptions/"
            r11.append(r9)
            r11.append(r10)
            java.lang.String r9 = r11.toString()
            kotlin.jvm.internal.s.d(r3)
            r5.label = r2
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            java.lang.Object r12 = i5.b.patch$default(r1, r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L6d
            return r0
        L6d:
            i5.a r12 = (i5.a) r12
            boolean r9 = r12.isSuccess()
            if (r9 == 0) goto L9f
            java.lang.String r9 = r12.getPayload()
            r10 = 0
            if (r9 == 0) goto L82
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>(r9)
            goto L83
        L82:
            r11 = r10
        L83:
            if (r11 == 0) goto L8c
            java.lang.String r9 = "ryw_token"
            java.lang.String r9 = com.onesignal.common.e.safeString(r11, r9)
            goto L8d
        L8c:
            r9 = r10
        L8d:
            if (r11 == 0) goto L96
            java.lang.String r12 = "ryw_delay"
            java.lang.Long r11 = com.onesignal.common.e.safeLong(r11, r12)
            goto L97
        L96:
            r11 = r10
        L97:
            if (r9 == 0) goto L9e
            u4.b r10 = new u4.b
            r10.<init>(r9, r11)
        L9e:
            return r10
        L9f:
            x4.a r9 = new x4.a
            int r10 = r12.getStatusCode()
            java.lang.String r11 = r12.getPayload()
            java.lang.Integer r12 = r12.getRetryAfterSeconds()
            r9.<init>(r10, r11, r12)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.c.updateSubscription(java.lang.String, java.lang.String, s7.h, i9.e):java.lang.Object");
    }
}
