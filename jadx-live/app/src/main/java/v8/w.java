package v8;

import g8.v;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends g8.v {
    public static final w c = new w();

    @Override // g8.v
    public final v.a b() {
        return new v();
    }

    @Override // g8.v
    public final i8.b c(Runnable runnable) {
        runnable.run();
        return l8.d.f2561j;
    }

    @Override // g8.v
    public final i8.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j10);
            m8.i.b(runnable, "run is null");
            runnable.run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            com.bumptech.glide.d.d0(e);
        }
        return l8.d.f2561j;
    }
}
