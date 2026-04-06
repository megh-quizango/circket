package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a3 extends p {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i2 f2828j;
    public final Object k;

    public a3(i2 i2Var, Object obj) {
        this.f2828j = i2Var;
        this.k = obj;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f2828j;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.k;
    }
}
