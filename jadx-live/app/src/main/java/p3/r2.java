package p3;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r2 extends i1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Object[] f2854r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final r2 f2855s;
    public final transient Object[] m;
    public final transient int n;
    public final transient Object[] o;
    public final transient int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final transient int f2856q;

    static {
        Object[] objArr = new Object[0];
        f2854r = objArr;
        f2855s = new r2(objArr, 0, objArr, 0, 0);
    }

    public r2(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.m = objArr;
        this.n = i10;
        this.o = objArr2;
        this.p = i11;
        this.f2856q = i12;
    }

    @Override // p3.n0
    public final int b(int i10, Object[] objArr) {
        Object[] objArr2 = this.m;
        int i11 = this.f2856q;
        System.arraycopy(objArr2, 0, objArr, i10, i11);
        return i10 + i11;
    }

    @Override // p3.n0
    public final Object[] c() {
        return this.m;
    }

    @Override // p3.n0, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.o;
            if (objArr.length != 0) {
                int iR = v.r(obj);
                while (true) {
                    int i10 = iR & this.p;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iR = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // p3.n0
    public final int d() {
        return this.f2856q;
    }

    @Override // p3.n0
    public final int e() {
        return 0;
    }

    @Override // p3.n0
    public final boolean f() {
        return false;
    }

    @Override // p3.n0
    /* JADX INFO: renamed from: g */
    public final c3 iterator() {
        return a().listIterator(0);
    }

    @Override // p3.i1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.n;
    }

    @Override // p3.i1
    public final s0 k() {
        return s0.h(this.f2856q, this.m);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f2856q;
    }
}
