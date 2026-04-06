package j0;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements g {
    public final f1.d b = new f1.d();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.b.size(); i10++) {
            i iVar = (i) this.b.keyAt(i10);
            Object objValueAt = this.b.valueAt(i10);
            h hVar = iVar.b;
            if (iVar.d == null) {
                iVar.d = iVar.c.getBytes(g.f2363a);
            }
            hVar.a(iVar.d, objValueAt, messageDigest);
        }
    }

    public final Object c(i iVar) {
        f1.d dVar = this.b;
        return dVar.containsKey(iVar) ? dVar.get(iVar) : iVar.f2364a;
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.b.equals(((j) obj).b);
        }
        return false;
    }

    @Override // j0.g
    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.b + '}';
    }
}
