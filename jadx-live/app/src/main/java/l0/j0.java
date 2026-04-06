package l0;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements j, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f2500j;
    public final k k;
    public int l;
    public int m = -1;
    public j0.g n;
    public List o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile p0.c0 f2501q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public File f2502r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public k0 f2503s;

    public j0(k kVar, m mVar) {
        this.k = kVar;
        this.f2500j = mVar;
    }

    @Override // l0.j
    public final boolean b() {
        List list;
        boolean z10;
        List list2;
        boolean z11;
        ArrayList arrayListD;
        ArrayList arrayListA = this.k.a();
        if (arrayListA.isEmpty()) {
            return false;
        }
        k kVar = this.k;
        com.bumptech.glide.j jVarA = kVar.c.a();
        Class<?> cls = kVar.d.getClass();
        Class cls2 = kVar.g;
        Class cls3 = kVar.k;
        a1.e eVar = jVarA.h;
        f1.o oVar = (f1.o) eVar.f100a.getAndSet(null);
        if (oVar == null) {
            oVar = new f1.o(cls, cls2, cls3);
        } else {
            oVar.f1994a = cls;
            oVar.b = cls2;
            oVar.c = cls3;
        }
        synchronized (eVar.b) {
            list = (List) eVar.b.get(oVar);
        }
        eVar.f100a.set(oVar);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            p0.g0 g0Var = jVarA.f1005a;
            synchronized (g0Var) {
                arrayListD = g0Var.f2788a.d(cls);
            }
            int size = arrayListD.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayListD.get(i10);
                i10++;
                ArrayList arrayListB = jVarA.c.b((Class) obj, cls2);
                int size2 = arrayListB.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayListB.get(i11);
                    i11++;
                    Class cls4 = (Class) obj2;
                    if (!jVarA.f.a(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            z10 = false;
            a1.e eVar2 = jVarA.h;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (eVar2.b) {
                eVar2.b.put(new f1.o(cls, cls2, cls3), listUnmodifiableList);
            }
            list2 = arrayList;
        } else {
            z10 = false;
            list2 = list;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.k.k)) {
                return z10;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.k.d.getClass() + " to " + this.k.k);
        }
        while (true) {
            List list3 = this.o;
            if (list3 != null && this.p < list3.size()) {
                this.f2501q = null;
                boolean z12 = z10;
                while (!z12 && this.p < this.o.size()) {
                    List list4 = this.o;
                    int i12 = this.p;
                    this.p = i12 + 1;
                    p0.d0 d0Var = (p0.d0) list4.get(i12);
                    File file = this.f2502r;
                    k kVar2 = this.k;
                    this.f2501q = d0Var.b(file, kVar2.e, kVar2.f, kVar2.f2505i);
                    if (this.f2501q != null && this.k.c(this.f2501q.c.a()) != null) {
                        this.f2501q.c.e(this.k.o, this);
                        z12 = true;
                    }
                }
                return z12;
            }
            int i13 = this.m + 1;
            this.m = i13;
            if (i13 >= list2.size()) {
                int i14 = this.l + 1;
                this.l = i14;
                if (i14 >= arrayListA.size()) {
                    return z10;
                }
                this.m = z10 ? 1 : 0;
            }
            j0.g gVar = (j0.g) arrayListA.get(this.l);
            Class cls5 = (Class) list2.get(this.m);
            j0.n nVarE = this.k.e(cls5);
            k kVar3 = this.k;
            this.f2503s = new k0(kVar3.c.f999a, gVar, kVar3.n, kVar3.e, kVar3.f, nVarE, cls5, kVar3.f2505i);
            File fileA = kVar3.h.a().a(this.f2503s);
            this.f2502r = fileA;
            if (fileA != null) {
                this.n = gVar;
                this.o = this.k.c.a().f(fileA);
                z11 = false;
                this.p = 0;
            } else {
                z11 = false;
            }
            z10 = z11;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        this.f2500j.a(this.f2503s, exc, this.f2501q.c, j0.a.m);
    }

    @Override // l0.j
    public final void cancel() {
        p0.c0 c0Var = this.f2501q;
        if (c0Var != null) {
            c0Var.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        this.f2500j.c(this.n, obj, this.f2501q.c, j0.a.m, this.f2503s);
    }
}
