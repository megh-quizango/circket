package p3;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class l0 extends m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f2844a;
    public int b;
    public boolean c;

    public l0(int i10) {
        v.c(i10, "initialCapacity");
        this.f2844a = new Object[i10];
        this.b = 0;
    }

    public final void c(Object obj) {
        obj.getClass();
        f(1);
        Object[] objArr = this.f2844a;
        int i10 = this.b;
        this.b = i10 + 1;
        objArr[i10] = obj;
    }

    public final void d(Object... objArr) {
        int length = objArr.length;
        v.a(length, objArr);
        f(length);
        System.arraycopy(objArr, 0, this.f2844a, this.b, length);
        this.b += length;
    }

    public final void e(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            f(collection.size());
            if (collection instanceof n0) {
                this.b = ((n0) collection).b(this.b, this.f2844a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public final void f(int i10) {
        Object[] objArr = this.f2844a;
        int iB = m0.b(objArr.length, this.b + i10);
        if (iB > objArr.length || this.c) {
            this.f2844a = Arrays.copyOf(this.f2844a, iB);
            this.c = false;
        }
    }
}
