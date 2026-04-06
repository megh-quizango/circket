package com.onesignal.user.internal.migrations;

import d9.r0;
import ea.b1;
import ea.c0;
import ea.f0;
import ea.p0;
import k9.j;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import l5.f;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements p5.b {
    private final com.onesignal.core.internal.config.b _configModelStore;
    private final v7.b _identityModelStore;
    private final f _operationRepo;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements e {
        int label;

        public a(i9.e<? super a> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return d.this.new a(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((a) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                f fVar = d.this._operationRepo;
                this.label = 1;
                if (fVar.awaitInitialized(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            if (d.this.isInBadState()) {
                com.onesignal.debug.internal.logging.b.warn$default("User with externalId:" + ((v7.a) d.this._identityModelStore.getModel()).getExternalId() + " was in a bad state, causing it to not update on OneSignal's backend! We are recovering and replaying all unsent operations now.", null, 2, null);
                d.this.recoverByAddingBackDroppedLoginOperation();
            }
            return r0.f1833a;
        }
    }

    public d(f _operationRepo, v7.b _identityModelStore, com.onesignal.core.internal.config.b _configModelStore) {
        s.g(_operationRepo, "_operationRepo");
        s.g(_identityModelStore, "_identityModelStore");
        s.g(_configModelStore, "_configModelStore");
        this._operationRepo = _operationRepo;
        this._identityModelStore = _identityModelStore;
        this._configModelStore = _configModelStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInBadState() {
        return (((v7.a) this._identityModelStore.getModel()).getExternalId() == null || !com.onesignal.common.d.INSTANCE.isLocalId(((v7.a) this._identityModelStore.getModel()).getOnesignalId()) || this._operationRepo.containsInstanceOf(m0.a(w7.f.class))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recoverByAddingBackDroppedLoginOperation() {
        l5.e.enqueue$default(this._operationRepo, new w7.f(((com.onesignal.core.internal.config.a) this._configModelStore.getModel()).getAppId(), ((v7.a) this._identityModelStore.getModel()).getOnesignalId(), ((v7.a) this._identityModelStore.getModel()).getExternalId(), null), false, 2, null);
    }

    @Override // p5.b
    public void start() {
        la.d dVar = p0.f1961a;
        f0.J(b1.f1931j, la.c.f2573j, new a(null), 2);
    }
}
