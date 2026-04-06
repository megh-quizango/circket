package w0;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.bumptech.glide.m;
import com.bumptech.glide.p;
import f1.q;
import j0.n;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0.b f3945a;
    public final Handler b;
    public final ArrayList c;
    public final p d;
    public final m0.d e;
    public boolean f;
    public boolean g;
    public m h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f3946i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3947j;
    public g k;
    public Bitmap l;
    public g m;
    public int n;
    public int o;
    public int p;

    public i(com.bumptech.glide.c cVar, i0.b bVar, int i10, int i11, n nVar, Bitmap bitmap) {
        m0.d dVar = cVar.f995j;
        com.bumptech.glide.f fVar = cVar.l;
        p pVarE = com.bumptech.glide.c.e(fVar.getBaseContext());
        m mVarU = com.bumptech.glide.c.e(fVar.getBaseContext()).i(Bitmap.class).a(p.f1023t).a(((b1.g) ((b1.g) ((b1.g) new b1.g().d(l0.p.b)).s()).o()).i(i10, i11));
        this.c = new ArrayList();
        this.d = pVarE;
        Handler handler = new Handler(Looper.getMainLooper(), new d3.f(this, 1));
        this.e = dVar;
        this.b = handler;
        this.h = mVarU;
        this.f3945a = bVar;
        c(nVar, bitmap);
    }

    public final void a() {
        int i10;
        if (!this.f || this.g) {
            return;
        }
        g gVar = this.m;
        if (gVar != null) {
            this.m = null;
            b(gVar);
            return;
        }
        this.g = true;
        i0.b bVar = this.f3945a;
        i0.f fVar = (i0.f) bVar;
        i0.d dVar = fVar.l;
        int i11 = dVar.c;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) ((i11 <= 0 || (i10 = fVar.k) < 0) ? 0 : (i10 < 0 || i10 >= i11) ? -1 : ((i0.c) dVar.e.get(i10)).f2303i));
        int i12 = (fVar.k + 1) % fVar.l.c;
        fVar.k = i12;
        this.k = new g(this.b, i12, jUptimeMillis);
        m mVarB = this.h.a((b1.g) new b1.g().n(new e1.d(Double.valueOf(Math.random())))).B(bVar);
        mVarB.y(this.k, mVarB);
    }

    public final void b(g gVar) {
        this.g = false;
        boolean z10 = this.f3947j;
        Handler handler = this.b;
        if (z10) {
            handler.obtainMessage(2, gVar).sendToTarget();
            return;
        }
        if (!this.f) {
            this.m = gVar;
            return;
        }
        if (gVar.p != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.e.b(bitmap);
                this.l = null;
            }
            g gVar2 = this.f3946i;
            this.f3946i = gVar;
            ArrayList arrayList = this.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) ((h) arrayList.get(size));
                Object callback = cVar.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    cVar.stop();
                    cVar.invalidateSelf();
                } else {
                    cVar.invalidateSelf();
                    g gVar3 = ((i) cVar.f3940j.b).f3946i;
                    if ((gVar3 != null ? gVar3.n : -1) == ((i0.f) r6.f3945a).l.c - 1) {
                        cVar.o++;
                    }
                    int i10 = cVar.p;
                    if (i10 != -1 && cVar.o >= i10) {
                        cVar.stop();
                        ArrayList arrayList2 = cVar.f3944t;
                        if (arrayList2 != null) {
                            int size2 = arrayList2.size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                ((Animatable2Compat.AnimationCallback) cVar.f3944t.get(i11)).onAnimationEnd(cVar);
                            }
                        }
                    }
                }
            }
            if (gVar2 != null) {
                handler.obtainMessage(2, gVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(n nVar, Bitmap bitmap) {
        f1.h.c(nVar, "Argument must not be null");
        f1.h.c(bitmap, "Argument must not be null");
        this.l = bitmap;
        this.h = this.h.a(new b1.g().q(nVar, true));
        this.n = q.c(bitmap);
        this.o = bitmap.getWidth();
        this.p = bitmap.getHeight();
    }
}
