package u3;

import android.os.StrictMode;
import android.util.Log;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import s8.d8;
import s8.ea;
import s8.fa;
import s8.p5;
import s8.s1;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3789j;
    public final Object k;
    public final Object l;

    public /* synthetic */ z(int i10, Object obj, Object obj2) {
        this.f3789j = i10;
        this.l = obj;
        this.k = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thA;
        switch (this.f3789j) {
            case 0:
                y yVar = (y) this.l;
                Future future = (Future) this.k;
                if ((future instanceof v3.a) && (thA = ((v3.a) future).a()) != null) {
                    yVar.onFailure(thA);
                    return;
                }
                try {
                    if (!future.isDone()) {
                        throw new IllegalStateException(ea.f0.K("Future was expected to be done: %s", future));
                    }
                    boolean z10 = false;
                    Future future2 = future;
                    while (true) {
                        try {
                            Object obj = future2.get();
                            if (z10) {
                                Thread.currentThread().interrupt();
                            }
                            yVar.onSuccess(obj);
                            return;
                        } catch (InterruptedException unused) {
                            z10 = true;
                            future2 = future2;
                        } catch (Throwable th) {
                            if (z10) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    yVar.onFailure(e.getCause());
                    return;
                } catch (Throwable th2) {
                    yVar.onFailure(th2);
                    return;
                }
                break;
            case 1:
                o0.c cVar = (o0.c) this.l;
                if (cVar.m) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.k).run();
                    return;
                } catch (Throwable th3) {
                    cVar.l.getClass();
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th3);
                        return;
                    }
                    return;
                }
            case 2:
                ((s1) this.l).f3465j.onNext(this.k);
                return;
            case 3:
                ((g8.p) ((d8) this.l).f3248j).subscribe((p5) this.k);
                return;
            case 4:
                fa faVar = (fa) this.l;
                faVar.l.offer(new ea((c9.f) this.k, false));
                if (faVar.m0()) {
                    faVar.q0();
                    return;
                }
                return;
            case 5:
                ((v8.u) this.k).m = true;
                ((v8.v) this.l).f3909j.remove((v8.u) this.k);
                return;
            default:
                s0.b0 b0VarA = s0.b0.a();
                b0VarA.getClass();
                f1.q.a();
                b0VarA.d.set(true);
                ((y0.e) this.l).k.k = true;
                ((y0.e) this.l).f4007j.getViewTreeObserver().removeOnDrawListener((y0.e) this.k);
                ((y0.e) this.l).k.f4008j.clear();
                return;
        }
    }

    public String toString() {
        switch (this.f3789j) {
            case 0:
                l0.h hVar = new l0.h(z.class.getSimpleName());
                y yVar = (y) this.l;
                d0.c cVar = new d0.c(16, false);
                ((d0.c) hVar.m).l = cVar;
                hVar.m = cVar;
                cVar.k = yVar;
                return hVar.toString();
            default:
                return super.toString();
        }
    }

    public z(f0 f0Var, y yVar) {
        this.f3789j = 0;
        this.k = f0Var;
        this.l = yVar;
    }
}
