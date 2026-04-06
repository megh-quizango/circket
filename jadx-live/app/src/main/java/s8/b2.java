package s8;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b2 extends o8.a {
    public final Collection o;
    public final k8.n p;

    public b2(g8.r rVar, k8.n nVar, Collection collection) {
        super(rVar);
        this.p = nVar;
        this.o = collection;
    }

    @Override // o8.a, n8.f
    public final void clear() {
        this.o.clear();
        super.clear();
    }

    @Override // o8.a, g8.r
    public final void onComplete() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.o.clear();
        this.f2754j.onComplete();
    }

    @Override // o8.a, g8.r
    public final void onError(Throwable th) {
        if (this.m) {
            com.bumptech.glide.d.d0(th);
            return;
        }
        this.m = true;
        this.o.clear();
        this.f2754j.onError(th);
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.m) {
            return;
        }
        int i10 = this.n;
        g8.r rVar = this.f2754j;
        if (i10 != 0) {
            rVar.onNext(null);
            return;
        }
        try {
            Object objApply = this.p.apply(obj);
            m8.i.b(objApply, "The keySelector returned a null key");
            if (this.o.add(objApply)) {
                rVar.onNext(obj);
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    @Override // n8.f
    public final Object poll() {
        Object objPoll;
        Object objApply;
        do {
            objPoll = this.l.poll();
            if (objPoll == null) {
                break;
            }
            objApply = this.p.apply(objPoll);
            m8.i.b(objApply, "The keySelector returned a null key");
        } while (!this.o.add(objApply));
        return objPoll;
    }
}
