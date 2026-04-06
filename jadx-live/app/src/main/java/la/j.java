package la;

import ea.f0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends i {
    public final Runnable l;

    public j(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.l = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.l.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.l;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(f0.w(runnable));
        sb.append(", ");
        sb.append(this.f2576j);
        sb.append(", ");
        boolean z10 = this.k;
        String str = k.f2577a;
        return androidx.compose.foundation.b.n(']', z10 ? "Blocking" : "Non-blocking", sb);
    }
}
