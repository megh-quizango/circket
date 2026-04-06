package h8;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Runnable, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f2235j;
    public final Runnable k;

    public d(Handler handler, Runnable runnable) {
        this.f2235j = handler;
        this.k = runnable;
    }

    @Override // i8.b
    public final void dispose() {
        this.f2235j.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.k.run();
        } catch (Throwable th) {
            com.bumptech.glide.d.d0(th);
        }
    }
}
