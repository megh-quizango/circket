package com.onesignal.notifications.services;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.device.messaging.ADMMessageHandlerBase;
import com.bumptech.glide.d;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class ADMMessageHandler extends ADMMessageHandlerBase {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements c {
        final /* synthetic */ String $newRegistrationId;
        final /* synthetic */ l0 $registerer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l0 l0Var, String str, e<? super a> eVar) {
            super(1, eVar);
            this.$registerer = l0Var;
            this.$newRegistrationId = str;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return new a(this.$registerer, this.$newRegistrationId, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((a) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                com.onesignal.notifications.internal.registration.impl.b bVar = (com.onesignal.notifications.internal.registration.impl.b) this.$registerer.f2480j;
                String str = this.$newRegistrationId;
                this.label = 1;
                if (bVar.fireCallback(str, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class b extends j implements c {
        final /* synthetic */ l0 $registerer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l0 l0Var, e<? super b> eVar) {
            super(1, eVar);
            this.$registerer = l0Var;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return new b(this.$registerer, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((b) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                com.onesignal.notifications.internal.registration.impl.b bVar = (com.onesignal.notifications.internal.registration.impl.b) this.$registerer.f2480j;
                this.label = 1;
                if (bVar.fireCallback(null, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    public ADMMessageHandler() {
        super("ADMMessageHandler");
    }

    public void onMessage(Intent intent) {
        s.g(intent, "intent");
        Context applicationContext = getApplicationContext();
        s.d(applicationContext);
        if (t4.d.b(applicationContext)) {
            Bundle extras = intent.getExtras();
            v6.b bVar = (v6.b) t4.d.a().getService(v6.b.class);
            s.d(extras);
            bVar.processBundleFromReceiver(applicationContext, extras);
        }
    }

    public void onRegistered(String newRegistrationId) {
        s.g(newRegistrationId, "newRegistrationId");
        com.onesignal.debug.internal.logging.b.info$default("ADM registration ID: ".concat(newRegistrationId), null, 2, null);
        l0 l0Var = new l0();
        l0Var.f2480j = t4.d.a().getService(com.onesignal.notifications.internal.registration.impl.b.class);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new a(l0Var, newRegistrationId, null), 1, null);
    }

    public void onRegistrationError(String error) {
        s.g(error, "error");
        com.onesignal.debug.internal.logging.b.error$default("ADM:onRegistrationError: ".concat(error), null, 2, null);
        if ("INVALID_SENDER".equals(error)) {
            com.onesignal.debug.internal.logging.b.error$default("Please double check that you have a matching package name (NOTE: Case Sensitive), api_key.txt, and the apk was signed with the same Keystore and Alias.", null, 2, null);
        }
        l0 l0Var = new l0();
        l0Var.f2480j = t4.d.a().getService(com.onesignal.notifications.internal.registration.impl.b.class);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new b(l0Var, null), 1, null);
    }

    public void onUnregistered(String info) {
        s.g(info, "info");
        com.onesignal.debug.internal.logging.b.info$default("ADM:onUnregistered: ".concat(info), null, 2, null);
    }
}
