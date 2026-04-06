package o8;

import ea.f0;
import g8.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements r, n8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f2754j;
    public i8.b k;
    public n8.b l;
    public boolean m;
    public int n;

    public a(r rVar) {
        this.f2754j = rVar;
    }

    public final void a(Throwable th) {
        f0.b0(th);
        this.k.dispose();
        onError(th);
    }

    @Override // n8.c
    public int b(int i10) {
        n8.b bVar = this.l;
        if (bVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int iB = bVar.b(i10);
        if (iB == 0) {
            return iB;
        }
        this.n = iB;
        return iB;
    }

    @Override // n8.f
    public void clear() {
        this.l.clear();
    }

    @Override // i8.b
    public final void dispose() {
        this.k.dispose();
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return this.l.isEmpty();
    }

    @Override // n8.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // g8.r
    public void onComplete() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.f2754j.onComplete();
    }

    @Override // g8.r
    public void onError(Throwable th) {
        if (this.m) {
            com.bumptech.glide.d.d0(th);
        } else {
            this.m = true;
            this.f2754j.onError(th);
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        if (l8.c.f(this.k, bVar)) {
            this.k = bVar;
            if (bVar instanceof n8.b) {
                this.l = (n8.b) bVar;
            }
            this.f2754j.onSubscribe(this);
        }
    }
}
