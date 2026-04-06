package b1;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.collection.SimpleArrayMap;
import f1.q;
import j0.j;
import j0.n;
import java.util.Map;
import l0.p;
import s0.v;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements Cloneable {
    public boolean A;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f808j;
    public int m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f810r;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f815w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Resources.Theme f816x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f817y;
    public p k = p.d;
    public com.bumptech.glide.i l = com.bumptech.glide.i.l;
    public boolean n = true;
    public int o = -1;
    public int p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j0.g f809q = e1.c.b;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f811s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j f812t = new j();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public f1.d f813u = new f1.d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Class f814v = Object.class;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f818z = true;

    public static boolean g(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public a a(a aVar) {
        if (this.f817y) {
            return clone().a(aVar);
        }
        int i10 = aVar.f808j;
        if (g(aVar.f808j, 1048576)) {
            this.A = aVar.A;
        }
        if (g(aVar.f808j, 4)) {
            this.k = aVar.k;
        }
        if (g(aVar.f808j, 8)) {
            this.l = aVar.l;
        }
        if (g(aVar.f808j, 16)) {
            this.m = 0;
            this.f808j &= -33;
        }
        if (g(aVar.f808j, 32)) {
            this.m = aVar.m;
            this.f808j &= -17;
        }
        if (g(aVar.f808j, 64)) {
            this.f808j &= -129;
        }
        if (g(aVar.f808j, 128)) {
            this.f808j &= -65;
        }
        if (g(aVar.f808j, 256)) {
            this.n = aVar.n;
        }
        if (g(aVar.f808j, 512)) {
            this.p = aVar.p;
            this.o = aVar.o;
        }
        if (g(aVar.f808j, 1024)) {
            this.f809q = aVar.f809q;
        }
        if (g(aVar.f808j, 4096)) {
            this.f814v = aVar.f814v;
        }
        if (g(aVar.f808j, 8192)) {
            this.f808j &= -16385;
        }
        if (g(aVar.f808j, 16384)) {
            this.f808j &= -8193;
        }
        if (g(aVar.f808j, 32768)) {
            this.f816x = aVar.f816x;
        }
        if (g(aVar.f808j, 65536)) {
            this.f811s = aVar.f811s;
        }
        if (g(aVar.f808j, 131072)) {
            this.f810r = aVar.f810r;
        }
        if (g(aVar.f808j, 2048)) {
            this.f813u.putAll((Map) aVar.f813u);
            this.f818z = aVar.f818z;
        }
        if (!this.f811s) {
            this.f813u.clear();
            int i11 = this.f808j;
            this.f810r = false;
            this.f808j = i11 & (-133121);
            this.f818z = true;
        }
        this.f808j |= aVar.f808j;
        this.f812t.b.putAll((SimpleArrayMap) aVar.f812t.b);
        l();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            j jVar = new j();
            aVar.f812t = jVar;
            jVar.b.putAll((SimpleArrayMap) this.f812t.b);
            f1.d dVar = new f1.d();
            aVar.f813u = dVar;
            dVar.putAll((Map) this.f813u);
            aVar.f815w = false;
            aVar.f817y = false;
            return aVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final a c(Class cls) {
        if (this.f817y) {
            return clone().c(cls);
        }
        this.f814v = cls;
        this.f808j |= 4096;
        l();
        return this;
    }

    public final a d(p pVar) {
        if (this.f817y) {
            return clone().d(pVar);
        }
        f1.h.c(pVar, "Argument must not be null");
        this.k = pVar;
        this.f808j |= 4;
        l();
        return this;
    }

    public final a e(int i10) {
        if (this.f817y) {
            return clone().e(i10);
        }
        this.m = i10;
        this.f808j = (this.f808j | 32) & (-17);
        l();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return f((a) obj);
        }
        return false;
    }

    public final boolean f(a aVar) {
        aVar.getClass();
        if (Float.compare(1.0f, 1.0f) != 0 || this.m != aVar.m) {
            return false;
        }
        char[] cArr = q.f1996a;
        return this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.f810r == aVar.f810r && this.f811s == aVar.f811s && this.k.equals(aVar.k) && this.l == aVar.l && this.f812t.equals(aVar.f812t) && this.f813u.equals(aVar.f813u) && this.f814v.equals(aVar.f814v) && q.b(this.f809q, aVar.f809q) && q.b(this.f816x, aVar.f816x);
    }

    public final a h(s0.q qVar, s0.g gVar) {
        if (this.f817y) {
            return clone().h(qVar, gVar);
        }
        j0.i iVar = s0.q.f;
        f1.h.c(qVar, "Argument must not be null");
        m(iVar, qVar);
        return q(gVar, false);
    }

    public int hashCode() {
        char[] cArr = q.f1996a;
        return q.h(q.h(q.h(q.h(q.h(q.h(q.h(q.g(0, q.g(0, q.g(this.f811s ? 1 : 0, q.g(this.f810r ? 1 : 0, q.g(this.p, q.g(this.o, q.g(this.n ? 1 : 0, q.h(q.g(0, q.h(q.g(0, q.h(q.g(this.m, q.g(Float.floatToIntBits(1.0f), 17)), null)), null)), null)))))))), this.k), this.l), this.f812t), this.f813u), this.f814v), this.f809q), this.f816x);
    }

    public final a i(int i10, int i11) {
        if (this.f817y) {
            return clone().i(i10, i11);
        }
        this.p = i10;
        this.o = i11;
        this.f808j |= 512;
        l();
        return this;
    }

    public final a j() {
        if (this.f817y) {
            return clone().j();
        }
        this.l = com.bumptech.glide.i.m;
        this.f808j |= 8;
        l();
        return this;
    }

    public final a k(j0.i iVar) {
        if (this.f817y) {
            return clone().k(iVar);
        }
        this.f812t.b.remove(iVar);
        l();
        return this;
    }

    public final void l() {
        if (this.f815w) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final a m(j0.i iVar, Object obj) {
        if (this.f817y) {
            return clone().m(iVar, obj);
        }
        f1.h.b(iVar);
        f1.h.b(obj);
        this.f812t.b.put(iVar, obj);
        l();
        return this;
    }

    public final a n(j0.g gVar) {
        if (this.f817y) {
            return clone().n(gVar);
        }
        this.f809q = gVar;
        this.f808j |= 1024;
        l();
        return this;
    }

    public final a o() {
        if (this.f817y) {
            return clone().o();
        }
        this.n = false;
        this.f808j |= 256;
        l();
        return this;
    }

    public final a p(Resources.Theme theme) {
        if (this.f817y) {
            return clone().p(theme);
        }
        this.f816x = theme;
        if (theme != null) {
            this.f808j |= 32768;
            return m(u0.d.b, theme);
        }
        this.f808j &= -32769;
        return k(u0.d.b);
    }

    public final a q(n nVar, boolean z10) {
        if (this.f817y) {
            return clone().q(nVar, z10);
        }
        v vVar = new v(nVar, z10);
        r(Bitmap.class, nVar, z10);
        r(Drawable.class, vVar, z10);
        r(BitmapDrawable.class, vVar, z10);
        r(w0.c.class, new w0.f(nVar), z10);
        l();
        return this;
    }

    public final a r(Class cls, n nVar, boolean z10) {
        if (this.f817y) {
            return clone().r(cls, nVar, z10);
        }
        f1.h.b(nVar);
        this.f813u.put(cls, nVar);
        int i10 = this.f808j;
        this.f811s = true;
        this.f808j = 67584 | i10;
        this.f818z = false;
        if (z10) {
            this.f808j = i10 | 198656;
            this.f810r = true;
        }
        l();
        return this;
    }

    public final a s() {
        if (this.f817y) {
            return clone().s();
        }
        this.A = true;
        this.f808j |= 1048576;
        l();
        return this;
    }
}
