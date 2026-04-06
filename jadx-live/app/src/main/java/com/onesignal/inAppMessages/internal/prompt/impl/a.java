package com.onesignal.inAppMessages.internal.prompt.impl;

import com.google.firebase.analytics.FirebaseAnalytics;
import i9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends b {
    private final g6.a _locationManager;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.prompt.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0186a extends k9.c {
        int label;
        /* synthetic */ Object result;

        public C0186a(e<? super C0186a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.handlePrompt(this);
        }
    }

    public a(g6.a _locationManager) {
        s.g(_locationManager, "_locationManager");
        this._locationManager = _locationManager;
    }

    @Override // com.onesignal.inAppMessages.internal.prompt.impl.b
    public String getPromptKey() {
        return FirebaseAnalytics.Param.LOCATION;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.onesignal.inAppMessages.internal.prompt.impl.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handlePrompt(i9.e<? super com.onesignal.inAppMessages.internal.prompt.impl.b.a> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.onesignal.inAppMessages.internal.prompt.impl.a.C0186a
            if (r0 == 0) goto L13
            r0 = r5
            com.onesignal.inAppMessages.internal.prompt.impl.a$a r0 = (com.onesignal.inAppMessages.internal.prompt.impl.a.C0186a) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.prompt.impl.a$a r0 = new com.onesignal.inAppMessages.internal.prompt.impl.a$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            com.bumptech.glide.d.p0(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            com.bumptech.glide.d.p0(r5)
            g6.a r5 = r4._locationManager
            r0.label = r3
            java.lang.Object r5 = r5.requestPermission(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != r3) goto L48
            com.onesignal.inAppMessages.internal.prompt.impl.b$a r5 = com.onesignal.inAppMessages.internal.prompt.impl.b.a.PERMISSION_GRANTED
            return r5
        L48:
            if (r5 != 0) goto L4d
            com.onesignal.inAppMessages.internal.prompt.impl.b$a r5 = com.onesignal.inAppMessages.internal.prompt.impl.b.a.PERMISSION_DENIED
            return r5
        L4d:
            d9.o r5 = new d9.o
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.prompt.impl.a.handlePrompt(i9.e):java.lang.Object");
    }
}
