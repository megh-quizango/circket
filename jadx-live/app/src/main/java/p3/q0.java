package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends a {
    public final s0 l;

    public q0(int i10, s0 s0Var) {
        super(s0Var.size(), i10);
        this.l = s0Var;
    }

    @Override // p3.a
    public final Object a(int i10) {
        return this.l.get(i10);
    }
}
