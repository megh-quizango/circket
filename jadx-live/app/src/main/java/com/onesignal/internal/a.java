package com.onesignal.internal;

import a8.g;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.h;
import com.onesignal.core.CoreModule;
import com.onesignal.session.SessionModule;
import com.onesignal.user.UserModule;
import d9.r0;
import e9.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k9.j;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import l5.f;
import o6.n;
import q7.c;
import s9.e;
import z4.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements t4.a, z4.b {
    private Boolean _consentGiven;
    private Boolean _consentRequired;
    private Boolean _disableGMSMissingPrompt;
    private com.onesignal.core.internal.config.a configModel;
    private boolean isInitialized;
    private final List<String> listOfModules;
    private f operationRepo;
    private final d services;
    private c sessionModel;
    private final String sdkVersion = h.INSTANCE.getSdkVersion();
    private final s5.a debug = new t5.a();
    private final Object initLock = new Object();
    private final Object loginLock = new Object();

    /* JADX INFO: renamed from: com.onesignal.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0192a extends t implements e {
        final /* synthetic */ String $externalId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0192a(String str) {
            super(2);
            this.$externalId = str;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((v7.a) obj, (com.onesignal.user.internal.properties.a) obj2);
            return r0.f1833a;
        }

        public final void invoke(v7.a identityModel, com.onesignal.user.internal.properties.a aVar) {
            s.g(identityModel, "identityModel");
            s.g(aVar, "<anonymous parameter 1>");
            identityModel.setExternalId(this.$externalId);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements s9.c {
        final /* synthetic */ l0 $currentIdentityExternalId;
        final /* synthetic */ l0 $currentIdentityOneSignalId;
        final /* synthetic */ String $externalId;
        final /* synthetic */ l0 $newIdentityOneSignalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l0 l0Var, String str, l0 l0Var2, l0 l0Var3, i9.e<? super b> eVar) {
            super(1, eVar);
            this.$newIdentityOneSignalId = l0Var;
            this.$externalId = str;
            this.$currentIdentityExternalId = l0Var2;
            this.$currentIdentityOneSignalId = l0Var3;
        }

        @Override // k9.a
        public final i9.e<r0> create(i9.e<?> eVar) {
            return a.this.new b(this.$newIdentityOneSignalId, this.$externalId, this.$currentIdentityExternalId, this.$currentIdentityOneSignalId, eVar);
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
                f fVar = a.this.operationRepo;
                s.d(fVar);
                com.onesignal.core.internal.config.a aVar2 = a.this.configModel;
                s.d(aVar2);
                w7.f fVar2 = new w7.f(aVar2.getAppId(), (String) this.$newIdentityOneSignalId.f2480j, this.$externalId, this.$currentIdentityExternalId.f2480j == null ? (String) this.$currentIdentityOneSignalId.f2480j : null);
                this.label = 1;
                obj = l5.e.enqueueAndWait$default(fVar, fVar2, false, this, 2, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                com.onesignal.debug.internal.logging.b.log(s5.c.ERROR, "Could not login user");
            }
            return r0.f1833a;
        }
    }

    public a() throws IllegalAccessException, InstantiationException {
        List<String> listI = d0.i("com.onesignal.notifications.NotificationsModule", "com.onesignal.inAppMessages.InAppMessagesModule", "com.onesignal.location.LocationModule");
        this.listOfModules = listI;
        z4.c cVar = new z4.c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CoreModule());
        arrayList.add(new SessionModule());
        arrayList.add(new UserModule());
        Iterator<String> it = listI.iterator();
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName(it.next()).newInstance();
                s.e(objNewInstance, "null cannot be cast to non-null type com.onesignal.common.modules.IModule");
                arrayList.add((y4.a) objNewInstance);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((y4.a) obj).register(cVar);
        }
        this.services = cVar.build();
    }

    private final void createAndSwitchToNewUser(boolean z10, e eVar) {
        Object next;
        String strCreateLocalId;
        String address;
        a8.f status;
        com.onesignal.debug.internal.logging.b.debug$default("createAndSwitchToNewUser()", null, 2, null);
        String strCreateLocalId2 = com.onesignal.common.d.INSTANCE.createLocalId();
        v7.a aVar = new v7.a();
        aVar.setOnesignalId(strCreateLocalId2);
        com.onesignal.user.internal.properties.a aVar2 = new com.onesignal.user.internal.properties.a();
        aVar2.setOnesignalId(strCreateLocalId2);
        if (eVar != null) {
            eVar.invoke(aVar, aVar2);
        }
        ArrayList arrayList = new ArrayList();
        a8.e subscriptionModelStore = getSubscriptionModelStore();
        s.d(subscriptionModelStore);
        Iterator<T> it = subscriptionModelStore.list().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String id = ((a8.d) next).getId();
            com.onesignal.core.internal.config.a aVar3 = this.configModel;
            s.d(aVar3);
            if (s.b(id, aVar3.getPushSubscriptionId())) {
                break;
            }
        }
        a8.d dVar = (a8.d) next;
        a8.d dVar2 = new a8.d();
        if (dVar == null || (strCreateLocalId = dVar.getId()) == null) {
            strCreateLocalId = com.onesignal.common.d.INSTANCE.createLocalId();
        }
        dVar2.setId(strCreateLocalId);
        dVar2.setType(g.PUSH);
        dVar2.setOptedIn(dVar != null ? dVar.getOptedIn() : true);
        if (dVar == null || (address = dVar.getAddress()) == null) {
            address = "";
        }
        dVar2.setAddress(address);
        if (dVar == null || (status = dVar.getStatus()) == null) {
            status = a8.f.NO_PERMISSION;
        }
        dVar2.setStatus(status);
        dVar2.setSdk(h.INSTANCE.getSdkVersion());
        String RELEASE = Build.VERSION.RELEASE;
        s.f(RELEASE, "RELEASE");
        dVar2.setDeviceOS(RELEASE);
        String carrierName = com.onesignal.common.c.INSTANCE.getCarrierName(((c5.f) this.services.getService(c5.f.class)).getAppContext());
        if (carrierName == null) {
            carrierName = "";
        }
        dVar2.setCarrier(carrierName);
        String appVersion = AndroidUtils.INSTANCE.getAppVersion(((c5.f) this.services.getService(c5.f.class)).getAppContext());
        dVar2.setAppVersion(appVersion != null ? appVersion : "");
        com.onesignal.core.internal.config.a aVar4 = this.configModel;
        s.d(aVar4);
        aVar4.setPushSubscriptionId(dVar2.getId());
        arrayList.add(dVar2);
        a8.e subscriptionModelStore2 = getSubscriptionModelStore();
        s.d(subscriptionModelStore2);
        subscriptionModelStore2.clear("NO_PROPOGATE");
        v7.b identityModelStore = getIdentityModelStore();
        s.d(identityModelStore);
        com.onesignal.common.modeling.e.replace$default(identityModelStore, aVar, null, 2, null);
        com.onesignal.user.internal.properties.b propertiesModelStore = getPropertiesModelStore();
        s.d(propertiesModelStore);
        com.onesignal.common.modeling.e.replace$default(propertiesModelStore, aVar2, null, 2, null);
        if (z10) {
            a8.e subscriptionModelStore3 = getSubscriptionModelStore();
            s.d(subscriptionModelStore3);
            subscriptionModelStore3.replaceAll(arrayList, "NO_PROPOGATE");
        } else {
            a8.e subscriptionModelStore4 = getSubscriptionModelStore();
            s.d(subscriptionModelStore4);
            com.onesignal.common.modeling.b.replaceAll$default(subscriptionModelStore4, arrayList, null, 2, null);
        }
    }

    public static /* synthetic */ void createAndSwitchToNewUser$default(a aVar, boolean z10, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            eVar = null;
        }
        aVar.createAndSwitchToNewUser(z10, eVar);
    }

    private final v7.b getIdentityModelStore() {
        return (v7.b) this.services.getService(v7.b.class);
    }

    private final String getLegacyAppId() {
        return o5.a.getString$default(getPreferencesService(), "OneSignal", "GT_APP_ID", null, 4, null);
    }

    private final o5.b getPreferencesService() {
        return (o5.b) this.services.getService(o5.b.class);
    }

    private final com.onesignal.user.internal.properties.b getPropertiesModelStore() {
        return (com.onesignal.user.internal.properties.b) this.services.getService(com.onesignal.user.internal.properties.b.class);
    }

    private final a8.e getSubscriptionModelStore() {
        return (a8.e) this.services.getService(a8.e.class);
    }

    @Override // z4.b
    public <T> List<T> getAllServices(Class<T> c) {
        s.g(c, "c");
        return this.services.getAllServices(c);
    }

    public boolean getConsentGiven() {
        Boolean consentGiven;
        com.onesignal.core.internal.config.a aVar = this.configModel;
        return (aVar == null || (consentGiven = aVar.getConsentGiven()) == null) ? s.b(this._consentGiven, Boolean.TRUE) : consentGiven.booleanValue();
    }

    public boolean getConsentRequired() {
        Boolean consentRequired;
        com.onesignal.core.internal.config.a aVar = this.configModel;
        return (aVar == null || (consentRequired = aVar.getConsentRequired()) == null) ? s.b(this._consentRequired, Boolean.TRUE) : consentRequired.booleanValue();
    }

    @Override // t4.a
    public s5.a getDebug() {
        return this.debug;
    }

    public boolean getDisableGMSMissingPrompt() {
        com.onesignal.core.internal.config.a aVar = this.configModel;
        return aVar != null ? aVar.getDisableGMSMissingPrompt() : s.b(this._disableGMSMissingPrompt, Boolean.TRUE);
    }

    public u5.j getInAppMessages() throws Exception {
        if (isInitialized()) {
            return (u5.j) this.services.getService(u5.j.class);
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    public g6.a getLocation() throws Exception {
        if (isInitialized()) {
            return (g6.a) this.services.getService(g6.a.class);
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    public n getNotifications() throws Exception {
        if (isInitialized()) {
            return (n) this.services.getService(n.class);
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    public String getSdkVersion() {
        return this.sdkVersion;
    }

    @Override // z4.b
    public <T> T getService(Class<T> c) {
        s.g(c, "c");
        return (T) this.services.getService(c);
    }

    @Override // z4.b
    public <T> T getServiceOrNull(Class<T> c) {
        s.g(c, "c");
        return (T) this.services.getServiceOrNull(c);
    }

    public l7.a getSession() throws Exception {
        if (isInitialized()) {
            return (l7.a) this.services.getService(l7.a.class);
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    public r7.a getUser() throws Exception {
        if (isInitialized()) {
            return (r7.a) this.services.getService(r7.a.class);
        }
        throw new Exception("Must call 'initWithContext' before use");
    }

    @Override // z4.b
    public <T> boolean hasService(Class<T> c) {
        s.g(c, "c");
        return this.services.hasService(c);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0180 A[Catch: all -> 0x0042, TryCatch #0 {, blocks: (B:4:0x0034, B:6:0x003b, B:11:0x0045, B:13:0x009e, B:15:0x00ab, B:17:0x00b1, B:20:0x00b8, B:23:0x00cc, B:25:0x00d9, B:28:0x00e9, B:29:0x00f1, B:31:0x00f5, B:32:0x0102, B:34:0x0106, B:35:0x0113, B:37:0x0117, B:38:0x0128, B:40:0x0134, B:43:0x014a, B:81:0x02dd, B:44:0x016c, B:46:0x0180, B:47:0x01c8, B:49:0x01e3, B:54:0x020a, B:61:0x021c, B:64:0x0229, B:66:0x022e, B:70:0x023c, B:72:0x0245, B:75:0x0270, B:78:0x028b, B:80:0x02a5, B:71:0x0240, B:57:0x0213, B:52:0x0204), top: B:86:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c8 A[Catch: all -> 0x0042, TryCatch #0 {, blocks: (B:4:0x0034, B:6:0x003b, B:11:0x0045, B:13:0x009e, B:15:0x00ab, B:17:0x00b1, B:20:0x00b8, B:23:0x00cc, B:25:0x00d9, B:28:0x00e9, B:29:0x00f1, B:31:0x00f5, B:32:0x0102, B:34:0x0106, B:35:0x0113, B:37:0x0117, B:38:0x0128, B:40:0x0134, B:43:0x014a, B:81:0x02dd, B:44:0x016c, B:46:0x0180, B:47:0x01c8, B:49:0x01e3, B:54:0x020a, B:61:0x021c, B:64:0x0229, B:66:0x022e, B:70:0x023c, B:72:0x0245, B:75:0x0270, B:78:0x028b, B:80:0x02a5, B:71:0x0240, B:57:0x0213, B:52:0x0204), top: B:86:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x022e A[Catch: all -> 0x0042, TryCatch #0 {, blocks: (B:4:0x0034, B:6:0x003b, B:11:0x0045, B:13:0x009e, B:15:0x00ab, B:17:0x00b1, B:20:0x00b8, B:23:0x00cc, B:25:0x00d9, B:28:0x00e9, B:29:0x00f1, B:31:0x00f5, B:32:0x0102, B:34:0x0106, B:35:0x0113, B:37:0x0117, B:38:0x0128, B:40:0x0134, B:43:0x014a, B:81:0x02dd, B:44:0x016c, B:46:0x0180, B:47:0x01c8, B:49:0x01e3, B:54:0x020a, B:61:0x021c, B:64:0x0229, B:66:0x022e, B:70:0x023c, B:72:0x0245, B:75:0x0270, B:78:0x028b, B:80:0x02a5, B:71:0x0240, B:57:0x0213, B:52:0x0204), top: B:86:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0240 A[Catch: all -> 0x0042, TryCatch #0 {, blocks: (B:4:0x0034, B:6:0x003b, B:11:0x0045, B:13:0x009e, B:15:0x00ab, B:17:0x00b1, B:20:0x00b8, B:23:0x00cc, B:25:0x00d9, B:28:0x00e9, B:29:0x00f1, B:31:0x00f5, B:32:0x0102, B:34:0x0106, B:35:0x0113, B:37:0x0117, B:38:0x0128, B:40:0x0134, B:43:0x014a, B:81:0x02dd, B:44:0x016c, B:46:0x0180, B:47:0x01c8, B:49:0x01e3, B:54:0x020a, B:61:0x021c, B:64:0x0229, B:66:0x022e, B:70:0x023c, B:72:0x0245, B:75:0x0270, B:78:0x028b, B:80:0x02a5, B:71:0x0240, B:57:0x0213, B:52:0x0204), top: B:86:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0289  */
    @Override // t4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean initWithContext(android.content.Context r18, java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.internal.a.initWithContext(android.content.Context, java.lang.String):boolean");
    }

    public boolean isInitialized() {
        return this.isInitialized;
    }

    public void login(String externalId) {
        s.g(externalId, "externalId");
        login(externalId, null);
    }

    public void logout() throws Exception {
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "logout()");
        if (!isInitialized()) {
            throw new Exception("Must call 'initWithContext' before 'logout'");
        }
        synchronized (this.loginLock) {
            v7.b identityModelStore = getIdentityModelStore();
            s.d(identityModelStore);
            if (((v7.a) identityModelStore.getModel()).getExternalId() == null) {
                return;
            }
            createAndSwitchToNewUser$default(this, false, null, 3, null);
            f fVar = this.operationRepo;
            s.d(fVar);
            com.onesignal.core.internal.config.a aVar = this.configModel;
            s.d(aVar);
            String appId = aVar.getAppId();
            v7.b identityModelStore2 = getIdentityModelStore();
            s.d(identityModelStore2);
            String onesignalId = ((v7.a) identityModelStore2.getModel()).getOnesignalId();
            v7.b identityModelStore3 = getIdentityModelStore();
            s.d(identityModelStore3);
            l5.e.enqueue$default(fVar, new w7.f(appId, onesignalId, ((v7.a) identityModelStore3.getModel()).getExternalId(), null, 8, null), false, 2, null);
        }
    }

    public void setConsentGiven(boolean z10) {
        f fVar;
        Boolean bool = this._consentGiven;
        this._consentGiven = Boolean.valueOf(z10);
        com.onesignal.core.internal.config.a aVar = this.configModel;
        if (aVar != null) {
            aVar.setConsentGiven(Boolean.valueOf(z10));
        }
        if (s.b(bool, Boolean.valueOf(z10)) || !z10 || (fVar = this.operationRepo) == null) {
            return;
        }
        fVar.forceExecuteOperations();
    }

    public void setConsentRequired(boolean z10) {
        this._consentRequired = Boolean.valueOf(z10);
        com.onesignal.core.internal.config.a aVar = this.configModel;
        if (aVar == null) {
            return;
        }
        aVar.setConsentRequired(Boolean.valueOf(z10));
    }

    public void setDisableGMSMissingPrompt(boolean z10) {
        this._disableGMSMissingPrompt = Boolean.valueOf(z10);
        com.onesignal.core.internal.config.a aVar = this.configModel;
        if (aVar == null) {
            return;
        }
        aVar.setDisableGMSMissingPrompt(z10);
    }

    public void setInitialized(boolean z10) {
        this.isInitialized = z10;
    }

    @Override // t4.a
    public void login(String externalId, String str) throws Exception {
        s.g(externalId, "externalId");
        com.onesignal.debug.internal.logging.b.log(s5.c.DEBUG, "login(externalId: " + externalId + ", jwtBearerToken: " + str + ')');
        if (isInitialized()) {
            l0 l0Var = new l0();
            l0 l0Var2 = new l0();
            l0 l0Var3 = new l0();
            l0Var3.f2480j = "";
            synchronized (this.loginLock) {
                v7.b identityModelStore = getIdentityModelStore();
                s.d(identityModelStore);
                l0Var.f2480j = ((v7.a) identityModelStore.getModel()).getExternalId();
                v7.b identityModelStore2 = getIdentityModelStore();
                s.d(identityModelStore2);
                l0Var2.f2480j = ((v7.a) identityModelStore2.getModel()).getOnesignalId();
                if (s.b(l0Var.f2480j, externalId)) {
                    return;
                }
                createAndSwitchToNewUser$default(this, false, new C0192a(externalId), 1, null);
                v7.b identityModelStore3 = getIdentityModelStore();
                s.d(identityModelStore3);
                l0Var3.f2480j = ((v7.a) identityModelStore3.getModel()).getOnesignalId();
                com.onesignal.common.threading.b.suspendifyOnThread$default(0, new b(l0Var3, externalId, l0Var, l0Var2, null), 1, null);
                return;
            }
        }
        throw new Exception("Must call 'initWithContext' before 'login'");
    }
}
