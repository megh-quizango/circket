package com.onesignal.notifications.activities;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bumptech.glide.d;
import com.onesignal.common.AndroidUtils;
import d9.r0;
import i9.e;
import k9.j;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class NotificationOpenedActivityBase extends Activity {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends j implements c {
        int label;

        public a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return NotificationOpenedActivityBase.this.new a(eVar);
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
                f7.a aVar2 = (f7.a) t4.d.a().getService(f7.a.class);
                NotificationOpenedActivityBase notificationOpenedActivityBase = NotificationOpenedActivityBase.this;
                Intent intent = notificationOpenedActivityBase.getIntent();
                s.f(intent, "getIntent(...)");
                this.label = 1;
                if (aVar2.processFromContext(notificationOpenedActivityBase, intent, this) == aVar) {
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
    public static final class b extends t implements s9.a {
        public b() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(NotificationOpenedActivityBase this$0) {
            s.g(this$0, "this$0");
            AndroidUtils.INSTANCE.finishSafely(this$0);
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m7313invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m7313invoke() {
            NotificationOpenedActivityBase notificationOpenedActivityBase = NotificationOpenedActivityBase.this;
            notificationOpenedActivityBase.runOnUiThread(new androidx.compose.material.ripple.a(notificationOpenedActivityBase, 15));
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        processIntent$com_onesignal_notifications();
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        s.g(intent, "intent");
        super.onNewIntent(intent);
        processIntent$com_onesignal_notifications();
    }

    public void processIntent$com_onesignal_notifications() {
        Context applicationContext = getApplicationContext();
        s.f(applicationContext, "getApplicationContext(...)");
        if (t4.d.b(applicationContext)) {
            com.onesignal.common.threading.b.suspendifyOnThread$default(0, new a(null), new b(), 1, (Object) null);
        }
    }
}
