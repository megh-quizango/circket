package n1;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2683a;
    public final byte[] b;
    public final k1.f c;

    public m(String str, byte[] bArr, k1.f fVar) {
        this.f2683a = str;
        this.b = bArr;
        this.c = fVar;
    }

    @Override // n1.x
    public final String a() {
        return this.f2683a;
    }

    @Override // n1.x
    public final byte[] b() {
        return this.b;
    }

    @Override // n1.x
    public final k1.f c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f2683a.equals(xVar.a())) {
            return Arrays.equals(this.b, xVar instanceof m ? ((m) xVar).b : xVar.b()) && this.c.equals(xVar.c());
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f2683a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003) ^ this.c.hashCode();
    }
}
