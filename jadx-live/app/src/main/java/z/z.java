package z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class z implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f4064a;
    public final y.b b;
    public final y.b c;
    public final y.b d;
    public final boolean e;

    public z(String str, y yVar, y.b bVar, y.b bVar2, y.b bVar3, boolean z10) {
        this.f4064a = yVar;
        this.b = bVar;
        this.c = bVar2;
        this.d = bVar3;
        this.e = z10;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        return new t.u(aVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.b + ", end: " + this.c + ", offset: " + this.d + "}";
    }
}
