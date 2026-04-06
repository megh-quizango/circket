package androidx.lifecycle;

import androidx.annotation.MainThread;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.i1;
import ea.p0;
import ja.p;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class BlockRunner<T> {
    private final s9.e block;
    private i1 cancellationJob;
    private final CoroutineLiveData<T> liveData;
    private final s9.a onDone;
    private i1 runningJob;
    private final c0 scope;
    private final long timeoutInMs;

    /* JADX INFO: renamed from: androidx.lifecycle.BlockRunner$cancel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.BlockRunner$cancel$1", f = "CoroutineLiveData.kt", l = {182}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass1 extends k9.j implements s9.e {
        int label;
        final /* synthetic */ BlockRunner<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BlockRunner<T> blockRunner, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.this$0 = blockRunner;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass1(this.this$0, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                long j10 = ((BlockRunner) this.this$0).timeoutInMs;
                this.label = 1;
                if (f0.o(j10, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            if (!((BlockRunner) this.this$0).liveData.hasActiveObservers()) {
                i1 i1Var = ((BlockRunner) this.this$0).runningJob;
                if (i1Var != null) {
                    i1Var.cancel(null);
                }
                ((BlockRunner) this.this$0).runningJob = null;
            }
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.BlockRunner$maybeRun$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.BlockRunner$maybeRun$1", f = "CoroutineLiveData.kt", l = {170}, m = "invokeSuspend", v = 1)
    public static final class C06901 extends k9.j implements s9.e {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ BlockRunner<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06901(BlockRunner<T> blockRunner, i9.e<? super C06901> eVar) {
            super(2, eVar);
            this.this$0 = blockRunner;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C06901 c06901 = new C06901(this.this$0, eVar);
            c06901.L$0 = obj;
            return c06901;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((C06901) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                LiveDataScopeImpl liveDataScopeImpl = new LiveDataScopeImpl(((BlockRunner) this.this$0).liveData, ((c0) this.L$0).getCoroutineContext());
                s9.e eVar = ((BlockRunner) this.this$0).block;
                this.label = 1;
                if (eVar.invoke(liveDataScopeImpl, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            ((BlockRunner) this.this$0).onDone.invoke();
            return r0.f1833a;
        }
    }

    public BlockRunner(CoroutineLiveData<T> liveData, s9.e block, long j10, c0 scope, s9.a onDone) {
        s.g(liveData, "liveData");
        s.g(block, "block");
        s.g(scope, "scope");
        s.g(onDone, "onDone");
        this.liveData = liveData;
        this.block = block;
        this.timeoutInMs = j10;
        this.scope = scope;
        this.onDone = onDone;
    }

    @MainThread
    public final void cancel() {
        if (this.cancellationJob != null) {
            throw new IllegalStateException("Cancel call cannot happen without a maybeRun");
        }
        c0 c0Var = this.scope;
        la.d dVar = p0.f1961a;
        this.cancellationJob = f0.J(c0Var, p.f2435a.m, new AnonymousClass1(this, null), 2);
    }

    @MainThread
    public final void maybeRun() {
        i1 i1Var = this.cancellationJob;
        if (i1Var != null) {
            i1Var.cancel(null);
        }
        this.cancellationJob = null;
        if (this.runningJob != null) {
            return;
        }
        this.runningJob = f0.J(this.scope, null, new C06901(this, null), 3);
    }
}
