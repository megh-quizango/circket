package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o extends kotlin.jvm.internal.p implements s9.e {
    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        ra.p p02 = (ra.p) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.s.g(p02, "p0");
        p pVar = (p) this.receiver;
        pVar.getClass();
        boolean z10 = !p02.i(iIntValue) && p02.g(iIntValue).b();
        pVar.b = z10;
        return Boolean.valueOf(z10);
    }
}
