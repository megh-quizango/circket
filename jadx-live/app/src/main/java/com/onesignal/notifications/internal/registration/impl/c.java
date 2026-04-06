package com.onesignal.notifications.internal.registration.impl;

import d9.r0;
import ea.c0;
import k9.j;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements i7.b, com.onesignal.notifications.internal.registration.impl.b {
    private final c5.f _applicationService;
    private com.onesignal.common.threading.d waiter;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public a(i9.e<? super a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.registerForPush(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements s9.e {
        final /* synthetic */ l0 $registrationId;
        Object L$0;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l0 l0Var, c cVar, i9.e<? super b> eVar) {
            super(2, eVar);
            this.$registrationId = l0Var;
            this.this$0 = cVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new b(this.$registrationId, this.this$0, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((b) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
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
                l0Var = this.$registrationId;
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

    public c(c5.f _applicationService) {
        s.g(_applicationService, "_applicationService");
        this._applicationService = _applicationService;
    }

    @Override // com.onesignal.notifications.internal.registration.impl.b
    public Object fireCallback(String str, i9.e<? super r0> eVar) {
        com.onesignal.common.threading.d dVar = this.waiter;
        if (dVar != null) {
            dVar.wake(str);
        }
        return r0.f1833a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // i7.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object registerForPush(i9.e<? super i7.a> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.onesignal.notifications.internal.registration.impl.c.a
            if (r0 == 0) goto L13
            r0 = r9
            com.onesignal.notifications.internal.registration.impl.c$a r0 = (com.onesignal.notifications.internal.registration.impl.c.a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.registration.impl.c$a r0 = new com.onesignal.notifications.internal.registration.impl.c$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            kotlin.jvm.internal.l0 r0 = (kotlin.jvm.internal.l0) r0
            com.bumptech.glide.d.p0(r9)
            goto L8e
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L35:
            com.bumptech.glide.d.p0(r9)
            com.onesignal.common.threading.d r9 = new com.onesignal.common.threading.d
            r9.<init>()
            r8.waiter = r9
            com.amazon.device.messaging.ADM r9 = new com.amazon.device.messaging.ADM
            c5.f r2 = r8._applicationService
            android.content.Context r2 = r2.getAppContext()
            r9.<init>(r2)
            kotlin.jvm.internal.l0 r2 = new kotlin.jvm.internal.l0
            r2.<init>()
            java.lang.String r6 = r9.getRegistrationId()
            r2.f2480j = r6
            if (r6 == 0) goto L78
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "ADM Already registered with ID:"
            r9.<init>(r0)
            java.lang.Object r0 = r2.f2480j
            java.lang.String r0 = (java.lang.String) r0
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            com.onesignal.debug.internal.logging.b.debug$default(r9, r5, r4, r5)
            i7.a r9 = new i7.a
            java.lang.Object r0 = r2.f2480j
            java.lang.String r0 = (java.lang.String) r0
            a8.f r1 = a8.f.SUBSCRIBED
            r9.<init>(r0, r1)
            return r9
        L78:
            r9.startRegister()
            com.onesignal.notifications.internal.registration.impl.c$b r9 = new com.onesignal.notifications.internal.registration.impl.c$b
            r9.<init>(r2, r8, r5)
            r0.L$0 = r2
            r0.label = r3
            r6 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r9 = com.bumptech.glide.d.w0(r6, r9, r0)
            if (r9 != r1) goto L8d
            return r1
        L8d:
            r0 = r2
        L8e:
            java.lang.Object r9 = r0.f2480j
            if (r9 == 0) goto Lb3
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r1 = "ADM registered with ID:"
            r9.<init>(r1)
            java.lang.Object r1 = r0.f2480j
            java.lang.String r1 = (java.lang.String) r1
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            com.onesignal.debug.internal.logging.b.error$default(r9, r5, r4, r5)
            i7.a r9 = new i7.a
            java.lang.Object r0 = r0.f2480j
            java.lang.String r0 = (java.lang.String) r0
            a8.f r1 = a8.f.SUBSCRIBED
            r9.<init>(r0, r1)
            return r9
        Lb3:
            java.lang.String r9 = "com.onesignal.ADMMessageHandler timed out, please check that your have the receiver, service, and your package name matches(NOTE: Case Sensitive) per the OneSignal instructions."
            com.onesignal.debug.internal.logging.b.error$default(r9, r5, r4, r5)
            i7.a r9 = new i7.a
            a8.f r0 = a8.f.ERROR
            r9.<init>(r5, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.registration.impl.c.registerForPush(i9.e):java.lang.Object");
    }
}
