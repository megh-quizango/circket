package o3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f2733j;
    public final k k;

    public b(k kVar, k kVar2) {
        kVar.getClass();
        this.f2733j = kVar;
        kVar2.getClass();
        this.k = kVar2;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        return c(((Character) obj).charValue());
    }

    @Override // o3.k
    public final boolean c(char c) {
        return this.f2733j.c(c) && this.k.c(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.f2733j + ", " + this.k + ")";
    }
}
