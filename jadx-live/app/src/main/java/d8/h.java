package d8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1812a = -1;
    public int b = -1;

    public abstract int a();

    public final void b(float f, int i10) {
        float f8 = i10 + f;
        float fA = a() - 1;
        if (f8 == fA) {
            f8 = fA - 1.0E-4f;
        }
        int i11 = (int) f8;
        int i12 = i11 + 1;
        if (i12 > fA || i11 < 0) {
            return;
        }
        c(f8 % 1, i11, i12);
        int i13 = this.f1812a;
        if (i13 != -1) {
            if (i11 > i13) {
                y9.e it = y9.h.h(i13, i11).iterator();
                while (it.l) {
                    d(it.nextInt());
                }
            }
            int i14 = this.b;
            if (i12 < i14) {
                d(i14);
                y9.e it2 = new y9.f(i11 + 2, this.b).iterator();
                while (it2.l) {
                    d(it2.nextInt());
                }
            }
        }
        this.f1812a = i11;
        this.b = i12;
    }

    public abstract void c(float f, int i10, int i11);

    public abstract void d(int i10);
}
