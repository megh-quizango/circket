package j4;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f2413a;

    public b(c cVar) {
        this.f2413a = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        synchronized (this.f2413a) {
            try {
                try {
                    c cVar = this.f2413a;
                    long jElapsedRealtime = cVar.d;
                    if (jElapsedRealtime <= 0) {
                        jElapsedRealtime = cVar.f - SystemClock.elapsedRealtime();
                        if (jElapsedRealtime < 0) {
                            jElapsedRealtime = 0;
                        }
                    }
                    if (jElapsedRealtime <= 0) {
                        this.f2413a.b.removeMessages(1);
                        this.f2413a.a();
                    } else if (jElapsedRealtime < this.f2413a.f2414a) {
                        sendMessageDelayed(obtainMessage(1), jElapsedRealtime);
                    } else {
                        long jElapsedRealtime2 = this.f2413a.f2414a - (SystemClock.elapsedRealtime() - SystemClock.elapsedRealtime());
                        while (jElapsedRealtime2 < 0) {
                            jElapsedRealtime2 += this.f2413a.f2414a;
                        }
                        sendMessageDelayed(obtainMessage(1), jElapsedRealtime2);
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
