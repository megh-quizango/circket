package o3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class i extends k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f2741j;

    public i(k kVar) {
        kVar.getClass();
        this.f2741j = kVar;
    }

    @Override // o3.o
    public final boolean apply(Object obj) {
        return c(((Character) obj).charValue());
    }

    @Override // o3.k
    public final boolean c(char c) {
        return !this.f2741j.c(c);
    }

    @Override // o3.k
    public final k d() {
        return this.f2741j;
    }

    public final String toString() {
        return this.f2741j + ".negate()";
    }
}
