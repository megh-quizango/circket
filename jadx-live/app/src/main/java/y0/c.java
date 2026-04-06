package y0;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f4006j;
    public final com.bumptech.glide.o k;

    public c(Context context, com.bumptech.glide.o oVar) {
        this.f4006j = context.getApplicationContext();
        this.k = oVar;
    }

    @Override // y0.j
    public final void onDestroy() {
    }

    @Override // y0.j
    public final void onStart() {
        u uVarA = u.a(this.f4006j);
        com.bumptech.glide.o oVar = this.k;
        synchronized (uVarA) {
            ((HashSet) uVarA.l).add(oVar);
            uVarA.b();
        }
    }

    @Override // y0.j
    public final void onStop() {
        u uVarA = u.a(this.f4006j);
        com.bumptech.glide.o oVar = this.k;
        synchronized (uVarA) {
            ((HashSet) uVarA.l).remove(oVar);
            if (uVarA.f4017j && ((HashSet) uVarA.l).isEmpty()) {
                h0.c cVar = (h0.c) uVarA.k;
                ((ConnectivityManager) ((f1.i) cVar.c).get()).unregisterNetworkCallback((t) cVar.d);
                uVarA.f4017j = false;
            }
        }
    }
}
