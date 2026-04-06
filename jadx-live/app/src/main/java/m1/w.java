package m1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class w extends m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f2629a;

    public w(Integer num) {
        this.f2629a = num;
    }

    @Override // m1.m0
    public final Integer a() {
        return this.f2629a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        Integer num = this.f2629a;
        Integer numA = ((m0) obj).a();
        return num == null ? numA == null : num.equals(numA);
    }

    public final int hashCode() {
        Integer num = this.f2629a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f2629a + "}";
    }
}
