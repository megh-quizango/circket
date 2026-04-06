package s0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends q {
    public final /* synthetic */ int h;

    @Override // s0.q
    public final int a(int i10, int i11, int i12, int i13) {
        switch (this.h) {
            case 2:
                if (b(i10, i11, i12, i13) != 1.0f) {
                    break;
                }
                break;
            case 4:
                if (q.g) {
                }
                break;
        }
        return 2;
    }

    @Override // s0.q
    public final float b(int i10, int i11, int i12, int i13) {
        switch (this.h) {
            case 0:
                if (Math.min(i11 / i13, i10 / i12) == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(r2);
            case 1:
                int iCeil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
                return 1.0f / (r3 << (Math.max(1, Integer.highestOneBit(iCeil)) >= iCeil ? 0 : 1));
            case 2:
                return Math.min(1.0f, q.f3161a.b(i10, i11, i12, i13));
            case 3:
                return Math.max(i12 / i10, i13 / i11);
            case 4:
                if (q.g) {
                    return Math.min(i12 / i10, i13 / i11);
                }
                if (Math.max(i11 / i13, i10 / i12) == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(r2);
            default:
                return 1.0f;
        }
    }
}
