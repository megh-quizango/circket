package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;
import d9.r0;
import d9.u;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class Latch {
    public static final int $stable = 8;
    private final Object lock = new Object();
    private List<i9.e<r0>> awaiters = new ArrayList();
    private List<i9.e<r0>> spareList = new ArrayList();
    private boolean _isOpen = true;

    public final Object await(i9.e<? super r0> eVar) {
        if (isOpen()) {
            return r0.f1833a;
        }
        final ea.k kVar = new ea.k(j9.f.b(eVar), 1);
        kVar.u();
        synchronized (this.lock) {
            this.awaiters.add(kVar);
        }
        kVar.q(new s9.c() { // from class: androidx.compose.runtime.Latch$await$2$2
            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return r0.f1833a;
            }

            public final void invoke(Throwable th) {
                Object obj = this.this$0.lock;
                Latch latch = this.this$0;
                ea.i iVar = kVar;
                synchronized (obj) {
                    latch.awaiters.remove(iVar);
                }
            }
        });
        Object objT = kVar.t();
        return objT == j9.a.f2417j ? objT : r0.f1833a;
    }

    public final void closeLatch() {
        synchronized (this.lock) {
            this._isOpen = false;
        }
    }

    public final boolean isOpen() {
        boolean z10;
        synchronized (this.lock) {
            z10 = this._isOpen;
        }
        return z10;
    }

    public final void openLatch() {
        synchronized (this.lock) {
            try {
                if (isOpen()) {
                    return;
                }
                List<i9.e<r0>> list = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = list;
                this._isOpen = true;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    i9.e<r0> eVar = list.get(i10);
                    int i11 = u.f1836j;
                    eVar.resumeWith(r0.f1833a);
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final <R> R withClosed(s9.a aVar) {
        closeLatch();
        try {
            return (R) aVar.invoke();
        } finally {
            openLatch();
        }
    }
}
