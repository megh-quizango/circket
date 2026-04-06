package o3;

import ea.f0;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements a0, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2737j;

    public d0(Object obj) {
        this.f2737j = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d0) {
            return f0.t(this.f2737j, ((d0) obj).f2737j);
        }
        return false;
    }

    @Override // o3.a0
    public final Object get() {
        return this.f2737j;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2737j});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f2737j + ")";
    }
}
