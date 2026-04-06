package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class r5 extends o8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3454j;
    public final g8.r k;
    public final long l;
    public long m;
    public boolean n;

    public /* synthetic */ r5(g8.r rVar, long j10, long j11, int i10) {
        this.f3454j = i10;
        this.k = rVar;
        this.m = j10;
        this.l = j11;
    }

    @Override // n8.c
    public final int b(int i10) {
        switch (this.f3454j) {
            case 0:
                this.n = true;
                break;
            default:
                this.n = true;
                break;
        }
        return 1;
    }

    @Override // n8.f
    public final void clear() {
        switch (this.f3454j) {
            case 0:
                this.m = this.l;
                lazySet(1);
                break;
            default:
                this.m = this.l;
                lazySet(1);
                break;
        }
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3454j) {
            case 0:
                set(1);
                break;
            default:
                set(1);
                break;
        }
    }

    @Override // n8.f
    public final boolean isEmpty() {
        switch (this.f3454j) {
            case 0:
                if (this.m == this.l) {
                }
                break;
            default:
                if (this.m == this.l) {
                }
                break;
        }
        return false;
    }

    @Override // n8.f
    public final Object poll() {
        switch (this.f3454j) {
            case 0:
                long j10 = this.m;
                if (j10 == this.l) {
                    lazySet(1);
                } else {
                    this.m = 1 + j10;
                }
                break;
            default:
                long j11 = this.m;
                if (j11 == this.l) {
                    lazySet(1);
                } else {
                    this.m = 1 + j11;
                }
                break;
        }
        return null;
    }
}
