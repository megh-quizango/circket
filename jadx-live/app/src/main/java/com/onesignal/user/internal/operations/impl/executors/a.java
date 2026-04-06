package com.onesignal.user.internal.operations.impl.executors;

import e9.d0;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements l5.d {
    public static final C0222a Companion = new C0222a(null);
    public static final String DELETE_ALIAS = "delete-alias";
    public static final String SET_ALIAS = "set-alias";
    private final t7.a _buildUserService;
    private final s7.b _identityBackend;
    private final v7.b _identityModelStore;
    private final y7.a _newRecordState;

    /* JADX INFO: renamed from: com.onesignal.user.internal.operations.impl.executors.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0222a {
        public /* synthetic */ C0222a(kotlin.jvm.internal.k kVar) {
            this();
        }

        private C0222a() {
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
            return a.this.execute(null, this);
        }
    }

    public a(s7.b _identityBackend, v7.b _identityModelStore, t7.a _buildUserService, y7.a _newRecordState) {
        s.g(_identityBackend, "_identityBackend");
        s.g(_identityModelStore, "_identityModelStore");
        s.g(_buildUserService, "_buildUserService");
        s.g(_newRecordState, "_newRecordState");
        this._identityBackend = _identityBackend;
        this._identityModelStore = _identityModelStore;
        this._buildUserService = _buildUserService;
        this._newRecordState = _newRecordState;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x026f A[Catch: a -> 0x0040, TRY_LEAVE, TryCatch #0 {a -> 0x0040, blocks: (B:14:0x003b, B:104:0x0256, B:106:0x026f), top: B:132:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014d A[Catch: a -> 0x005a, TRY_LEAVE, TryCatch #3 {a -> 0x005a, blocks: (B:21:0x0055, B:67:0x0134, B:69:0x014d), top: B:138:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0219  */
    @Override // l5.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(java.util.List<? extends l5.g> r24, i9.e<? super l5.a> r25) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.a.execute(java.util.List, i9.e):java.lang.Object");
    }

    @Override // l5.d
    public List<String> getOperations() {
        return d0.i(SET_ALIAS, DELETE_ALIAS);
    }
}
