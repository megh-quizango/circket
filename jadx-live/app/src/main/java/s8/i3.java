package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class i3 extends o8.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g8.r f3353j;
    public final Object[] k;
    public int l;
    public boolean m;
    public volatile boolean n;

    public i3(g8.r rVar, Object[] objArr) {
        this.f3353j = rVar;
        this.k = objArr;
    }

    @Override // n8.c
    public final int b(int i10) {
        this.m = true;
        return 1;
    }

    @Override // n8.f
    public final void clear() {
        this.l = this.k.length;
    }

    @Override // i8.b
    public final void dispose() {
        this.n = true;
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return this.l == this.k.length;
    }

    @Override // n8.f
    public final Object poll() {
        int i10 = this.l;
        Object[] objArr = this.k;
        if (i10 == objArr.length) {
            return null;
        }
        this.l = i10 + 1;
        Object obj = objArr[i10];
        m8.i.b(obj, "The array element is null");
        return obj;
    }
}
