package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import y0.v;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class p implements ComponentCallbacks2, y0.j {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final b1.g f1023t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final b1.g f1024u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f1025j;
    public final Context k;
    public final y0.h l;
    public final y0.q m;
    public final y0.p n;
    public final v o;
    public final n p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y0.b f1026q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f1027r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b1.g f1028s;

    static {
        b1.g gVar = (b1.g) new b1.g().c(Bitmap.class);
        gVar.f815w = true;
        f1023t = gVar;
        b1.g gVar2 = (b1.g) new b1.g().c(w0.c.class);
        gVar2.f815w = true;
        f1024u = gVar2;
    }

    public p(@NonNull c cVar, @NonNull y0.h hVar, @NonNull y0.p pVar, @NonNull Context context) {
        b1.g gVar;
        y0.q qVar = new y0.q();
        y0.d dVar = cVar.o;
        this.o = new v();
        n nVar = new n(this, 0);
        this.p = nVar;
        this.f1025j = cVar;
        this.l = hVar;
        this.n = pVar;
        this.m = qVar;
        this.k = context;
        Context applicationContext = context.getApplicationContext();
        o oVar = new o(this, qVar);
        dVar.getClass();
        boolean z10 = ContextCompat.checkSelfPermission(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z10 ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        y0.b cVar2 = z10 ? new y0.c(applicationContext, oVar) : new y0.m();
        this.f1026q = cVar2;
        synchronized (cVar.p) {
            if (cVar.p.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            cVar.p.add(this);
        }
        char[] cArr = f1.q.f1996a;
        if ((Looper.myLooper() == Looper.getMainLooper() ? 1 : 0) == 0) {
            f1.q.f().post(nVar);
        } else {
            hVar.f(this);
        }
        hVar.f(cVar2);
        this.f1027r = new CopyOnWriteArrayList(cVar.l.e);
        f fVar = cVar.l;
        synchronized (fVar) {
            try {
                if (fVar.f1001j == null) {
                    ((b4.c) fVar.d).getClass();
                    b1.g gVar2 = new b1.g();
                    gVar2.f815w = true;
                    fVar.f1001j = gVar2;
                }
                gVar = fVar.f1001j;
            } finally {
            }
        }
        synchronized (this) {
            b1.g gVar3 = (b1.g) gVar.clone();
            if (gVar3.f815w && !gVar3.f817y) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            gVar3.f817y = true;
            gVar3.f815w = true;
            this.f1028s = gVar3;
        }
    }

    public final m i(Class cls) {
        return new m(this.f1025j, this, cls, this.k);
    }

    public final m j() {
        return i(w0.c.class).a(f1024u);
    }

    public final void k(c1.h hVar) {
        if (hVar == null) {
            return;
        }
        boolean zP = p(hVar);
        b1.d dVarC = hVar.c();
        if (zP) {
            return;
        }
        c cVar = this.f1025j;
        synchronized (cVar.p) {
            try {
                ArrayList arrayList = cVar.p;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    if (((p) obj).p(hVar)) {
                        return;
                    }
                }
                if (dVarC != null) {
                    hVar.f(null);
                    dVarC.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final m l(Integer num) {
        return i(Drawable.class).A(num);
    }

    public final m m(String str) {
        return i(Drawable.class).B(str);
    }

    public final synchronized void n() {
        y0.q qVar = this.m;
        qVar.c = true;
        ArrayList arrayListE = f1.q.e(qVar.f4013a);
        int size = arrayListE.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayListE.get(i10);
            i10++;
            b1.d dVar = (b1.d) obj;
            if (dVar.isRunning()) {
                dVar.pause();
                qVar.b.add(dVar);
            }
        }
    }

    public final synchronized void o() {
        y0.q qVar = this.m;
        int i10 = 0;
        qVar.c = false;
        ArrayList arrayListE = f1.q.e(qVar.f4013a);
        int size = arrayListE.size();
        while (i10 < size) {
            Object obj = arrayListE.get(i10);
            i10++;
            b1.d dVar = (b1.d) obj;
            if (!dVar.isComplete() && !dVar.isRunning()) {
                dVar.i();
            }
        }
        qVar.b.clear();
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // y0.j
    public final synchronized void onDestroy() {
        int i10;
        this.o.onDestroy();
        synchronized (this) {
            try {
                ArrayList arrayListE = f1.q.e(this.o.f4018j);
                int size = arrayListE.size();
                i10 = 0;
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayListE.get(i11);
                    i11++;
                    k((c1.h) obj);
                }
                this.o.f4018j.clear();
            } finally {
            }
        }
        y0.q qVar = this.m;
        ArrayList arrayListE2 = f1.q.e(qVar.f4013a);
        int size2 = arrayListE2.size();
        while (i10 < size2) {
            Object obj2 = arrayListE2.get(i10);
            i10++;
            qVar.a((b1.d) obj2);
        }
        qVar.b.clear();
        this.l.a(this);
        this.l.a(this.f1026q);
        f1.q.f().removeCallbacks(this.p);
        c cVar = this.f1025j;
        synchronized (cVar.p) {
            if (!cVar.p.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            cVar.p.remove(this);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // y0.j
    public final synchronized void onStart() {
        o();
        this.o.onStart();
    }

    @Override // y0.j
    public final synchronized void onStop() {
        this.o.onStop();
        n();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
    }

    public final synchronized boolean p(c1.h hVar) {
        b1.d dVarC = hVar.c();
        if (dVarC == null) {
            return true;
        }
        if (!this.m.a(dVarC)) {
            return false;
        }
        this.o.f4018j.remove(hVar);
        hVar.f(null);
        return true;
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.m + ", treeNode=" + this.n + "}";
    }
}
