package x8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3996a;
    public int b;
    public int c;
    public int d;
    public Object[] e;

    public m() {
        this(16, 0.75f);
    }

    public final void a(i8.b bVar) {
        Object obj;
        Object obj2;
        Object[] objArr = this.e;
        int i10 = this.b;
        int iHashCode = bVar.hashCode() * (-1640531527);
        int i11 = (iHashCode ^ (iHashCode >>> 16)) & i10;
        Object obj3 = objArr[i11];
        if (obj3 != null) {
            if (obj3.equals(bVar)) {
                return;
            }
            do {
                i11 = (i11 + 1) & i10;
                obj2 = objArr[i11];
                if (obj2 == null) {
                }
            } while (!obj2.equals(bVar));
            return;
        }
        objArr[i11] = bVar;
        int i12 = this.c + 1;
        this.c = i12;
        if (i12 < this.d) {
            return;
        }
        Object[] objArr2 = this.e;
        int length = objArr2.length;
        int i13 = length << 1;
        int i14 = i13 - 1;
        Object[] objArr3 = new Object[i13];
        while (true) {
            int i15 = i12 - 1;
            if (i12 == 0) {
                this.b = i14;
                this.d = (int) (i13 * this.f3996a);
                this.e = objArr3;
                return;
            }
            do {
                length--;
                obj = objArr2[length];
            } while (obj == null);
            int iHashCode2 = obj.hashCode() * (-1640531527);
            int i16 = (iHashCode2 ^ (iHashCode2 >>> 16)) & i14;
            if (objArr3[i16] != null) {
                do {
                    i16 = (i16 + 1) & i14;
                } while (objArr3[i16] != null);
            }
            objArr3[i16] = objArr2[length];
            i12 = i15;
        }
    }

    public final void b(int i10, int i11, Object[] objArr) {
        int i12;
        Object obj;
        this.c--;
        while (true) {
            int i13 = i10 + 1;
            while (true) {
                i12 = i13 & i11;
                obj = objArr[i12];
                if (obj == null) {
                    objArr[i10] = null;
                    return;
                }
                int iHashCode = obj.hashCode() * (-1640531527);
                int i14 = (iHashCode ^ (iHashCode >>> 16)) & i11;
                if (i10 <= i12) {
                    if (i10 >= i14 || i14 > i12) {
                        break;
                    } else {
                        i13 = i12 + 1;
                    }
                } else if (i10 < i14 || i14 <= i12) {
                    i13 = i12 + 1;
                }
            }
            objArr[i10] = obj;
            i10 = i12;
        }
    }

    public m(int i10) {
        this(i10, 0.75f);
    }

    public m(int i10, float f) {
        this.f3996a = f;
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(i10 - 1));
        this.b = iNumberOfLeadingZeros - 1;
        this.d = (int) (f * iNumberOfLeadingZeros);
        this.e = new Object[iNumberOfLeadingZeros];
    }
}
