package com.onesignal.notifications.internal.backend.impl;

import i5.c;
import i9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements r6.a {
    private final c _httpClient;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.backend.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0201a extends k9.c {
        int label;
        /* synthetic */ Object result;

        public C0201a(e<? super C0201a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.updateNotificationAsOpened(null, null, null, null, this);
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
            return a.this.updateNotificationAsReceived(null, null, null, null, this);
        }
    }

    public a(c _httpClient) {
        s.g(_httpClient, "_httpClient");
        this._httpClient = _httpClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // r6.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateNotificationAsOpened(java.lang.String r9, java.lang.String r10, java.lang.String r11, h5.a r12, i9.e<? super d9.r0> r13) throws org.json.JSONException, x4.a {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.onesignal.notifications.internal.backend.impl.a.C0201a
            if (r0 == 0) goto L14
            r0 = r13
            com.onesignal.notifications.internal.backend.impl.a$a r0 = (com.onesignal.notifications.internal.backend.impl.a.C0201a) r0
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
            com.onesignal.notifications.internal.backend.impl.a$a r0 = new com.onesignal.notifications.internal.backend.impl.a$a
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
            goto L66
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            com.bumptech.glide.d.p0(r13)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r13 = "app_id"
            r3.put(r13, r9)
            java.lang.String r9 = "player_id"
            r3.put(r9, r11)
            java.lang.String r9 = "opened"
            r3.put(r9, r2)
            java.lang.String r9 = "device_type"
            int r11 = r12.getValue()
            r3.put(r9, r11)
            i5.c r1 = r8._httpClient
            java.lang.String r9 = "notifications/"
            java.lang.String r9 = a5.a.j(r9, r10)
            r5.label = r2
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            java.lang.Object r13 = i5.b.put$default(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L66
            return r0
        L66:
            i5.a r13 = (i5.a) r13
            boolean r9 = r13.isSuccess()
            if (r9 == 0) goto L71
            d9.r0 r9 = d9.r0.f1833a
            return r9
        L71:
            x4.a r9 = new x4.a
            int r10 = r13.getStatusCode()
            java.lang.String r11 = r13.getPayload()
            java.lang.Integer r12 = r13.getRetryAfterSeconds()
            r9.<init>(r10, r11, r12)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.backend.impl.a.updateNotificationAsOpened(java.lang.String, java.lang.String, java.lang.String, h5.a, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // r6.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateNotificationAsReceived(java.lang.String r9, java.lang.String r10, java.lang.String r11, h5.a r12, i9.e<? super d9.r0> r13) throws org.json.JSONException, x4.a {
        /*
            r8 = this;
            boolean r0 = r13 instanceof com.onesignal.notifications.internal.backend.impl.a.b
            if (r0 == 0) goto L14
            r0 = r13
            com.onesignal.notifications.internal.backend.impl.a$b r0 = (com.onesignal.notifications.internal.backend.impl.a.b) r0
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
            com.onesignal.notifications.internal.backend.impl.a$b r0 = new com.onesignal.notifications.internal.backend.impl.a$b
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
            goto L6b
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L31:
            com.bumptech.glide.d.p0(r13)
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            java.lang.String r1 = "app_id"
            org.json.JSONObject r9 = r13.put(r1, r9)
            java.lang.String r13 = "player_id"
            org.json.JSONObject r9 = r9.put(r13, r11)
            java.lang.String r11 = "device_type"
            int r12 = r12.getValue()
            org.json.JSONObject r3 = r9.put(r11, r12)
            java.lang.String r9 = "put(...)"
            kotlin.jvm.internal.s.f(r3, r9)
            i5.c r1 = r8._httpClient
            java.lang.String r9 = "notifications/"
            java.lang.String r11 = "/report_received"
            java.lang.String r9 = a5.a.k(r9, r10, r11)
            r5.label = r2
            r4 = 0
            r6 = 4
            r7 = 0
            r2 = r9
            java.lang.Object r13 = i5.b.put$default(r1, r2, r3, r4, r5, r6, r7)
            if (r13 != r0) goto L6b
            return r0
        L6b:
            i5.a r13 = (i5.a) r13
            boolean r9 = r13.isSuccess()
            if (r9 == 0) goto L76
            d9.r0 r9 = d9.r0.f1833a
            return r9
        L76:
            x4.a r9 = new x4.a
            int r10 = r13.getStatusCode()
            java.lang.String r11 = r13.getPayload()
            java.lang.Integer r12 = r13.getRetryAfterSeconds()
            r9.<init>(r10, r11, r12)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.backend.impl.a.updateNotificationAsReceived(java.lang.String, java.lang.String, java.lang.String, h5.a, i9.e):java.lang.Object");
    }
}
