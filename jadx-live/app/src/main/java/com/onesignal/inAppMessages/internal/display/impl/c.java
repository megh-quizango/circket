package com.onesignal.inAppMessages.internal.display.impl;

import android.app.Activity;
import ba.a0;
import d9.r0;
import ea.c0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements x5.a {
    public static final a Companion = new a(null);
    private static final int IN_APP_MESSAGE_INIT_DELAY = 200;
    private final c5.f _applicationService;
    private final v5.b _backend;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final m7.a _influenceManager;
    private final j5.a _languageContext;
    private final z5.b _lifecycle;
    private final c6.a _promptFactory;
    private final q5.a _time;
    private n lastInstance;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends k9.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public b(i9.e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.displayMessage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0180c extends k9.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C0180c(i9.e<? super C0180c> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.displayPreviewMessage(null, this);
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
            return c.this.initInAppMessage(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends k9.j implements s9.e {
        final /* synthetic */ String $base64Str;
        final /* synthetic */ com.onesignal.inAppMessages.internal.d $content;
        final /* synthetic */ Activity $currentActivity;
        final /* synthetic */ n $webViewManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(n nVar, Activity activity, String str, com.onesignal.inAppMessages.internal.d dVar, i9.e<? super e> eVar) {
            super(2, eVar);
            this.$webViewManager = nVar;
            this.$currentActivity = activity;
            this.$base64Str = str;
            this.$content = dVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new e(this.$webViewManager, this.$currentActivity, this.$base64Str, this.$content, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((e) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) throws Exception {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    n nVar = this.$webViewManager;
                    Activity activity = this.$currentActivity;
                    String base64Str = this.$base64Str;
                    s.f(base64Str, "$base64Str");
                    boolean zIsFullBleed = this.$content.isFullBleed();
                    this.label = 1;
                    if (nVar.setupWebView(activity, base64Str, zIsFullBleed, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
            } catch (Exception e) {
                if (e.getMessage() != null) {
                    String message = e.getMessage();
                    s.d(message);
                    if (a0.t(message, "No WebView installed", false)) {
                        com.onesignal.debug.internal.logging.b.error("Error setting up WebView: ", e);
                    }
                }
                throw e;
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public f(i9.e<? super f> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return c.this.showMessageContent(null, null, this);
        }
    }

    public c(c5.f _applicationService, z5.b _lifecycle, c6.a _promptFactory, v5.b _backend, m7.a _influenceManager, com.onesignal.core.internal.config.b _configModelStore, j5.a _languageContext, q5.a _time) {
        s.g(_applicationService, "_applicationService");
        s.g(_lifecycle, "_lifecycle");
        s.g(_promptFactory, "_promptFactory");
        s.g(_backend, "_backend");
        s.g(_influenceManager, "_influenceManager");
        s.g(_configModelStore, "_configModelStore");
        s.g(_languageContext, "_languageContext");
        s.g(_time, "_time");
        this._applicationService = _applicationService;
        this._lifecycle = _lifecycle;
        this._promptFactory = _promptFactory;
        this._backend = _backend;
        this._influenceManager = _influenceManager;
        this._configModelStore = _configModelStore;
        this._languageContext = _languageContext;
        this._time = _time;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object initInAppMessage(android.app.Activity r18, com.onesignal.inAppMessages.internal.a r19, com.onesignal.inAppMessages.internal.d r20, i9.e<? super d9.r0> r21) {
        /*
            r17 = this;
            r1 = r17
            r0 = r21
            boolean r2 = r0 instanceof com.onesignal.inAppMessages.internal.display.impl.c.d
            if (r2 == 0) goto L17
            r2 = r0
            com.onesignal.inAppMessages.internal.display.impl.c$d r2 = (com.onesignal.inAppMessages.internal.display.impl.c.d) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.onesignal.inAppMessages.internal.display.impl.c$d r2 = new com.onesignal.inAppMessages.internal.display.impl.c$d
            r2.<init>(r0)
        L1c:
            java.lang.Object r0 = r2.result
            j9.a r3 = j9.a.f2417j
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L37
            if (r4 != r5) goto L2f
            com.bumptech.glide.d.p0(r0)     // Catch: java.io.UnsupportedEncodingException -> L2c
            goto L9d
        L2c:
            r0 = move-exception
            goto L98
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L37:
            com.bumptech.glide.d.p0(r0)
            java.lang.String r0 = r20.getContentHtml()     // Catch: java.io.UnsupportedEncodingException -> L2c
            kotlin.jvm.internal.s.d(r0)     // Catch: java.io.UnsupportedEncodingException -> L2c
            java.lang.String r4 = "UTF-8"
            java.nio.charset.Charset r4 = java.nio.charset.Charset.forName(r4)     // Catch: java.io.UnsupportedEncodingException -> L2c
            java.lang.String r6 = "forName(...)"
            kotlin.jvm.internal.s.f(r4, r6)     // Catch: java.io.UnsupportedEncodingException -> L2c
            byte[] r0 = r0.getBytes(r4)     // Catch: java.io.UnsupportedEncodingException -> L2c
            java.lang.String r4 = "getBytes(...)"
            kotlin.jvm.internal.s.f(r0, r4)     // Catch: java.io.UnsupportedEncodingException -> L2c
            r4 = 2
            java.lang.String r9 = android.util.Base64.encodeToString(r0, r4)     // Catch: java.io.UnsupportedEncodingException -> L2c
            com.onesignal.inAppMessages.internal.display.impl.n r7 = new com.onesignal.inAppMessages.internal.display.impl.n     // Catch: java.io.UnsupportedEncodingException -> L2c
            z5.b r14 = r1._lifecycle     // Catch: java.io.UnsupportedEncodingException -> L2c
            c5.f r15 = r1._applicationService     // Catch: java.io.UnsupportedEncodingException -> L2c
            c6.a r0 = r1._promptFactory     // Catch: java.io.UnsupportedEncodingException -> L2c
            r12 = r18
            r11 = r19
            r13 = r20
            r16 = r0
            r10 = r7
            r10.<init>(r11, r12, r13, r14, r15, r16)     // Catch: java.io.UnsupportedEncodingException -> L2c
            r7 = r10
            r1.lastInstance = r7     // Catch: java.io.UnsupportedEncodingException -> L2c
            boolean r0 = r20.isFullBleed()     // Catch: java.io.UnsupportedEncodingException -> L2c
            if (r0 == 0) goto L7f
            r12 = r18
            r13 = r20
            r7.setContentSafeAreaInsets(r13, r12)     // Catch: java.io.UnsupportedEncodingException -> L2c
            goto L83
        L7f:
            r12 = r18
            r13 = r20
        L83:
            la.d r0 = ea.p0.f1961a     // Catch: java.io.UnsupportedEncodingException -> L2c
            fa.d r0 = ja.p.f2435a     // Catch: java.io.UnsupportedEncodingException -> L2c
            com.onesignal.inAppMessages.internal.display.impl.c$e r6 = new com.onesignal.inAppMessages.internal.display.impl.c$e     // Catch: java.io.UnsupportedEncodingException -> L2c
            r11 = 0
            r8 = r12
            r10 = r13
            r6.<init>(r7, r8, r9, r10, r11)     // Catch: java.io.UnsupportedEncodingException -> L2c
            r2.label = r5     // Catch: java.io.UnsupportedEncodingException -> L2c
            java.lang.Object r0 = ea.f0.j0(r0, r6, r2)     // Catch: java.io.UnsupportedEncodingException -> L2c
            if (r0 != r3) goto L9d
            return r3
        L98:
            java.lang.String r2 = "Catch on initInAppMessage: "
            com.onesignal.debug.internal.logging.b.error(r2, r0)
        L9d:
            d9.r0 r0 = d9.r0.f1833a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.c.initInAppMessage(android.app.Activity, com.onesignal.inAppMessages.internal.a, com.onesignal.inAppMessages.internal.d, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showMessageContent(com.onesignal.inAppMessages.internal.a r12, com.onesignal.inAppMessages.internal.d r13, i9.e<? super d9.r0> r14) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.c.showMessageContent(com.onesignal.inAppMessages.internal.a, com.onesignal.inAppMessages.internal.d, i9.e):java.lang.Object");
    }

    @Override // x5.a
    public void dismissCurrentInAppMessage() {
        com.onesignal.debug.internal.logging.b.debug$default("WebViewManager IAM dismissAndAwaitNextMessage lastInstance: " + this.lastInstance, null, 2, null);
        n nVar = this.lastInstance;
        if (nVar != null) {
            s.d(nVar);
            nVar.backgroundDismissAndAwaitNextMessage();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a2, code lost:
    
        if (r2.showMessageContent(r9, r10, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // x5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object displayMessage(com.onesignal.inAppMessages.internal.a r9, i9.e<? super java.lang.Boolean> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.onesignal.inAppMessages.internal.display.impl.c.b
            if (r0 == 0) goto L13
            r0 = r10
            com.onesignal.inAppMessages.internal.display.impl.c$b r0 = (com.onesignal.inAppMessages.internal.display.impl.c.b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.c$b r0 = new com.onesignal.inAppMessages.internal.display.impl.c$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            com.bumptech.glide.d.p0(r10)
            goto La5
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            java.lang.Object r9 = r0.L$1
            com.onesignal.inAppMessages.internal.a r9 = (com.onesignal.inAppMessages.internal.a) r9
            java.lang.Object r2 = r0.L$0
            com.onesignal.inAppMessages.internal.display.impl.c r2 = (com.onesignal.inAppMessages.internal.display.impl.c) r2
            com.bumptech.glide.d.p0(r10)
            goto L6a
        L3f:
            com.bumptech.glide.d.p0(r10)
            v5.b r10 = r8._backend
            com.onesignal.core.internal.config.b r2 = r8._configModelStore
            com.onesignal.common.modeling.i r2 = r2.getModel()
            com.onesignal.core.internal.config.a r2 = (com.onesignal.core.internal.config.a) r2
            java.lang.String r2 = r2.getAppId()
            java.lang.String r5 = r9.getMessageId()
            w5.a r6 = w5.a.INSTANCE
            j5.a r7 = r8._languageContext
            java.lang.String r6 = r6.variantIdForMessage(r9, r7)
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r10 = r10.getIAMData(r2, r5, r6, r0)
            if (r10 != r1) goto L69
            goto La4
        L69:
            r2 = r8
        L6a:
            v5.a r10 = (v5.a) r10
            com.onesignal.inAppMessages.internal.d r4 = r10.getContent()
            r5 = 0
            if (r4 == 0) goto La8
            com.onesignal.inAppMessages.internal.d r4 = r10.getContent()
            kotlin.jvm.internal.s.d(r4)
            java.lang.Double r4 = r4.getDisplayDuration()
            kotlin.jvm.internal.s.d(r4)
            double r6 = r4.doubleValue()
            r9.setDisplayDuration(r6)
            m7.a r4 = r2._influenceManager
            java.lang.String r6 = r9.getMessageId()
            r4.onInAppMessageDisplayed(r6)
            com.onesignal.inAppMessages.internal.d r10 = r10.getContent()
            kotlin.jvm.internal.s.d(r10)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r9 = r2.showMessageContent(r9, r10, r0)
            if (r9 != r1) goto La5
        La4:
            return r1
        La5:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        La8:
            boolean r9 = r10.getShouldRetry()
            if (r9 == 0) goto Laf
            return r5
        Laf:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.c.displayMessage(com.onesignal.inAppMessages.internal.a, i9.e):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0086, code lost:
    
        if (r2.showMessageContent(r8, r9, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // x5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object displayPreviewMessage(java.lang.String r8, i9.e<? super java.lang.Boolean> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.onesignal.inAppMessages.internal.display.impl.c.C0180c
            if (r0 == 0) goto L13
            r0 = r9
            com.onesignal.inAppMessages.internal.display.impl.c$c r0 = (com.onesignal.inAppMessages.internal.display.impl.c.C0180c) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.c$c r0 = new com.onesignal.inAppMessages.internal.display.impl.c$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            com.bumptech.glide.d.p0(r9)
            goto L89
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            java.lang.Object r8 = r0.L$1
            com.onesignal.inAppMessages.internal.a r8 = (com.onesignal.inAppMessages.internal.a) r8
            java.lang.Object r2 = r0.L$0
            com.onesignal.inAppMessages.internal.display.impl.c r2 = (com.onesignal.inAppMessages.internal.display.impl.c) r2
            com.bumptech.glide.d.p0(r9)
            goto L67
        L3e:
            com.bumptech.glide.d.p0(r9)
            com.onesignal.inAppMessages.internal.a r9 = new com.onesignal.inAppMessages.internal.a
            q5.a r2 = r7._time
            r9.<init>(r4, r2)
            v5.b r2 = r7._backend
            com.onesignal.core.internal.config.b r5 = r7._configModelStore
            com.onesignal.common.modeling.i r5 = r5.getModel()
            com.onesignal.core.internal.config.a r5 = (com.onesignal.core.internal.config.a) r5
            java.lang.String r5 = r5.getAppId()
            r0.L$0 = r7
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r8 = r2.getIAMPreviewData(r5, r8, r0)
            if (r8 != r1) goto L63
            goto L88
        L63:
            r2 = r9
            r9 = r8
            r8 = r2
            r2 = r7
        L67:
            com.onesignal.inAppMessages.internal.d r9 = (com.onesignal.inAppMessages.internal.d) r9
            if (r9 != 0) goto L6d
            r4 = 0
            goto L89
        L6d:
            java.lang.Double r5 = r9.getDisplayDuration()
            kotlin.jvm.internal.s.d(r5)
            double r5 = r5.doubleValue()
            r8.setDisplayDuration(r5)
            r5 = 0
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r8 = r2.showMessageContent(r8, r9, r0)
            if (r8 != r1) goto L89
        L88:
            return r1
        L89:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.c.displayPreviewMessage(java.lang.String, i9.e):java.lang.Object");
    }
}
