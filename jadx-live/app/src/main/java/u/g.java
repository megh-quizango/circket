package u;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends f0.c {
    public final /* synthetic */ f0.c c;

    public g(f0.c cVar) {
        this.c = cVar;
    }

    @Override // f0.c
    public final Object a(f0.b bVar) {
        Float f = (Float) this.c.b;
        if (f == null) {
            return null;
        }
        return Float.valueOf(f.floatValue() * 2.55f);
    }
}
