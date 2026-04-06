package com.onesignal.notifications.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.bumptech.glide.d;
import com.onesignal.common.threading.b;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class NotificationDismissReceiver extends BroadcastReceiver {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements c {
        final /* synthetic */ Context $context;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ l0 $notificationOpenedProcessor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(l0 l0Var, Context context, Intent intent, e<? super a> eVar) {
            super(1, eVar);
            this.$notificationOpenedProcessor = l0Var;
            this.$context = context;
            this.$intent = intent;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return new a(this.$notificationOpenedProcessor, this.$context, this.$intent, eVar);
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
                f7.a aVar2 = (f7.a) this.$notificationOpenedProcessor.f2480j;
                Context context = this.$context;
                Intent intent = this.$intent;
                this.label = 1;
                if (aVar2.processFromContext(context, intent, this) == aVar) {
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

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        s.g(context, "context");
        s.g(intent, "intent");
        Context applicationContext = context.getApplicationContext();
        s.f(applicationContext, "getApplicationContext(...)");
        if (t4.d.b(applicationContext)) {
            l0 l0Var = new l0();
            l0Var.f2480j = t4.d.a().getService(f7.a.class);
            b.suspendifyBlocking(new a(l0Var, context, intent, null));
        }
    }
}
