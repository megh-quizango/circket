package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import d9.r0;
import ea.c0;
import ga.w;
import ha.k;
import ha.m;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FlowExtKt {

    /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {92}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass1 extends k9.j implements s9.e {
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Lifecycle.State $minActiveState;
        final /* synthetic */ ha.j $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @k9.e(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {92}, m = "invokeSuspend", v = 1)
        public static final class C01231 extends k9.j implements s9.e {
            final /* synthetic */ w $$this$callbackFlow;
            final /* synthetic */ ha.j $this_flowWithLifecycle;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01231(ha.j jVar, w wVar, i9.e<? super C01231> eVar) {
                super(2, eVar);
                this.$this_flowWithLifecycle = jVar;
                this.$$this$callbackFlow = wVar;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new C01231(this.$this_flowWithLifecycle, this.$$this$callbackFlow, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((C01231) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                int i10 = this.label;
                if (i10 == 0) {
                    com.bumptech.glide.d.p0(obj);
                    ha.j jVar = this.$this_flowWithLifecycle;
                    final w wVar = this.$$this$callbackFlow;
                    k kVar = new k() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
                        @Override // ha.k
                        public final Object emit(T t2, i9.e<? super r0> eVar) {
                            Object objE = ((ga.i) wVar).m.e(eVar, t2);
                            return objE == j9.a.f2417j ? objE : r0.f1833a;
                        }
                    };
                    this.label = 1;
                    if (jVar.collect(kVar, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.bumptech.glide.d.p0(obj);
                }
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, ha.j jVar, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = jVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // s9.e
        public final Object invoke(w wVar, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(wVar, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            c0 c0Var;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                w wVar = (w) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                C01231 c01231 = new C01231(this.$this_flowWithLifecycle, wVar, null);
                this.L$0 = wVar;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c01231, this) == aVar) {
                    return aVar;
                }
                c0Var = wVar;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0Var = (w) this.L$0;
                com.bumptech.glide.d.p0(obj);
            }
            ((ga.i) c0Var).n(null);
            return r0.f1833a;
        }
    }

    public static final <T> ha.j flowWithLifecycle(ha.j jVar, Lifecycle lifecycle, Lifecycle.State minActiveState) {
        s.g(jVar, "<this>");
        s.g(lifecycle, "lifecycle");
        s.g(minActiveState, "minActiveState");
        return m.d(new AnonymousClass1(lifecycle, minActiveState, jVar, null));
    }

    public static /* synthetic */ ha.j flowWithLifecycle$default(ha.j jVar, Lifecycle lifecycle, Lifecycle.State state, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(jVar, lifecycle, state);
    }
}
