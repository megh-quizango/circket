package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import d9.r0;
import d9.u;
import ea.k;
import ea.p0;
import ea.y;
import ja.p;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class WithLifecycleStateKt {

    /* JADX INFO: renamed from: androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 implements s9.a {
        final /* synthetic */ s9.a $block;

        public AnonymousClass2(s9.a aVar) {
            this.$block = aVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [R, java.lang.Object] */
        @Override // s9.a
        public final R invoke() {
            return this.$block.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.lifecycle.LifecycleObserver, androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1] */
    public static final <R> Object suspendWithStateAtLeastUnchecked(final Lifecycle lifecycle, final Lifecycle.State state, boolean z10, final y yVar, final s9.a aVar, i9.e<? super R> eVar) {
        final k kVar = new k(j9.f.b(eVar), 1);
        kVar.u();
        final ?? r72 = new LifecycleEventObserver() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Object objD;
                s.g(source, "source");
                s.g(event, "event");
                if (event != Lifecycle.Event.Companion.upTo(state)) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        lifecycle.removeObserver(this);
                        ea.i iVar = kVar;
                        int i10 = u.f1836j;
                        iVar.resumeWith(com.bumptech.glide.d.D(new LifecycleDestroyedException()));
                        return;
                    }
                    return;
                }
                lifecycle.removeObserver(this);
                ea.i iVar2 = kVar;
                s9.a aVar2 = aVar;
                try {
                    int i11 = u.f1836j;
                    objD = aVar2.invoke();
                } catch (Throwable th) {
                    int i12 = u.f1836j;
                    objD = com.bumptech.glide.d.D(th);
                }
                iVar2.resumeWith(objD);
            }
        };
        if (z10) {
            yVar.dispatch(i9.k.f2339j, new Runnable() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$1
                @Override // java.lang.Runnable
                public final void run() {
                    lifecycle.addObserver(r72);
                }
            });
        } else {
            lifecycle.addObserver(r72);
        }
        kVar.q(new s9.c() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2
            @Override // s9.c
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return r0.f1833a;
            }

            public final void invoke(Throwable th) {
                y yVar2 = yVar;
                i9.k kVar2 = i9.k.f2339j;
                if (!yVar2.isDispatchNeeded(kVar2)) {
                    lifecycle.removeObserver(r72);
                    return;
                }
                y yVar3 = yVar;
                final Lifecycle lifecycle2 = lifecycle;
                final WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 = r72;
                yVar3.dispatch(kVar2, new Runnable() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        lifecycle2.removeObserver(withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1);
                    }
                });
            }
        });
        Object objT = kVar.t();
        j9.a aVar2 = j9.a.f2417j;
        return objT;
    }

    public static final <R> Object withCreated(Lifecycle lifecycle, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return aVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
    }

    private static final <R> Object withCreated$$forInline(Lifecycle lifecycle, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        throw null;
    }

    public static final <R> Object withResumed(Lifecycle lifecycle, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return aVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
    }

    private static final <R> Object withResumed$$forInline(Lifecycle lifecycle, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        throw null;
    }

    public static final <R> Object withStarted(Lifecycle lifecycle, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return aVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
    }

    private static final <R> Object withStarted$$forInline(Lifecycle lifecycle, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        throw null;
    }

    public static final <R> Object withStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, s9.a aVar, i9.e<? super R> eVar) {
        if (state.compareTo(Lifecycle.State.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
        }
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return aVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
    }

    private static final <R> Object withStateAtLeast$$forInline(Lifecycle lifecycle, Lifecycle.State state, s9.a aVar, i9.e<? super R> eVar) {
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            la.d dVar = p0.f1961a;
            fa.d dVar2 = p.f2435a.m;
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final <R> Object withStateAtLeastUnchecked(Lifecycle lifecycle, Lifecycle.State state, s9.a aVar, i9.e<? super R> eVar) {
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return aVar.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
    }

    private static final <R> Object withStateAtLeastUnchecked$$forInline(Lifecycle lifecycle, Lifecycle.State state, s9.a aVar, i9.e<? super R> eVar) {
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        throw null;
    }

    private static final <R> Object withCreated$$forInline(LifecycleOwner lifecycleOwner, s9.a aVar, i9.e<? super R> eVar) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        throw null;
    }

    private static final <R> Object withResumed$$forInline(LifecycleOwner lifecycleOwner, s9.a aVar, i9.e<? super R> eVar) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        throw null;
    }

    private static final <R> Object withStarted$$forInline(LifecycleOwner lifecycleOwner, s9.a aVar, i9.e<? super R> eVar) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        throw null;
    }

    private static final <R> Object withStateAtLeast$$forInline(LifecycleOwner lifecycleOwner, Lifecycle.State state, s9.a aVar, i9.e<? super R> eVar) {
        lifecycleOwner.getLifecycle();
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            la.d dVar = p0.f1961a;
            fa.d dVar2 = p.f2435a.m;
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final <R> Object withCreated(LifecycleOwner lifecycleOwner, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.CREATED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return aVar.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
    }

    public static final <R> Object withResumed(LifecycleOwner lifecycleOwner, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return aVar.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
    }

    public static final <R> Object withStarted(LifecycleOwner lifecycleOwner, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.STARTED;
        la.d dVar = p0.f1961a;
        fa.d dVar2 = p.f2435a.m;
        boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return aVar.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
    }

    public static final <R> Object withStateAtLeast(LifecycleOwner lifecycleOwner, Lifecycle.State state, s9.a aVar, i9.e<? super R> eVar) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            la.d dVar = p0.f1961a;
            fa.d dVar2 = p.f2435a.m;
            boolean zIsDispatchNeeded = dVar2.isDispatchNeeded(eVar.getContext());
            if (!zIsDispatchNeeded) {
                if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                    if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                        return aVar.invoke();
                    }
                } else {
                    throw new LifecycleDestroyedException();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, dVar2, new AnonymousClass2(aVar), eVar);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }
}
