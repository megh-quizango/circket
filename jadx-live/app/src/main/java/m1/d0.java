package m1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2599a;

    public d0(long j10) {
        this.f2599a = j10;
    }

    @Override // m1.q0
    public final long b() {
        return this.f2599a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof q0) && this.f2599a == ((q0) obj).b();
    }

    public final int hashCode() {
        long j10 = this.f2599a;
        return ((int) ((j10 >>> 32) ^ j10)) ^ 1000003;
    }

    public final String toString() {
        return androidx.compose.ui.graphics.vector.a.i(this.f2599a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
