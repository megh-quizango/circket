package com.onesignal.user.internal.operations.impl.executors;

import android.os.Build;
import com.onesignal.common.AndroidUtils;
import e9.a1;
import e9.c0;
import e9.m0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.s;
import w7.o;
import w7.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements l5.d {
    public static final a Companion = new a(null);
    public static final String LOGIN_USER = "login-user";
    private final c5.f _application;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final h5.c _deviceService;
    private final v7.b _identityModelStore;
    private final com.onesignal.user.internal.operations.impl.executors.a _identityOperationExecutor;
    private final j5.a _languageContext;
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
            return e.this.createUser(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class c extends k9.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public c(i9.e<? super c> eVar) {
            super(eVar);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.loginUser(null, null, this);
        }
    }

    public e(com.onesignal.user.internal.operations.impl.executors.a _identityOperationExecutor, c5.f _application, h5.c _deviceService, s7.d _userBackend, v7.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, a8.e _subscriptionsModelStore, com.onesignal.core.internal.config.b _configModelStore, j5.a _languageContext) {
        s.g(_identityOperationExecutor, "_identityOperationExecutor");
        s.g(_application, "_application");
        s.g(_deviceService, "_deviceService");
        s.g(_userBackend, "_userBackend");
        s.g(_identityModelStore, "_identityModelStore");
        s.g(_propertiesModelStore, "_propertiesModelStore");
        s.g(_subscriptionsModelStore, "_subscriptionsModelStore");
        s.g(_configModelStore, "_configModelStore");
        s.g(_languageContext, "_languageContext");
        this._identityOperationExecutor = _identityOperationExecutor;
        this._application = _application;
        this._deviceService = _deviceService;
        this._userBackend = _userBackend;
        this._identityModelStore = _identityModelStore;
        this._propertiesModelStore = _propertiesModelStore;
        this._subscriptionsModelStore = _subscriptionsModelStore;
        this._configModelStore = _configModelStore;
        this._languageContext = _languageContext;
    }

    private final Map<String, s7.h> createSubscriptionsFromOperation(o oVar, Map<String, s7.h> map) {
        LinkedHashMap linkedHashMapL = a1.l(map);
        if (!linkedHashMapL.containsKey(oVar.getSubscriptionId())) {
            linkedHashMapL.put(oVar.getSubscriptionId(), new s7.h(oVar.getSubscriptionId(), null, null, null, null, null, null, null, null, null, null, null, 4094, null));
            return linkedHashMapL;
        }
        String subscriptionId = oVar.getSubscriptionId();
        String subscriptionId2 = oVar.getSubscriptionId();
        s7.h hVar = map.get(oVar.getSubscriptionId());
        s.d(hVar);
        s7.j type = hVar.getType();
        s7.h hVar2 = map.get(oVar.getSubscriptionId());
        s.d(hVar2);
        String token = hVar2.getToken();
        s7.h hVar3 = map.get(oVar.getSubscriptionId());
        s.d(hVar3);
        Boolean enabled = hVar3.getEnabled();
        s7.h hVar4 = map.get(oVar.getSubscriptionId());
        s.d(hVar4);
        Integer notificationTypes = hVar4.getNotificationTypes();
        s7.h hVar5 = map.get(oVar.getSubscriptionId());
        s.d(hVar5);
        String sdk = hVar5.getSdk();
        s7.h hVar6 = map.get(oVar.getSubscriptionId());
        s.d(hVar6);
        String deviceModel = hVar6.getDeviceModel();
        s7.h hVar7 = map.get(oVar.getSubscriptionId());
        s.d(hVar7);
        String deviceOS = hVar7.getDeviceOS();
        s7.h hVar8 = map.get(oVar.getSubscriptionId());
        s.d(hVar8);
        Boolean rooted = hVar8.getRooted();
        s7.h hVar9 = map.get(oVar.getSubscriptionId());
        s.d(hVar9);
        Integer netType = hVar9.getNetType();
        s7.h hVar10 = map.get(oVar.getSubscriptionId());
        s.d(hVar10);
        String carrier = hVar10.getCarrier();
        s7.h hVar11 = map.get(oVar.getSubscriptionId());
        s.d(hVar11);
        linkedHashMapL.put(subscriptionId, new s7.h(subscriptionId2, type, token, enabled, notificationTypes, sdk, deviceModel, deviceOS, rooted, netType, carrier, hVar11.getAppVersion()));
        return linkedHashMapL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createUser(w7.f r22, java.util.List<? extends l5.g> r23, i9.e<? super l5.a> r24) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.e.createUser(w7.f, java.util.List, i9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loginUser(w7.f r22, java.util.List<? extends l5.g> r23, i9.e<? super l5.a> r24) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.user.internal.operations.impl.executors.e.loginUser(w7.f, java.util.List, i9.e):java.lang.Object");
    }

    @Override // l5.d
    public Object execute(List<? extends l5.g> list, i9.e<? super l5.a> eVar) throws Exception {
        com.onesignal.debug.internal.logging.b.debug$default("LoginUserOperationExecutor(operation: " + list + ')', null, 2, null);
        l5.g gVar = (l5.g) m0.B(list);
        if (gVar instanceof w7.f) {
            return loginUser((w7.f) gVar, m0.A(list, 1), eVar);
        }
        throw new Exception("Unrecognized operation: " + gVar);
    }

    @Override // l5.d
    public List<String> getOperations() {
        return c0.c(LOGIN_USER);
    }

    private final Map<String, s7.h> createSubscriptionsFromOperation(w7.a aVar, Map<String, s7.h> map) {
        s7.j jVarFromDeviceType;
        LinkedHashMap linkedHashMapL = a1.l(map);
        int i10 = f.$EnumSwitchMapping$2[aVar.getType().ordinal()];
        if (i10 == 1) {
            jVarFromDeviceType = s7.j.SMS;
        } else if (i10 != 2) {
            jVarFromDeviceType = s7.j.Companion.fromDeviceType(this._deviceService.getDeviceType());
        } else {
            jVarFromDeviceType = s7.j.EMAIL;
        }
        s7.j jVar = jVarFromDeviceType;
        String subscriptionId = !com.onesignal.common.d.INSTANCE.isLocalId(aVar.getSubscriptionId()) ? aVar.getSubscriptionId() : null;
        String subscriptionId2 = aVar.getSubscriptionId();
        String address = aVar.getAddress();
        Boolean boolValueOf = Boolean.valueOf(aVar.getEnabled());
        Integer numValueOf = Integer.valueOf(aVar.getStatus().getValue());
        String sdkVersion = com.onesignal.common.h.INSTANCE.getSdkVersion();
        String str = Build.MODEL;
        String str2 = Build.VERSION.RELEASE;
        Boolean boolValueOf2 = Boolean.valueOf(com.onesignal.common.j.INSTANCE.isRooted());
        com.onesignal.common.c cVar = com.onesignal.common.c.INSTANCE;
        linkedHashMapL.put(subscriptionId2, new s7.h(subscriptionId, jVar, address, boolValueOf, numValueOf, sdkVersion, str, str2, boolValueOf2, cVar.getNetType(this._application.getAppContext()), cVar.getCarrierName(this._application.getAppContext()), AndroidUtils.INSTANCE.getAppVersion(this._application.getAppContext())));
        return linkedHashMapL;
    }

    private final Map<String, s7.h> createSubscriptionsFromOperation(p pVar, Map<String, s7.h> map) {
        LinkedHashMap linkedHashMapL = a1.l(map);
        if (linkedHashMapL.containsKey(pVar.getSubscriptionId())) {
            String subscriptionId = pVar.getSubscriptionId();
            s7.h hVar = map.get(pVar.getSubscriptionId());
            s.d(hVar);
            String id = hVar.getId();
            s7.h hVar2 = map.get(pVar.getSubscriptionId());
            s.d(hVar2);
            s7.j type = hVar2.getType();
            String address = pVar.getAddress();
            Boolean boolValueOf = Boolean.valueOf(pVar.getEnabled());
            Integer numValueOf = Integer.valueOf(pVar.getStatus().getValue());
            s7.h hVar3 = map.get(pVar.getSubscriptionId());
            s.d(hVar3);
            String sdk = hVar3.getSdk();
            s7.h hVar4 = map.get(pVar.getSubscriptionId());
            s.d(hVar4);
            String deviceModel = hVar4.getDeviceModel();
            s7.h hVar5 = map.get(pVar.getSubscriptionId());
            s.d(hVar5);
            String deviceOS = hVar5.getDeviceOS();
            s7.h hVar6 = map.get(pVar.getSubscriptionId());
            s.d(hVar6);
            Boolean rooted = hVar6.getRooted();
            s7.h hVar7 = map.get(pVar.getSubscriptionId());
            s.d(hVar7);
            Integer netType = hVar7.getNetType();
            s7.h hVar8 = map.get(pVar.getSubscriptionId());
            s.d(hVar8);
            String carrier = hVar8.getCarrier();
            s7.h hVar9 = map.get(pVar.getSubscriptionId());
            s.d(hVar9);
            linkedHashMapL.put(subscriptionId, new s7.h(id, type, address, boolValueOf, numValueOf, sdk, deviceModel, deviceOS, rooted, netType, carrier, hVar9.getAppVersion()));
        }
        return linkedHashMapL;
    }

    private final Map<String, s7.h> createSubscriptionsFromOperation(w7.c cVar, Map<String, s7.h> map) {
        LinkedHashMap linkedHashMapL = a1.l(map);
        linkedHashMapL.remove(cVar.getSubscriptionId());
        return linkedHashMapL;
    }
}
