package e1;

import androidx.annotation.NonNull;
import f1.h;
import j0.g;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements g {
    public final Object b;

    public d(@NonNull Object obj) {
        h.c(obj, "Argument must not be null");
        this.b = obj;
    }

    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.b.toString().getBytes(g.f2363a));
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.b.equals(((d) obj).b);
        }
        return false;
    }

    @Override // j0.g
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.b + '}';
    }
}
