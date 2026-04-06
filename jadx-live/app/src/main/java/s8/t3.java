package s8;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class t3 extends s8.a {
    public final k8.n k;
    public final k8.n l;
    public final int m;
    public final boolean n;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class a extends AtomicInteger implements g8.r, i8.b {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final Object f3473r = new Object();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final g8.r f3474j;
        public final k8.n k;
        public final k8.n l;
        public final int m;
        public final boolean n;
        public i8.b p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final AtomicBoolean f3475q = new AtomicBoolean();
        public final ConcurrentHashMap o = new ConcurrentHashMap();

        public a(g8.r rVar, k8.n nVar, k8.n nVar2, int i10, boolean z10) {
            this.f3474j = rVar;
            this.k = nVar;
            this.l = nVar2;
            this.m = i10;
            this.n = z10;
            lazySet(1);
        }

        @Override // i8.b
        public final void dispose() {
            if (this.f3475q.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.p.dispose();
            }
        }

        @Override // g8.r
        public final void onComplete() {
            ArrayList arrayList = new ArrayList(this.o.values());
            this.o.clear();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                v3 v3Var = ((u3) obj).k;
                v3Var.n = true;
                v3Var.a();
            }
            this.f3474j.onComplete();
        }

        @Override // g8.r
        public final void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.o.values());
            this.o.clear();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                v3 v3Var = ((u3) obj).k;
                v3Var.o = th;
                v3Var.n = true;
                v3Var.a();
            }
            this.f3474j.onError(th);
        }

        @Override // g8.r
        public final void onNext(Object obj) {
            try {
                Object objApply = this.k.apply(obj);
                Object obj2 = objApply != null ? objApply : f3473r;
                ConcurrentHashMap concurrentHashMap = this.o;
                u3 u3Var = (u3) concurrentHashMap.get(obj2);
                if (u3Var == null) {
                    if (this.f3475q.get()) {
                        return;
                    }
                    u3 u3Var2 = new u3(objApply, new v3(this.m, this, objApply, this.n));
                    concurrentHashMap.put(obj2, u3Var2);
                    getAndIncrement();
                    this.f3474j.onNext(u3Var2);
                    u3Var = u3Var2;
                }
                try {
                    Object objApply2 = this.l.apply(obj);
                    m8.i.b(objApply2, "The value supplied is null");
                    v3 v3Var = u3Var.k;
                    v3Var.k.offer(objApply2);
                    v3Var.a();
                } catch (Throwable th) {
                    ea.f0.b0(th);
                    this.p.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                ea.f0.b0(th2);
                this.p.dispose();
                onError(th2);
            }
        }

        @Override // g8.r
        public final void onSubscribe(i8.b bVar) {
            if (l8.c.f(this.p, bVar)) {
                this.p = bVar;
                this.f3474j.onSubscribe(this);
            }
        }
    }

    public t3(g8.p pVar, k8.n nVar, k8.n nVar2, int i10, boolean z10) {
        super(pVar);
        this.k = nVar;
        this.l = nVar2;
        this.m = i10;
        this.n = z10;
    }

    @Override // g8.l
    public final void subscribeActual(g8.r rVar) {
        ((g8.p) this.f3248j).subscribe(new a(rVar, this.k, this.l, this.m, this.n));
    }
}
