package com.onesignal.notifications.internal.registration.impl;

import com.onesignal.common.AndroidUtils;
import d9.r0;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d implements i7.b, com.onesignal.notifications.internal.registration.impl.b {
    public static final a Companion = new a(null);
    private static final int REGISTRATION_RETRY_BACKOFF_MS = 10000;
    private static final int REGISTRATION_RETRY_COUNT = 5;
    private com.onesignal.core.internal.config.b _configModelStore;
    private final h5.c _deviceService;
    private final com.onesignal.notifications.internal.registration.impl.a _upgradePrompt;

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
        int I$0;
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
            return d.this.attemptRegistration(null, 0, this);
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
            return d.this.internalRegisterForPush(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.registration.impl.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0213d extends k9.c {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C0213d(i9.e<? super C0213d> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.registerInBackground(null, this);
        }
    }

    public d(h5.c _deviceService, com.onesignal.core.internal.config.b _configModelStore, com.onesignal.notifications.internal.registration.impl.a _upgradePrompt) {
        s.g(_deviceService, "_deviceService");
        s.g(_configModelStore, "_configModelStore");
        s.g(_upgradePrompt, "_upgradePrompt");
        this._deviceService = _deviceService;
        this._configModelStore = _configModelStore;
        this._upgradePrompt = _upgradePrompt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object attemptRegistration(java.lang.String r9, int r10, i9.e<? super i7.a> r11) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.registration.impl.d.attemptRegistration(java.lang.String, int, i9.e):java.lang.Object");
    }

    public static /* synthetic */ Object fireCallback$suspendImpl(d dVar, String str, i9.e<? super r0> eVar) throws Exception {
        throw new Exception("Google has no callback mechanism for push registration!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.onesignal.notifications.internal.registration.impl.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.onesignal.notifications.internal.registration.impl.d] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object internalRegisterForPush(java.lang.String r7, i9.e<? super i7.a> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.onesignal.notifications.internal.registration.impl.d.c
            if (r0 == 0) goto L13
            r0 = r8
            com.onesignal.notifications.internal.registration.impl.d$c r0 = (com.onesignal.notifications.internal.registration.impl.d.c) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.registration.impl.d$c r0 = new com.onesignal.notifications.internal.registration.impl.d$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r3) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r7 = r0.L$0
            com.onesignal.notifications.internal.registration.impl.d r7 = (com.onesignal.notifications.internal.registration.impl.d) r7
            com.bumptech.glide.d.p0(r8)     // Catch: java.lang.Throwable -> L2f
            goto L6c
        L2f:
            r8 = move-exception
            goto L79
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            java.lang.Object r7 = r0.L$0
            com.onesignal.notifications.internal.registration.impl.d r7 = (com.onesignal.notifications.internal.registration.impl.d) r7
            com.bumptech.glide.d.p0(r8)     // Catch: java.lang.Throwable -> L2f
            goto L58
        L41:
            com.bumptech.glide.d.p0(r8)
            h5.c r8 = r6._deviceService     // Catch: java.lang.Throwable -> L5b
            boolean r8 = r8.isGMSInstalledAndEnabled()     // Catch: java.lang.Throwable -> L5b
            if (r8 == 0) goto L5e
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L5b
            r0.label = r3     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r8 = r6.registerInBackground(r7, r0)     // Catch: java.lang.Throwable -> L5b
            if (r8 != r1) goto L57
            goto L6a
        L57:
            r7 = r6
        L58:
            i7.a r8 = (i7.a) r8     // Catch: java.lang.Throwable -> L2f
            return r8
        L5b:
            r8 = move-exception
            r7 = r6
            goto L79
        L5e:
            com.onesignal.notifications.internal.registration.impl.a r7 = r6._upgradePrompt     // Catch: java.lang.Throwable -> L5b
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L5b
            r0.label = r4     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r7 = r7.showUpdateGPSDialog(r0)     // Catch: java.lang.Throwable -> L5b
            if (r7 != r1) goto L6b
        L6a:
            return r1
        L6b:
            r7 = r6
        L6c:
            java.lang.String r8 = "'Google Play services' app not installed or disabled on the device."
            com.onesignal.debug.internal.logging.b.error$default(r8, r5, r4, r5)     // Catch: java.lang.Throwable -> L2f
            i7.a r8 = new i7.a     // Catch: java.lang.Throwable -> L2f
            a8.f r0 = a8.f.OUTDATED_GOOGLE_PLAY_SERVICES_APP     // Catch: java.lang.Throwable -> L2f
            r8.<init>(r5, r0)     // Catch: java.lang.Throwable -> L2f
            return r8
        L79:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Could not register with "
            r0.<init>(r1)
            java.lang.String r7 = r7.getProviderName()
            r0.append(r7)
            java.lang.String r7 = " due to an issue with your AndroidManifest.xml or with 'Google Play services'."
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            com.onesignal.debug.internal.logging.b.error(r7, r8)
            i7.a r7 = new i7.a
            a8.f r8 = a8.f.FIREBASE_FCM_INIT_ERROR
            r7.<init>(r5, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.registration.impl.d.internalRegisterForPush(java.lang.String, i9.e):java.lang.Object");
    }

    private final boolean isValidProjectNumber(String str) {
        try {
            s.d(str);
            Float.parseFloat(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private final a8.f pushStatusFromThrowable(Throwable th) {
        String rootCauseMessage = AndroidUtils.INSTANCE.getRootCauseMessage(th);
        return th instanceof IOException ? s.b(rootCauseMessage, "SERVICE_NOT_AVAILABLE") ? a8.f.FIREBASE_FCM_ERROR_IOEXCEPTION_SERVICE_NOT_AVAILABLE : s.b(rootCauseMessage, "AUTHENTICATION_FAILED") ? a8.f.FIREBASE_FCM_ERROR_IOEXCEPTION_AUTHENTICATION_FAILED : a8.f.FIREBASE_FCM_ERROR_IOEXCEPTION_OTHER : a8.f.FIREBASE_FCM_ERROR_MISC_EXCEPTION;
    }

    public static /* synthetic */ Object registerForPush$suspendImpl(d dVar, i9.e<? super i7.a> eVar) {
        if (!((com.onesignal.core.internal.config.a) dVar._configModelStore.getModel()).isInitializedWithRemote()) {
            return new i7.a(null, a8.f.FIREBASE_FCM_INIT_ERROR);
        }
        if (!dVar._deviceService.getHasFCMLibrary()) {
            com.onesignal.debug.internal.logging.b.fatal$default("The Firebase FCM library is missing! Please make sure to include it in your project.", null, 2, null);
            return new i7.a(null, a8.f.MISSING_FIREBASE_FCM_LIBRARY);
        }
        if (!dVar.isValidProjectNumber(((com.onesignal.core.internal.config.a) dVar._configModelStore.getModel()).getGoogleProjectNumber())) {
            com.onesignal.debug.internal.logging.b.error$default("Missing Google Project number!\nPlease enter a Google Project number / Sender ID on under App Settings > Android > Configuration on the OneSignal dashboard.", null, 2, null);
            return new i7.a(null, a8.f.INVALID_FCM_SENDER_ID);
        }
        String googleProjectNumber = ((com.onesignal.core.internal.config.a) dVar._configModelStore.getModel()).getGoogleProjectNumber();
        s.d(googleProjectNumber);
        return dVar.internalRegisterForPush(googleProjectNumber, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (ea.f0.o((r10 + 1) * 10000, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007c -> B:29:0x007f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object registerInBackground(java.lang.String r10, i9.e<? super i7.a> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.onesignal.notifications.internal.registration.impl.d.C0213d
            if (r0 == 0) goto L13
            r0 = r11
            com.onesignal.notifications.internal.registration.impl.d$d r0 = (com.onesignal.notifications.internal.registration.impl.d.C0213d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.registration.impl.d$d r0 = new com.onesignal.notifications.internal.registration.impl.d$d
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            int r10 = r0.I$0
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.L$0
            com.onesignal.notifications.internal.registration.impl.d r5 = (com.onesignal.notifications.internal.registration.impl.d) r5
            com.bumptech.glide.d.p0(r11)
            goto L7f
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3c:
            int r10 = r0.I$0
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.L$0
            com.onesignal.notifications.internal.registration.impl.d r5 = (com.onesignal.notifications.internal.registration.impl.d) r5
            com.bumptech.glide.d.p0(r11)
            goto L66
        L4a:
            com.bumptech.glide.d.p0(r11)
            r11 = 0
            r2 = r9
        L4f:
            r5 = 5
            if (r11 >= r5) goto L84
            r0.L$0 = r2
            r0.L$1 = r10
            r0.I$0 = r11
            r0.label = r4
            java.lang.Object r5 = r2.attemptRegistration(r10, r11, r0)
            if (r5 != r1) goto L61
            goto L7e
        L61:
            r8 = r2
            r2 = r10
            r10 = r11
            r11 = r5
            r5 = r8
        L66:
            i7.a r11 = (i7.a) r11
            if (r11 == 0) goto L6b
            return r11
        L6b:
            int r11 = r10 + 1
            int r11 = r11 * 10000
            long r6 = (long) r11
            r0.L$0 = r5
            r0.L$1 = r2
            r0.I$0 = r10
            r0.label = r3
            java.lang.Object r11 = ea.f0.o(r6, r0)
            if (r11 != r1) goto L7f
        L7e:
            return r1
        L7f:
            int r11 = r10 + 1
            r10 = r2
            r2 = r5
            goto L4f
        L84:
            i7.a r10 = new i7.a
            r11 = 0
            a8.f r0 = a8.f.FIREBASE_FCM_INIT_ERROR
            r10.<init>(r11, r0)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.registration.impl.d.registerInBackground(java.lang.String, i9.e):java.lang.Object");
    }

    @Override // com.onesignal.notifications.internal.registration.impl.b
    public Object fireCallback(String str, i9.e<? super r0> eVar) {
        return fireCallback$suspendImpl(this, str, eVar);
    }

    public abstract String getProviderName();

    public abstract Object getToken(String str, i9.e<? super String> eVar) throws ExecutionException, InterruptedException, IOException;

    @Override // i7.b
    public Object registerForPush(i9.e<? super i7.a> eVar) {
        return registerForPush$suspendImpl(this, eVar);
    }
}
