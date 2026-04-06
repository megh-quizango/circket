package o8;

import g8.r;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class i extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f2758j;
    public Object k;

    public i(r rVar) {
        this.f2758j = rVar;
    }

    public final void a(Object obj) {
        int i10 = get();
        if ((i10 & 54) != 0) {
            return;
        }
        r rVar = this.f2758j;
        if (i10 == 8) {
            this.k = obj;
            lazySet(16);
            rVar.onNext(null);
        } else {
            lazySet(2);
            rVar.onNext(obj);
        }
        if (get() != 4) {
            rVar.onComplete();
        }
    }

    @Override // n8.c
    public final int b(int i10) {
        lazySet(8);
        return 2;
    }

    @Override // n8.f
    public final void clear() {
        lazySet(32);
        this.k = null;
    }

    @Override // i8.b
    public void dispose() {
        set(4);
        this.k = null;
    }

    @Override // n8.f
    public final boolean isEmpty() {
        return get() != 16;
    }

    public void onSuccess(Object obj) {
        a(obj);
    }

    @Override // n8.f
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.k;
        this.k = null;
        lazySet(32);
        return obj;
    }
}
