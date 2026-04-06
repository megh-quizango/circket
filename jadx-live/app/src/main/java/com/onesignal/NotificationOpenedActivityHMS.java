package com.onesignal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import f7.b;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import t4.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class NotificationOpenedActivityHMS extends Activity {
    public final void a() throws Throwable {
        Intent intent = getIntent();
        Context applicationContext = getApplicationContext();
        s.f(applicationContext, "getApplicationContext(...)");
        if (d.b(applicationContext)) {
            l0 l0Var = new l0();
            l0Var.f2480j = d.a().getService(b.class);
            com.onesignal.common.threading.b.suspendifyBlocking(new t4.b(l0Var, this, intent, null));
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        a();
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) throws Throwable {
        s.g(intent, "intent");
        super.onNewIntent(intent);
        a();
    }
}
