package ea;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1966a;
    public final h b;
    public final s9.f c;
    public final Object d;
    public final Throwable e;

    public u(Object obj, h hVar, s9.f fVar, Object obj2, Throwable th) {
        this.f1966a = obj;
        this.b = hVar;
        this.c = fVar;
        this.d = obj2;
        this.e = th;
    }

    public static u a(u uVar, h hVar, Throwable th, int i10) {
        Object obj = uVar.f1966a;
        if ((i10 & 2) != 0) {
            hVar = uVar.b;
        }
        h hVar2 = hVar;
        s9.f fVar = uVar.c;
        Object obj2 = uVar.d;
        if ((i10 & 16) != 0) {
            th = uVar.e;
        }
        return new u(obj, hVar2, fVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.jvm.internal.s.b(this.f1966a, uVar.f1966a) && kotlin.jvm.internal.s.b(this.b, uVar.b) && kotlin.jvm.internal.s.b(this.c, uVar.c) && kotlin.jvm.internal.s.b(this.d, uVar.d) && kotlin.jvm.internal.s.b(this.e, uVar.e);
    }

    public final int hashCode() {
        Object obj = this.f1966a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        h hVar = this.b;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        s9.f fVar = this.c;
        int iHashCode3 = (iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f1966a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ u(Object obj, h hVar, s9.f fVar, Object obj2, Throwable th, int i10, kotlin.jvm.internal.k kVar) {
        this(obj, (i10 & 2) != 0 ? null : hVar, (i10 & 4) != 0 ? null : fVar, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}
