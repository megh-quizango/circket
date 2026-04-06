package androidx.lifecycle;

import androidx.annotation.MainThread;
import ea.c0;
import ea.f0;
import ea.p0;
import ea.r0;
import ja.p;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class EmittedSource implements r0 {
    private boolean disposed;
    private final MediatorLiveData<?> mediator;
    private final LiveData<?> source;

    /* JADX INFO: renamed from: androidx.lifecycle.EmittedSource$dispose$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.EmittedSource$dispose$1", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass1 extends k9.j implements s9.e {
        int label;

        public AnonymousClass1(i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<d9.r0> create(Object obj, i9.e<?> eVar) {
            return EmittedSource.this.new AnonymousClass1(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super d9.r0> eVar) {
            return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(d9.r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
            EmittedSource.this.removeSource();
            return d9.r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.EmittedSource$disposeNow$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.EmittedSource$disposeNow$2", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass2 extends k9.j implements s9.e {
        int label;

        public AnonymousClass2(i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<d9.r0> create(Object obj, i9.e<?> eVar) {
            return EmittedSource.this.new AnonymousClass2(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super d9.r0> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(d9.r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.bumptech.glide.d.p0(obj);
            EmittedSource.this.removeSource();
            return d9.r0.f1833a;
        }
    }

    public EmittedSource(LiveData<?> source, MediatorLiveData<?> mediator) {
        s.g(source, "source");
        s.g(mediator, "mediator");
        this.source = source;
        this.mediator = mediator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    public final void removeSource() {
        if (this.disposed) {
            return;
        }
        this.mediator.removeSource(this.source);
        this.disposed = true;
    }

    @Override // ea.r0
    public void dispose() {
        la.d dVar = p0.f1961a;
        f0.J(com.bumptech.glide.d.b(p.f2435a.m), null, new AnonymousClass1(null), 3);
    }

    public final Object disposeNow(i9.e<? super d9.r0> eVar) {
        la.d dVar = p0.f1961a;
        Object objJ0 = f0.j0(p.f2435a.m, new AnonymousClass2(null), eVar);
        return objJ0 == j9.a.f2417j ? objJ0 : d9.r0.f1833a;
    }
}
