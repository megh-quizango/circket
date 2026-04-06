package m1;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class u extends l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2627a;
    public final byte[] b;

    public u(byte[] bArr, byte[] bArr2) {
        this.f2627a = bArr;
        this.b = bArr2;
    }

    @Override // m1.l0
    public final byte[] a() {
        return this.f2627a;
    }

    @Override // m1.l0
    public final byte[] b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        boolean z10 = l0Var instanceof u;
        if (Arrays.equals(this.f2627a, z10 ? ((u) l0Var).f2627a : l0Var.a())) {
            return Arrays.equals(this.b, z10 ? ((u) l0Var).b : l0Var.b());
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f2627a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f2627a) + ", encryptedBlob=" + Arrays.toString(this.b) + "}";
    }
}
