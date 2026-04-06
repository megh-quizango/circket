package p3;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class h1 extends l0 {
    public h1() {
        super(4);
    }

    @Override // p3.m0
    public final m0 a(Object obj) {
        obj.getClass();
        c(obj);
        return this;
    }

    public final i1 g() {
        int i10 = this.b;
        if (i10 == 0) {
            int i11 = i1.l;
            return r2.f2855s;
        }
        if (i10 != 1) {
            i1 i1VarI = i1.i(i10, this.f2844a);
            this.b = i1VarI.size();
            this.c = true;
            return i1VarI;
        }
        Object obj = this.f2844a[0];
        Objects.requireNonNull(obj);
        int i12 = i1.l;
        return new y2(obj);
    }
}
