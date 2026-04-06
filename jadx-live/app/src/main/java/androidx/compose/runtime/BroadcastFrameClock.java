package androidx.compose.runtime;

import androidx.collection.MutableObjectList;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.internal.StabilityInferred;
import d9.r0;
import d9.u;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class BroadcastFrameClock implements MonotonicFrameClock {
    public static final int $stable = 8;
    private MutableObjectList<FrameAwaiter<?>> awaiters;
    private Throwable failureCause;
    private final Object lock;
    private final s9.a onNewAwaiters;
    private final AtomicInt pendingAwaitersCountUnlocked;
    private MutableObjectList<FrameAwaiter<?>> spareList;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AtomicAwaitersCount {
        private static final int COUNT_BITS = 27;
        public static final Companion Companion = new Companion(null);
        private static final int VERSION_BITS = 4;
        private final AtomicInt value;

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
                this();
            }

            private Companion() {
            }
        }

        private /* synthetic */ AtomicAwaitersCount(AtomicInt atomicInt) {
            this.value = atomicInt;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ AtomicAwaitersCount m3389boximpl(AtomicInt atomicInt) {
            return new AtomicAwaitersCount(atomicInt);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        private static AtomicInt m3391constructorimpl(AtomicInt atomicInt) {
            return atomicInt;
        }

        /* JADX INFO: renamed from: decrementCount-impl, reason: not valid java name */
        public static final void m3392decrementCountimpl(AtomicInt atomicInt, int i10) {
            int i11;
            do {
                i11 = atomicInt.get();
            } while (!atomicInt.compareAndSet(i11, ((i11 >>> 27) & 15) == i10 ? i11 - 1 : i11));
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3393equalsimpl(AtomicInt atomicInt, Object obj) {
            return (obj instanceof AtomicAwaitersCount) && s.b(atomicInt, ((AtomicAwaitersCount) obj).m3404unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3394equalsimpl0(AtomicInt atomicInt, AtomicInt atomicInt2) {
            return s.b(atomicInt, atomicInt2);
        }

        /* JADX INFO: renamed from: getCount-impl, reason: not valid java name */
        private static final int m3395getCountimpl(AtomicInt atomicInt, int i10) {
            return 134217727 & i10;
        }

        /* JADX INFO: renamed from: getVersion-impl, reason: not valid java name */
        private static final int m3396getVersionimpl(AtomicInt atomicInt, int i10) {
            return (i10 >>> 27) & 15;
        }

        /* JADX INFO: renamed from: hasAwaiters-impl, reason: not valid java name */
        public static final boolean m3397hasAwaitersimpl(AtomicInt atomicInt) {
            return (atomicInt.get() & 134217727) > 0;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3398hashCodeimpl(AtomicInt atomicInt) {
            return atomicInt.hashCode();
        }

        /* JADX INFO: renamed from: incrementCountAndGetVersion-impl, reason: not valid java name */
        public static final int m3399incrementCountAndGetVersionimpl(AtomicInt atomicInt, s9.a aVar) {
            int i10;
            int i11;
            do {
                i10 = atomicInt.get();
                i11 = i10 + 1;
            } while (!atomicInt.compareAndSet(i10, i11));
            if ((134217727 & i11) == 1) {
                aVar.invoke();
            }
            return (i11 >>> 27) & 15;
        }

        /* JADX INFO: renamed from: incrementVersionAndResetCount-impl, reason: not valid java name */
        public static final void m3400incrementVersionAndResetCountimpl(AtomicInt atomicInt) {
            int i10;
            do {
                i10 = atomicInt.get();
            } while (!atomicInt.compareAndSet(i10, m3401packimpl(atomicInt, ((i10 >>> 27) & 15) + 1, 0)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: pack-impl, reason: not valid java name */
        public static final int m3401packimpl(AtomicInt atomicInt, int i10, int i11) {
            return ((i10 & 15) << 27) | (134217727 & i11);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3402toStringimpl(AtomicInt atomicInt) {
            int i10 = atomicInt.get();
            StringBuilder sb = new StringBuilder("AtomicAwaitersCount(version = ");
            sb.append((i10 >>> 27) & 15);
            sb.append(", count = ");
            return a5.a.m(sb, i10 & 134217727, ')');
        }

        /* JADX INFO: renamed from: update-impl, reason: not valid java name */
        private static final int m3403updateimpl(AtomicInt atomicInt, s9.c cVar) {
            int i10;
            int iIntValue;
            do {
                i10 = atomicInt.get();
                iIntValue = ((Number) cVar.invoke(Integer.valueOf(i10))).intValue();
            } while (!atomicInt.compareAndSet(i10, iIntValue));
            return iIntValue;
        }

        public boolean equals(Object obj) {
            return m3393equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m3398hashCodeimpl(this.value);
        }

        public String toString() {
            return m3402toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ AtomicInt m3404unboximpl() {
            return this.value;
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static AtomicInt m3390constructorimpl() {
            return m3391constructorimpl(new AtomicInt(0));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class FrameAwaiter<R> {
        private ea.i continuation;
        private s9.c onFrame;

        public FrameAwaiter(s9.c cVar, ea.i iVar) {
            this.onFrame = cVar;
            this.continuation = iVar;
        }

        public final void cancel() {
            this.onFrame = null;
            this.continuation = null;
        }

        public final void resume(long j10) {
            ea.i iVar;
            Object objD;
            s9.c cVar = this.onFrame;
            if (cVar == null || (iVar = this.continuation) == null) {
                return;
            }
            try {
                int i10 = u.f1836j;
                objD = cVar.invoke(Long.valueOf(j10));
            } catch (Throwable th) {
                int i11 = u.f1836j;
                objD = com.bumptech.glide.d.D(th);
            }
            iVar.resumeWith(objD);
        }

        public final void resumeWithException(Throwable th) {
            ea.i iVar = this.continuation;
            if (iVar != null) {
                int i10 = u.f1836j;
                iVar.resumeWith(com.bumptech.glide.d.D(th));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BroadcastFrameClock() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void cancel$default(BroadcastFrameClock broadcastFrameClock, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = new CancellationException("clock cancelled");
        }
        broadcastFrameClock.cancel(cancellationException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(Throwable th) {
        int i10;
        synchronized (this.lock) {
            try {
                if (this.failureCause != null) {
                    return;
                }
                this.failureCause = th;
                MutableObjectList<FrameAwaiter<?>> mutableObjectList = this.awaiters;
                Object[] objArr = mutableObjectList.content;
                int i11 = mutableObjectList._size;
                for (int i12 = 0; i12 < i11; i12++) {
                    ((FrameAwaiter) objArr[i12]).resumeWithException(th);
                }
                this.awaiters.clear();
                AtomicInt atomicInt = this.pendingAwaitersCountUnlocked;
                do {
                    i10 = atomicInt.get();
                } while (!atomicInt.compareAndSet(i10, AtomicAwaitersCount.m3401packimpl(atomicInt, ((i10 >>> 27) & 15) + 1, 0)));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void cancel(CancellationException cancellationException) {
        fail(cancellationException);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, i9.j
    public <R> R fold(R r10, s9.e eVar) {
        return (R) MonotonicFrameClock.DefaultImpls.fold(this, r10, eVar);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, i9.j
    public <E extends i9.h> E get(i9.i iVar) {
        return (E) MonotonicFrameClock.DefaultImpls.get(this, iVar);
    }

    public final boolean getHasAwaiters() {
        return (this.pendingAwaitersCountUnlocked.get() & 134217727) > 0;
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, i9.j
    public i9.j minusKey(i9.i iVar) {
        return MonotonicFrameClock.DefaultImpls.minusKey(this, iVar);
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock, i9.j
    public i9.j plus(i9.j jVar) {
        return MonotonicFrameClock.DefaultImpls.plus(this, jVar);
    }

    public final void sendFrame(long j10) {
        int i10;
        int i11;
        synchronized (this.lock) {
            try {
                MutableObjectList<FrameAwaiter<?>> mutableObjectList = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = mutableObjectList;
                AtomicInt atomicInt = this.pendingAwaitersCountUnlocked;
                do {
                    i10 = atomicInt.get();
                } while (!atomicInt.compareAndSet(i10, AtomicAwaitersCount.m3401packimpl(atomicInt, ((i10 >>> 27) & 15) + 1, 0)));
                int size = mutableObjectList.getSize();
                for (i11 = 0; i11 < size; i11++) {
                    mutableObjectList.get(i11).resume(j10);
                }
                mutableObjectList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.MonotonicFrameClock
    public <R> Object withFrameNanos(s9.c cVar, i9.e<? super R> eVar) {
        int i10;
        int i11;
        boolean z10 = true;
        ea.k kVar = new ea.k(j9.f.b(eVar), 1);
        kVar.u();
        final FrameAwaiter frameAwaiter = new FrameAwaiter(cVar, kVar);
        final j0 j0Var = new j0();
        j0Var.f2477j = -1;
        synchronized (this.lock) {
            Throwable th = this.failureCause;
            if (th != null) {
                int i12 = u.f1836j;
                kVar.resumeWith(com.bumptech.glide.d.D(th));
            } else {
                AtomicInt atomicInt = this.pendingAwaitersCountUnlocked;
                do {
                    i10 = atomicInt.get();
                    i11 = i10 + 1;
                } while (!atomicInt.compareAndSet(i10, i11));
                if ((134217727 & i11) != 1) {
                    z10 = false;
                }
                j0Var.f2477j = (i11 >>> 27) & 15;
                this.awaiters.add(frameAwaiter);
                kVar.q(new s9.c() { // from class: androidx.compose.runtime.BroadcastFrameClock$withFrameNanos$2$2
                    @Override // s9.c
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Throwable) obj);
                        return r0.f1833a;
                    }

                    public final void invoke(Throwable th2) {
                        int i13;
                        frameAwaiter.cancel();
                        AtomicInt atomicInt2 = this.pendingAwaitersCountUnlocked;
                        int i14 = j0Var.f2477j;
                        do {
                            i13 = atomicInt2.get();
                        } while (!atomicInt2.compareAndSet(i13, ((i13 >>> 27) & 15) == i14 ? i13 - 1 : i13));
                    }
                });
                if (z10 && this.onNewAwaiters != null) {
                    try {
                        this.onNewAwaiters.invoke();
                    } catch (Throwable th2) {
                        fail(th2);
                    }
                }
            }
        }
        Object objT = kVar.t();
        j9.a aVar = j9.a.f2417j;
        return objT;
    }

    public BroadcastFrameClock(s9.a aVar) {
        this.onNewAwaiters = aVar;
        this.lock = new Object();
        this.pendingAwaitersCountUnlocked = AtomicAwaitersCount.m3390constructorimpl();
        this.awaiters = new MutableObjectList<>(0, 1, null);
        this.spareList = new MutableObjectList<>(0, 1, null);
    }

    public /* synthetic */ BroadcastFrameClock(s9.a aVar, int i10, kotlin.jvm.internal.k kVar) {
        this((i10 & 1) != 0 ? null : aVar);
    }
}
