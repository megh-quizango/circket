package b0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public enum c {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f805j;

    c(String str) {
        this.f805j = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f805j;
    }
}
