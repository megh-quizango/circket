package com.onesignal.notifications.internal;

import d9.r0;
import ea.c0;
import ea.f0;
import ea.p0;
import ja.p;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import o6.n;
import o6.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements n, g7.a, c5.e {
    private final c5.f _applicationService;
    private final a7.d _notificationDataController;
    private final d7.b _notificationLifecycleService;
    private final g7.b _notificationPermissionController;
    private final j7.c _notificationRestoreWorkManager;
    private final k7.a _summaryManager;
    private boolean permission;
    private final com.onesignal.common.events.b permissionChangedNotifier;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements s9.c {
        int label;

        public a(i9.e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return h.this.new a(eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super r0> eVar) {
            return ((a) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                a7.d dVar = h.this._notificationDataController;
                this.label = 1;
                if (dVar.deleteExpiredNotifications(this) == aVar) {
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

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements s9.c {
        int label;

        public b(i9.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return h.this.new b(eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super r0> eVar) {
            return ((b) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                a7.d dVar = h.this._notificationDataController;
                this.label = 1;
                if (dVar.markAsDismissedForOutstanding(this) == aVar) {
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

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends j implements s9.c {
        final /* synthetic */ String $group;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, i9.e<? super c> eVar) {
            super(1, eVar);
            this.$group = str;
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return h.this.new c(this.$group, eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super r0> eVar) {
            return ((c) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                a7.d dVar = h.this._notificationDataController;
                String str = this.$group;
                this.label = 1;
                if (dVar.markAsDismissedForGroup(str, this) == aVar) {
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

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends j implements s9.c {
        final /* synthetic */ int $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i10, i9.e<? super d> eVar) {
            super(1, eVar);
            this.$id = i10;
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return h.this.new d(this.$id, eVar);
        }

        @Override // s9.c
        public final Object invoke(i9.e<? super r0> eVar) {
            return ((d) create(eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (r5.updatePossibleDependentSummaryOnDismiss(r1, r4) == r0) goto L17;
         */
        @Override // k9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                j9.a r0 = j9.a.f2417j
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                com.bumptech.glide.d.p0(r5)
                goto L49
            L10:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L18:
                com.bumptech.glide.d.p0(r5)
                goto L30
            L1c:
                com.bumptech.glide.d.p0(r5)
                com.onesignal.notifications.internal.h r5 = com.onesignal.notifications.internal.h.this
                a7.d r5 = com.onesignal.notifications.internal.h.access$get_notificationDataController$p(r5)
                int r1 = r4.$id
                r4.label = r3
                java.lang.Object r5 = r5.markAsDismissed(r1, r4)
                if (r5 != r0) goto L30
                goto L48
            L30:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 == 0) goto L49
                com.onesignal.notifications.internal.h r5 = com.onesignal.notifications.internal.h.this
                k7.a r5 = com.onesignal.notifications.internal.h.access$get_summaryManager$p(r5)
                int r1 = r4.$id
                r4.label = r2
                java.lang.Object r5 = r5.updatePossibleDependentSummaryOnDismiss(r1, r4)
                if (r5 != r0) goto L49
            L48:
                return r0
            L49:
                d9.r0 r5 = d9.r0.f1833a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.h.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends j implements s9.e {
        final /* synthetic */ boolean $fallbackToSettings;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z10, i9.e<? super e> eVar) {
            super(2, eVar);
            this.$fallbackToSettings = z10;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return h.this.new e(this.$fallbackToSettings, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super Boolean> eVar) {
            return ((e) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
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
            g7.b bVar = h.this._notificationPermissionController;
            boolean z10 = this.$fallbackToSettings;
            this.label = 1;
            Object objPrompt = bVar.prompt(z10, this);
            return objPrompt == aVar ? aVar : objPrompt;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class f extends t implements s9.c {
        final /* synthetic */ boolean $isEnabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z10) {
            super(1);
            this.$isEnabled = z10;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((o) obj);
            return r0.f1833a;
        }

        public final void invoke(o it) {
            s.g(it, "it");
            it.onNotificationPermissionChange(this.$isEnabled);
        }
    }

    public h(c5.f _applicationService, g7.b _notificationPermissionController, j7.c _notificationRestoreWorkManager, d7.b _notificationLifecycleService, a7.d _notificationDataController, k7.a _summaryManager) {
        s.g(_applicationService, "_applicationService");
        s.g(_notificationPermissionController, "_notificationPermissionController");
        s.g(_notificationRestoreWorkManager, "_notificationRestoreWorkManager");
        s.g(_notificationLifecycleService, "_notificationLifecycleService");
        s.g(_notificationDataController, "_notificationDataController");
        s.g(_summaryManager, "_summaryManager");
        this._applicationService = _applicationService;
        this._notificationPermissionController = _notificationPermissionController;
        this._notificationRestoreWorkManager = _notificationRestoreWorkManager;
        this._notificationLifecycleService = _notificationLifecycleService;
        this._notificationDataController = _notificationDataController;
        this._summaryManager = _summaryManager;
        this.permission = z6.e.areNotificationsEnabled$default(z6.e.INSTANCE, _applicationService.getAppContext(), null, 2, null);
        this.permissionChangedNotifier = new com.onesignal.common.events.b();
        _applicationService.addApplicationLifecycleHandler(this);
        _notificationPermissionController.subscribe(this);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new a(null), 1, null);
    }

    private final void refreshNotificationState() {
        this._notificationRestoreWorkManager.beginEnqueueingWork(this._applicationService.getAppContext(), false);
        setPermissionStatusAndFire(z6.e.areNotificationsEnabled$default(z6.e.INSTANCE, this._applicationService.getAppContext(), null, 2, null));
    }

    private final void setPermissionStatusAndFire(boolean z10) {
        boolean zMo7319getPermission = mo7319getPermission();
        setPermission(z10);
        if (zMo7319getPermission != z10) {
            this.permissionChangedNotifier.fireOnMain(new f(z10));
        }
    }

    @Override // o6.n
    /* JADX INFO: renamed from: addClickListener */
    public void mo7314addClickListener(o6.h listener) {
        s.g(listener, "listener");
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.addClickListener(handler: " + listener + ')', null, 2, null);
        this._notificationLifecycleService.addExternalClickListener(listener);
    }

    @Override // o6.n
    /* JADX INFO: renamed from: addForegroundLifecycleListener */
    public void mo7315addForegroundLifecycleListener(o6.j listener) {
        s.g(listener, "listener");
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.addForegroundLifecycleListener(listener: " + listener + ')', null, 2, null);
        this._notificationLifecycleService.addExternalForegroundLifecycleListener(listener);
    }

    @Override // o6.n
    /* JADX INFO: renamed from: addPermissionObserver */
    public void mo7316addPermissionObserver(o observer) {
        s.g(observer, "observer");
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.addPermissionObserver(observer: " + observer + ')', null, 2, null);
        this.permissionChangedNotifier.subscribe(observer);
    }

    @Override // o6.n
    /* JADX INFO: renamed from: clearAllNotifications */
    public void mo7317clearAllNotifications() {
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.clearAllNotifications()", null, 2, null);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new b(null), 1, null);
    }

    @Override // o6.n
    /* JADX INFO: renamed from: getCanRequestPermission */
    public boolean mo7318getCanRequestPermission() {
        return this._notificationPermissionController.getCanRequestPermission();
    }

    @Override // o6.n
    /* JADX INFO: renamed from: getPermission */
    public boolean mo7319getPermission() {
        return this.permission;
    }

    @Override // c5.e
    public void onFocus(boolean z10) {
        refreshNotificationState();
    }

    @Override // g7.a
    public void onNotificationPermissionChanged(boolean z10) {
        setPermissionStatusAndFire(z10);
    }

    @Override // c5.e
    public void onUnfocused() {
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removeClickListener */
    public void mo7320removeClickListener(o6.h listener) {
        s.g(listener, "listener");
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.removeClickListener(listener: " + listener + ')', null, 2, null);
        this._notificationLifecycleService.removeExternalClickListener(listener);
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removeForegroundLifecycleListener */
    public void mo7321removeForegroundLifecycleListener(o6.j listener) {
        s.g(listener, "listener");
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.removeForegroundLifecycleListener(listener: " + listener + ')', null, 2, null);
        this._notificationLifecycleService.removeExternalForegroundLifecycleListener(listener);
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removeGroupedNotifications */
    public void mo7322removeGroupedNotifications(String group) {
        s.g(group, "group");
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.removeGroupedNotifications(group: " + group + ')', null, 2, null);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new c(group, null), 1, null);
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removeNotification */
    public void mo7323removeNotification(int i10) {
        com.onesignal.debug.internal.logging.b.debug$default(a5.a.i("NotificationsManager.removeNotification(id: ", i10, ')'), null, 2, null);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new d(i10, null), 1, null);
    }

    @Override // o6.n
    /* JADX INFO: renamed from: removePermissionObserver */
    public void mo7324removePermissionObserver(o observer) {
        s.g(observer, "observer");
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.removePermissionObserver(observer: " + observer + ')', null, 2, null);
        this.permissionChangedNotifier.unsubscribe(observer);
    }

    @Override // o6.n
    public Object requestPermission(boolean z10, i9.e<? super Boolean> eVar) {
        com.onesignal.debug.internal.logging.b.debug$default("NotificationsManager.requestPermission()", null, 2, null);
        la.d dVar = p0.f1961a;
        return f0.j0(p.f2435a, new e(z10, null), eVar);
    }

    public void setPermission(boolean z10) {
        this.permission = z10;
    }
}
