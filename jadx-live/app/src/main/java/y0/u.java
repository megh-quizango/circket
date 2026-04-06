package y0;

import android.content.Context;
import android.net.ConnectivityManager;
import android.util.Log;
import androidx.tracing.Trace;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements f1.j {
    public static volatile u m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4017j;
    public final Object k;
    public final AbstractCollection l;

    public u(Context context) {
        this.l = new HashSet();
        this.k = new h0.c(new f1.i(new n1.n(context, 6)), new r(this));
    }

    public static u a(Context context) {
        if (m == null) {
            synchronized (u.class) {
                try {
                    if (m == null) {
                        m = new u(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return m;
    }

    public void b() {
        if (this.f4017j || ((HashSet) this.l).isEmpty()) {
            return;
        }
        h0.c cVar = (h0.c) this.k;
        f1.i iVar = (f1.i) cVar.c;
        boolean z10 = false;
        cVar.f2212a = ((ConnectivityManager) iVar.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) iVar.get()).registerDefaultNetworkCallback((t) cVar.d);
            z10 = true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e);
            }
        }
        this.f4017j = z10;
    }

    @Override // f1.j
    public Object get() {
        if (this.f4017j) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        Trace.beginSection("Glide registry");
        this.f4017j = true;
        try {
            return com.bumptech.glide.k.a((com.bumptech.glide.c) this.k, (ArrayList) this.l);
        } finally {
            this.f4017j = false;
            Trace.endSection();
        }
    }

    public u(com.bumptech.glide.c cVar, ArrayList arrayList, z0.a aVar) {
        this.k = cVar;
        this.l = arrayList;
    }
}
