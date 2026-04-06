package com.onesignal.user.internal.operations.impl.executors;

import e9.d0;
import e9.m0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.s;
import w7.o;
import w7.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements l5.d {
    public static final String CREATE_SUBSCRIPTION = "create-subscription";
    public static final a Companion = new a(null);
    public static final String DELETE_SUBSCRIPTION = "delete-subscription";
    public static final String TRANSFER_SUBSCRIPTION = "transfer-subscription";
    public static final String UPDATE_SUBSCRIPTION = "update-subscription";
    private final c5.f _applicationService;
    private final t7.a _buildUserService;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final w4.c _consistencyManager;
    private final h5.c _deviceService;
    private final y7.a _newRecordState;
    private final s7.c _subscriptionBackend;
    private final a8.e _subscriptionModelStore;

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
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public b(i9.e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return j.this.createSubscription(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends k9.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public c(i9.e<? super c> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return j.this.deleteSubscription(null, this);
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
            return j.this.transferSubscription(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class e extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public e(i9.e<? super e> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return j.this.updateSubscription(null, null, this);
        }
    }

    public j(s7.c _subscriptionBackend, h5.c _deviceService, c5.f _applicationService, a8.e _subscriptionModelStore, com.onesignal.core.internal.config.b _configModelStore, t7.a _buildUserService, y7.a _newRecordState, w4.c _consistencyManager) {
        s.g(_subscriptionBackend, "_subscriptionBackend");
        s.g(_deviceService, "_deviceService");
        s.g(_applicationService, "_applicationService");
        s.g(_subscriptionModelStore, "_subscriptionModelStore");
        s.g(_configModelStore, "_configModelStore");
        s.g(_buildUserService, "_buildUserService");
        s.g(_newRecordState, "_newRecordState");
        s.g(_consistencyManager, "_consistencyManager");
        this._subscriptionBackend = _subscriptionBackend;
        this._deviceService = _deviceService;
        this._applicationService = _applicationService;
        this._subscriptionModelStore = _subscriptionModelStore;
        this._configModelStore = _configModelStore;
        this._buildUserService = _buildUserService;
        this._newRecordState = _newRecordState;
        this._consistencyManager = _consistencyManager;
    }

    private final s7.j convert(a8.g gVar) {
        int i10 = k.$EnumSwitchMapping$1[gVar.ordinal()];
        return i10 != 1 ? i10 != 2 ? s7.j.Companion.fromDeviceType(this._deviceService.getDeviceType()) : s7.j.EMAIL : s7.j.SMS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b6, code lost:
    
        if (r0.resolveConditionsWithID(u4.a.ID, r9) == r3) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016d A[Catch: a -> 0x017e, TryCatch #0 {a -> 0x017e, blocks: (B:70:0x0169, B:72:0x016d, B:76:0x0181, B:78:0x018b, B:83:0x01a6), top: B:124:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0181 A[Catch: a -> 0x017e, TryCatch #0 {a -> 0x017e, blocks: (B:70:0x0169, B:72:0x016d, B:76:0x0181, B:78:0x018b, B:83:0x01a6), top: B:124:0x0169 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c8 A[Catch: a -> 0x0042, TryCatch #3 {a -> 0x0042, blocks: (B:15:0x003d, B:86:0x01b9, B:88:0x01c8, B:89:0x01d5, B:91:0x01eb, B:92:0x01f6), top: B:129:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01eb A[Catch: a -> 0x0042, TryCatch #3 {a -> 0x0042, blocks: (B:15:0x003d, B:86:0x01b9, B:88:0x01c8, B:89:0x01d5, B:91:0x01eb, B:92:0x01f6), top: B:129:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createSubscription(w7.a r27, java.util.List<? extends l5.g> r28, i9.e<? super l5.a> r29) {
        /*
            Method dump skipped, instruction units count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.j.createSubscription(w7.a, java.util.List, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteSubscription(w7.c r12, i9.e<? super l5.a> r13) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.j.deleteSubscription(w7.c, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object transferSubscription(w7.o r9, i9.e<? super l5.a> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.onesignal.user.internal.operations.impl.executors.j.d
            if (r0 == 0) goto L14
            r0 = r10
            com.onesignal.user.internal.operations.impl.executors.j$d r0 = (com.onesignal.user.internal.operations.impl.executors.j.d) r0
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
            com.onesignal.user.internal.operations.impl.executors.j$d r0 = new com.onesignal.user.internal.operations.impl.executors.j$d
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            j9.a r0 = j9.a.f2417j
            int r1 = r6.label
            r7 = 1
            if (r1 == 0) goto L34
            if (r1 != r7) goto L2c
            com.bumptech.glide.d.p0(r10)     // Catch: x4.a -> L29
            goto L50
        L29:
            r0 = move-exception
            r9 = r0
            goto L5e
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            com.bumptech.glide.d.p0(r10)
            s7.c r1 = r8._subscriptionBackend     // Catch: x4.a -> L29
            java.lang.String r2 = r9.getAppId()     // Catch: x4.a -> L29
            java.lang.String r3 = r9.getSubscriptionId()     // Catch: x4.a -> L29
            java.lang.String r4 = "onesignal_id"
            java.lang.String r5 = r9.getOnesignalId()     // Catch: x4.a -> L29
            r6.label = r7     // Catch: x4.a -> L29
            java.lang.Object r9 = r1.transferSubscription(r2, r3, r4, r5, r6)     // Catch: x4.a -> L29
            if (r9 != r0) goto L50
            return r0
        L50:
            l5.a r1 = new l5.a
            l5.b r2 = l5.b.SUCCESS
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L5e:
            com.onesignal.common.g r10 = com.onesignal.common.g.INSTANCE
            int r0 = r9.getStatusCode()
            com.onesignal.common.g$a r10 = r10.getResponseStatusType(r0)
            int[] r0 = com.onesignal.user.internal.operations.impl.executors.k.$EnumSwitchMapping$0
            int r10 = r10.ordinal()
            r10 = r0[r10]
            if (r10 != r7) goto L82
            l5.a r0 = new l5.a
            l5.b r1 = l5.b.FAIL_RETRY
            java.lang.Integer r4 = r9.getRetryAfterSeconds()
            r5 = 6
            r6 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            goto L90
        L82:
            l5.a r1 = new l5.a
            l5.b r2 = l5.b.FAIL_NORETRY
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = r1
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.j.transferSubscription(w7.o, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0110, code lost:
    
        if (r0.resolveConditionsWithID(u4.a.ID, r2) == r3) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e9 A[Catch: a -> 0x0056, TryCatch #1 {a -> 0x0056, blocks: (B:21:0x0051, B:30:0x00e4, B:32:0x00e9, B:35:0x0100), top: B:64:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0100 A[Catch: a -> 0x0056, TRY_LEAVE, TryCatch #1 {a -> 0x0056, blocks: (B:21:0x0051, B:30:0x00e4, B:32:0x00e9, B:35:0x0100), top: B:64:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object updateSubscription(w7.p r22, java.util.List<? extends l5.g> r23, i9.e<? super l5.a> r24) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.j.updateSubscription(w7.p, java.util.List, i9.e):java.lang.Object");
    }

    @Override // l5.d
    public Object execute(List<? extends l5.g> list, i9.e<? super l5.a> eVar) throws Exception {
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "SubscriptionOperationExecutor(operations: " + list + ')');
        l5.g gVar = (l5.g) m0.B(list);
        if (gVar instanceof w7.a) {
            return createSubscription((w7.a) gVar, list, eVar);
        }
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((l5.g) it.next()) instanceof w7.c) {
                    if (list.size() > 1) {
                        throw new Exception("Only supports one operation! Attempted operations:\n" + list);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof w7.c) {
                            arrayList.add(obj);
                        }
                    }
                    return deleteSubscription((w7.c) m0.B(arrayList), eVar);
                }
            }
        }
        if (gVar instanceof p) {
            return updateSubscription((p) gVar, list, eVar);
        }
        if (!(gVar instanceof o)) {
            throw new Exception("Unrecognized operation: " + gVar);
        }
        if (list.size() <= 1) {
            return transferSubscription((o) gVar, eVar);
        }
        throw new Exception("TransferSubscriptionOperation only supports one operation! Attempted operations:\n" + list);
    }

    @Override // l5.d
    public List<String> getOperations() {
        return d0.i(CREATE_SUBSCRIPTION, UPDATE_SUBSCRIPTION, DELETE_SUBSCRIPTION, TRANSFER_SUBSCRIPTION);
    }
}
