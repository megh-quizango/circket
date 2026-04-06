package z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class o implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4051a;
    public final y.o b;
    public final y.o c;
    public final y.b d;
    public final boolean e;

    public o(String str, y.o oVar, y.o oVar2, y.b bVar, boolean z10) {
        this.f4051a = str;
        this.b = oVar;
        this.c = oVar2;
        this.d = bVar;
        this.e = z10;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        return new t.p(wVar, aVar, this);
    }

    public final String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}
