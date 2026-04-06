package x8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3986a;
    public final Object[] b;
    public Object[] c;
    public int d;

    public a(int i10) {
        this.f3986a = i10;
        Object[] objArr = new Object[i10 + 1];
        this.b = objArr;
        this.c = objArr;
    }

    public final void a(Object obj) {
        int i10 = this.d;
        int i11 = this.f3986a;
        if (i10 == i11) {
            Object[] objArr = new Object[i11 + 1];
            this.c[i11] = objArr;
            this.c = objArr;
            i10 = 0;
        }
        this.c[i10] = obj;
        this.d = i10 + 1;
    }
}
