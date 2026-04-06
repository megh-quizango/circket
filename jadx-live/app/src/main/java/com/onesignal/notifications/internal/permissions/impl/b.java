package com.onesignal.notifications.internal.permissions.impl;

import android.app.Activity;
import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import com.onesignal.common.AndroidUtils;
import com.onesignal.notifications.R$string;
import d9.r0;
import ea.c0;
import ea.f0;
import k9.j;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements n5.e, g7.b {
    private static final String ANDROID_PERMISSION_STRING = "android.permission.POST_NOTIFICATIONS";
    public static final C0210b Companion = new C0210b(null);
    private static final String PERMISSION_TYPE = "NOTIFICATION";
    private final c5.f _application;
    private final c5.f _applicationService;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final o5.b _preferenceService;
    private final n5.f _requestPermission;
    private final c0 coroutineScope;
    private boolean enabled;
    private final com.onesignal.common.events.b events;
    private long pollingWaitInterval;
    private final com.onesignal.common.threading.c pollingWaiter;

    @ChecksSdkIntAtLeast(api = 33)
    private final boolean supportsNativePrompt;
    private final com.onesignal.common.threading.d waiter;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements s9.e {
        int label;

        public a(i9.e<? super a> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return b.this.new a(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((a) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                b bVar = b.this;
                this.label = 1;
                if (bVar.pollForPermission(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.permissions.impl.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0210b {
        public /* synthetic */ C0210b(k kVar) {
            this();
        }

        private C0210b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends t implements s9.c {
        final /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10) {
            super(1);
            this.$enabled = z10;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((g7.a) obj);
            return r0.f1833a;
        }

        public final void invoke(g7.a it) {
            s.g(it, "it");
            it.onNotificationPermissionChanged(this.$enabled);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public d(i9.e<? super d> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.pollForPermission(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends t implements s9.c {
        final /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10) {
            super(1);
            this.$enabled = z10;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((g7.a) obj);
            return r0.f1833a;
        }

        public final void invoke(g7.a it) {
            s.g(it, "it");
            it.onNotificationPermissionChanged(this.$enabled);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends j implements s9.e {
        int label;

        public f(i9.e<? super f> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return b.this.new f(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<Object> eVar) {
            return ((f) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
                return obj;
            }
            com.bumptech.glide.d.p0(obj);
            com.onesignal.common.threading.c cVar = b.this.pollingWaiter;
            this.label = 1;
            Object objWaitForWake = cVar.waitForWake(this);
            return objWaitForWake == aVar ? aVar : objWaitForWake;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class g extends k9.c {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public g(i9.e<? super g> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return b.this.prompt(false, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class h extends c5.c {
        public h() {
        }

        @Override // c5.c, c5.e
        public void onFocus(boolean z10) {
            super.onFocus(z10);
            b bVar = b.this;
            bVar.pollingWaitInterval = ((com.onesignal.core.internal.config.a) bVar._configModelStore.getModel()).getForegroundFetchNotificationPermissionInterval();
            b.this.pollingWaiter.wake();
        }

        @Override // c5.c, c5.e
        public void onUnfocused() {
            super.onUnfocused();
            b bVar = b.this;
            bVar.pollingWaitInterval = ((com.onesignal.core.internal.config.a) bVar._configModelStore.getModel()).getBackgroundFetchNotificationPermissionInterval();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class i implements n5.c {
        final /* synthetic */ Activity $activity;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class a extends c5.c {
            final /* synthetic */ b this$0;

            public a(b bVar) {
                this.this$0 = bVar;
            }

            @Override // c5.c, c5.e
            public void onFocus(boolean z10) {
                if (z10) {
                    return;
                }
                super.onFocus(false);
                this.this$0._applicationService.removeApplicationLifecycleHandler(this);
                this.this$0.permissionPromptCompleted(AndroidUtils.INSTANCE.hasPermission(b.ANDROID_PERMISSION_STRING, true, this.this$0._applicationService));
            }
        }

        public i(Activity activity) {
            this.$activity = activity;
        }

        @Override // n5.c
        public void onAccept() {
            b.this._applicationService.addApplicationLifecycleHandler(new a(b.this));
            com.onesignal.notifications.internal.permissions.impl.a.INSTANCE.show(this.$activity);
        }

        @Override // n5.c
        public void onDecline() {
            b.this.permissionPromptCompleted(false);
        }
    }

    public b(c5.f _application, n5.f _requestPermission, c5.f _applicationService, o5.b _preferenceService, com.onesignal.core.internal.config.b _configModelStore) {
        s.g(_application, "_application");
        s.g(_requestPermission, "_requestPermission");
        s.g(_applicationService, "_applicationService");
        s.g(_preferenceService, "_preferenceService");
        s.g(_configModelStore, "_configModelStore");
        this._application = _application;
        this._requestPermission = _requestPermission;
        this._applicationService = _applicationService;
        this._preferenceService = _preferenceService;
        this._configModelStore = _configModelStore;
        this.waiter = new com.onesignal.common.threading.d();
        this.pollingWaiter = new com.onesignal.common.threading.c();
        this.events = new com.onesignal.common.events.b();
        ja.c cVarB = com.bumptech.glide.d.b(f0.L("NotificationPermissionController"));
        this.coroutineScope = cVarB;
        this.enabled = notificationsEnabled();
        _requestPermission.registerAsCallback(PERMISSION_TYPE, this);
        this.pollingWaitInterval = ((com.onesignal.core.internal.config.a) _configModelStore.getModel()).getBackgroundFetchNotificationPermissionInterval();
        registerPollingLifecycleListener();
        f0.J(cVarB, null, new a(null), 3);
        this.supportsNativePrompt = Build.VERSION.SDK_INT > 32 && AndroidUtils.INSTANCE.getTargetSdkVersion(_application.getAppContext()) > 32;
    }

    private final boolean notificationsEnabled() {
        return z6.e.areNotificationsEnabled$default(z6.e.INSTANCE, this._application.getAppContext(), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void permissionPromptCompleted(boolean z10) {
        this.enabled = z10;
        this.waiter.wake(Boolean.valueOf(z10));
        this.events.fire(new c(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object pollForPermission(i9.e<? super d9.r0> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.onesignal.notifications.internal.permissions.impl.b.d
            if (r0 == 0) goto L13
            r0 = r8
            com.onesignal.notifications.internal.permissions.impl.b$d r0 = (com.onesignal.notifications.internal.permissions.impl.b.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.permissions.impl.b$d r0 = new com.onesignal.notifications.internal.permissions.impl.b$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r2 = r0.L$0
            com.onesignal.notifications.internal.permissions.impl.b r2 = (com.onesignal.notifications.internal.permissions.impl.b) r2
            com.bumptech.glide.d.p0(r8)
            goto L37
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L33:
            com.bumptech.glide.d.p0(r8)
            r2 = r7
        L37:
            boolean r8 = r2.notificationsEnabled()
            boolean r4 = r2.enabled
            if (r4 == r8) goto L4b
            r2.enabled = r8
            com.onesignal.common.events.b r4 = r2.events
            com.onesignal.notifications.internal.permissions.impl.b$e r5 = new com.onesignal.notifications.internal.permissions.impl.b$e
            r5.<init>(r8)
            r4.fire(r5)
        L4b:
            long r4 = r2.pollingWaitInterval
            com.onesignal.notifications.internal.permissions.impl.b$f r8 = new com.onesignal.notifications.internal.permissions.impl.b$f
            r6 = 0
            r8.<init>(r6)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r8 = com.bumptech.glide.d.x0(r4, r8, r0)
            if (r8 != r1) goto L37
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.permissions.impl.b.pollForPermission(i9.e):java.lang.Object");
    }

    private final void registerPollingLifecycleListener() {
        this._applicationService.addApplicationLifecycleHandler(new h());
    }

    private final boolean showFallbackAlertDialog() {
        Activity current = this._application.getCurrent();
        if (current == null) {
            return false;
        }
        n5.d dVar = n5.d.INSTANCE;
        String string = current.getString(R$string.notification_permission_name_for_title);
        s.f(string, "getString(...)");
        String string2 = current.getString(R$string.notification_permission_settings_message);
        s.f(string2, "getString(...)");
        dVar.show(current, string, string2, new i(current));
        return true;
    }

    @Override // g7.b
    public boolean getCanRequestPermission() {
        s.d(this._preferenceService.getBool("OneSignal", "USER_RESOLVED_PERMISSION_android.permission.POST_NOTIFICATIONS", Boolean.FALSE));
        return !r0.booleanValue();
    }

    @Override // g7.b, com.onesignal.common.events.d
    public boolean getHasSubscribers() {
        return this.events.getHasSubscribers();
    }

    public final boolean getSupportsNativePrompt() {
        return this.supportsNativePrompt;
    }

    @Override // n5.e
    public void onAccept() {
        permissionPromptCompleted(true);
    }

    @Override // n5.e
    public void onReject(boolean z10) {
        if (z10 ? showFallbackAlertDialog() : false) {
            return;
        }
        permissionPromptCompleted(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // g7.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object prompt(boolean r8, i9.e<? super java.lang.Boolean> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.onesignal.notifications.internal.permissions.impl.b.g
            if (r0 == 0) goto L13
            r0 = r9
            com.onesignal.notifications.internal.permissions.impl.b$g r0 = (com.onesignal.notifications.internal.permissions.impl.b.g) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.permissions.impl.b$g r0 = new com.onesignal.notifications.internal.permissions.impl.b$g
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            com.bumptech.glide.d.p0(r9)
            return r9
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            boolean r8 = r0.Z$0
            java.lang.Object r2 = r0.L$0
            com.onesignal.notifications.internal.permissions.impl.b r2 = (com.onesignal.notifications.internal.permissions.impl.b) r2
            com.bumptech.glide.d.p0(r9)
            goto L4d
        L3c:
            com.bumptech.glide.d.p0(r9)
            r0.L$0 = r7
            r0.Z$0 = r8
            r0.label = r4
            java.lang.Object r9 = ea.f0.k0(r0)
            if (r9 != r1) goto L4c
            goto L78
        L4c:
            r2 = r7
        L4d:
            boolean r9 = r2.notificationsEnabled()
            if (r9 == 0) goto L56
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L56:
            boolean r9 = r2.supportsNativePrompt
            if (r9 == 0) goto L66
            n5.f r9 = r2._requestPermission
            java.lang.String r4 = "android.permission.POST_NOTIFICATIONS"
            java.lang.Class<com.onesignal.notifications.internal.permissions.impl.b> r5 = com.onesignal.notifications.internal.permissions.impl.b.class
            java.lang.String r6 = "NOTIFICATION"
            r9.startPrompt(r8, r6, r4, r5)
            goto L6b
        L66:
            if (r8 == 0) goto L7a
            r2.showFallbackAlertDialog()
        L6b:
            com.onesignal.common.threading.d r8 = r2.waiter
            r9 = 0
            r0.L$0 = r9
            r0.label = r3
            java.lang.Object r8 = r8.waitForWake(r0)
            if (r8 != r1) goto L79
        L78:
            return r1
        L79:
            return r8
        L7a:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.permissions.impl.b.prompt(boolean, i9.e):java.lang.Object");
    }

    @Override // g7.b, com.onesignal.common.events.d
    public void subscribe(g7.a handler) {
        s.g(handler, "handler");
        this.events.subscribe(handler);
    }

    @Override // g7.b, com.onesignal.common.events.d
    public void unsubscribe(g7.a handler) {
        s.g(handler, "handler");
        this.events.subscribe(handler);
    }
}
