package l0;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements j0.g {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final j0.g g;
    public final Map h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final j0.j f2487i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2488j;

    public a0(Object obj, j0.g gVar, int i10, int i11, Map map, Class cls, Class cls2, j0.j jVar) {
        f1.h.c(obj, "Argument must not be null");
        this.b = obj;
        f1.h.c(gVar, "Signature must not be null");
        this.g = gVar;
        this.c = i10;
        this.d = i11;
        f1.h.c(map, "Argument must not be null");
        this.h = map;
        f1.h.c(cls, "Resource class must not be null");
        this.e = cls;
        f1.h.c(cls2, "Transcode class must not be null");
        this.f = cls2;
        f1.h.c(jVar, "Argument must not be null");
        this.f2487i = jVar;
    }

    @Override // j0.g
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // j0.g
    public final boolean equals(Object obj) {
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (this.b.equals(a0Var.b) && this.g.equals(a0Var.g) && this.d == a0Var.d && this.c == a0Var.c && this.h.equals(a0Var.h) && this.e.equals(a0Var.e) && this.f.equals(a0Var.f) && this.f2487i.equals(a0Var.f2487i)) {
                return true;
            }
        }
        return false;
    }

    @Override // j0.g
    public final int hashCode() {
        if (this.f2488j == 0) {
            int iHashCode = this.b.hashCode();
            this.f2488j = iHashCode;
            int iHashCode2 = ((((this.g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.d;
            this.f2488j = iHashCode2;
            int iHashCode3 = this.h.hashCode() + (iHashCode2 * 31);
            this.f2488j = iHashCode3;
            int iHashCode4 = this.e.hashCode() + (iHashCode3 * 31);
            this.f2488j = iHashCode4;
            int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
            this.f2488j = iHashCode5;
            this.f2488j = this.f2487i.b.hashCode() + (iHashCode5 * 31);
        }
        return this.f2488j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.f2488j + ", transformations=" + this.h + ", options=" + this.f2487i + '}';
    }
}
