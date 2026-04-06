package ia;

import ha.l1;
import ha.y0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends y0 implements l1 {
    public x(int i10) {
        super(1, Integer.MAX_VALUE, ga.a.k);
        a(Integer.valueOf(i10));
    }

    @Override // ha.l1
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) p()).intValue());
        }
        return numValueOf;
    }

    public final void w(int i10) {
        synchronized (this) {
            a(Integer.valueOf(((Number) p()).intValue() + i10));
        }
    }
}
