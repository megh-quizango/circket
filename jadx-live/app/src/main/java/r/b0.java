package r;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2998a;
    public final Throwable b;

    public b0(Object obj) {
        this.f2998a = obj;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        Object obj2 = this.f2998a;
        if (obj2 != null && obj2.equals(b0Var.f2998a)) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || b0Var.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2998a, this.b});
    }

    public b0(Throwable th) {
        this.b = th;
        this.f2998a = null;
    }
}
