package t1;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;
import n1.x;
import u1.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f3649j;
    public final /* synthetic */ x k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Runnable m;

    public /* synthetic */ h(j jVar, x xVar, int i10, Runnable runnable) {
        this.f3649j = jVar;
        this.k = xVar;
        this.l = i10;
        this.m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.k;
        int i10 = this.l;
        Runnable runnable = this.m;
        j jVar = this.f3649j;
        v1.c cVar = jVar.f;
        try {
            try {
                u1.d dVar = jVar.c;
                Objects.requireNonNull(dVar);
                ((o) cVar).f(new i(dVar, 1));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) jVar.f3651a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    ((o) cVar).f(new androidx.media3.common.g(i10, 2, jVar, xVar));
                } else {
                    jVar.a(xVar, i10);
                }
                runnable.run();
            } catch (v1.a unused) {
                jVar.d.b(xVar, i10 + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
