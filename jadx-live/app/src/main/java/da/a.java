package da;

import ba.y;
import d9.h0;
import d9.i0;
import java.io.Serializable;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Comparable, Serializable {
    public static final C0227a l = new C0227a(null);
    public static final a m = new a(0, 0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1840j;
    public final long k;

    /* JADX INFO: renamed from: da.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C0227a {
        public C0227a(k kVar) {
        }
    }

    public /* synthetic */ a(long j10, long j11, k kVar) {
        this(j10, j11);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a other = (a) obj;
        s.g(other, "other");
        long j10 = other.f1840j;
        long j11 = this.f1840j;
        if (j11 != j10) {
            h0 h0Var = i0.k;
            return Long.compare(j11 ^ Long.MIN_VALUE, j10 ^ Long.MIN_VALUE);
        }
        h0 h0Var2 = i0.k;
        return Long.compare(this.k ^ Long.MIN_VALUE, other.k ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1840j == aVar.f1840j && this.k == aVar.k;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1840j ^ this.k);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        b.a(this.f1840j, bArr, 0, 0, 4);
        bArr[8] = 45;
        b.a(this.f1840j, bArr, 9, 4, 6);
        bArr[13] = 45;
        b.a(this.f1840j, bArr, 14, 6, 8);
        bArr[18] = 45;
        b.a(this.k, bArr, 19, 0, 2);
        bArr[23] = 45;
        b.a(this.k, bArr, 24, 2, 8);
        return y.j(bArr);
    }

    public a(long j10, long j11) {
        this.f1840j = j10;
        this.k = j11;
    }
}
