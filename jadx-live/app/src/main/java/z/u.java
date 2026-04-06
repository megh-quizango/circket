package z;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class u implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4057a;
    public final int b;
    public final y.h c;
    public final boolean d;

    public u(String str, int i10, y.h hVar, boolean z10) {
        this.f4057a = str;
        this.b = i10;
        this.c = hVar;
        this.d = z10;
    }

    @Override // z.c
    public final t.d a(r.w wVar, r.i iVar, a0.a aVar) {
        return new t.s(wVar, aVar, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.f4057a);
        sb.append(", index=");
        return a5.a.m(sb, this.b, '}');
    }
}
