package y9;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4029j;
    public final float k;

    public a(float f, float f8) {
        this.f4029j = f;
        this.k = f8;
    }

    public final boolean a() {
        return this.f4029j > this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (a() && ((a) obj).a()) {
            return true;
        }
        a aVar = (a) obj;
        return this.f4029j == aVar.f4029j && this.k == aVar.k;
    }

    @Override // y9.c
    public final Comparable getEndInclusive() {
        return Float.valueOf(this.k);
    }

    @Override // y9.c
    public final Comparable getStart() {
        return Float.valueOf(this.f4029j);
    }

    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return Float.hashCode(this.k) + (Float.hashCode(this.f4029j) * 31);
    }

    public final String toString() {
        return this.f4029j + ".." + this.k;
    }
}
