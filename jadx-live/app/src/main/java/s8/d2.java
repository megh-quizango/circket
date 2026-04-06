package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class d2 extends o8.a {
    public final k8.n o;
    public final k8.d p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Object f3275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3276r;

    public d2(g8.r rVar, k8.n nVar, k8.d dVar) {
        super(rVar);
        this.o = nVar;
        this.p = dVar;
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        if (this.m) {
            return;
        }
        int i10 = this.n;
        g8.r rVar = this.f2754j;
        if (i10 != 0) {
            rVar.onNext(obj);
            return;
        }
        try {
            Object objApply = this.o.apply(obj);
            if (this.f3276r) {
                k8.d dVar = this.p;
                Object obj2 = this.f3275q;
                ((b4.c) dVar).getClass();
                boolean zA = m8.i.a(obj2, objApply);
                this.f3275q = objApply;
                if (zA) {
                    return;
                }
            } else {
                this.f3276r = true;
                this.f3275q = objApply;
            }
            rVar.onNext(obj);
        } catch (Throwable th) {
            a(th);
        }
    }

    @Override // n8.f
    public final Object poll() {
        while (true) {
            Object objPoll = this.l.poll();
            if (objPoll == null) {
                return null;
            }
            Object objApply = this.o.apply(objPoll);
            if (!this.f3276r) {
                this.f3276r = true;
                this.f3275q = objApply;
                return objPoll;
            }
            Object obj = this.f3275q;
            ((b4.c) this.p).getClass();
            if (!m8.i.a(obj, objApply)) {
                this.f3275q = objApply;
                return objPoll;
            }
            this.f3275q = objApply;
        }
    }
}
