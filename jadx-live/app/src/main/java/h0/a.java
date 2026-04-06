package h0;

import g8.l;
import java.util.concurrent.Callable;
import k8.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Callable, n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2211j;
    public final Object k;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2211j = i10;
        this.k = obj;
    }

    @Override // k8.n
    public Object apply(Object obj) {
        return this.k;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f2211j) {
            case 0:
                synchronized (((e) this.k)) {
                    try {
                        e eVar = (e) this.k;
                        if (eVar.f2216r == null) {
                            return null;
                        }
                        eVar.n();
                        if (((e) this.k).g()) {
                            ((e) this.k).l();
                            ((e) this.k).f2218t = 0;
                        }
                        return null;
                    } finally {
                    }
                }
            case 1:
                return this.k;
            case 2:
                return ((l) this.k).replay();
            default:
                ((androidx.media3.exoplayer.a) this.k).run();
                return null;
        }
    }
}
