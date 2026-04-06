package b1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.e;
import d1.a;
import f1.k;
import f1.q;
import j0.j;
import java.util.ArrayList;
import java.util.List;
import l0.e0;
import l0.i0;
import l0.p;
import l0.u;
import l0.y;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements d, c1.g {
    public static final boolean C = Log.isLoggable("GlideRequest", 2);
    public final RuntimeException A;
    public int B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f820a;
    public final g1.h b;
    public final Object c;
    public final e d;
    public final Context e;
    public final com.bumptech.glide.f f;
    public final Object g;
    public final Class h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f822j;
    public final int k;
    public final com.bumptech.glide.i l;
    public final c1.h m;
    public final List n;
    public final d1.b o;
    public final f1.g p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public i0 f823q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public l0.h f824r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f825s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile u f826t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Drawable f827u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f828v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f829w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f830x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f831y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f832z;

    public h(Context context, com.bumptech.glide.f fVar, Object obj, Object obj2, Class cls, a aVar, int i10, int i11, com.bumptech.glide.i iVar, c1.h hVar, ArrayList arrayList, e eVar, u uVar, d1.b bVar) {
        f1.g gVar = f1.h.f1988a;
        this.f820a = C ? String.valueOf(hashCode()) : null;
        this.b = new g1.h();
        this.c = obj;
        this.e = context;
        this.f = fVar;
        this.g = obj2;
        this.h = cls;
        this.f821i = aVar;
        this.f822j = i10;
        this.k = i11;
        this.l = iVar;
        this.m = hVar;
        this.n = arrayList;
        this.d = eVar;
        this.f826t = uVar;
        this.o = bVar;
        this.p = gVar;
        this.B = 1;
        if (this.A == null && fVar.h.f1003a.containsKey(e.a.class)) {
            this.A = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // b1.d
    public final boolean a() {
        boolean z10;
        synchronized (this.c) {
            z10 = this.B == 4;
        }
        return z10;
    }

    public final void b() {
        if (this.f832z) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.b.a();
        this.m.e(this);
        l0.h hVar = this.f824r;
        if (hVar != null) {
            synchronized (((u) hVar.m)) {
                ((y) hVar.k).h((h) hVar.l);
            }
            this.f824r = null;
        }
    }

    @Override // b1.d
    public final boolean c(d dVar) {
        int i10;
        int i11;
        Object obj;
        Class cls;
        a aVar;
        com.bumptech.glide.i iVar;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class cls2;
        a aVar2;
        com.bumptech.glide.i iVar2;
        int size2;
        if (!(dVar instanceof h)) {
            return false;
        }
        synchronized (this.c) {
            try {
                i10 = this.f822j;
                i11 = this.k;
                obj = this.g;
                cls = this.h;
                aVar = this.f821i;
                iVar = this.l;
                List list = this.n;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        h hVar = (h) dVar;
        synchronized (hVar.c) {
            try {
                i12 = hVar.f822j;
                i13 = hVar.k;
                obj2 = hVar.g;
                cls2 = hVar.h;
                aVar2 = hVar.f821i;
                iVar2 = hVar.l;
                List list2 = hVar.n;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        if (i10 == i12 && i11 == i13) {
            char[] cArr = q.f1996a;
            if ((obj == null ? obj2 == null : obj.equals(obj2)) && cls.equals(cls2)) {
                if ((aVar == null ? aVar2 == null : aVar.f(aVar2)) && iVar == iVar2 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // b1.d
    public final void clear() {
        synchronized (this.c) {
            try {
                if (this.f832z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                if (this.B == 6) {
                    return;
                }
                b();
                i0 i0Var = this.f823q;
                if (i0Var != null) {
                    this.f823q = null;
                } else {
                    i0Var = null;
                }
                e eVar = this.d;
                if (eVar == null || eVar.h(this)) {
                    this.m.d(d());
                }
                this.B = 6;
                if (i0Var != null) {
                    this.f826t.getClass();
                    u.f(i0Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Drawable d() {
        if (this.f828v == null) {
            this.f821i.getClass();
            this.f828v = null;
        }
        return this.f828v;
    }

    @Override // b1.d
    public final boolean e() {
        boolean z10;
        synchronized (this.c) {
            z10 = this.B == 6;
        }
        return z10;
    }

    public final void f(String str) {
        StringBuilder sbT = a5.a.t(str, " this: ");
        sbT.append(this.f820a);
        Log.v("GlideRequest", sbT.toString());
    }

    public final void g(e0 e0Var, int i10) {
        Drawable drawableD;
        this.b.a();
        synchronized (this.c) {
            try {
                e0Var.getClass();
                int i11 = this.f.f1000i;
                if (i11 <= i10) {
                    Log.w("Glide", "Load failed for [" + this.g + "] with dimensions [" + this.f830x + "x" + this.f831y + "]", e0Var);
                    if (i11 <= 4) {
                        e0Var.d();
                    }
                }
                this.f824r = null;
                this.B = 5;
                e eVar = this.d;
                if (eVar != null) {
                    eVar.d(this);
                }
                boolean z10 = true;
                this.f832z = true;
                try {
                    List<f> list = this.n;
                    if (list != null) {
                        for (f fVar : list) {
                            e eVar2 = this.d;
                            if (eVar2 != null) {
                                eVar2.getRoot().a();
                            }
                            fVar.b();
                        }
                    }
                    e eVar3 = this.d;
                    if (eVar3 != null && !eVar3.f(this)) {
                        z10 = false;
                    }
                    if (z10) {
                        if (this.g == null) {
                            if (this.f829w == null) {
                                this.f821i.getClass();
                                this.f829w = null;
                            }
                            drawableD = this.f829w;
                        } else {
                            drawableD = null;
                        }
                        if (drawableD == null) {
                            if (this.f827u == null) {
                                a aVar = this.f821i;
                                aVar.getClass();
                                this.f827u = null;
                                int i12 = aVar.m;
                                if (i12 > 0) {
                                    Context context = this.e;
                                    Resources.Theme theme = this.f821i.f816x;
                                    if (theme == null) {
                                        theme = context.getTheme();
                                    }
                                    this.f827u = pa.e.B(context, context, i12, theme);
                                }
                            }
                            drawableD = this.f827u;
                        }
                        if (drawableD == null) {
                            drawableD = d();
                        }
                        this.m.g(drawableD);
                    }
                } finally {
                    this.f832z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(i0 i0Var, j0.a aVar, boolean z10) {
        this.b.a();
        i0 i0Var2 = null;
        try {
            synchronized (this.c) {
                try {
                    this.f824r = null;
                    if (i0Var == null) {
                        g(new e0("Expected to receive a Resource<R> with an object of " + this.h + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = i0Var.get();
                    try {
                        if (obj == null || !this.h.isAssignableFrom(obj.getClass())) {
                            this.f823q = null;
                            StringBuilder sb = new StringBuilder("Expected to receive an object of ");
                            sb.append(this.h);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(i0Var);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            g(new e0(sb.toString()), 5);
                        } else {
                            e eVar = this.d;
                            if (eVar == null || eVar.g(this)) {
                                j(i0Var, obj, aVar, z10);
                                return;
                            } else {
                                this.f823q = null;
                                this.B = 4;
                            }
                        }
                        this.f826t.getClass();
                        u.f(i0Var);
                    } catch (Throwable th) {
                        i0Var2 = i0Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (i0Var2 != null) {
                this.f826t.getClass();
                u.f(i0Var2);
            }
            throw th3;
        }
    }

    @Override // b1.d
    public final void i() {
        synchronized (this.c) {
            try {
                if (this.f832z) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.b.a();
                int i10 = k.b;
                this.f825s = SystemClock.elapsedRealtimeNanos();
                if (this.g == null) {
                    if (q.i(this.f822j, this.k)) {
                        this.f830x = this.f822j;
                        this.f831y = this.k;
                    }
                    if (this.f829w == null) {
                        this.f821i.getClass();
                        this.f829w = null;
                    }
                    g(new e0("Received null model"), this.f829w == null ? 5 : 3);
                    return;
                }
                int i11 = this.B;
                if (i11 == 2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (i11 == 4) {
                    h(this.f823q, j0.a.n, false);
                    return;
                }
                List<f> list = this.n;
                if (list != null) {
                    for (f fVar : list) {
                    }
                }
                this.B = 3;
                if (q.i(this.f822j, this.k)) {
                    k(this.f822j, this.k);
                } else {
                    this.m.h(this);
                }
                int i12 = this.B;
                if (i12 == 2 || i12 == 3) {
                    e eVar = this.d;
                    if (eVar == null || eVar.f(this)) {
                        this.m.b(d());
                    }
                }
                if (C) {
                    f("finished run method in " + k.a(this.f825s));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // b1.d
    public final boolean isComplete() {
        boolean z10;
        synchronized (this.c) {
            z10 = this.B == 4;
        }
        return z10;
    }

    @Override // b1.d
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.c) {
            int i10 = this.B;
            z10 = i10 == 2 || i10 == 3;
        }
        return z10;
    }

    public final void j(i0 i0Var, Object obj, j0.a aVar, boolean z10) {
        boolean zC;
        e eVar = this.d;
        if (eVar != null) {
            eVar.getRoot().a();
        }
        this.B = 4;
        this.f823q = i0Var;
        if (this.f.f1000i <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + aVar + " for " + this.g + " with size [" + this.f830x + "x" + this.f831y + "] in " + k.a(this.f825s) + " ms");
        }
        if (eVar != null) {
            eVar.b(this);
        }
        this.f832z = true;
        try {
            List<f> list = this.n;
            if (list != null) {
                zC = false;
                for (f fVar : list) {
                    fVar.a(obj);
                    if (fVar instanceof c) {
                        zC |= ((c) fVar).c();
                    }
                }
            } else {
                zC = false;
            }
            if (!zC) {
                ((a.C0226a) this.o).getClass();
                a.C0226a c0226a = d1.a.f1782a;
                this.m.a(obj);
            }
            this.f832z = false;
        } catch (Throwable th) {
            this.f832z = false;
            throw th;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k(int i10, int i11) throws Throwable {
        Object obj;
        h hVar = this;
        int iRound = i10;
        hVar.b.a();
        Object obj2 = hVar.c;
        synchronized (obj2) {
            try {
                try {
                    boolean z10 = C;
                    if (z10) {
                        hVar.f("Got onSizeReady in " + k.a(hVar.f825s));
                    }
                    if (hVar.B == 3) {
                        hVar.B = 2;
                        hVar.f821i.getClass();
                        if (iRound != Integer.MIN_VALUE) {
                            iRound = Math.round(iRound * 1.0f);
                        }
                        hVar.f830x = iRound;
                        hVar.f831y = i11 == Integer.MIN_VALUE ? i11 : Math.round(1.0f * i11);
                        if (z10) {
                            hVar.f("finished setup for calling load in " + k.a(hVar.f825s));
                        }
                        u uVar = hVar.f826t;
                        com.bumptech.glide.f fVar = hVar.f;
                        Object obj3 = hVar.g;
                        a aVar = hVar.f821i;
                        j0.g gVar = aVar.f809q;
                        try {
                            int i12 = hVar.f830x;
                            int i13 = hVar.f831y;
                            Class cls = aVar.f814v;
                            try {
                                Class cls2 = hVar.h;
                                com.bumptech.glide.i iVar = hVar.l;
                                p pVar = aVar.k;
                                try {
                                    f1.d dVar = aVar.f813u;
                                    boolean z11 = aVar.f810r;
                                    boolean z12 = aVar.f818z;
                                    try {
                                        j jVar = aVar.f812t;
                                        boolean z13 = aVar.n;
                                        boolean z14 = aVar.A;
                                        f1.g gVar2 = hVar.p;
                                        Object obj4 = obj2;
                                        try {
                                            hVar.f824r = uVar.a(fVar, obj3, gVar, i12, i13, cls, cls2, iVar, pVar, dVar, z11, z12, jVar, z13, z14, hVar, gVar2);
                                            if (hVar.B != 2) {
                                                hVar.f824r = null;
                                            }
                                            if (z10) {
                                                hVar.f("finished onSizeReady in " + k.a(hVar.f825s));
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = hVar;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = obj2;
            }
        }
    }

    @Override // b1.d
    public final void pause() {
        synchronized (this.c) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.c) {
            obj = this.g;
            cls = this.h;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
