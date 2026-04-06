package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class r1 extends y {
    @Override // ea.y
    public y limitedParallelism(int i10, String str) {
        com.bumptech.glide.d.w(i10);
        return str != null ? new ja.r(this, str) : this;
    }

    @Override // ea.y
    public String toString() {
        fa.d dVar;
        String str;
        la.d dVar2 = p0.f1961a;
        fa.d dVar3 = ja.p.f2435a;
        if (this == dVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar3.m;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        return getClass().getSimpleName() + '@' + f0.w(this);
    }
}
