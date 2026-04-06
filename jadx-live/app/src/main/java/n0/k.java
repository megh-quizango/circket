package n0;

import l0.i0;
import l0.u;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class k extends f1.m implements l {
    public u d;

    public k(long j10) {
        super(j10);
    }

    @Override // f1.m
    public final int b(Object obj) {
        i0 i0Var = (i0) obj;
        if (i0Var == null) {
            return 1;
        }
        return i0Var.getSize();
    }

    @Override // f1.m
    public final void c(Object obj, Object obj2) {
        i0 i0Var = (i0) obj2;
        u uVar = this.d;
        if (uVar == null || i0Var == null) {
            return;
        }
        uVar.e.a(i0Var, true);
    }
}
