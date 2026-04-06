package k1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f2447a;

    public b(Integer num) {
        this.f2447a = num;
    }

    @Override // k1.g
    public final Integer a() {
        return this.f2447a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        Integer num = this.f2447a;
        Integer numA = ((g) obj).a();
        return num == null ? numA == null : num.equals(numA);
    }

    public final int hashCode() {
        Integer num = this.f2447a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f2447a + "}";
    }
}
