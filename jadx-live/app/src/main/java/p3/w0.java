package p3;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f2866a;
    public int b;
    public v0 c;

    public w0() {
        this(4);
    }

    public final p2 a(boolean z10) {
        v0 v0Var;
        v0 v0Var2;
        if (z10 && (v0Var2 = this.c) != null) {
            throw v0Var2.a();
        }
        p2 p2VarE = p2.e(this.b, this.f2866a, this);
        if (!z10 || (v0Var = this.c) == null) {
            return p2VarE;
        }
        throw v0Var.a();
    }

    public final void b(Object obj, Object obj2) {
        int i10 = (this.b + 1) * 2;
        Object[] objArr = this.f2866a;
        if (i10 > objArr.length) {
            this.f2866a = Arrays.copyOf(objArr, m0.b(objArr.length, i10));
        }
        v.b(obj, obj2);
        Object[] objArr2 = this.f2866a;
        int i11 = this.b;
        int i12 = i11 * 2;
        objArr2[i12] = obj;
        objArr2[i12 + 1] = obj2;
        this.b = i11 + 1;
    }

    public final void c(Iterable iterable) {
        if (iterable instanceof Collection) {
            int size = (((Collection) iterable).size() + this.b) * 2;
            Object[] objArr = this.f2866a;
            if (size > objArr.length) {
                this.f2866a = Arrays.copyOf(objArr, m0.b(objArr.length, size));
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            b(entry.getKey(), entry.getValue());
        }
    }

    public w0(int i10) {
        this.f2866a = new Object[i10 * 2];
        this.b = 0;
    }
}
