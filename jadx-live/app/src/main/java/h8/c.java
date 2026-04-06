package h8;

import android.os.Handler;
import android.os.Message;
import g8.v;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends v.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f2234j;
    public volatile boolean k;

    public c(Handler handler) {
        this.f2234j = handler;
    }

    @Override // g8.v.a
    public final i8.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
        l8.d dVar = l8.d.f2561j;
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        if (this.k) {
            return dVar;
        }
        Handler handler = this.f2234j;
        d dVar2 = new d(handler, runnable);
        Message messageObtain = Message.obtain(handler, dVar2);
        messageObtain.obj = this;
        this.f2234j.sendMessageDelayed(messageObtain, timeUnit.toMillis(j10));
        if (!this.k) {
            return dVar2;
        }
        this.f2234j.removeCallbacks(dVar2);
        return dVar;
    }

    @Override // i8.b
    public final void dispose() {
        this.k = true;
        this.f2234j.removeCallbacksAndMessages(this);
    }
}
