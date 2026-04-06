package com.onesignal.notifications.internal.receivereceipt.impl;

import h5.c;
import i9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements h7.a {
    private final r6.a _backend;
    private final c _deviceService;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.receivereceipt.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0211a extends k9.c {
        int label;
        /* synthetic */ Object result;

        public C0211a(e<? super C0211a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.sendReceiveReceipt(null, null, null, this);
        }
    }

    public a(c _deviceService, r6.a _backend) {
        s.g(_deviceService, "_deviceService");
        s.g(_backend, "_backend");
        this._deviceService = _deviceService;
        this._backend = _backend;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // h7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object sendReceiveReceipt(java.lang.String r8, java.lang.String r9, java.lang.String r10, i9.e<? super d9.r0> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.onesignal.notifications.internal.receivereceipt.impl.a.C0211a
            if (r0 == 0) goto L14
            r0 = r11
            com.onesignal.notifications.internal.receivereceipt.impl.a$a r0 = (com.onesignal.notifications.internal.receivereceipt.impl.a.C0211a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.onesignal.notifications.internal.receivereceipt.impl.a$a r0 = new com.onesignal.notifications.internal.receivereceipt.impl.a$a
            r0.<init>(r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.result
            j9.a r0 = j9.a.f2417j
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            com.bumptech.glide.d.p0(r11)     // Catch: x4.a -> L29
            goto L6e
        L29:
            r0 = move-exception
            r8 = r0
            goto L4b
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            com.bumptech.glide.d.p0(r11)
            h5.c r11 = r7._deviceService
            h5.a r5 = r11.getDeviceType()
            r6.a r1 = r7._backend     // Catch: x4.a -> L29
            r6.label = r2     // Catch: x4.a -> L29
            r2 = r8
            r4 = r9
            r3 = r10
            java.lang.Object r8 = r1.updateNotificationAsReceived(r2, r3, r4, r5, r6)     // Catch: x4.a -> L29
            if (r8 != r0) goto L6e
            return r0
        L4b:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Receive receipt failed with statusCode: "
            r9.<init>(r10)
            int r10 = r8.getStatusCode()
            r9.append(r10)
            java.lang.String r10 = " response: "
            r9.append(r10)
            java.lang.String r8 = r8.getResponse()
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r9 = 2
            r10 = 0
            com.onesignal.debug.internal.logging.b.error$default(r8, r10, r9, r10)
        L6e:
            d9.r0 r8 = d9.r0.f1833a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.receivereceipt.impl.a.sendReceiveReceipt(java.lang.String, java.lang.String, java.lang.String, i9.e):java.lang.Object");
    }
}
