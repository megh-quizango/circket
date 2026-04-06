package k3;

import android.app.PendingIntent;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PendingIntent f2456j;
    public final boolean k;

    public c(PendingIntent pendingIntent, boolean z10) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f2456j = pendingIntent;
        this.k = z10;
    }

    @Override // k3.b
    public final PendingIntent a() {
        return this.f2456j;
    }

    @Override // k3.b
    public final boolean b() {
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2456j.equals(bVar.a()) && this.k == bVar.b();
    }

    public final int hashCode() {
        return ((this.f2456j.hashCode() ^ 1000003) * 1000003) ^ (true != this.k ? 1237 : 1231);
    }

    public final String toString() {
        StringBuilder sbU = a5.a.u("ReviewInfo{pendingIntent=", this.f2456j.toString(), ", isNoOp=");
        sbU.append(this.k);
        sbU.append("}");
        return sbU.toString();
    }
}
