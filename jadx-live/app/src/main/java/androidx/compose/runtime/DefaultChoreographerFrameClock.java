package androidx.compose.runtime;

import android.view.Choreographer;
import androidx.compose.runtime.MonotonicFrameClock;
import d9.r0;
import d9.u;
import ea.f0;
import ea.p0;
import ja.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class DefaultChoreographerFrameClock implements MonotonicFrameClock {
    public static final DefaultChoreographerFrameClock INSTANCE = new DefaultChoreographerFrameClock();
    private static final Choreographer choreographer;

    static {
        la.d dVar = p0.f1961a;
        choreographer = (Choreographer) f0.U(p.f2435a.m, new DefaultChoreographerFrameClock$choreographer$1(null));
    }

    private DefaultChoreographerFrameClock() {
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, i9.j
    public <R> R fold(R r10, s9.e eVar) {
        return (R) MonotonicFrameClock.DefaultImpls.fold(this, r10, eVar);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, i9.j
    public <E extends i9.h> E get(i9.i iVar) {
        return (E) MonotonicFrameClock.DefaultImpls.get(this, iVar);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, i9.j
    public i9.j minusKey(i9.i iVar) {
        return MonotonicFrameClock.DefaultImpls.minusKey(this, iVar);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, i9.j
    public i9.j plus(i9.j jVar) {
        return MonotonicFrameClock.DefaultImpls.plus(this, jVar);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock
    public <R> Object withFrameNanos(final s9.c cVar, i9.e<? super R> eVar) {
        final ea.k kVar = new ea.k(j9.f.b(eVar), 1);
        kVar.u();
        final Choreographer.FrameCallback frameCallback = new Choreographer.FrameCallback() { // from class: androidx.compose.runtime.DefaultChoreographerFrameClock$withFrameNanos$2$callback$1
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                Object objD;
                ea.i iVar = kVar;
                DefaultChoreographerFrameClock defaultChoreographerFrameClock = DefaultChoreographerFrameClock.INSTANCE;
                s9.c cVar2 = cVar;
                try {
                    int i10 = u.f1836j;
                    objD = cVar2.invoke(Long.valueOf(j10));
                } catch (Throwable th) {
                    int i11 = u.f1836j;
                    objD = com.bumptech.glide.d.D(th);
                }
                iVar.resumeWith(objD);
            }
        };
        choreographer.postFrameCallback(frameCallback);
        kVar.q(new s9.c() { // from class: androidx.compose.runtime.DefaultChoreographerFrameClock$withFrameNanos$2$1
            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return r0.f1833a;
            }

            public final void invoke(Throwable th) {
                DefaultChoreographerFrameClock.choreographer.removeFrameCallback(frameCallback);
            }
        });
        Object objT = kVar.t();
        j9.a aVar = j9.a.f2417j;
        return objT;
    }
}
