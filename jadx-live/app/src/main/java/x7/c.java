package x7;

import a8.d;
import a8.e;
import d9.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;
import l5.f;
import l5.g;
import w7.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends m5.a {
    public static final a Companion = new a(null);
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final v7.b _identityModelStore;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final d9.q getSubscriptionEnabledAndStatus(a8.d r3) {
            /*
                r2 = this;
                java.lang.String r0 = "model"
                kotlin.jvm.internal.s.g(r3, r0)
                boolean r0 = r3.getOptedIn()
                if (r0 == 0) goto L1f
                a8.f r0 = r3.getStatus()
                a8.f r1 = a8.f.SUBSCRIBED
                if (r0 != r1) goto L1f
                java.lang.String r0 = r3.getAddress()
                int r0 = r0.length()
                if (r0 <= 0) goto L1f
                r3 = 1
                goto L2f
            L1f:
                boolean r0 = r3.getOptedIn()
                if (r0 != 0) goto L29
                a8.f r3 = a8.f.UNSUBSCRIBE
            L27:
                r1 = r3
                goto L2e
            L29:
                a8.f r3 = r3.getStatus()
                goto L27
            L2e:
                r3 = 0
            L2f:
                d9.q r0 = new d9.q
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                r0.<init>(r3, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: x7.c.a.getSubscriptionEnabledAndStatus(a8.d):d9.q");
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e store, f opRepo, v7.b _identityModelStore, com.onesignal.core.internal.config.b _configModelStore) {
        super(store, opRepo);
        s.g(store, "store");
        s.g(opRepo, "opRepo");
        s.g(_identityModelStore, "_identityModelStore");
        s.g(_configModelStore, "_configModelStore");
        this._identityModelStore = _identityModelStore;
        this._configModelStore = _configModelStore;
    }

    @Override // m5.a
    public g getAddOperation(d model) {
        s.g(model, "model");
        q subscriptionEnabledAndStatus = Companion.getSubscriptionEnabledAndStatus(model);
        return new w7.a(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), ((v7.a) this._identityModelStore.getModel()).getOnesignalId(), model.getId(), model.getType(), ((Boolean) subscriptionEnabledAndStatus.f1832j).booleanValue(), model.getAddress(), (a8.f) subscriptionEnabledAndStatus.k);
    }

    @Override // m5.a
    public g getRemoveOperation(d model) {
        s.g(model, "model");
        return new w7.c(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), ((v7.a) this._identityModelStore.getModel()).getOnesignalId(), model.getId());
    }

    @Override // m5.a
    public g getUpdateOperation(d model, String path, String property, Object obj, Object obj2) {
        s.g(model, "model");
        s.g(path, "path");
        s.g(property, "property");
        q subscriptionEnabledAndStatus = Companion.getSubscriptionEnabledAndStatus(model);
        return new p(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), ((v7.a) this._identityModelStore.getModel()).getOnesignalId(), model.getId(), model.getType(), ((Boolean) subscriptionEnabledAndStatus.f1832j).booleanValue(), model.getAddress(), (a8.f) subscriptionEnabledAndStatus.k);
    }
}
