package com.onesignal.user.internal.backend.impl;

import i9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements s7.b {
    private final i5.c _httpClient;

    /* JADX INFO: renamed from: com.onesignal.user.internal.backend.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0219a extends k9.c {
        int label;
        /* synthetic */ Object result;

        public C0219a(e<? super C0219a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.deleteAlias(null, null, null, null, this);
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
            return a.this.setAlias(null, null, null, null, this);
        }
    }

    public a(i5.c _httpClient) {
        s.g(_httpClient, "_httpClient");
        this._httpClient = _httpClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object deleteAlias(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, i9.e<? super d9.r0> r12) throws x4.a {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.onesignal.user.internal.backend.impl.a.C0219a
            if (r0 == 0) goto L14
            r0 = r12
            com.onesignal.user.internal.backend.impl.a$a r0 = (com.onesignal.user.internal.backend.impl.a.C0219a) r0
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
            com.onesignal.user.internal.backend.impl.a$a r0 = new com.onesignal.user.internal.backend.impl.a$a
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r4.result
            j9.a r0 = j9.a.f2417j
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            com.bumptech.glide.d.p0(r12)
            goto L60
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            com.bumptech.glide.d.p0(r12)
            i5.c r1 = r7._httpClient
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r3 = "apps/"
            r12.<init>(r3)
            r12.append(r8)
            java.lang.String r8 = "/users/by/"
            r12.append(r8)
            r12.append(r9)
            r8 = 47
            r12.append(r8)
            java.lang.String r8 = "/identity/"
            java.lang.String r8 = androidx.compose.ui.graphics.vector.a.n(r12, r10, r8, r11)
            r4.label = r2
            r3 = 0
            r5 = 2
            r6 = 0
            r2 = r8
            java.lang.Object r12 = i5.b.delete$default(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L60
            return r0
        L60:
            i5.a r12 = (i5.a) r12
            boolean r8 = r12.isSuccess()
            if (r8 == 0) goto L6b
            d9.r0 r8 = d9.r0.f1833a
            return r8
        L6b:
            x4.a r8 = new x4.a
            int r9 = r12.getStatusCode()
            java.lang.String r10 = r12.getPayload()
            java.lang.Integer r11 = r12.getRetryAfterSeconds()
            r8.<init>(r9, r10, r11)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.a.deleteAlias(java.lang.String, java.lang.String, java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // s7.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object setAlias(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.util.Map<java.lang.String, java.lang.String> r13, i9.e<? super java.util.Map<java.lang.String, java.lang.String>> r14) throws org.json.JSONException, x4.a {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.backend.impl.a.setAlias(java.lang.String, java.lang.String, java.lang.String, java.util.Map, i9.e):java.lang.Object");
    }
}
