package p0;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h0 implements com.bumptech.glide.load.data.e, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f2790j;
    public final Pools.Pool k;
    public int l;
    public com.bumptech.glide.i m;
    public com.bumptech.glide.load.data.d n;
    public List o;
    public boolean p;

    public h0(ArrayList arrayList, Pools.Pool pool) {
        this.k = pool;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f2790j = arrayList;
        this.l = 0;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        return ((com.bumptech.glide.load.data.e) this.f2790j.get(0)).a();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        List list = this.o;
        if (list != null) {
            this.k.release(list);
        }
        this.o = null;
        ArrayList arrayList = this.f2790j;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((com.bumptech.glide.load.data.e) obj).b();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        List list = this.o;
        f1.h.c(list, "Argument must not be null");
        list.add(exc);
        g();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.p = true;
        ArrayList arrayList = this.f2790j;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((com.bumptech.glide.load.data.e) obj).cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final j0.a d() {
        return ((com.bumptech.glide.load.data.e) this.f2790j.get(0)).d();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.i iVar, com.bumptech.glide.load.data.d dVar) {
        this.m = iVar;
        this.n = dVar;
        this.o = (List) this.k.acquire();
        ((com.bumptech.glide.load.data.e) this.f2790j.get(this.l)).e(iVar, this);
        if (this.p) {
            cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        if (obj != null) {
            this.n.f(obj);
        } else {
            g();
        }
    }

    public final void g() {
        if (this.p) {
            return;
        }
        if (this.l < this.f2790j.size() - 1) {
            this.l++;
            e(this.m, this.n);
        } else {
            f1.h.b(this.o);
            this.n.c(new l0.e0("Fetch failed", new ArrayList(this.o)));
        }
    }
}
