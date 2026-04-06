package com.onesignal.notifications.internal.restoration.impl;

import a7.d;
import android.service.notification.StatusBarNotification;
import c5.f;
import d9.r0;
import ea.f0;
import i9.e;
import java.util.ArrayList;
import java.util.List;
import k9.c;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements j7.b {
    public static final C0214a Companion = new C0214a(null);
    public static final int DEFAULT_TTL_IF_NOT_IN_PAYLOAD = 259200;
    private static final int DELAY_BETWEEN_NOTIFICATION_RESTORES_MS = 200;
    private final f _applicationService;
    private final s6.a _badgeCountUpdater;
    private final d _dataController;
    private final c7.b _workManager;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.restoration.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0214a {
        public /* synthetic */ C0214a(k kVar) {
            this();
        }

        private C0214a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.process(this);
        }
    }

    public a(f _applicationService, c7.b _workManager, d _dataController, s6.a _badgeCountUpdater) {
        s.g(_applicationService, "_applicationService");
        s.g(_workManager, "_workManager");
        s.g(_dataController, "_dataController");
        s.g(_badgeCountUpdater, "_badgeCountUpdater");
        this._applicationService = _applicationService;
        this._workManager = _workManager;
        this._dataController = _dataController;
        this._badgeCountUpdater = _badgeCountUpdater;
    }

    private final List<Integer> getVisibleNotifications() {
        StatusBarNotification[] activeNotifications = z6.e.INSTANCE.getActiveNotifications(this._applicationService.getAppContext());
        if (activeNotifications.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            arrayList.add(Integer.valueOf(statusBarNotification.getId()));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006d A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:13:0x002e, B:28:0x0067, B:30:0x006d, B:33:0x0082, B:20:0x0040, B:27:0x005f, B:23:0x004d), top: B:38:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j7.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object process(i9.e<? super d9.r0> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.onesignal.notifications.internal.restoration.impl.a.b
            if (r0 == 0) goto L13
            r0 = r7
            com.onesignal.notifications.internal.restoration.impl.a$b r0 = (com.onesignal.notifications.internal.restoration.impl.a.b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.restoration.impl.a$b r0 = new com.onesignal.notifications.internal.restoration.impl.a$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L44
            if (r2 == r3) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r2 = r0.L$1
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r0.L$0
            com.onesignal.notifications.internal.restoration.impl.a r3 = (com.onesignal.notifications.internal.restoration.impl.a) r3
            com.bumptech.glide.d.p0(r7)     // Catch: java.lang.Throwable -> L32
            goto L67
        L32:
            r7 = move-exception
            goto L88
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3c:
            java.lang.Object r2 = r0.L$0
            com.onesignal.notifications.internal.restoration.impl.a r2 = (com.onesignal.notifications.internal.restoration.impl.a) r2
            com.bumptech.glide.d.p0(r7)     // Catch: java.lang.Throwable -> L32
            goto L5f
        L44:
            com.bumptech.glide.d.p0(r7)
            java.lang.String r7 = "Restoring notifications"
            r2 = 0
            com.onesignal.debug.internal.logging.b.info$default(r7, r2, r4, r2)
            java.util.List r7 = r6.getVisibleNotifications()     // Catch: java.lang.Throwable -> L32
            a7.d r2 = r6._dataController     // Catch: java.lang.Throwable -> L32
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L32
            r0.label = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r7 = r2.listNotificationsForOutstanding(r7, r0)     // Catch: java.lang.Throwable -> L32
            if (r7 != r1) goto L5e
            goto L81
        L5e:
            r2 = r6
        L5f:
            java.util.List r7 = (java.util.List) r7     // Catch: java.lang.Throwable -> L32
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L32
            r3 = r2
            r2 = r7
        L67:
            boolean r7 = r2.hasNext()     // Catch: java.lang.Throwable -> L32
            if (r7 == 0) goto L82
            java.lang.Object r7 = r2.next()     // Catch: java.lang.Throwable -> L32
            a7.c r7 = (a7.c) r7     // Catch: java.lang.Throwable -> L32
            r0.L$0 = r3     // Catch: java.lang.Throwable -> L32
            r0.L$1 = r2     // Catch: java.lang.Throwable -> L32
            r0.label = r4     // Catch: java.lang.Throwable -> L32
            r5 = 200(0xc8, float:2.8E-43)
            java.lang.Object r7 = r3.processNotification(r7, r5, r0)     // Catch: java.lang.Throwable -> L32
            if (r7 != r1) goto L67
        L81:
            return r1
        L82:
            s6.a r7 = r3._badgeCountUpdater     // Catch: java.lang.Throwable -> L32
            r7.update()     // Catch: java.lang.Throwable -> L32
            goto L8d
        L88:
            java.lang.String r0 = "Error restoring notification records! "
            com.onesignal.debug.internal.logging.b.error(r0, r7)
        L8d:
            d9.r0 r7 = d9.r0.f1833a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.restoration.impl.a.process(i9.e):java.lang.Object");
    }

    @Override // j7.b
    public Object processNotification(a7.c cVar, int i10, e<? super r0> eVar) {
        Object objO;
        this._workManager.beginEnqueueingWork(this._applicationService.getAppContext(), cVar.getId(), cVar.getAndroidId(), new JSONObject(cVar.getFullData()), cVar.getCreatedAt(), true, false);
        return (i10 <= 0 || (objO = f0.o((long) i10, eVar)) != j9.a.f2417j) ? r0.f1833a : objO;
    }
}
