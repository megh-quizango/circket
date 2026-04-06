package va;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f3931a = new Object[8];
    public int[] b;
    public int c;

    public u() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.b = iArr;
        this.c = -1;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder("$");
        int i10 = this.c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f3931a[i11];
            if (obj instanceof ra.p) {
                ra.p pVar = (ra.p) obj;
                if (!kotlin.jvm.internal.s.b(pVar.getKind(), ra.w.f3135a)) {
                    int i12 = this.b[i11];
                    if (i12 >= 0) {
                        sb.append(".");
                        sb.append(pVar.e(i12));
                    }
                } else if (this.b[i11] != -1) {
                    sb.append("[");
                    sb.append(this.b[i11]);
                    sb.append("]");
                }
            } else if (obj != t.f3930a) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.s.f(string, "toString(...)");
        return string;
    }

    public final String toString() {
        return a();
    }
}
