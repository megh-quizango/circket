package x8;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Throwable f3994j;

    public k(Throwable th) {
        this.f3994j = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return m8.i.a(this.f3994j, ((k) obj).f3994j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3994j.hashCode();
    }

    public final String toString() {
        return "NotificationLite.Error[" + this.f3994j + "]";
    }
}
