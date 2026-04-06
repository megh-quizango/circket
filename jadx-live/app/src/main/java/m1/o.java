package m1;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f2620a;

    public o(ArrayList arrayList) {
        this.f2620a = arrayList;
    }

    @Override // m1.g0
    public final List a() {
        return this.f2620a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g0) {
            return this.f2620a.equals(((g0) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f2620a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "BatchedLogRequest{logRequests=" + this.f2620a + "}";
    }
}
