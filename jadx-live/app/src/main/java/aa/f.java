package aa;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Iterator, t9.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f153j;
    public int k;
    public Object l;
    public final /* synthetic */ h m;

    public f(u uVar) {
        this.f153j = 1;
        this.m = uVar;
        this.l = uVar.f161a.iterator();
    }

    public void a() {
        Object objInvoke;
        g gVar = (g) this.m;
        if (this.k == -2) {
            objInvoke = gVar.f154a.invoke();
        } else {
            s9.c cVar = gVar.b;
            Object obj = this.l;
            kotlin.jvm.internal.s.d(obj);
            objInvoke = cVar.invoke(obj);
        }
        this.l = objInvoke;
        this.k = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f153j) {
            case 0:
                if (this.k < 0) {
                    a();
                }
                if (this.k == 1) {
                }
                break;
            default:
                u uVar = (u) this.m;
                Iterator it = (Iterator) this.l;
                while (this.k < uVar.b && it.hasNext()) {
                    it.next();
                    this.k++;
                }
                if (this.k >= uVar.c || !it.hasNext()) {
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f153j) {
            case 0:
                if (this.k < 0) {
                    a();
                }
                if (this.k == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.l;
                kotlin.jvm.internal.s.e(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.k = -1;
                return obj;
            default:
                u uVar = (u) this.m;
                Iterator it = (Iterator) this.l;
                while (this.k < uVar.b && it.hasNext()) {
                    it.next();
                    this.k++;
                }
                int i10 = this.k;
                if (i10 >= uVar.c) {
                    throw new NoSuchElementException();
                }
                this.k = i10 + 1;
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f153j) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(g gVar) {
        this.f153j = 0;
        this.m = gVar;
        this.k = -2;
    }
}
