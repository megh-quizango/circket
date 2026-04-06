package m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements a {
    @Override // m0.a
    public final int a() {
        return 4;
    }

    @Override // m0.a
    public final int b(Object obj) {
        return ((int[]) obj).length;
    }

    @Override // m0.a
    public final String getTag() {
        return "IntegerArrayPool";
    }

    @Override // m0.a
    public final Object newArray(int i10) {
        return new int[i10];
    }
}
