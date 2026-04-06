package com.onesignal.user.internal.operations.impl.executors;

import e9.c0;
import e9.m0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements l5.d {
    public static final a Companion = new a(null);
    public static final String REFRESH_USER = "refresh-user";
    private final t7.a _buildUserService;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final v7.b _identityModelStore;
    private final y7.a _newRecordState;
    private final com.onesignal.user.internal.properties.b _propertiesModelStore;
    private final a8.e _subscriptionsModelStore;
    private final s7.d _userBackend;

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
            return h.this.getUser(null, this);
        }
    }

    public h(s7.d _userBackend, v7.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, a8.e _subscriptionsModelStore, com.onesignal.core.internal.config.b _configModelStore, t7.a _buildUserService, y7.a _newRecordState) {
        s.g(_userBackend, "_userBackend");
        s.g(_identityModelStore, "_identityModelStore");
        s.g(_propertiesModelStore, "_propertiesModelStore");
        s.g(_subscriptionsModelStore, "_subscriptionsModelStore");
        s.g(_configModelStore, "_configModelStore");
        s.g(_buildUserService, "_buildUserService");
        s.g(_newRecordState, "_newRecordState");
        this._userBackend = _userBackend;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._subscriptionsModelStore = _subscriptionsModelStore;
        this._configModelStore = _configModelStore;
        this._buildUserService = _buildUserService;
        this._newRecordState = _newRecordState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079 A[Catch: a -> 0x0036, TryCatch #2 {a -> 0x0036, blocks: (B:12:0x0032, B:25:0x0061, B:27:0x0079, B:29:0x0087, B:30:0x0098, B:32:0x009e, B:33:0x00b0, B:35:0x00c6, B:36:0x00d1, B:38:0x00db, B:39:0x00e6, B:41:0x00f0, B:42:0x0100, B:44:0x0106, B:46:0x0112, B:47:0x0125, B:48:0x013b, B:50:0x0141, B:54:0x015f, B:56:0x016a, B:58:0x0175, B:60:0x017b, B:61:0x017d, B:64:0x0193, B:67:0x019b, B:69:0x01a6, B:73:0x01b1, B:76:0x01bb, B:79:0x01c5, B:82:0x01cf, B:86:0x01da, B:88:0x01e5, B:65:0x0196, B:66:0x0199, B:57:0x016f, B:89:0x01ea, B:91:0x01f8, B:93:0x0202, B:94:0x0205), top: B:124:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087 A[Catch: a -> 0x0036, TryCatch #2 {a -> 0x0036, blocks: (B:12:0x0032, B:25:0x0061, B:27:0x0079, B:29:0x0087, B:30:0x0098, B:32:0x009e, B:33:0x00b0, B:35:0x00c6, B:36:0x00d1, B:38:0x00db, B:39:0x00e6, B:41:0x00f0, B:42:0x0100, B:44:0x0106, B:46:0x0112, B:47:0x0125, B:48:0x013b, B:50:0x0141, B:54:0x015f, B:56:0x016a, B:58:0x0175, B:60:0x017b, B:61:0x017d, B:64:0x0193, B:67:0x019b, B:69:0x01a6, B:73:0x01b1, B:76:0x01bb, B:79:0x01c5, B:82:0x01cf, B:86:0x01da, B:88:0x01e5, B:65:0x0196, B:66:0x0199, B:57:0x016f, B:89:0x01ea, B:91:0x01f8, B:93:0x0202, B:94:0x0205), top: B:124:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUser(w7.h r18, i9.e<? super l5.a> r19) {
        /*
            Method dump skipped, instruction units count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.h.getUser(w7.h, i9.e):java.lang.Object");
    }

    @Override // l5.d
    public Object execute(List<? extends l5.g> list, i9.e<? super l5.a> eVar) throws Exception {
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "RefreshUserOperationExecutor(operation: " + list + ')');
        if (list == null || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (!(((l5.g) it.next()) instanceof w7.h)) {
                    throw new Exception("Unrecognized operation(s)! Attempted operations:\n" + list);
                }
            }
        }
        l5.g gVar = (l5.g) m0.B(list);
        if (gVar instanceof w7.h) {
            return getUser((w7.h) gVar, eVar);
        }
        throw new Exception("Unrecognized operation: " + gVar);
    }

    @Override // l5.d
    public List<String> getOperations() {
        return c0.c(REFRESH_USER);
    }
}
