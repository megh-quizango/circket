package s8;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class o4 implements g8.r, i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3421j;
    public i8.b k;
    public Object l;
    public final Object m;

    public /* synthetic */ o4(Object obj, int i10) {
        this.f3421j = i10;
        this.m = obj;
    }

    @Override // i8.b
    public final void dispose() {
        switch (this.f3421j) {
            case 0:
                this.k.dispose();
                this.k = l8.c.f2560j;
                break;
            case 1:
                this.l = null;
                this.k.dispose();
                break;
            case 2:
                this.k.dispose();
                break;
            default:
                this.k.dispose();
                break;
        }
    }

    @Override // g8.r
    public final void onComplete() {
        switch (this.f3421j) {
            case 0:
                g8.i iVar = (g8.i) this.m;
                this.k = l8.c.f2560j;
                Object obj = this.l;
                if (obj == null) {
                    iVar.onComplete();
                } else {
                    this.l = null;
                    iVar.onSuccess(obj);
                }
                break;
            case 1:
                g8.r rVar = (g8.r) this.m;
                Object obj2 = this.l;
                if (obj2 != null) {
                    this.l = null;
                    rVar.onNext(obj2);
                }
                rVar.onComplete();
                break;
            case 2:
                Collection collection = (Collection) this.l;
                this.l = null;
                g8.r rVar2 = (g8.r) this.m;
                rVar2.onNext(collection);
                rVar2.onComplete();
                break;
            default:
                Collection collection2 = (Collection) this.l;
                this.l = null;
                ((g8.x) this.m).onSuccess(collection2);
                break;
        }
    }

    @Override // g8.r
    public final void onError(Throwable th) {
        switch (this.f3421j) {
            case 0:
                this.k = l8.c.f2560j;
                this.l = null;
                ((g8.i) this.m).onError(th);
                break;
            case 1:
                this.l = null;
                ((g8.r) this.m).onError(th);
                break;
            case 2:
                this.l = null;
                ((g8.r) this.m).onError(th);
                break;
            default:
                this.l = null;
                ((g8.x) this.m).onError(th);
                break;
        }
    }

    @Override // g8.r
    public final void onNext(Object obj) {
        switch (this.f3421j) {
            case 0:
                this.l = obj;
                break;
            case 1:
                this.l = obj;
                break;
            case 2:
                ((Collection) this.l).add(obj);
                break;
            default:
                ((Collection) this.l).add(obj);
                break;
        }
    }

    @Override // g8.r
    public final void onSubscribe(i8.b bVar) {
        switch (this.f3421j) {
            case 0:
                if (l8.c.f(this.k, bVar)) {
                    this.k = bVar;
                    ((g8.i) this.m).onSubscribe(this);
                }
                break;
            case 1:
                if (l8.c.f(this.k, bVar)) {
                    this.k = bVar;
                    ((g8.r) this.m).onSubscribe(this);
                }
                break;
            case 2:
                if (l8.c.f(this.k, bVar)) {
                    this.k = bVar;
                    ((g8.r) this.m).onSubscribe(this);
                }
                break;
            default:
                if (l8.c.f(this.k, bVar)) {
                    this.k = bVar;
                    ((g8.x) this.m).onSubscribe(this);
                }
                break;
        }
    }

    public /* synthetic */ o4(Object obj, Collection collection, int i10) {
        this.f3421j = i10;
        this.m = obj;
        this.l = collection;
    }
}
