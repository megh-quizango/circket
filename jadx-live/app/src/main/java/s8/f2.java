package s8;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f2 extends o8.a {
    public final /* synthetic */ int o;
    public final Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f2(g8.r rVar, Object obj, int i10) {
        super(rVar);
        this.o = i10;
        this.p = obj;
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.o) {
            case 0:
                this.f2754j.onNext(obj);
                if (this.n == 0) {
                    try {
                        ((k8.f) this.p).accept(obj);
                    } catch (Throwable th) {
                        a(th);
                        return;
                    }
                }
                break;
            case 1:
                int i10 = this.n;
                g8.r rVar = this.f2754j;
                if (i10 != 0) {
                    rVar.onNext(null);
                } else {
                    try {
                        if (((k8.o) this.p).test(obj)) {
                            rVar.onNext(obj);
                        }
                    } catch (Throwable th2) {
                        a(th2);
                        return;
                    }
                }
                break;
            default:
                if (!this.m) {
                    int i11 = this.n;
                    g8.r rVar2 = this.f2754j;
                    if (i11 != 0) {
                        rVar2.onNext(null);
                    } else {
                        try {
                            Object objApply = ((k8.n) this.p).apply(obj);
                            m8.i.b(objApply, "The mapper function returned a null value.");
                            rVar2.onNext(objApply);
                        } catch (Throwable th3) {
                            a(th3);
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // n8.f
    public final Object poll() {
        Object objPoll;
        switch (this.o) {
            case 0:
                Object objPoll2 = this.l.poll();
                if (objPoll2 != null) {
                    ((k8.f) this.p).accept(objPoll2);
                }
                return objPoll2;
            case 1:
                break;
            default:
                Object objPoll3 = this.l.poll();
                if (objPoll3 == null) {
                    return null;
                }
                Object objApply = ((k8.n) this.p).apply(objPoll3);
                m8.i.b(objApply, "The mapper function returned a null value.");
                return objApply;
        }
        do {
            objPoll = this.l.poll();
            if (objPoll != null) {
            }
            return objPoll;
        } while (!((k8.o) this.p).test(objPoll));
        return objPoll;
    }
}
