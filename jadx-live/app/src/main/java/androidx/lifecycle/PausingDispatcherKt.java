package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.h1;
import ea.i1;
import ea.p0;
import ja.p;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class PausingDispatcherKt {

    /* JADX INFO: renamed from: androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.jvm.kt", l = {213}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass2 extends k9.j implements s9.e {
        final /* synthetic */ s9.e $block;
        final /* synthetic */ Lifecycle.State $minState;
        final /* synthetic */ Lifecycle $this_whenStateAtLeast;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Lifecycle lifecycle, Lifecycle.State state, s9.e eVar, i9.e<? super AnonymousClass2> eVar2) {
            super(2, eVar2);
            this.$this_whenStateAtLeast = lifecycle;
            this.$minState = state;
            this.$block = eVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_whenStateAtLeast, this.$minState, this.$block, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super T> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            LifecycleController lifecycleController;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                lifecycleController = (LifecycleController) this.L$0;
                try {
                    com.bumptech.glide.d.p0(obj);
                    lifecycleController.finish();
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    lifecycleController.finish();
                    throw th;
                }
            }
            com.bumptech.glide.d.p0(obj);
            i1 i1Var = (i1) ((c0) this.L$0).getCoroutineContext().get(h1.f1945j);
            if (i1Var == null) {
                throw new IllegalStateException("when[State] methods should have a parent job");
            }
            PausingDispatcher pausingDispatcher = new PausingDispatcher();
            LifecycleController lifecycleController2 = new LifecycleController(this.$this_whenStateAtLeast, this.$minState, pausingDispatcher.dispatchQueue, i1Var);
            try {
                s9.e eVar = this.$block;
                this.L$0 = lifecycleController2;
                this.label = 1;
                obj = f0.j0(pausingDispatcher, eVar, this);
                if (obj == aVar) {
                    return aVar;
                }
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                return obj;
            } catch (Throwable th2) {
                th = th2;
                lifecycleController = lifecycleController2;
                lifecycleController.finish();
                throw th;
            }
        }
    }

    @d9.e
    public static final <T> Object whenCreated(LifecycleOwner lifecycleOwner, s9.e eVar, i9.e<? super T> eVar2) {
        return whenCreated(lifecycleOwner.getLifecycle(), eVar, eVar2);
    }

    @d9.e
    public static final <T> Object whenResumed(LifecycleOwner lifecycleOwner, s9.e eVar, i9.e<? super T> eVar2) {
        return whenResumed(lifecycleOwner.getLifecycle(), eVar, eVar2);
    }

    @d9.e
    public static final <T> Object whenStarted(LifecycleOwner lifecycleOwner, s9.e eVar, i9.e<? super T> eVar2) {
        return whenStarted(lifecycleOwner.getLifecycle(), eVar, eVar2);
    }

    @d9.e
    public static final <T> Object whenStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, s9.e eVar, i9.e<? super T> eVar2) {
        la.d dVar = p0.f1961a;
        return f0.j0(p.f2435a.m, new AnonymousClass2(lifecycle, state, eVar, null), eVar2);
    }

    @d9.e
    public static final <T> Object whenCreated(Lifecycle lifecycle, s9.e eVar, i9.e<? super T> eVar2) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.CREATED, eVar, eVar2);
    }

    @d9.e
    public static final <T> Object whenResumed(Lifecycle lifecycle, s9.e eVar, i9.e<? super T> eVar2) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.RESUMED, eVar, eVar2);
    }

    @d9.e
    public static final <T> Object whenStarted(Lifecycle lifecycle, s9.e eVar, i9.e<? super T> eVar2) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.STARTED, eVar, eVar2);
    }
}
