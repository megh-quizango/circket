package com.onesignal.user.internal.operations.impl.executors;

import e9.d0;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements l5.d {
    public static final a Companion = new a(null);
    public static final String DELETE_TAG = "delete-tag";
    public static final String SET_PROPERTY = "set-property";
    public static final String SET_TAG = "set-tag";
    public static final String TRACK_PURCHASE = "track-purchase";
    public static final String TRACK_SESSION_END = "track-session-end";
    public static final String TRACK_SESSION_START = "track-session-start";
    private final t7.a _buildUserService;
    private final w4.c _consistencyManager;
    private final v7.b _identityModelStore;
    private final y7.a _newRecordState;
    private final com.onesignal.user.internal.properties.b _propertiesModelStore;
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
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public b(i9.e<? super b> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return l.this.execute(null, this);
        }
    }

    public l(s7.d _userBackend, v7.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, t7.a _buildUserService, y7.a _newRecordState, w4.c _consistencyManager) {
        s.g(_userBackend, "_userBackend");
        s.g(_identityModelStore, "_identityModelStore");
        s.g(_propertiesModelStore, "_propertiesModelStore");
        s.g(_buildUserService, "_buildUserService");
        s.g(_newRecordState, "_newRecordState");
        s.g(_consistencyManager, "_consistencyManager");
        this._userBackend = _userBackend;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._buildUserService = _buildUserService;
        this._newRecordState = _newRecordState;
        this._consistencyManager = _consistencyManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x029c, code lost:
    
        if (r2.resolveConditionsWithID(u4.a.ID, r11) == r3) goto L96;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x026f A[Catch: a -> 0x006a, TryCatch #2 {a -> 0x006a, blocks: (B:22:0x0065, B:88:0x026b, B:90:0x026f, B:94:0x0289), top: B:142:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0289 A[Catch: a -> 0x006a, TRY_LEAVE, TryCatch #2 {a -> 0x006a, blocks: (B:22:0x0065, B:88:0x026b, B:90:0x026f, B:94:0x0289), top: B:142:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b1 A[Catch: a -> 0x0048, TryCatch #0 {a -> 0x0048, blocks: (B:15:0x0043, B:97:0x029f, B:99:0x02b1, B:100:0x02b5, B:102:0x02bb, B:104:0x02c5, B:105:0x02e8, B:107:0x02ec, B:108:0x0309, B:110:0x030d), top: B:138:0x0043 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // l5.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(java.util.List<? extends l5.g> r25, i9.e<? super l5.a> r26) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.l.execute(java.util.List, i9.e):java.lang.Object");
    }

    @Override // l5.d
    public List<String> getOperations() {
        return d0.i(SET_TAG, DELETE_TAG, SET_PROPERTY, TRACK_SESSION_START, TRACK_SESSION_END, TRACK_PURCHASE);
    }
}
