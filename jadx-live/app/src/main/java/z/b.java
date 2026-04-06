package z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4035a;
    public final y.o b;
    public final y.f c;
    public final boolean d;
    public final boolean e;

    public b(String str, y.o oVar, y.f fVar, boolean z10, boolean z11) {
        this.f4035a = str;
        this.b = oVar;
        this.c = fVar;
        this.d = z10;
        this.e = z11;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        return new t.g(wVar, aVar, this);
    }
}
