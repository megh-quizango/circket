package v8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Runnable f3908j;
    public final long k;
    public final int l;
    public volatile boolean m;

    public u(Runnable runnable, Long l, int i10) {
        this.f3908j = runnable;
        this.k = l.longValue();
        this.l = i10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        u uVar = (u) obj;
        long j10 = this.k;
        long j11 = uVar.k;
        int i10 = j10 < j11 ? -1 : j10 > j11 ? 1 : 0;
        if (i10 != 0) {
            return i10;
        }
        int i11 = uVar.l;
        int i12 = this.l;
        if (i12 < i11) {
            return -1;
        }
        return i12 > i11 ? 1 : 0;
    }
}
