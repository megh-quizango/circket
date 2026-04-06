package x7;

import ba.y;
import kotlin.jvm.internal.s;
import l5.f;
import l5.g;
import w7.d;
import w7.j;
import w7.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends m5.b {
    private final com.onesignal.core.internal.config.b _configModelStore;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.onesignal.user.internal.properties.b store, f opRepo, com.onesignal.core.internal.config.b _configModelStore) {
        super(store, opRepo);
        s.g(store, "store");
        s.g(opRepo, "opRepo");
        s.g(_configModelStore, "_configModelStore");
        this._configModelStore = _configModelStore;
    }

    @Override // m5.b
    public g getReplaceOperation(com.onesignal.user.internal.properties.a model) {
        s.g(model, "model");
        return null;
    }

    @Override // m5.b
    public g getUpdateOperation(com.onesignal.user.internal.properties.a model, String path, String property, Object obj, Object obj2) {
        s.g(model, "model");
        s.g(path, "path");
        s.g(property, "property");
        if (y.s(path, "locationTimestamp", false) || y.s(path, "locationBackground", false) || y.s(path, "locationType", false) || y.s(path, "locationAccuracy", false)) {
            return null;
        }
        return y.s(path, "tags", false) ? (obj2 == null || !(obj2 instanceof String)) ? new d(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), model.getOnesignalId(), property) : new k(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), model.getOnesignalId(), property, (String) obj2) : new j(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), model.getOnesignalId(), property, obj2);
    }
}
