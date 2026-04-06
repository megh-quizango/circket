package p3;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements Iterator {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2867j;
    public int k;
    public int l;
    public final /* synthetic */ a0 m;
    public final /* synthetic */ int n;
    public final /* synthetic */ a0 o;

    public x(a0 a0Var, int i10) {
        this.n = i10;
        this.o = a0Var;
        this.m = a0Var;
        this.f2867j = a0Var.n;
        this.k = a0Var.isEmpty() ? -1 : 0;
        this.l = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.k >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object zVar;
        a0 a0Var = this.m;
        if (a0Var.n != this.f2867j) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.k;
        this.l = i10;
        switch (this.n) {
            case 0:
                zVar = this.o.j()[i10];
                break;
            case 1:
                zVar = new z(this.o, i10);
                break;
            default:
                zVar = this.o.k()[i10];
                break;
        }
        int i11 = this.k + 1;
        if (i11 >= a0Var.o) {
            i11 = -1;
        }
        this.k = i11;
        return zVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        a0 a0Var = this.m;
        if (a0Var.n != this.f2867j) {
            throw new ConcurrentModificationException();
        }
        com.bumptech.glide.d.A(this.l >= 0, "no calls to next() since the last call to remove()");
        this.f2867j += 32;
        a0Var.remove(a0Var.j()[this.l]);
        this.k--;
        this.l = -1;
    }
}
