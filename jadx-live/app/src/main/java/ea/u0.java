package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u0 implements d1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1967j;

    public u0(boolean z10) {
        this.f1967j = z10;
    }

    @Override // ea.d1
    public final s1 b() {
        return null;
    }

    @Override // ea.d1
    public final boolean isActive() {
        return this.f1967j;
    }

    public final String toString() {
        return androidx.compose.foundation.b.n('}', this.f1967j ? "Active" : "New", new StringBuilder("Empty{"));
    }
}
