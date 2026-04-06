package o1;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterable f2725a;
    public final byte[] b;

    public b(Iterable iterable, byte[] bArr) {
        this.f2725a = iterable;
        this.b = bArr;
    }

    @Override // o1.f
    public final Iterable a() {
        return this.f2725a;
    }

    @Override // o1.f
    public final byte[] b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f2725a.equals(fVar.a())) {
            return Arrays.equals(this.b, fVar instanceof b ? ((b) fVar).b : fVar.b());
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2725a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.f2725a + ", extras=" + Arrays.toString(this.b) + "}";
    }
}
