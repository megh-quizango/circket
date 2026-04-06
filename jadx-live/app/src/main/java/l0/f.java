package l0;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements j, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f2494j;
    public final k k;
    public final i l;
    public int m = -1;
    public j0.g n;
    public List o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile p0.c0 f2495q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public File f2496r;

    public f(List list, k kVar, i iVar) {
        this.f2494j = list;
        this.k = kVar;
        this.l = iVar;
    }

    @Override // l0.j
    public final boolean b() {
        while (true) {
            List list = this.o;
            boolean z10 = false;
            if (list != null && this.p < list.size()) {
                this.f2495q = null;
                while (!z10 && this.p < this.o.size()) {
                    List list2 = this.o;
                    int i10 = this.p;
                    this.p = i10 + 1;
                    p0.d0 d0Var = (p0.d0) list2.get(i10);
                    File file = this.f2496r;
                    k kVar = this.k;
                    this.f2495q = d0Var.b(file, kVar.e, kVar.f, kVar.f2505i);
                    if (this.f2495q != null && this.k.c(this.f2495q.c.a()) != null) {
                        this.f2495q.c.e(this.k.o, this);
                        z10 = true;
                    }
                }
                return z10;
            }
            int i11 = this.m + 1;
            this.m = i11;
            if (i11 >= this.f2494j.size()) {
                return false;
            }
            j0.g gVar = (j0.g) this.f2494j.get(this.m);
            k kVar2 = this.k;
            File fileA = kVar2.h.a().a(new g(gVar, kVar2.n));
            this.f2496r = fileA;
            if (fileA != null) {
                this.n = gVar;
                this.o = this.k.c.a().f(fileA);
                this.p = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        this.l.a(this.n, exc, this.f2495q.c, j0.a.l);
    }

    @Override // l0.j
    public final void cancel() {
        p0.c0 c0Var = this.f2495q;
        if (c0Var != null) {
            c0Var.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        this.l.c(this.n, obj, this.f2495q.c, j0.a.l, this.n);
    }
}
