package m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2582a;
    public int b;
    public Class c;

    public i(j jVar) {
        this.f2582a = jVar;
    }

    @Override // m0.m
    public final void a() {
        this.f2582a.d(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.b == iVar.b && this.c == iVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.b * 31;
        Class cls = this.c;
        return i10 + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.b + "array=" + this.c + '}';
    }
}
