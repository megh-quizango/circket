package com.onesignal.notifications.internal.registration.impl;

import d9.r0;
import ea.c0;
import k9.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements i7.b, com.onesignal.notifications.internal.registration.impl.b {
    public static final a Companion = new a(null);
    private static final String HMS_CLIENT_APP_ID = "client/app_id";
    private final c5.f _applicationService;
    private final h5.c _deviceService;
    private com.onesignal.common.threading.d waiter;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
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
            return f.this.getHMSTokenTask(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends j implements s9.e {
        final /* synthetic */ l0 $pushToken;
        Object L$0;
        int label;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(l0 l0Var, f fVar, i9.e<? super c> eVar) {
            super(2, eVar);
            this.$pushToken = l0Var;
            this.this$0 = fVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new c(this.$pushToken, this.this$0, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((c) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            l0 l0Var;
            String str;
            l0 l0Var2;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                l0Var = this.$pushToken;
                com.onesignal.common.threading.d dVar = this.this$0.waiter;
                if (dVar == null) {
                    str = null;
                    l0Var.f2480j = str;
                    return r0.f1833a;
                }
                this.L$0 = l0Var;
                this.label = 1;
                Object objWaitForWake = dVar.waitForWake(this);
                if (objWaitForWake == aVar) {
                    return aVar;
                }
                l0Var2 = l0Var;
                obj = objWaitForWake;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l0Var2 = (l0) this.L$0;
                com.bumptech.glide.d.p0(obj);
            }
            l0 l0Var3 = l0Var2;
            str = (String) obj;
            l0Var = l0Var3;
            l0Var.f2480j = str;
            return r0.f1833a;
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
            return f.this.registerForPush(this);
        }
    }

    public f(h5.c _deviceService, c5.f _applicationService) {
        s.g(_deviceService, "_deviceService");
        s.g(_applicationService, "_applicationService");
        this._deviceService = _deviceService;
        this._applicationService = _applicationService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getHMSTokenTask(android.content.Context r9, i9.e<? super i7.a> r10) throws com.huawei.hms.common.ApiException {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.registration.impl.f.getHMSTokenTask(android.content.Context, i9.e):java.lang.Object");
    }

    @Override // com.onesignal.notifications.internal.registration.impl.b
    public Object fireCallback(String str, i9.e<? super r0> eVar) {
        com.onesignal.common.threading.d dVar = this.waiter;
        if (dVar != null) {
            dVar.wake(str);
        }
        return r0.f1833a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.huawei.hms.common.ApiException */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // i7.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object registerForPush(i9.e<? super i7.a> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.onesignal.notifications.internal.registration.impl.f.d
            if (r0 == 0) goto L13
            r0 = r5
            com.onesignal.notifications.internal.registration.impl.f$d r0 = (com.onesignal.notifications.internal.registration.impl.f.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.registration.impl.f$d r0 = new com.onesignal.notifications.internal.registration.impl.f$d
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.bumptech.glide.d.p0(r5)     // Catch: com.huawei.hms.common.ApiException -> L27
            goto L43
        L27:
            r5 = move-exception
            goto L46
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            com.bumptech.glide.d.p0(r5)
            c5.f r5 = r4._applicationService     // Catch: com.huawei.hms.common.ApiException -> L27
            android.content.Context r5 = r5.getAppContext()     // Catch: com.huawei.hms.common.ApiException -> L27
            r0.label = r3     // Catch: com.huawei.hms.common.ApiException -> L27
            java.lang.Object r5 = r4.getHMSTokenTask(r5, r0)     // Catch: com.huawei.hms.common.ApiException -> L27
            if (r5 != r1) goto L43
            return r1
        L43:
            i7.a r5 = (i7.a) r5     // Catch: com.huawei.hms.common.ApiException -> L27
            goto L63
        L46:
            java.lang.String r0 = "HMS ApiException getting Huawei push token!"
            r1 = r5
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.onesignal.debug.internal.logging.b.error(r0, r1)
            int r5 = r5.getStatusCode()
            r0 = 907135000(0x3611c818, float:2.1723154E-6)
            if (r5 != r0) goto L5a
            a8.f r5 = a8.f.HMS_ARGUMENTS_INVALID
            goto L5c
        L5a:
            a8.f r5 = a8.f.HMS_API_EXCEPTION_OTHER
        L5c:
            i7.a r0 = new i7.a
            r1 = 0
            r0.<init>(r1, r5)
            r5 = r0
        L63:
            kotlin.jvm.internal.s.d(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.registration.impl.f.registerForPush(i9.e):java.lang.Object");
    }
}
