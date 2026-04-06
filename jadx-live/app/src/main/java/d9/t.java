package d9;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Throwable f1835j;

    public t(Throwable exception) {
        kotlin.jvm.internal.s.g(exception, "exception");
        this.f1835j = exception;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            return kotlin.jvm.internal.s.b(this.f1835j, ((t) obj).f1835j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1835j.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f1835j + ')';
    }
}
