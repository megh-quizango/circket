package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s0 implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r0 f1964j;

    public s0(r0 r0Var) {
        this.f1964j = r0Var;
    }

    @Override // ea.h
    public final void a(Throwable th) {
        this.f1964j.dispose();
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.f1964j + ']';
    }
}
