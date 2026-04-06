package z7;

import c5.f;
import com.onesignal.common.d;
import kotlin.jvm.internal.s;
import l5.e;
import p5.b;
import w7.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b, q7.a {
    private final f _applicationService;
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final v7.b _identityModelStore;
    private final l5.f _operationRepo;
    private final q7.b _sessionService;

    public a(f _applicationService, q7.b _sessionService, l5.f _operationRepo, com.onesignal.core.internal.config.b _configModelStore, v7.b _identityModelStore) {
        s.g(_applicationService, "_applicationService");
        s.g(_sessionService, "_sessionService");
        s.g(_operationRepo, "_operationRepo");
        s.g(_configModelStore, "_configModelStore");
        s.g(_identityModelStore, "_identityModelStore");
        this._applicationService = _applicationService;
        this._sessionService = _sessionService;
        this._operationRepo = _operationRepo;
        this._configModelStore = _configModelStore;
        this._identityModelStore = _identityModelStore;
    }

    private final void refreshUser() {
        if (d.INSTANCE.isLocalId(((v7.a) this._identityModelStore.getModel()).getOnesignalId()) || !this._applicationService.isInForeground()) {
            return;
        }
        e.enqueue$default(this._operationRepo, new h(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), ((v7.a) this._identityModelStore.getModel()).getOnesignalId()), false, 2, null);
    }

    @Override // q7.a
    public void onSessionActive() {
    }

    @Override // q7.a
    public void onSessionEnded(long j10) {
    }

    @Override // q7.a
    public void onSessionStarted() {
        refreshUser();
    }

    @Override // p5.b
    public void start() {
        this._sessionService.subscribe(this);
    }
}
