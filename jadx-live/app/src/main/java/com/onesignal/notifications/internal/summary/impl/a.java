package com.onesignal.notifications.internal.summary.impl;

import c5.f;
import d9.r0;
import i9.e;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements k7.a {
    private final f _applicationService;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final a7.d _dataController;
    private final j7.b _notificationRestoreProcessor;
    private final b7.c _summaryNotificationDisplayer;
    private final q5.a _time;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.summary.impl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0215a extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C0215a(e<? super C0215a> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.clearNotificationOnSummaryClick(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends k9.c {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public b(e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.internalUpdateSummaryNotificationAfterChildRemoved(null, false, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends k9.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public c(e<? super c> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.restoreSummary(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class d extends k9.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public d(e<? super d> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return a.this.updatePossibleDependentSummaryOnDismiss(0, this);
        }
    }

    public a(f _applicationService, a7.d _dataController, b7.c _summaryNotificationDisplayer, com.onesignal.core.internal.config.b _configModelStore, j7.b _notificationRestoreProcessor, q5.a _time) {
        s.g(_applicationService, "_applicationService");
        s.g(_dataController, "_dataController");
        s.g(_summaryNotificationDisplayer, "_summaryNotificationDisplayer");
        s.g(_configModelStore, "_configModelStore");
        s.g(_notificationRestoreProcessor, "_notificationRestoreProcessor");
        s.g(_time, "_time");
        this._applicationService = _applicationService;
        this._dataController = _dataController;
        this._summaryNotificationDisplayer = _summaryNotificationDisplayer;
        this._configModelStore = _configModelStore;
        this._notificationRestoreProcessor = _notificationRestoreProcessor;
        this._time = _time;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (r13.updateSummaryNotification(r15, r6) == r0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object internalUpdateSummaryNotificationAfterChildRemoved(java.lang.String r13, boolean r14, i9.e<? super d9.r0> r15) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.summary.impl.a.internalUpdateSummaryNotificationAfterChildRemoved(java.lang.String, boolean, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object restoreSummary(java.lang.String r11, i9.e<? super d9.r0> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.onesignal.notifications.internal.summary.impl.a.c
            if (r0 == 0) goto L13
            r0 = r12
            com.onesignal.notifications.internal.summary.impl.a$c r0 = (com.onesignal.notifications.internal.summary.impl.a.c) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.summary.impl.a$c r0 = new com.onesignal.notifications.internal.summary.impl.a$c
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r11 = r0.L$1
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r2 = r0.L$0
            com.onesignal.notifications.internal.summary.impl.a r2 = (com.onesignal.notifications.internal.summary.impl.a) r2
            com.bumptech.glide.d.p0(r12)
            goto L5b
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            java.lang.Object r11 = r0.L$0
            com.onesignal.notifications.internal.summary.impl.a r11 = (com.onesignal.notifications.internal.summary.impl.a) r11
            com.bumptech.glide.d.p0(r12)
            goto L53
        L42:
            com.bumptech.glide.d.p0(r12)
            a7.d r12 = r10._dataController
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r12 = r12.listNotificationsForGroup(r11, r0)
            if (r12 != r1) goto L52
            goto L7a
        L52:
            r11 = r10
        L53:
            java.util.List r12 = (java.util.List) r12
            java.util.Iterator r12 = r12.iterator()
            r2 = r11
            r11 = r12
        L5b:
            r7 = r0
        L5c:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L7b
            java.lang.Object r12 = r11.next()
            r5 = r12
            a7.c r5 = (a7.c) r5
            j7.b r4 = r2._notificationRestoreProcessor
            r7.L$0 = r2
            r7.L$1 = r11
            r7.label = r3
            r6 = 0
            r8 = 2
            r9 = 0
            java.lang.Object r12 = j7.a.processNotification$default(r4, r5, r6, r7, r8, r9)
            if (r12 != r1) goto L5c
        L7a:
            return r1
        L7b:
            d9.r0 r11 = d9.r0.f1833a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.summary.impl.a.restoreSummary(java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // k7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object clearNotificationOnSummaryClick(java.lang.String r12, i9.e<? super d9.r0> r13) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.summary.impl.a.clearNotificationOnSummaryClick(java.lang.String, i9.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // k7.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updatePossibleDependentSummaryOnDismiss(int r7, i9.e<? super d9.r0> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.onesignal.notifications.internal.summary.impl.a.d
            if (r0 == 0) goto L13
            r0 = r8
            com.onesignal.notifications.internal.summary.impl.a$d r0 = (com.onesignal.notifications.internal.summary.impl.a.d) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.summary.impl.a$d r0 = new com.onesignal.notifications.internal.summary.impl.a$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            j9.a r1 = j9.a.f2417j
            int r2 = r0.label
            d9.r0 r3 = d9.r0.f1833a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            com.bumptech.glide.d.p0(r8)
            goto L5d
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$0
            com.onesignal.notifications.internal.summary.impl.a r7 = (com.onesignal.notifications.internal.summary.impl.a) r7
            com.bumptech.glide.d.p0(r8)
            goto L4d
        L3c:
            com.bumptech.glide.d.p0(r8)
            a7.d r8 = r6._dataController
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r8 = r8.getGroupId(r7, r0)
            if (r8 != r1) goto L4c
            goto L5c
        L4c:
            r7 = r6
        L4d:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L5d
            r2 = 0
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r7.internalUpdateSummaryNotificationAfterChildRemoved(r8, r5, r0)
            if (r7 != r1) goto L5d
        L5c:
            return r1
        L5d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.summary.impl.a.updatePossibleDependentSummaryOnDismiss(int, i9.e):java.lang.Object");
    }

    @Override // k7.a
    public Object updateSummaryNotificationAfterChildRemoved(String str, boolean z10, e<? super r0> eVar) {
        Object objInternalUpdateSummaryNotificationAfterChildRemoved = internalUpdateSummaryNotificationAfterChildRemoved(str, z10, eVar);
        return objInternalUpdateSummaryNotificationAfterChildRemoved == j9.a.f2417j ? objInternalUpdateSummaryNotificationAfterChildRemoved : r0.f1833a;
    }
}
