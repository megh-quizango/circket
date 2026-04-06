package com.onesignal.notifications.bridges;

import android.content.Context;
import android.os.Bundle;
import com.bumptech.glide.d;
import com.huawei.hms.push.RemoteMessage;
import com.onesignal.common.f;
import com.onesignal.notifications.internal.registration.impl.b;
import d9.r0;
import i9.e;
import java.util.concurrent.atomic.AtomicBoolean;
import k9.j;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.s;
import org.json.JSONException;
import org.json.JSONObject;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public static final String HMS_SENT_TIME_KEY = "hms.sent_time";
    public static final String HMS_TTL_KEY = "hms.ttl";
    public static final a INSTANCE = new a();
    private static final AtomicBoolean firstToken = new AtomicBoolean(true);

    /* JADX INFO: renamed from: com.onesignal.notifications.bridges.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0200a extends j implements c {
        final /* synthetic */ l0 $registerer;
        final /* synthetic */ String $token;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0200a(l0 l0Var, String str, e<? super C0200a> eVar) {
            super(1, eVar);
            this.$registerer = l0Var;
            this.$token = str;
        }

        @Override // k9.a
        public final e<r0> create(e<?> eVar) {
            return new C0200a(this.$registerer, this.$token, eVar);
        }

        @Override // s9.c
        public final Object invoke(e<? super r0> eVar) {
            return ((C0200a) create(eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                b bVar = (b) this.$registerer.f2480j;
                String str = this.$token;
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

    private a() {
    }

    public final void onMessageReceived(Context context, RemoteMessage message) {
        Bundle bundleJsonStringToBundle;
        s.g(context, "context");
        s.g(message, "message");
        if (t4.d.b(context)) {
            q5.a aVar = (q5.a) t4.d.a().getService(q5.a.class);
            v6.b bVar = (v6.b) t4.d.a().getService(v6.b.class);
            String data = message.getData();
            try {
                JSONObject jSONObject = new JSONObject(message.getData());
                if (message.getTtl() == 0) {
                    jSONObject.put(HMS_TTL_KEY, 259200);
                } else {
                    jSONObject.put(HMS_TTL_KEY, message.getTtl());
                }
                if (message.getSentTime() == 0) {
                    jSONObject.put(HMS_SENT_TIME_KEY, aVar.getCurrentTimeMillis());
                } else {
                    jSONObject.put(HMS_SENT_TIME_KEY, message.getSentTime());
                }
                data = jSONObject.toString();
            } catch (JSONException unused) {
                com.onesignal.debug.internal.logging.b.error$default("OneSignalHmsEventBridge error when trying to create RemoteMessage data JSON", null, 2, null);
            }
            if (data == null || (bundleJsonStringToBundle = f.INSTANCE.jsonStringToBundle(data)) == null) {
                return;
            }
            bVar.processBundleFromReceiver(context, bundleJsonStringToBundle);
        }
    }

    public final void onNewToken(Context context, String token, Bundle bundle) {
        s.g(context, "context");
        s.g(token, "token");
        if (!firstToken.compareAndSet(true, false)) {
            com.onesignal.debug.internal.logging.b.info$default("OneSignalHmsEventBridge ignoring onNewToken - HMS token: " + token + " Bundle: " + bundle, null, 2, null);
            return;
        }
        com.onesignal.debug.internal.logging.b.info$default("OneSignalHmsEventBridge onNewToken - HMS token: " + token + " Bundle: " + bundle, null, 2, null);
        l0 l0Var = new l0();
        l0Var.f2480j = t4.d.a().getService(b.class);
        com.onesignal.common.threading.b.suspendifyOnThread$default(0, new C0200a(l0Var, token, null), 1, null);
    }

    @d9.e
    public final void onNewToken(Context context, String token) {
        s.g(context, "context");
        s.g(token, "token");
        onNewToken(context, token, null);
    }
}
